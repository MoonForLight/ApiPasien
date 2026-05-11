package com.example.apipasien.utils

import android.content.Context

class SessionManager(context: Context) {

    private val pref =
        context.getSharedPreferences(
            "LOGIN_SESSION",
            Context.MODE_PRIVATE
        )

    fun saveToken(token: String) {

        pref.edit()
            .putString("TOKEN", token)
            .apply()
    }

    fun getToken(): String {

        return pref.getString(
            "TOKEN",
            ""
        ) ?: ""
    }

    fun saveName(name: String) {

        pref.edit()
            .putString("NAME", name)
            .apply()
    }

    fun getName(): String {

        return pref.getString(
            "NAME",
            ""
        ) ?: ""
    }

    fun clearSession() {

        pref.edit()
            .clear()
            .apply()
    }
}