package com.mendoxy.picksy.presentation.ui.albumSelectScreen.albumSelectViewModel

import android.content.Context
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mendoxy.picksy.domain.model.AlbumModel
import com.mendoxy.picksy.domain.repository.AlbumRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AlbumSelectScreenViewModel @Inject constructor(
    val albumRepository: AlbumRepository
) : ViewModel() {

    private val _albums = mutableStateOf<List<AlbumModel>>(emptyList())
    val albums: State<List<AlbumModel>> = _albums

    fun getAlbums() {
        viewModelScope.launch {
            _albums.value =  albumRepository.getAlbums()
        }
    }

    fun convertSize(sizeBytes: Long): String{
        val sizeInMb = sizeBytes / (1024.0 * 1024.0)
        return "%.2f MB".format(sizeInMb)

    }

}