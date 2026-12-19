package io.github.ccch1mneyyy.dsh_app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import dagger.hilt.android.HiltAndroidApp

/** DSHVM: Hilt-enabled application so the Wayondroid engine modules share one Hilt component. */
@HiltAndroidApp
class DshVmApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val nm = getSystemService(NotificationManager::class.java)
            nm.createNotificationChannel(
                NotificationChannel("vine_vm_running", "Running VMs", NotificationManager.IMPORTANCE_LOW).apply {
                    description = "Shown while a Wayondroid virtual machine is active"
                    setShowBadge(false)
                },
            )
            nm.createNotificationChannel(
                NotificationChannel("vine_rom_download", "ROM Downloads", NotificationManager.IMPORTANCE_LOW).apply {
                    description = "Progress notifications for ROM image downloads"
                    setShowBadge(false)
                },
            )
        }
    }
}
