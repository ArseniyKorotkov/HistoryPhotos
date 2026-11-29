package by.arsy.historyphotos.feature.places.data.mapper

import kotlin.test.Test
import kotlin.test.assertEquals

class ImageMapperTest {
    private val testData = ImageMapperTestData()

    @Test
    fun `should build image url and map to ImageModel()`() {
        val url = "https://img.pastvu.com/d/"
        val imageDto = testData.getImageDto()
        val imageModel = ImageMapper().map(url, imageDto)

        assertEquals(imageDto.cid, imageModel.id)

        assertEquals(imageDto.title, imageModel.title)

        val expectedFile = "https://img.pastvu.com/d/f/0/o/f0o4h75hj65k7jexwq.jpg"
        assertEquals(expectedFile, imageModel.imageUrl)
    }
}
