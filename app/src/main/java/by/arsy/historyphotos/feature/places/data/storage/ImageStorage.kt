package by.arsy.historyphotos.feature.places.data.storage

import by.arsy.historyphotos.feature.places.data.entity.ImageDto
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class ImageStorage {
    private val url = "https://img.pastvu.com/"
    val standardSizeUrl: String = "${url}d/"
    val originalSizeUrl: String = "${url}a/"
    val thumbnailSizeUrl: String = "${url}h/"

    suspend fun getImageList(): List<ImageDto> {
        delay(3000.milliseconds)
        return listOf(
            ImageDto(
                s = 0,
                cid = 801671,
                title = "Перекрёсток улиц Советской и Ленинской",
                file = "/f/0/o/f0o4h75hj65k7jexwq.jpg",
                dir = null,
                geo = listOf(),
                year = null,
                ccount = null,
            ),
            ImageDto(
                s = 0,
                cid = 530072,
                title = "Беларуская кантора Дзяржаўнага банка СССР",
                file = "3/s/q/3sq6yxxuzafzcpy2dr.jpg",
                dir = null,
                geo = listOf(),
                year = null,
                ccount = null,
            ),
            ImageDto(
                s = 0,
                cid = 2427813,
                title = "На санях па вуліцы Захараўскай",
                file = "l/n/0/ln024018hymlbhjrr9.jpg",
                dir = null,
                geo = listOf(),
                year = null,
                ccount = null,
            ),
            ImageDto(
                s = 0,
                cid = 2616361,
                title = "Руіны Ленінскай вуліцы",
                file = "4/9/5/4955kqd6z01414ar16.jpg",
                dir = null,
                geo = listOf(),
                year = null,
                ccount = null,
            ),
        )
    }
}
