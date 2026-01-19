package com.example.dragger

import dagger.Binds
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
abstract class UserRepositoryModule {

    @Binds
    @ApplicationScope
    abstract fun getFirebaseRepository(sqlRepository: SqlRepository):UserRepository
}