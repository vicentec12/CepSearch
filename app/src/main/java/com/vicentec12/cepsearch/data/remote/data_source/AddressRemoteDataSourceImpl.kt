package com.vicentec12.cepsearch.data.remote.data_source

import com.vicentec12.cepsearch.data.remote.service.AddressService

class AddressRemoteDataSourceImpl(
    private val service: AddressService
) : AddressRemoteDataSource {

    override suspend fun getAddress(cep: String) = service.getAddress(cep)
}