package com.vicentec12.cepsearch.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(
    tableName = "address",
    indices = [Index(value = ["cep"], unique = true)]
)
data class AddressEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    @ColumnInfo("cep") val cep: String,
    @ColumnInfo("logradouro") val publicPlace: String?,
    @ColumnInfo("complemento") val complement: String?,
    @ColumnInfo("bairro") val district: String?,
    @ColumnInfo("localidade") val city: String,
    @ColumnInfo("estado") val state: String,
)
