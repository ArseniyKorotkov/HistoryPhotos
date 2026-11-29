package by.arsy.historyphotos.feature.places.data.entity

data class ImageDto(
    val s: Int,
    val cid: Long,
    val title: String,
    val file: String,
    val dir: String?,
    val geo: List<Double>,
    val year: Int?,
    val ccount: Int?,
)
