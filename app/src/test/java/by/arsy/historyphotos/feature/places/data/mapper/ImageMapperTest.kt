package by.arsy.historyphotos.feature.places.data.mapper

import by.arsy.historyphotos.feature.places.data.entity.ImageDto
import junit.framework.TestCase.assertEquals
import org.junit.Test

class ImageMapperTest {
    @Test
    fun mapTest() {
        val url = "exampleUrl"
        val imageDto =
            ImageDto(
                s = 0,
                cid = 801671,
                title = "Перекрёсток улиц Советской и Ленинской",
                file = "/f/0/o/f0o4h75hj65k7jexwq.jpg",
                dir = null,
                geo = listOf(),
                year = null,
                ccount = null,
            )
        val imageModel = ImageMapper().toModel(url, imageDto)

        assertEquals(imageDto.cid, imageModel.id)

        assertEquals(imageDto.title, imageModel.title)

        val expectedFile = "$url${imageDto.file}"
        assertEquals(expectedFile, imageModel.file)
    }
}
