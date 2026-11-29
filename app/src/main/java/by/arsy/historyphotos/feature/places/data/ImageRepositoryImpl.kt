package by.arsy.historyphotos.feature.places.data

import by.arsy.historyphotos.feature.places.data.mapper.ImageMapper
import by.arsy.historyphotos.feature.places.data.storage.ImageStorage
import by.arsy.historyphotos.feature.places.domain.ImageModel
import by.arsy.historyphotos.feature.places.domain.ImageRepository

class ImageRepositoryImpl(
    private val imageStorage: ImageStorage,
    private val imageMapper: ImageMapper = ImageMapper(),
) : ImageRepository {
    override suspend fun getImageList(): List<ImageModel> =
        imageStorage.getImageList().map {
            imageMapper.map(
                url = imageStorage.standardSizeUrl,
                imageDto = it,
            )
        }
}
