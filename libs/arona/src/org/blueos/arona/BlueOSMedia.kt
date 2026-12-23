/*
 * SPDX-FileCopyrightText: 2026 m89wppy (BlueOS)
 * SPDX-License-Identifier: Apache-2.0
 *
 * Part of BlueOS by m89wppy: https://github.com/m89wppy/BlueOS
 * Reusing this code (as it is, changed or renamed)? Keep this notice, copy NOTICE and say
 * "based on BlueOS by m89wppy" with the link in your project's description. See LICENSE.
 */

package org.blueos.arona

import android.content.BroadcastReceiver
import android.content.ContentResolver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.database.ContentObserver
import android.os.Handler
import android.os.HandlerThread
import android.os.PowerManager
import android.os.Process
import android.os.SystemClock
import android.provider.Settings
import android.util.Log
import java.io.File

/**
 * 1.1.1 «Автосмена»: the lobby, the chibis and the live character take turns by themselves, each by its own settings
 * ([BlueOSSettings.ROT_LOBBY]…). Everybody who shows them asks [now]; only SystemUI changes them ([start]): when the
 * screen goes off (nobody sees the change) or, while it is on, when the time is up. No alarms: it never wakes the phone.
 */
object BlueOSRotation {
    private const val TAG = "BlueOSRotation"

    enum class Kind(val key: String) {
        LOBBY(BlueOSSettings.ROT_LOBBY), CHIBI(BlueOSSettings.ROT_CHIBI), CHARACTER(BlueOSSettings.ROT_CHARACTER);

        val pool get() = key + "_pool"
        val order get() = key + "_order"
        val every get() = key + "_every"
        val limit get() = key + "_limit"
        val list get() = key + "_list"
        internal val now get() = key + "_now"
        internal val at get() = key + "_at"
        internal val seen get() = key + "_seen"
        internal val day get() = key + "_day"
    }

    private fun names(cr: ContentResolver, key: String): List<String> =
        Settings.Secure.getString(cr, key)?.split(';')?.filter { it.isNotBlank() }.orEmpty()

    /** Whose turn it is; null = off or not chosen yet: the user's own choice is shown. */
    @JvmStatic
    fun now(cr: ContentResolver, kind: Kind): List<String>? =
        if (Settings.Secure.getInt(cr, kind.key, 0) == 0) null else names(cr, kind.now).ifEmpty { null }

    /** Everyone there is on this phone, in the list's order (a character is her id). */
    fun all(kind: Kind): List<String> = when (kind) {
        Kind.LOBBY -> BlueOSLobbies.list().map { it.name }
        Kind.CHIBI -> BlueOSMedia.chibis().map { it.name.dropLast(4) }
        Kind.CHARACTER -> Character.entries.filter { it.available }.map { it.id.toString() }
    }

    fun picked(cr: ContentResolver, kind: Kind): List<String> = names(cr, kind.list)

    private fun pool(cr: ContentResolver, kind: Kind): List<String> {
        val all = all(kind)
        if (BlueOSSettings.int(cr, kind.pool) == 0) return all
        val want = picked(cr, kind).toSet()
        return all.filter { it in want }
    }

    private fun atOnce(cr: ContentResolver, kind: Kind) =
        if (kind == Kind.CHIBI) BlueOSSettings.int(cr, BlueOSSettings.ROT_CHIBI_COUNT).coerceIn(1, BlueOSMedia.CHIBI_MAX) else 1

    /** The user picked someone by hand while the turns are on: they are shown until the next change. */
    fun show(cr: ContentResolver, kind: Kind, names: List<String>) {
        if (Settings.Secure.getInt(cr, kind.key, 0) == 0) return
        Settings.Secure.putString(cr, kind.at, System.currentTimeMillis().toString())
        Settings.Secure.putString(cr, kind.now, names.joinToString(";"))
    }

    /** The next one(s); false = nobody to choose from. */
    fun advance(cr: ContentResolver, kind: Kind): Boolean {
        val pool = pool(cr, kind)
        if (pool.isEmpty()) return false
        val cur = names(cr, kind.now)
        val (next, seen) = pick(pool, cur, names(cr, kind.seen).toSet(), BlueOSSettings.int(cr, kind.order), atOnce(cr, kind))
        Settings.Secure.putString(cr, kind.seen, seen.joinToString(";"))
        Settings.Secure.putString(cr, kind.at, System.currentTimeMillis().toString())
        if (next != cur) Settings.Secure.putString(cr, kind.now, next.joinToString(";"))
        return true
    }

