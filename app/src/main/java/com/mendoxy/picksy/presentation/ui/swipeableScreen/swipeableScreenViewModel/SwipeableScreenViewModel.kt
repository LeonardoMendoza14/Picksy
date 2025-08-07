package com.mendoxy.picksy.presentation.ui.swipeableScreen.swipeableScreenViewModel

import android.net.Uri
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mendoxy.picksy.domain.repository.PhotoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SwipeableScreenViewModel @Inject constructor(
    private val photoRepository: PhotoRepository
) : ViewModel() {

    private val _photos = MutableStateFlow<List<Uri>>(emptyList())
    val photos: StateFlow<List<Uri>> = _photos.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun getAllPhotos(albumId: String) {
        viewModelScope.launch {
            photoRepository.getPhotosFromAlbumId(albumId).collect { photos ->
                _photos.value = photos
            }
        }
    }

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex: StateFlow<Int> = _currentIndex

    fun nextPhoto() {
        _currentIndex.value = _currentIndex.value + 1
    }

    fun resetPhotoIndex() {
        _currentIndex.value = 0
    }


}