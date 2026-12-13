package by.arsy.historyphotos.feature.places.domain

import by.arsy.model.ImageModel

class GetImagesUseCase(
    private val imageRepository: ImageRepository,
) {
    suspend fun execute(): List<ImageModel> = imageRepository.getImageList()
}
