package com.kykara4a.rickandmortypediaapp.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.kykara4a.rickandmortypediaapp.data.local.dao.CharacterDao
import com.kykara4a.rickandmortypediaapp.data.local.entity.CharacterEntity

@Database(
    entities = [CharacterEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun characterDao(): CharacterDao
}
