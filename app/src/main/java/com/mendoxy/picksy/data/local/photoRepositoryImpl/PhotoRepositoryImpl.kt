package com.mendoxy.picksy.data.local.photoRepositoryImpl

import android.content.ContentUris
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import com.mendoxy.picksy.domain.repository.PhotoRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import javax.inject.Inject


class PhotoRepositoryImpl @Inject constructor(
    @ApplicationContext private val context : Context
): PhotoRepository {

    override fun getPhotosFromAlbumId(bucketId: String): Flow<List<Uri>> = flow {
        val imageUris = withContext(Dispatchers.IO) {
            val result = mutableListOf<Uri>()

            val projection = arrayOf(
                MediaStore.Images.Media._ID,
                MediaStore.Images.Media.BUCKET_ID
            )

            val selection = "${MediaStore.Images.Media.BUCKET_ID} = ?"
            val selectionArgs = arrayOf(bucketId)
            val sortOrder = "${MediaStore.Images.Media.DATE_ADDED} DESC"
            val uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI

            context.contentResolver.query(
                uri,
                projection,
                selection,
                selectionArgs,
                sortOrder
            )?.use { cursor ->
                val idColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID)

                while (cursor.moveToNext()) {
                    val imageId = cursor.getLong(idColumn)
                    val imageUri = ContentUris.withAppendedId(uri, imageId)
                    result.add(imageUri)
                }
            }

            result
        }
        emit(imageUris)
    }


}