package com.vicentec12.cepsearch.data.repository

import androidx.sqlite.SQLiteException
import com.vicentec12.cepsearch.data.local.data_source.AddressLocalDataSource
import com.vicentec12.cepsearch.data.mapper.toDto
import com.vicentec12.cepsearch.data.mapper.toEntity
import com.vicentec12.cepsearch.data.remote.data_source.AddressRemoteDataSource
import com.vicentec12.cepsearch.utils.mocks.mockAddressDto
import com.vicentec12.cepsearch.utils.mocks.mockAddressEntity
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.net.UnknownHostException
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class AddressRepositoryTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private val remoteDataSource = mockk<AddressRemoteDataSource>()
    private val localDataSource = mockk<AddressLocalDataSource>()
    private lateinit var repository: AddressRepository

    @Before
    fun setUp() {
        repository = AddressRepositoryImpl(
            localDataSource = localDataSource,
            remoteDataSource = remoteDataSource,
            coroutineDispatcher = testDispatcher,
        )
    }

    @Test
    fun `given getAddress when localDataSource returns null then call from remoteDataSource and save`() =
        runTest(testDispatcher) {
            // Arrange
            val dtoMock = mockAddressDto()
            val entityMock = dtoMock.toEntity()
            val cep = dtoMock.cep
            coEvery { localDataSource.getAddressByCep(cep) } returns null
            coEvery { remoteDataSource.getAddress(cep) } returns dtoMock
            // Act
            val result = repository.getAddress(cep).first()
            // Assert
            coVerify(exactly = 1) { localDataSource.getAddressByCep(cep) }
            coVerify(exactly = 1) { remoteDataSource.getAddress(cep) }
            coVerify(exactly = 1) { localDataSource.add(entityMock) }
            assertEquals(dtoMock, result)
        }

    @Test
    fun `given getAddress when localDataSource returns null and remoteDataSource throws an exception then catch exception`() =
        runTest(testDispatcher) {
            // Arrange
            val exception = UnknownHostException()
            var exceptionResult: Throwable? = null
            val dtoMock = mockAddressDto()
            val cep = dtoMock.cep
            coEvery { localDataSource.getAddressByCep(cep) } returns null
            coEvery { remoteDataSource.getAddress(cep) } throws exception
            // Act
            repository.getAddress(cep).catch {
                exceptionResult = it
            }.collect()
            // Assert
            coVerify(exactly = 1) { localDataSource.getAddressByCep(cep) }
            coVerify(exactly = 1) { remoteDataSource.getAddress(cep) }
            coVerify(exactly = 0) { localDataSource.add(any()) }
            assertEquals(exception, exceptionResult)
        }

    @Test
    fun `given getAddress when localDataSource throws an exception then call from remoteDataSource and save`() =
        runTest(testDispatcher) {
            // Arrange
            val dtoMock = mockAddressDto()
            val entityMock = dtoMock.toEntity()
            val cep = dtoMock.cep
            coEvery { localDataSource.getAddressByCep(cep) } throws SQLiteException()
            coEvery { remoteDataSource.getAddress(cep) } returns dtoMock
            // Act
            val result = repository.getAddress(cep).first()
            // Assert
            coVerify(exactly = 1) { localDataSource.getAddressByCep(cep) }
            coVerify(exactly = 1) { remoteDataSource.getAddress(cep) }
            coVerify(exactly = 1) { localDataSource.add(entityMock) }
            assertEquals(dtoMock, result)
        }

    @Test
    fun `given getAddress when localDataSource throws an exception on both functions then calls from remoteDataSource and returns dto`() =
        runTest(testDispatcher) {
            // Arrange
            val dtoMock = mockAddressDto()
            val entityMock = dtoMock.toEntity()
            val cep = dtoMock.cep
            coEvery { localDataSource.getAddressByCep(cep) } throws SQLiteException()
            coEvery { remoteDataSource.getAddress(cep) } returns dtoMock
            coEvery { localDataSource.add(entityMock) } throws SQLiteException()
            // Act
            val result = repository.getAddress(cep).first()
            // Assert
            coVerify(exactly = 1) { localDataSource.getAddressByCep(cep) }
            coVerify(exactly = 1) { remoteDataSource.getAddress(cep) }
            coVerify(exactly = 1) { localDataSource.add(entityMock) }
            assertEquals(dtoMock, result)
        }

    @Test
    fun `given getAddress when localDataSource returns dto then does not call from remoteDataSource and does not save`() =
        runTest(testDispatcher) {
            // Arrange
            val entityMock = mockAddressEntity()
            val cep = entityMock.cep
            coEvery { localDataSource.getAddressByCep(cep) } returns entityMock
            // Act
            val result = repository.getAddress(cep).first()
            // Assert
            coVerify(exactly = 1) { localDataSource.getAddressByCep(cep) }
            coVerify(exactly = 0) { remoteDataSource.getAddress(any()) }
            coVerify(exactly = 0) { localDataSource.add(any()) }
            assertEquals(entityMock.toDto(), result)
        }
}
