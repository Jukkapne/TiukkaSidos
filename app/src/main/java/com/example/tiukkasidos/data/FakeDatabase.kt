package com.example.tightcouplingdemo.data

class FakeDatabase {

    private val users = mutableListOf<String>()

    fun saveUsers(newUsers: List<String>) {
        users.clear()
        users.addAll(newUsers)
    }

    fun getAllUsers(): List<String> = users.toList()
}