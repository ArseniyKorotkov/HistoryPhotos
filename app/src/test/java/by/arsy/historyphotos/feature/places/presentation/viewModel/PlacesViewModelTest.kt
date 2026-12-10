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
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class PlacesViewModelTest {
    private val dispatcherProvider = StandardTestDispatcherProvider()
    private val getImagesUseCase: GetImagesUseCase = mockk()
    private lateinit var viewModel: PlacesViewModel

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(dispatcherProvider.testDispatcher)

        viewModel =
            PlacesViewModel(
                getImagesUseCase = getImagesUseCase,
                dispatcherProvider = dispatcherProvider,
            )
    }

    @AfterTest
    fun reset() {
        Dispatchers.resetMain()
    }

    @Test
    fun `should load data after create view model`() {
        runTest(context = dispatcherProvider.testDispatcher) {
            coEvery { getImagesUseCase.execute() } returns getImageModelList()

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
    fun `should make error state when load data fail`() {
        runTest(context = dispatcherProvider.testDispatcher) {
            val exception = TestFailLoadException()
            coEvery { getImagesUseCase.execute() } throws exception

            viewModel.placesUiState.test {
                assertEquals(
                    PlacesUiState.Loading,
                    awaitItem(),
                )

                assertEquals(
                    PlacesUiState.Error(exception = exception),
                    awaitItem(),
                )
            }
        }
    }
}
