package by.arsy.historyphotos.feature.places.data.mapper

import by.arsy.historyphotos.feature.places.domain.ImageModel
import kotlin.test.Test
import kotlin.test.assertEquals

class ImageMapperTest {
    @Test
    fun `should build image url and map to ImageModel()`() {
        val url = "https://img.pastvu.com/d/"
        val imageDto = getImageDto()
        val imageModel = ImageMapper().map(url, imageDto)

        val expectedModel =
            ImageModel(
                id = imageDto.cid,
                title = imageDto.title,
                imageUrl = "https://img.pastvu.com/d/f/0/o/f0o4h75hj65k7jexwq.jpg",
            )

        assertEquals(expectedModel, imageModel)
    }
}
