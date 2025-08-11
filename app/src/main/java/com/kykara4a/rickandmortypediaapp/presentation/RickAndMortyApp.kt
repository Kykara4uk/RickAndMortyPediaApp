package com.kykara4a.rickandmortypediaapp.presentation

import android.app.Application
import com.kykara4a.rickandmortypediaapp.data.di.DataModule
import com.kykara4a.rickandmortypediaapp.data.di.UseCaseModule
import com.kykara4a.rickandmortypediaapp.data.di.ViewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class RickAndMortyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@RickAndMortyApp)
            modules(
                DataModule, ViewModelModule, UseCaseModule
            )
        }
    }
}
