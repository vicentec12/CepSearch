package com.vicentec12.cepsearch.di

import androidx.room3.Room.databaseBuilder
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.vicentec12.cepsearch.BuildConfig
import com.vicentec12.cepsearch.data.local.AppDatabase
import com.vicentec12.cepsearch.data.local.dao.AddressDao
import com.vicentec12.cepsearch.data.local.data_source.AddressLocalDataSource
import com.vicentec12.cepsearch.data.local.data_source.AddressLocalDataSourceImpl
import com.vicentec12.cepsearch.data.remote.data_source.AddressRemoteDataSource
import com.vicentec12.cepsearch.data.remote.data_source.AddressRemoteDataSourceImpl
import com.vicentec12.cepsearch.data.remote.service.AddressService
import com.vicentec12.cepsearch.data.repository.AddressRepository
import com.vicentec12.cepsearch.data.repository.AddressRepositoryImpl
import kotlinx.coroutines.Dispatchers
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val dataModule = module {
    single {
        val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
        OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }
    single {
        Retrofit.Builder()
            .baseUrl(BuildConfig.BFF_BASE_URL)
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    single<AddressService> { get<Retrofit>().create(AddressService::class.java) }
    single<AddressRemoteDataSourceImpl>() bind AddressRemoteDataSource::class
    single<AddressLocalDataSourceImpl>() bind AddressLocalDataSource::class
    single<AddressRepository> {
        AddressRepositoryImpl(
            remoteDataSource = get(),
            localDataSource = get(),
            coroutineDispatcher = Dispatchers.IO
        )
    }
    single<AppDatabase> {
        databaseBuilder<AppDatabase>(context = androidContext(), name = AppDatabase.DATABASE_NAME)
            .setDriver(AndroidSQLiteDriver())
            .build()
    }
    single<AddressDao> {
        get<AppDatabase>().addressDao()
    }
}
