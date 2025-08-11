package com.kykara4a.rickandmortypediaapp.data.di

import android.app.Application
import androidx.room.Room
import com.google.gson.Gson
import com.kykara4a.rickandmortypediaapp.data.local.dao.CharacterDao
import com.kykara4a.rickandmortypediaapp.data.local.db.AppDatabase
import com.kykara4a.rickandmortypediaapp.data.local.transaction.DatabaseTransactionRunner
import com.kykara4a.rickandmortypediaapp.data.remote.RickAndMortyApi
import com.kykara4a.rickandmortypediaapp.data.repository.CharacterRepositoryImpl
import com.kykara4a.rickandmortypediaapp.domain.repository.CharacterRepository
import com.kykara4a.rickandmortypediaapp.domain.usecase.GetCharactersUseCase
import okhttp3.OkHttpClient
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val DataModule = module {
    single { Gson() }
    single { OkHttpClient.Builder().build() }
    single {
        Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com/api/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create(get()))
            .build()
    }
    single<RickAndMortyApi> { get<Retrofit>().create(RickAndMortyApi::class.java) }
    single {
        Room.databaseBuilder(
            get<Application>(),
            AppDatabase::class.java,
            "rick_and_morty.db"
        ).build()
    }
    single<CharacterDao> { get<AppDatabase>().characterDao() }

    factory { DatabaseTransactionRunner(get()) }

    single<CharacterRepository> { CharacterRepositoryImpl(get(), get(), get(), get()) }
}
