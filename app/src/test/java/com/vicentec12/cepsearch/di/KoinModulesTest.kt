package com.vicentec12.cepsearch.di

import org.junit.Test
import org.junit.runner.manipulation.Ordering
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.test.verify.verify

@OptIn(KoinExperimentalAPI::class)
class KoinModulesTest {

    @Test
    fun `verify koin dependency graph`() {
        val allModules = module {
            includes(
                dataModule,
                viewModelModule,
            )
        }
        allModules.verify(
            extraTypes = listOf(Ordering.Context::class)
        )
    }
}
