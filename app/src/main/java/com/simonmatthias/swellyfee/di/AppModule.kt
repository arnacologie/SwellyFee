package com.simonmatthias.swellyfee.di


import android.content.Context
import com.simonmatthias.swellyfee.SwellyFee
import com.simonmatthias.swellyfee.data.repository.*
import com.simonmatthias.swellyfee.utils.DispatcherProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideAuthRepository(userRepository: UserRepository): AuthRepository = DefaultAuthRepository(userRepository)

    @Singleton
    @Provides
    fun provideUserRepository(): UserRepository = DefaultUserRepository()

    @Singleton
    @Provides
    fun providePlacesRepository(
        @ApplicationContext applicationContext: Context
    ): PlacesRepository = DefaultPlacesRepository(
        applicationContext
    )

    @Singleton
    @Provides
    fun provideDispatchers(): DispatcherProvider = object : DispatcherProvider {
        override val main: CoroutineDispatcher
            get() = Dispatchers.Main
        override val io: CoroutineDispatcher
            get() = Dispatchers.IO
        override val default: CoroutineDispatcher
            get() = Dispatchers.Default
        override val unconfined: CoroutineDispatcher
            get() = Dispatchers.Unconfined
    }

}