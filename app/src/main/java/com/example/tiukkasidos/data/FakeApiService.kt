package com.example.tightcouplingdemo.data

import kotlinx.coroutines.delay

class FakeApiService {

    suspend fun fetchUsers(): List<String> {
        delay(1500) // simuloitu verkko viive
        return listOf(
            "Matti Meikäläinen",
            "Maija Mallikas",
            "Ville Virtanen"
        )
    }
}