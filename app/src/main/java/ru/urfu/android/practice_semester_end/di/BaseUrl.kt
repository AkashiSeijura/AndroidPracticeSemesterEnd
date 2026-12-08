package ru.urfu.android.practice_semester_end.di

import android.os.Build

/** В эмуляторе 10.0.2.2 — это компьютер, на котором он запущен. */
private const val EMULATOR_BASE_URL = "http://10.0.2.2:8080/"

/**
 * На реальном устройстве по USB сервер доступен через проброс порта:
 * `adb reverse tcp:8080 tcp:8080`.
 */
private const val DEVICE_BASE_URL = "http://localhost:8080/"

/** Адрес сервера событий: сам выбирается в зависимости от того, где запущено приложение. */
internal fun resolveBaseUrl(): String =
    if (isEmulator()) EMULATOR_BASE_URL else DEVICE_BASE_URL

private fun isEmulator(): Boolean =
    Build.FINGERPRINT.startsWith("generic") ||
        Build.FINGERPRINT.startsWith("unknown") ||
        Build.FINGERPRINT.contains("emulator") ||
        Build.HARDWARE.contains("goldfish") ||
        Build.HARDWARE.contains("ranchu") ||
        Build.MODEL.contains("sdk_gphone") ||
        Build.MODEL.contains("Emulator") ||
        Build.MODEL.contains("Android SDK built for") ||
        Build.PRODUCT.contains("sdk_gphone") ||
        Build.PRODUCT.contains("emulator") ||
        Build.PRODUCT.contains("simulator")
