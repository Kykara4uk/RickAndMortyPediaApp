package com.kykara4a.rickandmortypediaapp.data.local.transaction

import androidx.room.withTransaction
import com.kykara4a.rickandmortypediaapp.data.local.db.AppDatabase

class DatabaseTransactionRunner(
    private val database: AppDatabase
) {

    suspend fun <R>invoke(call: suspend () -> R): R {
        return database.withTransaction {
            call.invoke()
        }
    }

}