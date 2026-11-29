package by.arsy.historyphotos.feature.places.data.mapper

import by.arsy.historyphotos.feature.places.data.entity.ImageDto
import by.arsy.historyphotos.feature.places.domain.ImageModel

class ImageMapper {
    fun toModel(
        url: String,
        imageDto: ImageDto,
    ): ImageModel {
        imageDto.run {
            return ImageModel(
                id = cid,
                title = title,
                file = "$url$file",
            )
        }
    }
}
