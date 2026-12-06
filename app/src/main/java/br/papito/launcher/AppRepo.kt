package br.papito.launcher

import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable

/** Lista os apps instalados, encontra por nome e abre. */
class AppRepo(private val ctx: Context) {

    data class App(val label: String, val pkg: String, val norm: String)

    private val pm = ctx.packageManager
    private val prefs = ctx.getSharedPreferences("papito", Context.MODE_PRIVATE)
    private var cache: List<App>? = null
    private var cacheAt = 0L

    fun list(): List<App> {
        val now = System.currentTimeMillis()
        cache?.let { if (now - cacheAt < 30_000) return it }
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val result = pm.queryIntentActivities(intent, 0)
            .filter { it.activityInfo.packageName != ctx.packageName }
            .map {
                val label = it.loadLabel(pm).toString()
                App(label, it.activityInfo.packageName, Text.norm(label))
            }
            .distinctBy { it.pkg }
            .sortedBy { it.norm }
        cache = result
        cacheAt = now
        return result
    }

    fun isInstalled(pkg: String): Boolean = pm.getLaunchIntentForPackage(pkg) != null

    fun launch(pkg: String): Boolean = try {
        val i = pm.getLaunchIntentForPackage(pkg)
        if (i == null) false else {
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            ctx.startActivity(i)
            true
        }
    } catch (e: Exception) {
        false
    }

    fun icon(pkg: String): Drawable? = try {
        pm.getApplicationIcon(pkg)
    } catch (e: Exception) {
        null
    }

    fun label(pkg: String): String = try {
        pm.getApplicationLabel(pm.getApplicationInfo(pkg, 0)).toString()
    } catch (e: Exception) {
        ""
    }

    /** Qual app abre este ícone: o escolhido por você, um conhecido, ou um parecido pelo nome. */
    fun tilePackage(t: Tile): String? {
        prefs.getString("tile_" + t.key, null)?.let { if (isInstalled(it)) return it }
        t.packages.firstOrNull { isInstalled(it) }?.let { return it }
        return list().firstOrNull { app ->
            t.keywords.any { k -> app.norm.contains(k) || app.pkg.lowercase().contains(k.replace(" ", "")) }
        }?.pkg
    }

    fun setTilePackage(t: Tile, pkg: String) {
        prefs.edit().putString("tile_" + t.key, pkg).apply()
    }

    /** Acha um app pelo nome falado ("waze", "you tube", "netflix"...). */
    fun findByName(query: String): App? {
        val q = Text.norm(query)
        if (q.length < 2) return null
        val apps = list()
        val compact = q.replace(" ", "")
        apps.firstOrNull { it.norm == q || it.norm.replace(" ", "") == compact }?.let { return it }
        apps.firstOrNull { it.norm.startsWith(q) }?.let { return it }
        apps.firstOrNull { it.norm.contains(q) }?.let { return it }
        apps.filter { it.norm.length >= 3 && q.contains(it.norm) }
            .maxByOrNull { it.norm.length }?.let { return it }
        val best = apps.map { it to Text.similarity(it.norm, q) }.maxByOrNull { it.second }
        return if (best != null && best.second >= 0.6) best.first else null
    }

    fun flag(name: String): Boolean = prefs.getBoolean(name, false)

    fun setFlag(name: String) {
        prefs.edit().putBoolean(name, true).apply()
    }
}
