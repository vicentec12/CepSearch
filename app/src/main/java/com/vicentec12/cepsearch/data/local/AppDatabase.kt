package com.vicentec12.cepsearch.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.vicentec12.cepsearch.data.local.dao.AddressDao
import com.vicentec12.cepsearch.data.local.entity.AddressEntity

@Database(
    entities = [
        AddressEntity::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun addressDao(): AddressDao
    companion object {
        const val DATABASE_NAME = "cep_search.db"
    }
}