    /** [n] names from [pool] after [cur], and who has been shown in this round ([order] 0 = nobody twice in a round). */
    internal fun pick(pool: List<String>, cur: List<String>, seen: Set<String>, order: Int, n: Int): Pair<List<String>, Set<String>> {
        if (pool.size <= n) return pool to emptySet()
        val others = pool.filter { it !in cur }
        return when (order) {
            2 -> {
                val from = cur.lastOrNull()?.let { pool.indexOf(it) } ?: -1
                List(n) { pool[(from + 1 + it) % pool.size] } to emptySet()
            }
            1 -> (others.shuffled() + pool.filter { it in cur }.shuffled()).take(n) to emptySet()
            else -> {
                val fresh = others.filter { it !in seen }.shuffled().take(n)
                if (fresh.size == n) fresh to (seen.filter { it in pool }.toSet() + cur.filter { it in pool } + fresh)
                else {
                    // everybody has been shown: a new round, starting with those who weren't there just now
                    val more = (others.filter { it !in fresh }.shuffled() + pool.filter { it in cur }.shuffled()).take(n - fresh.size)
                    (fresh + more) to (fresh + more).toSet()
                }
            }
        }
    }

    private var engine: Engine? = null

    /** SystemUI only. [busy]: don't change it now (the open lobby); call the returned action when it isn't any more. */
    fun start(context: Context, busy: (Kind) -> Boolean): Runnable {
        val e = engine ?: Engine(context.applicationContext ?: context, busy).also { engine = it }
        return Runnable { e.handler.post { e.tick() } }
    }

    private class Engine(app: Context, private val busy: (Kind) -> Boolean) {
        private val cr = app.contentResolver
        private val power = app.getSystemService(PowerManager::class.java)
        // reads folders with hundreds of files: never on SystemUI's main thread
        val handler = Handler(HandlerThread(TAG, Process.THREAD_PRIORITY_BACKGROUND).apply { start() }.looper)
        private val timer = Runnable { tick() }

        init {
            app.registerReceiver(object : BroadcastReceiver() {
                override fun onReceive(c: Context, i: Intent) = tick(screenOff = i.action == Intent.ACTION_SCREEN_OFF)
            }, IntentFilter().apply { addAction(Intent.ACTION_SCREEN_ON); addAction(Intent.ACTION_SCREEN_OFF) },
                null, handler, Context.RECEIVER_NOT_EXPORTED)
            val changed = object : ContentObserver(handler) {
                override fun onChange(selfChange: Boolean) = tick(settings = true)
            }
            val keys = Kind.entries.flatMap { listOf(it.key, it.pool, it.every, it.limit, it.list) } + BlueOSSettings.ROT_CHIBI_COUNT
            keys.forEach { cr.registerContentObserver(Settings.Secure.getUriFor(it), false, changed) }
            handler.post { tick() }
        }

        fun tick(screenOff: Boolean = false, settings: Boolean = false) {
            handler.removeCallbacks(timer)
            var wait = Long.MAX_VALUE
            for (kind in Kind.entries) try {
                wait = minOf(wait, turn(kind, screenOff, settings))
            } catch (e: Exception) {
                Log.w(TAG, "can't change ${kind.key}", e)
            }
            if (wait != Long.MAX_VALUE && power?.isInteractive == true) handler.postDelayed(timer, wait + 500)
        }

        /** Changes [kind] if it is time; returns how long until the next time, or Long.MAX_VALUE (nothing to wait for). */
        private fun turn(kind: Kind, screenOff: Boolean, settings: Boolean): Long {
            if (Settings.Secure.getInt(cr, kind.key, 0) == 0) return Long.MAX_VALUE
            val every = BlueOSSettings.int(cr, kind.every).coerceIn(0, 7 * 24 * 60) * 60_000L
            val cur = names(cr, kind.now)
            if (cur.isEmpty() || (settings && !fits(kind, cur))) {          // the first one isn't counted as a change
                if (busy(kind)) return Long.MAX_VALUE
                return if (advance(cr, kind) && every > 0) every else Long.MAX_VALUE
            }
            val at = Settings.Secure.getString(cr, kind.at)?.toLongOrNull() ?: 0L
            val past = System.currentTimeMillis() - at
            val due = if (every == 0L) screenOff else past >= every || past < 0
            if (!due) return if (every > 0) every - past else Long.MAX_VALUE
            if (busy(kind) || !countToday(kind) || !advance(cr, kind)) return Long.MAX_VALUE
            return if (every > 0) every else Long.MAX_VALUE
        }

