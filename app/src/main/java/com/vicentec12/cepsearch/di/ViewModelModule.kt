package com.vicentec12.cepsearch.di

import com.vicentec12.cepsearch.ui.screens.address.AddressViewModel
import org.koin.dsl.module
import org.koin.plugin.module.dsl.viewModel

val viewModelModule = module {
    viewModel<AddressViewModel>()
}
