package com.kykara4a.rickandmortypediaapp.data.di

import com.kykara4a.rickandmortypediaapp.domain.usecase.GetCharactersUseCase
import org.koin.dsl.module

val UseCaseModule = module {

    single { GetCharactersUseCase(get()) }
}