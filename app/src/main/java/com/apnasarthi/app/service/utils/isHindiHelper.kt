package com.apnasarthi.app.service.utils

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate

fun isHindiHelper(): Boolean {
    getCurrentLanguage()
    return getCurrentLanguage().startsWith("hi")
}

fun getCurrentLanguage(): String {
    val locales = AppCompatDelegate.getApplicationLocales()
    return locales[0]?.language ?: "en"
}