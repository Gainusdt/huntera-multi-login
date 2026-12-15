package com.idris.hunteramulti

import android.app.Application
import android.app.ActivityManager
import android.os.Build
import android.os.Process
import android.webkit.WebView

/**
 * Runs once per process (the launcher process AND each of the 4 :accN
 * profile processes get their own instance). Before any WebView object
 * is created in a process, we give that process its own WebView data
 * directory suffix. That is what isolates cookies / localStorage /
 * IndexedDB per account slot -> each Huntera login persists on its own.
 */
class HunteraApp : Application() {

    override fun onCreate() {
        super.onCreate()

        val processName = currentProcessName() ?: return
        val suffix = processName.substringAfterLast(':', missingDelimiterValue = "main")

        // Must run before the first WebView is instantiated in this process.
        if (suffix != "main") {
            try {
                WebView.setDataDirectorySuffix(suffix)
            } catch (e: IllegalStateException) {
                // A WebView was already created in this process (shouldn't happen
                // here since this runs from Application.onCreate) - ignore safely.
            }
        }
    }

    private fun currentProcessName(): String? {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            return Application.getProcessName()
        }
        val pid = Process.myPid()
        val am = getSystemService(ACTIVITY_SERVICE) as ActivityManager
        return am.runningAppProcesses?.firstOrNull { it.pid == pid }?.processName
    }
}
