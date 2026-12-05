package by.arsy.historyphotos.feature.places.presentation.navigation

import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import by.arsy.historyphotos.feature.places.presentation.ui.PlacesRoute
import by.arsy.historyphotos.presentation.navigation.NavType
import org.koin.androidx.compose.koinViewModel

fun NavGraphBuilder.placesScreen(modifier: Modifier = Modifier) {
    composable<NavType.Places> {
        PlacesRoute(
            viewModel = koinViewModel(),
            modifier = modifier,
        )
    }
}
