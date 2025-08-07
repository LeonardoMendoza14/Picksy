package com.mendoxy.picksy.domain.model

import android.net.Uri

data class AlbumModel(
    val id: String,
    val name: String,
    val thumbnailUri: Uri?,
    val photoCount: Int,
    val totalSizeBytes: Long
)
