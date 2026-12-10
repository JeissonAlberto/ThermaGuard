package com.jeissonalberto.thermaguard.data

import android.content.Context
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/** Single-process gate shared by foreground and WorkManager writes and deletion. */
object HistoryPrivacy {
    private val mutex = Mutex()
    private fun prefs(context: Context) = context.getSharedPreferences("telemetry_preferences", Context.MODE_PRIVATE)
    fun isEnabled(context: Context): Boolean = prefs(context).getBoolean("history_enabled", false)
    suspend fun setEnabled(context: Context, enabled: Boolean) = mutex.withLock {
        check(prefs(context).edit().putBoolean("history_enabled", enabled).commit())
        if (!enabled) ThermalDatabase.getInstance(context).thermalDao().deleteAll()
    }
    suspend fun clear(context: Context) = mutex.withLock {
        ThermalDatabase.getInstance(context).thermalDao().deleteAll()
    }
    suspend fun maintain(context: Context, cutoff: Long, snapshot: ThermalSnapshot?) = mutex.withLock {
        val dao = ThermalDatabase.getInstance(context).thermalDao()
        if (!isEnabled(context)) {
            dao.deleteAll()
        } else {
            dao.deleteOlderThan(cutoff)
            if (snapshot != null && snapshot.timestamp >= cutoff) dao.insert(snapshot)
        }
    }
}
