package com.vicentec12.cepsearch.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AddressDto(
    @SerializedName("cep") val cep: String,
    @SerializedName("logradouro") val publicPlace: String?,
    @SerializedName("complemento") val complement: String?,
    @SerializedName("bairro") val district: String?,
    @SerializedName("localidade") val city: String,
    @SerializedName("estado") val state: String,
)
