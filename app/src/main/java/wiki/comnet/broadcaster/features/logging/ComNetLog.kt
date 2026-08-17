package wiki.comnet.broadcaster.features.logging

import android.util.Log

/**
 * Drop-in replacement for [android.util.Log] that writes to logcat only.
 */
object ComNetLog {
    fun v(tag: String, message: String, throwable: Throwable? = null) {
        if (throwable != null) Log.v(tag, message, throwable) else Log.v(tag, message)
    }

    fun d(tag: String, message: String, throwable: Throwable? = null) {
        if (throwable != null) Log.d(tag, message, throwable) else Log.d(tag, message)
    }

    fun i(tag: String, message: String, throwable: Throwable? = null) {
        if (throwable != null) Log.i(tag, message, throwable) else Log.i(tag, message)
    }

    fun w(tag: String, message: String, throwable: Throwable? = null) {
        if (throwable != null) Log.w(tag, message, throwable) else Log.w(tag, message)
    }

    fun e(tag: String, message: String, throwable: Throwable? = null) {
        if (throwable != null) Log.e(tag, message, throwable) else Log.e(tag, message)
    }

    fun wtf(tag: String, message: String, throwable: Throwable? = null) {
        if (throwable != null) Log.wtf(tag, message, throwable) else Log.wtf(tag, message)
    }
}
