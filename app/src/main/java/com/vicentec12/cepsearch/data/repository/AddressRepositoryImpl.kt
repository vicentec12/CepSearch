package com.vicentec12.cepsearch.data.repository

import com.vicentec12.cepsearch.data.local.data_source.AddressLocalDataSource
import com.vicentec12.cepsearch.data.mapper.toDto
import com.vicentec12.cepsearch.data.mapper.toEntity
import com.vicentec12.cepsearch.data.remote.data_source.AddressRemoteDataSource
import com.vicentec12.cepsearch.data.remote.dto.AddressDto
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class AddressRepositoryImpl(
    private val remoteDataSource: AddressRemoteDataSource,
    private val localDataSource: AddressLocalDataSource,
    private val coroutineDispatcher: CoroutineDispatcher,
) : AddressRepository {

    override fun getAddress(cep: String): Flow<AddressDto> = flow {
        val result = runCatching {
            localDataSource.getAddressByCep(cep)
        }.getOrNull()
        if (result != null) {
            emit(result.toDto())
        } else {
            emit(
                remoteDataSource.getAddress(cep).also {
                    runCatching { localDataSource.add(it.toEntity()) }
                }
            )
        }
    }.flowOn(coroutineDispatcher)
}
