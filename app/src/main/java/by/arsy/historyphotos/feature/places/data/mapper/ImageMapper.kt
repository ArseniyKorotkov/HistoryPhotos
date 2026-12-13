package by.arsy.historyphotos.feature.places.data.mapper

import by.arsy.historyphotos.feature.places.data.entity.ImageDto
import by.arsy.model.ImageModel

class ImageMapper {
    fun map(
        url: String,
        imageDto: ImageDto,
    ): ImageModel =
        ImageModel(
            id = imageDto.cid,
            title = imageDto.title,
            imageUrl = "$url${imageDto.file}",
        )
}
