package com.mendoxy.picksy.data.local.albumRepositoryImpl

import android.content.ContentUris
import android.content.Context
import android.provider.MediaStore
import com.mendoxy.picksy.domain.model.AlbumModel
import com.mendoxy.picksy.domain.repository.AlbumRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AlbumRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : AlbumRepository {

    override suspend fun getAlbums(): List<AlbumModel> {
        val albums = mutableMapOf<String, AlbumModel>()
        val photoCounts = mutableMapOf<String, Int>()
        val totalSizes = mutableMapOf<String, Long>()

        val projection = arrayOf(
            MediaStore.Images.Media._ID,
            MediaStore.Images.Media.BUCKET_DISPLAY_NAME,
            MediaStore.Images.Media.BUCKET_ID,
            MediaStore.Images.Media.SIZE
        )

        val sortOrder = "${MediaStore.Images.Media.DATE_ADDED} DESC"

        val uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI

        context.contentResolver.query(
            uri,
            projection,
            null,
            null,
            sortOrder
        )?.use{cursor ->
            val idColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
            val bucketNameColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.BUCKET_DISPLAY_NAME)
            val bucketIdColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.BUCKET_ID)
            val sizeColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.SIZE)

            while (cursor.moveToNext()){
                val imageId = cursor.getLong(idColumn)
                val bucketName = cursor.getString(bucketNameColumn) ?: "Desconocido"
                val bucketId = cursor.getString(bucketIdColumn)
                val sizeBytes = cursor.getLong(sizeColumn)

                photoCounts[bucketId] = (photoCounts[bucketId] ?: 0) + 1
                totalSizes[bucketId] = (totalSizes[bucketId] ?: 0L) + sizeBytes

                if(!albums.containsKey(bucketId)){
                    val imageUri = ContentUris.withAppendedId(uri, imageId)
                    albums[bucketId] = AlbumModel(bucketId, bucketName, imageUri, 0, 0L)
                }

            }

        }

        return albums.map{ (bucketId, album) ->
            album.copy(
                photoCount = photoCounts[bucketId] ?: 0,
                totalSizeBytes = totalSizes[bucketId] ?: 0L
            )
        }.toList()

    }

}