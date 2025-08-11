package com.kykara4a.rickandmortypediaapp.data.di

import com.kykara4a.rickandmortypediaapp.presentation.character.detail.CharacterDetailViewModel
import com.kykara4a.rickandmortypediaapp.presentation.character.list.CharacterListViewModel
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel

val ViewModelModule = module {

    viewModel { CharacterListViewModel(get()) }
    viewModel { CharacterDetailViewModel(get()) }
}