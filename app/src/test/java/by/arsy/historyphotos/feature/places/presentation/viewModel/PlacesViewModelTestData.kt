package by.arsy.historyphotos.feature.places.presentation.viewModel

import by.arsy.historyphotos.feature.places.domain.ImageModel
import java.io.IOException

fun getImageModelList(): List<ImageModel> =
    listOf(
        ImageModel(
            id = 801671,
            title = "Перекрёсток улиц Советской и Ленинской",
            imageUrl = "/f/0/o/f0o4h75hj65k7jexwq.jpg",
        ),
        ImageModel(
            id = 530072,
            title = "Беларуская кантора Дзяржаўнага банка СССР",
            imageUrl = "3/s/q/3sq6yxxuzafzcpy2dr.jpg",
        ),
        ImageModel(
            id = 2427813,
            title = "На санях па вуліцы Захараўскай",
            imageUrl = "l/n/0/ln024018hymlbhjrr9.jpg",
        ),
        ImageModel(
            id = 2616361,
            title = "Руіны Ленінскай вуліцы",
            imageUrl = "4/9/5/4955kqd6z01414ar16.jpg",
        ),
    )

class TestFailLoadException : IOException()
