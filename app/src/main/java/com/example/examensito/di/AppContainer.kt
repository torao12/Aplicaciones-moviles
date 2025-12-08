package com.example.examensito.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.examensito.data.local.AppDatabase
import com.example.examensito.data.remote.HpApi
import com.example.examensito.data.repository.CharacterRepositoryImpl
import com.example.examensito.domain.repository.CharacterRepository
import com.example.examensito.domain.usecase.*
import com.example.examensito.presentation.ui.detail.CharacterDetailViewModel
import com.example.examensito.presentation.ui.favorites.FavoritesViewModel
import com.example.examensito.presentation.ui.list.CharacterListViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface AppContainer {
    val characterRepository: CharacterRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {

    private val baseUrl = "https://hp-api.onrender.com/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val hpApi: HpApi by lazy {
        retrofit.create(HpApi::class.java)
    }

    private val database: AppDatabase by lazy {
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "hp_db"
        )
        .fallbackToDestructiveMigration()
        .build()
    }

    override val characterRepository: CharacterRepository by lazy {
        CharacterRepositoryImpl(hpApi, database.favoriteDao())
    }
}

class ViewModelFactory(private val repository: CharacterRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(CharacterListViewModel::class.java) -> {
                CharacterListViewModel(
                    GetCharactersUseCase(repository),
                    ToggleFavoriteUseCase(repository)
                ) as T
            }
            modelClass.isAssignableFrom(FavoritesViewModel::class.java) -> {
                FavoritesViewModel(
                    GetFavoriteCharactersUseCase(repository),
                    ToggleFavoriteUseCase(repository)
                ) as T
            }
            modelClass.isAssignableFrom(CharacterDetailViewModel::class.java) -> {
                CharacterDetailViewModel(
                    GetCharacterByIdUseCase(repository),
                    ToggleFavoriteUseCase(repository)
                ) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
