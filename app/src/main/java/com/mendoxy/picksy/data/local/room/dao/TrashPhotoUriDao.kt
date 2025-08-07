package com.mendoxy.picksy.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mendoxy.picksy.data.local.room.entities.TrashPhotoUriEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TrashPhotoUriDao {

    @Query("SELECT * FROM trashPhotoUri_table")
    fun getAllPhotoUris(): Flow<List<TrashPhotoUriEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhotoUri(trashPhotoUriEntity: TrashPhotoUriEntity)

    @Query("DELETE FROM trashPhotoUri_table WHERE photoUri = :photoUri")
    suspend fun deletePhotoUri(photoUri: String)
}