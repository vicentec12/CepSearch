package com.vicentec12.cepsearch.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import com.vicentec12.cepsearch.data.local.entity.AddressEntity

@Dao
interface AddressDao {

    @Query("SELECT * FROM address WHERE cep = :cep")
    suspend fun getAddressByCep(cep: String): AddressEntity?

    @Insert
    suspend fun add(address: AddressEntity): Long
}
