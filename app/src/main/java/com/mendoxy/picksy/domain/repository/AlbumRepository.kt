package com.mendoxy.picksy.domain.repository

import android.content.Context
import com.mendoxy.picksy.domain.model.AlbumModel

interface AlbumRepository {

    suspend fun getAlbums(): List<AlbumModel>

}