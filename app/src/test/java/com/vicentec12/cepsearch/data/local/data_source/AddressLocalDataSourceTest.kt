package com.vicentec12.cepsearch.data.local.data_source

import com.vicentec12.cepsearch.data.local.dao.AddressDao
import com.vicentec12.cepsearch.utils.mocks.mockAddressEntity
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

class AddressLocalDataSourceTest {

    private val addressDao = mockk<AddressDao>()
    private lateinit var localDataSource: AddressLocalDataSource

    @Before
    fun setUp() {
        localDataSource = AddressLocalDataSourceImpl(addressDao)
    }

    @Test
    fun `given add when address has added then returns address id`() = runTest {
        // Arrange
        val addressMock = mockAddressEntity()
        coEvery { addressDao.add(addressMock) } returns addressMock.id
        // Act
        val result = localDataSource.add(addressMock)
        // Assert
        coVerify(exactly = 1) { addressDao.add(addressMock) }
        assertEquals(addressMock.id, result)
    }

    @Test(expected = RuntimeException::class)
    fun `given add when add error then throws RuntimeException`() = runTest {
        // Arrange
        val addressMock = mockAddressEntity()
        coEvery { addressDao.add(addressMock) } throws RuntimeException()
        // Act
        localDataSource.add(addressMock)
    }

    @Test
    fun `given getAddressByCep when success then returns address`() = runTest {
        // Arrange
        val addressMock = mockAddressEntity()
        coEvery { addressDao.getAddressByCep(addressMock.cep) } returns addressMock
        // Act
        val result = localDataSource.getAddressByCep(addressMock.cep)
        // Assert
        coVerify(exactly = 1) { addressDao.getAddressByCep(addressMock.cep) }
        assertEquals(addressMock, result)
    }

    @Test
    fun `given getAddressByCep when cep not found then returns null`() = runTest {
        // Arrange
        val addressMock = mockAddressEntity()
        coEvery { addressDao.getAddressByCep(addressMock.cep) } returns null
        // Act
        val result = localDataSource.getAddressByCep(addressMock.cep)
        // Assert
        coVerify(exactly = 1) { addressDao.getAddressByCep(addressMock.cep) }
        assertEquals(null, result)
    }
}
