package com.example.tiffin.data

import android.util.Log

// Defines the analytics events used by the app
interface Analytics {

    fun trackEvent(eventName: String)
}

// Logs analytics events to Logcat for debugging
class LogcatAnalytics : Analytics {

    override fun trackEvent(eventName: String) {
        Log.d("TiffinAnalytics", "Event: $eventName")
    }
}