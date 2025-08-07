package com.mendoxy.picksy.data.local.room.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trashPhotoUri_table")
data class TrashPhotoUriEntity(
    @PrimaryKey
    @ColumnInfo(name = "photoUri") val photoUri: String,
    @ColumnInfo(name = "albumId") val albumId: String,
    @ColumnInfo(name = "albumName") val albumName: String
)
