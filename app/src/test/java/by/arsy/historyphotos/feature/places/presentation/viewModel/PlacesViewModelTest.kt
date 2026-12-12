package by.arsy.historyphotos.feature.places.presentation.viewModel

import app.cash.turbine.test
import by.arsy.historyphotos.feature.places.domain.GetImagesUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import java.io.IOException
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class PlacesViewModelTest {
    private val dispatcherProvider = StandardTestDispatcherProvider()
    private val getImagesUseCase: GetImagesUseCase = mockk()

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(dispatcherProvider.testDispatcher)
    }

    @AfterTest
    fun reset() {
        Dispatchers.resetMain()
    }

    @Test
    fun `should load data after create view model`() {
        runTest(context = dispatcherProvider.testDispatcher) {
            coEvery { getImagesUseCase.execute() } returns getImageModelList()

            val viewModel = createPlacesViewModel()

            viewModel.placesUiState.test {
                assertEquals(
                    PlacesUiState.Loading,
                    awaitItem(),
                )

                assertEquals(
                    PlacesUiState.Content(images = getImageModelList()),
                    awaitItem(),
                )
            }
        }
    }

    @Test
    fun `should start update data after update images in view model`() {
        runTest(context = dispatcherProvider.testDispatcher) {
            coEvery { getImagesUseCase.execute() } returns getImageModelList()

            val viewModel = createPlacesViewModel()

            viewModel.placesUiState.test {
                assertEquals(
                    PlacesUiState.Loading,
                    awaitItem(),
                )

                assertEquals(
                    PlacesUiState.Content(images = getImageModelList()),
                    awaitItem(),
                )

                viewModel.updateImages()

                assertEquals(
                    PlacesUiState.Loading,
                    awaitItem(),
                )

                assertEquals(
                    PlacesUiState.Content(images = getImageModelList()),
                    awaitItem(),
                )
            }
        }
    }

    @Test
    fun `should show no internet error state when load data fail with IOException`() {
        runTest(context = dispatcherProvider.testDispatcher) {
            coEvery { getImagesUseCase.execute() } throws IOException()

            val viewModel = createPlacesViewModel()

            viewModel.placesUiState.test {
                assertEquals(
                    PlacesUiState.Loading,
                    awaitItem(),
                )

                assertEquals(
                    PlacesUiState.Error(errorReason = LoadingError.NO_INTERNET),
                    awaitItem(),
                )
            }
        }
    }

    @Test
    fun `should show unknown error state when load data fail with not IOException`() {
        runTest(context = dispatcherProvider.testDispatcher) {
            coEvery { getImagesUseCase.execute() } throws RuntimeException()

            val viewModel = createPlacesViewModel()

            viewModel.placesUiState.test {
                assertEquals(
                    PlacesUiState.Loading,
                    awaitItem(),
                )

                assertEquals(
                    PlacesUiState.Error(errorReason = LoadingError.UNKNOWN),
                    awaitItem(),
                )
            }
        }
    }

    private fun createPlacesViewModel(): PlacesViewModel =
        PlacesViewModel(
            getImagesUseCase = getImagesUseCase,
            dispatcherProvider = dispatcherProvider,
        )
}
