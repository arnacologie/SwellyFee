package com.simonmatthias.swellyfee.di


import com.simonmatthias.swellyfee.data.repository.AuthRepository
import com.simonmatthias.swellyfee.data.repository.DefaultAuthRepository
import com.simonmatthias.swellyfee.data.repository.DefaultUserRepository
import com.simonmatthias.swellyfee.data.repository.UserRepository
import com.simonmatthias.swellyfee.utils.DispatcherProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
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