package com.vicentec12.cepsearch.data.remote.data_source

import com.vicentec12.cepsearch.data.remote.service.AddressService
import com.vicentec12.cepsearch.utils.mocks.mockAddressDto
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.net.UnknownHostException
import kotlin.test.assertEquals

class AddressRemoteDataSourceTest {

    private val service = mockk<AddressService>()
    private lateinit var remoteDataSource: AddressRemoteDataSourceImpl

    @Before
    fun setUp() {
        remoteDataSource = AddressRemoteDataSourceImpl(service)
    }

    @Test
    fun `given getAddress when valid cep then returns AddressDto`() = runTest {
        // Arrange
        val mockCep = "00000-000"
        val mockAddress = mockAddressDto()
        coEvery { service.getAddress(mockCep) } returns mockAddress
        // Act
        val result = remoteDataSource.getAddress(mockCep)
        // Assert
        coVerify(exactly = 1) { service.getAddress(mockCep) }
        assertEquals(mockAddress, result)
    }

    @Test(expected = UnknownHostException::class)
    fun `given getAddress when network failure then throws UnknownHostException`() =
        runTest {
            // Arrange
            val cep = "66035-400"
            coEvery { service.getAddress(cep) } throws UnknownHostException()
            // Act
            remoteDataSource.getAddress(cep)
        }
}