        private fun fits(kind: Kind, cur: List<String>): Boolean {
            val pool = pool(cr, kind)
            return pool.isEmpty() || (pool.containsAll(cur) && cur.size == minOf(atOnce(cr, kind), pool.size))
        }

        /** «Сколько раз менять за день»: true = one more change is allowed (and counted). */
        private fun countToday(kind: Kind): Boolean {
            val limit = BlueOSSettings.int(cr, kind.limit)
            if (limit <= 0) return true
            val today = java.time.LocalDate.now().toEpochDay()
            val (day, n) = Settings.Secure.getString(cr, kind.day)?.split(':')?.mapNotNull { it.toLongOrNull() }
                ?.takeIf { it.size == 2 } ?: listOf(today, 0L)
            val done = if (day == today) n else 0L
            if (done >= limit) return false
            Settings.Secure.putString(cr, kind.day, "$today:${done + 1}")
            return true
        }
    }
}

/**
 * 0.8.1: where the characters' files are. A build made with the game's files has them on /product; a public build
 * (no files from the game) gets them from the user — Settings → «Файлы персонажа» (BlueOSAssetsActivity) copies them
 * to /data/misc/blueos in the same layout (sepolicy blueos_media_file: Settings writes, SystemUI, Launcher3 and
 * Wallpaper & style read). /product wins when both have a file.
 */
object BlueOSMedia {
    const val PRODUCT = "/product/media/blueos"
    const val ADDED = "/data/misc/blueos"

    /** [rel] on /product if [probe] (a file in it, or the folder itself) is there, else the user's copy. */
    @JvmStatic
    fun dir(rel: String, probe: String? = null): String =
        if (exists("$PRODUCT/$rel", probe)) "$PRODUCT/$rel" else "$ADDED/$rel"

    /** [probe] in [rel] on /product or in the user's copy. */
    @JvmStatic
    fun has(rel: String, probe: String): Boolean = exists("$PRODUCT/$rel", probe) || exists("$ADDED/$rel", probe)

    /** 0.9: the 3D chibis' folder under [ADDED] (Settings' importer puts every usable .glb of the user's here). */
    const val CHIBI = "chibi"

    /** 0.9: the user's chibi models, by name; names in [hidden] (without .glb) are left out. */
    @JvmStatic
    fun chibis(hidden: Set<String> = emptySet()): List<File> =
        (File("$ADDED/$CHIBI").listFiles { f -> f.isFile && f.name.endsWith(".glb", true) } ?: emptyArray())
            .filter { it.name.dropLast(4) !in hidden }
            .sortedBy { it.name.lowercase() }

    /** 0.9: at most this many chibis on the screen at once (each one costs: 3 ≈ 43 % of a core idle). */
    const val CHIBI_MAX = 5
    /** 0.9: how many are on the screen before the user picks (a whole collection is ~290 models). */
    const val CHIBI_FIRST = 3

    /**
     * 0.9: the chibis on the screen. [shown] = Secure blueos_chibi_shown (names without .glb, ';'); null = never
     * picked → the first [CHIBI_FIRST]. A new import adds nobody (the user: all 200-odd models came on at once).
     */
    @JvmStatic
    fun chibisShown(shown: String?): List<File> {
        val all = chibis()
        val want = shown?.split(';')?.filter { it.isNotBlank() }?.toSet() ?: return all.take(CHIBI_FIRST)
        return all.filter { it.name.dropLast(4) in want }.take(CHIBI_MAX)
    }

    /** 1.1.1: the chibis on the screen now: whose turn it is with «Автосмена», else the user's own choice. */
    @JvmStatic
    fun chibisNow(cr: ContentResolver): List<File> {
        BlueOSRotation.now(cr, BlueOSRotation.Kind.CHIBI)?.let { turn ->
            chibisShown(turn.joinToString(";")).ifEmpty { null }?.let { return it }
        }
        return chibisShown(Settings.Secure.getString(cr, BlueOSSettings.CHIBI_SHOWN))
    }

    // asked often (BlueOSSettings reads «is there a character» with every setting) — a file check every 2 s is plenty
    private val cache = HashMap<String, Pair<Long, Boolean>>()

    private fun exists(dir: String, probe: String?): Boolean {
        val key = "$dir/${probe ?: ""}"
        val now = SystemClock.uptimeMillis()
        synchronized(cache) { cache[key]?.let { (at, v) -> if (now - at < 2000) return v } }
        val v = if (probe == null) File(dir).isDirectory else File(dir, probe).isFile
        synchronized(cache) { cache[key] = now to v }
        return v
    }
}
