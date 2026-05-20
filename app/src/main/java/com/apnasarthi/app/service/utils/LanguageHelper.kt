package com.apnasarthi.app.service.utils

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

object LanguageHelper {

    fun changeLanguage(
        activity: Activity,
        language: String
    ) {

        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(language)
        )

//        val intent = activity.packageManager
//            .getLaunchIntentForPackage(activity.packageName)
//
//        intent?.addFlags(
//            Intent.FLAG_ACTIVITY_NEW_TASK or
//                    Intent.FLAG_ACTIVITY_CLEAR_TASK
//        )
//
//        activity.startActivity(intent)
//
//        activity.finish()

        activity.window.decorView.animate()
            .alpha(0f)
            .setDuration(200)
            .withEndAction {
                val intent = activity.packageManager
                    .getLaunchIntentForPackage(activity.packageName)

                intent?.addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
                )

                activity.startActivity(intent)
                activity.finish()
            }
    }
}