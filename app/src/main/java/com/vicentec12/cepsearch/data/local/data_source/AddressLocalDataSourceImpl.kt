package com.vicentec12.cepsearch.data.local.data_source

import com.vicentec12.cepsearch.data.local.dao.AddressDao
import com.vicentec12.cepsearch.data.local.entity.AddressEntity

class AddressLocalDataSourceImpl(
    private val addressDao: AddressDao
) : AddressLocalDataSource {

    override suspend fun getAddressByCep(cep: String) =
        addressDao.getAddressByCep(cep)

    override suspend fun add(addressEntity: AddressEntity) =
        addressDao.add(addressEntity)
}
