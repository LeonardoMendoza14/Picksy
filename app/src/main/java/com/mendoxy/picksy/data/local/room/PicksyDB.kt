package com.mendoxy.picksy.data.local.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mendoxy.picksy.data.local.room.dao.TrashPhotoUriDao
import com.mendoxy.picksy.data.local.room.entities.TrashPhotoUriEntity

@Database(entities = [TrashPhotoUriEntity::class], version = 1, exportSchema = false)
abstract class PicksyDB : RoomDatabase(){

    abstract fun trashPhotoUriDao() : TrashPhotoUriDao

}