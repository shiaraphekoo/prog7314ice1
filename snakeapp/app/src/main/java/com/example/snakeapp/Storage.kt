package com.example.snakeapp

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object Storage {
    private const val PREFS = "snake_prefs"
    private const val USERS_KEY = "users"
    private const val LEADERBOARD_KEY = "leaderboard"
    private const val CURRENT_USER_KEY = "current_user"


    fun register(context: Context, email: String, username: String, password: String): Boolean {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val usersJson = prefs.getString(USERS_KEY, "{}") ?: "{}"
        val users = JSONObject(usersJson)
        if (users.has(email)) return false

        val userObj = JSONObject()
        userObj.put("username", username)
        userObj.put("password", password)
        users.put(email, userObj)


        prefs.edit().putString(USERS_KEY, users.toString()).apply()
        prefs.edit().putString(CURRENT_USER_KEY, email).apply()
        return true
    }

    fun login(context: Context, email: String, password: String): Boolean {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val usersJson = prefs.getString(USERS_KEY, "{}") ?: "{}"
        val users = JSONObject(usersJson)
        if (!users.has(email)) return false
        val userObj = users.getJSONObject(email)
        if (userObj.getString("password") != password) return false


        prefs.edit().putString(CURRENT_USER_KEY, email).apply()
        return true
    }


    fun currentUsername(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val email = prefs.getString(CURRENT_USER_KEY, null) ?: return "Player"
        val users = JSONObject(prefs.getString(USERS_KEY, "{}") ?: "{}")
        return if (users.has(email)) users.getJSONObject(email).getString("username") else "Player"
    }

    fun saveScore(context: Context, entry: ScoreEntry) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val arrJson = prefs.getString(LEADERBOARD_KEY, "[]") ?: "[]"
        val arr = JSONArray(arrJson)


// add
        val newObj = JSONObject()
        newObj.put("username", entry.username)
        newObj.put("score", entry.score)
        arr.put(newObj)


// convert to list, sort, trim to 10
        val list = mutableListOf<ScoreEntry>()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            list.add(ScoreEntry(o.getString("username"), o.getInt("score")))
        }
        list.sortByDescending { it.score }
        val trimmed = list.take(10)
        val newArr = JSONArray()
        for (e in trimmed) {
            val o = JSONObject()
            o.put("username", e.username)
            o.put("score", e.score)
            newArr.put(o)
        }


        prefs.edit().putString(LEADERBOARD_KEY, newArr.toString()).apply()
    }


    fun topScores(context: Context): List<ScoreEntry> {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val arrJson = prefs.getString(LEADERBOARD_KEY, "[]") ?: "[]"
        val arr = JSONArray(arrJson)
        val list = mutableListOf<ScoreEntry>()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            list.add(ScoreEntry(o.getString("username"), o.getInt("score")))
        }
        return list
    }
}