package com.vicentec12.cepsearch.data.local.dao

import android.database.SQLException
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.vicentec12.cepsearch.data.local.AppDatabase
import com.vicentec12.cepsearch.utils.mocks.mockAddressEntity
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

class AddressDaoTest {

    private lateinit var dao: AddressDao
    private lateinit var testDatabase: AppDatabase

    @Before
    fun setUp() {
        testDatabase = Room.inMemoryDatabaseBuilder<AppDatabase>()
            .setDriver(BundledSQLiteDriver())
            .build()
        dao = testDatabase.addressDao()
    }

    @After
    fun tearDown() {
        testDatabase.close()
    }

    @Test
    fun `given getAddressByCep and add when success then returns AddressEntity`() = runTest {
        // Arrange
        val addressMock = mockAddressEntity()
        // Act
        dao.add(addressMock)
        val result = dao.getAddressByCep(addressMock.cep)
        // Assert
        assertEquals(addressMock, result)
    }

    @Test(expected = SQLException::class)
    fun `given add when add same cep then throws error`() = runTest {
        // Arrange
        val addressMock = mockAddressEntity()
        // Act
        dao.add(addressMock)
        dao.add(addressMock)
    }

    @Test
    fun `given getAddressByCep when cep does not find then returns null`() = runTest {
        // Arrange
        val addressMock = "00000-000"
        // Act
        val result = dao.getAddressByCep(addressMock)
        // Assert
        assertEquals(null, result)
    }
}
