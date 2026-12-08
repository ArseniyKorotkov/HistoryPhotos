package by.arsy.historyphotos.feature.places.presentation.viewModel

import app.cash.turbine.test
import by.arsy.historyphotos.feature.places.domain.GetImagesUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class PlacesViewModelTest {
    private val dispatcherProvider = StandardTestDispatcherProvider()
    private val getImagesUseCase: GetImagesUseCase = mockk()

    private lateinit var viewModel: PlacesViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcherProvider.testDispatcher)

        viewModel =
            PlacesViewModel(
                getImagesUseCase = getImagesUseCase,
                dispatcherProvider = dispatcherProvider,
            )
    }

    @After
    fun reset() {
        Dispatchers.resetMain()
    }

    @Test
    fun `update image models list`() =
        runTest(context = dispatcherProvider.testDispatcher) {
            coEvery { getImagesUseCase.execute() } returns getImageModelList()

            viewModel.placesUiState.test {
                assertEquals(
                    PlacesUiState.Loading,
                    awaitItem(),
                )

                advanceUntilIdle()

                assertEquals(
                    PlacesUiState.Content(images = getImageModelList()),
                    awaitItem(),
                )
            }
        }
}
