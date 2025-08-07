package com.mendoxy.picksy.domain.repository

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.flow.Flow

interface PhotoRepository {

    fun getPhotosFromAlbumId(bucketId: String): Flow<List<Uri>>

}