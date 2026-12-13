package by.arsy.historyphotos.feature.places.domain

import by.arsy.model.ImageModel

interface ImageRepository {
    suspend fun getImageList(): List<ImageModel>
}
