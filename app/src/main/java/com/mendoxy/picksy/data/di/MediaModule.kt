package com.mendoxy.picksy.data.di

import android.content.Context
import androidx.room.Room
import com.mendoxy.picksy.data.local.albumRepositoryImpl.AlbumRepositoryImpl
import com.mendoxy.picksy.data.local.photoRepositoryImpl.PhotoRepositoryImpl
import com.mendoxy.picksy.data.local.room.PicksyDB
import com.mendoxy.picksy.domain.repository.AlbumRepository
import com.mendoxy.picksy.domain.repository.PhotoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MediaModule {

    private const val DATABASE_NAME = "picksy_database"

    @Provides
    @Singleton
    fun provideRoom(@ApplicationContext context: Context): PicksyDB =
        Room.databaseBuilder(context, PicksyDB::class.java, DATABASE_NAME).fallbackToDestructiveMigration().build()

    @Provides
    @Singleton
    fun provideTrashPhotoUriDao(database: PicksyDB) = database.trashPhotoUriDao()

    @Provides
    @Singleton
    fun provideMediaRepository(@ApplicationContext context: Context): AlbumRepository {
        return AlbumRepositoryImpl(context)
    }

    @Singleton
    @Provides
    fun providePhotoRepository(@ApplicationContext context: Context): PhotoRepository{
        return PhotoRepositoryImpl(context)
    }


}