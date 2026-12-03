
package com.peeboa.telex

import android.content.Context

class ProtectionSettings(context: Context) {

    private val preferences = context.getSharedPreferences(
        "peeboa_telex_settings",
        Context.MODE_PRIVATE
    )

    var protectionEnabled: Boolean
        get() = preferences.getBoolean("protection_enabled", true)
        set(value) {
            preferences.edit()
                .putBoolean("protection_enabled", value)
                .apply()
        }

    var unlockUntil: Long
        get() = preferences.getLong("unlock_until", 0L)
        set(value) {
            preferences.edit()
                .putLong("unlock_until", value)
                .apply()
        }
}
