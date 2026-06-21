package com.passports.di

import android.content.Context
import com.passports.data.local.PassportsDatabase
import com.passports.data.local.dao.PassportsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): PassportsDatabase {
        return PassportsDatabase.getDatabase(context)
    }

    @Provides
    fun providePassportsDao(database: PassportsDatabase): PassportsDao {
        return database.passportsDao()
    }
}
