package rs.ruffle

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

object Destinations {
    const val SELECT_SWF_ROUTE = "select"
    const val LIBRARY_ROUTE = "library"
    const val ABOUT_ROUTE = "about"
}

@Composable
fun RuffleNavHost(
    navController: NavHostController = rememberNavController(),
    openSwf: (uri: Uri) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Destinations.SELECT_SWF_ROUTE
    ) {
        composable(Destinations.SELECT_SWF_ROUTE) {
            SelectSwfRoute(
                openSwf = openSwf,
                openLibrary = { navController.navigate(Destinations.LIBRARY_ROUTE) },
                openAbout = { navController.navigate(Destinations.ABOUT_ROUTE) }
            )
        }
        composable(Destinations.ABOUT_ROUTE) {
            AboutScreen(onBack = { navController.popBackStack() })
        }
        composable(Destinations.LIBRARY_ROUTE) {
            LibraryScreen(
                openSwf = openSwf,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
