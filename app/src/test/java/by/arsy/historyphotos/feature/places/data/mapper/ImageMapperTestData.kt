package by.arsy.historyphotos.feature.places.data.mapper

import by.arsy.historyphotos.feature.places.data.entity.ImageDto

class ImageMapperTestData {
    fun getImageDto(
        cid: Long = 801671,
        title: String = "Перекрёсток улиц Советской и Ленинской",
        file: String = "f/0/o/f0o4h75hj65k7jexwq.jpg",
    ) = ImageDto(
        s = 0,
        cid = cid,
        title = title,
        file = file,
        dir = null,
        geo = listOf(),
        year = null,
        ccount = null,
    )
}
