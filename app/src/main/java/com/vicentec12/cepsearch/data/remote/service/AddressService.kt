package com.vicentec12.cepsearch.data.remote.service

import com.vicentec12.cepsearch.data.remote.dto.AddressDto
import retrofit2.http.GET
import retrofit2.http.Path

interface AddressService {

    @GET("{cep}/json")
    suspend fun getAddress(
       @Path("cep") cep: String
    ): AddressDto
}
