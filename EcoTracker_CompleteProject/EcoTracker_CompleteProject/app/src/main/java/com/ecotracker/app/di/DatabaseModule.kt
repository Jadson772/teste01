package com.ecotracker.app.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.ecotracker.app.data.local.AppDatabase
import com.ecotracker.app.data.local.MeasurementDao

@Module @InstallIn(SingletonComponent::class) object DatabaseModule {
    @Provides @Singleton fun provideDatabase(@ApplicationContext context: Context): AppDatabase = Room.databaseBuilder(context, AppDatabase::class.java, "ecotracker.db").build()
    @Provides fun provideMeasurementDao(db: AppDatabase): MeasurementDao = db.measurementDao()
}
