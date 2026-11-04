package com.example.pdfreader.presentation.navigation

import android.app.Activity
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.example.pdfreader.presentation.screen.addbook.AddBookScreen
import com.example.pdfreader.presentation.screen.auth.LoginEvent
import com.example.pdfreader.presentation.screen.auth.LoginScreen
import com.example.pdfreader.presentation.screen.auth.LoginViewModel
import com.example.pdfreader.presentation.screen.dashboard.DashboardScreen
import com.example.pdfreader.presentation.screen.dashboard.PdfViewModel
import com.example.pdfreader.presentation.screen.profile.ProfileViewModel
import com.example.pdfreader.presentation.screen.reader.PdfReaderScreen
import com.example.pdfreader.presentation.screen.splash.SplashScreen
import com.example.pdfreader.presentation.screen.splash.SplashViewModel
import com.example.pdfreader.presentation.screen.welcome.WelcomeEvent
import com.example.pdfreader.presentation.screen.welcome.WelcomeScreen
import com.example.pdfreader.presentation.screen.welcome.WelcomeViewModel

@Composable
fun AppNavGraph(
    startDestination: String = AppRoutes.Splash.route
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController, startDestination = startDestination
    ) {

        // Splash
        composable(AppRoutes.Splash.route) {

            val viewModel: SplashViewModel = hiltViewModel()

            SplashScreen(
                viewModel = viewModel,

                onNavigateToWelcome = {
                    navController.navigate(AppRoutes.Welcome.route) {
                        popUpTo(AppRoutes.Splash.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },

                onNavigateToLogin = {
                    navController.navigate(AppRoutes.Login.route) {
                        popUpTo(AppRoutes.Splash.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },

                onNavigateToHome = {
                    navController.navigate(AppRoutes.Dashboard.route) {
                        popUpTo(AppRoutes.Splash.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                })
        }

        // Welcome
        composable(AppRoutes.Welcome.route) {

            val viewModel: WelcomeViewModel = hiltViewModel()
            val context = LocalContext.current

            LaunchedEffect(viewModel) {
                viewModel.events.collect { event ->

                    when (event) {

                        WelcomeEvent.NavigateToLogin -> {
                            navController.navigate(AppRoutes.Login.route) {
                                popUpTo(AppRoutes.Welcome.route) {
                                    inclusive = true
                                }
                                launchSingleTop = true
                            }
                        }

                        is WelcomeEvent.ShowError -> {
                            Toast.makeText(
                                context, event.message, Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
            }

            WelcomeScreen(
                onGetStarted = {
                    viewModel.onGetStarted()
                })
        }

        // Login
        composable(AppRoutes.Login.route) {

            val viewModel: LoginViewModel = hiltViewModel()

            val context = LocalContext.current
            val activity = context as? Activity

            val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
            val errorMessage by viewModel.error.collectAsStateWithLifecycle()

            LaunchedEffect(viewModel) {
                viewModel.events.collect { event ->

                    when (event) {

                        LoginEvent.NavigateToDashboard -> {
                            navController.navigate(AppRoutes.Dashboard.route) {
                                popUpTo(AppRoutes.Login.route) {
                                    inclusive = true
                                }
                                launchSingleTop = true
                            }
                        }
                    }
                }
            }

            LoginScreen(
                isLoading = isLoading, errorMessage = errorMessage,

                onGoogleLogin = {
                    if (activity != null && !isLoading) {
                        viewModel.signInWithGoogle(activity)
                    }
                },

                onTermsClick = {
                    // TODO: Terms screen
                },

                onPrivacyClick = {
                    // TODO: Privacy screen
                })
        }

        // Dashboard + Profile
        composable(AppRoutes.Dashboard.route) {

            val profileViewModel: ProfileViewModel = hiltViewModel()
            val pdfViewModel: PdfViewModel = hiltViewModel()

            val context = LocalContext.current

            val user by profileViewModel.user.collectAsStateWithLifecycle()
            val isLoggingOut by profileViewModel.isLoggingOut.collectAsStateWithLifecycle()
            val logoutCompleted by profileViewModel.logoutCompleted.collectAsStateWithLifecycle()
            val logoutError by profileViewModel.error.collectAsStateWithLifecycle()
            val stats by profileViewModel.stats.collectAsStateWithLifecycle()

            val pdfs by pdfViewModel.pdfs.collectAsStateWithLifecycle()
            val lastRead by pdfViewModel.lastRead.collectAsStateWithLifecycle()

            DashboardScreen(
                name = user?.name,
                email = user?.email,
                photoUrl = user?.photoUrl,
                isLoggingOut = isLoggingOut,
                pdfs = pdfs,
                lastRead = lastRead,
                stats = stats,

                onLogoutClick = {
                    profileViewModel.logout()
                },

                onAddPdf = {
                    navController.navigate(AppRoutes.AddBook.route) {
                        launchSingleTop = true
                    }
                },

                onPdfClick = { pdf ->
                    navController.navigate(
                        AppRoutes.PdfReader.createRoute(pdf.filePath)
                    )
                },

                onDeletePdf = { pdf ->
                    pdfViewModel.deletePdf(pdf)
                },

                onContinueReading = { path ->
                    navController.navigate(
                        AppRoutes.PdfReader.createRoute(path)
                    )
                })

            LaunchedEffect(logoutCompleted) {
                if (logoutCompleted) {
                    navController.navigate(AppRoutes.Login.route) {
                        popUpTo(AppRoutes.Dashboard.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            }

            LaunchedEffect(logoutError) {
                logoutError?.let { message ->
                    Toast.makeText(
                        context, message, Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        // Add book
        composable(AppRoutes.AddBook.route) {

            val pdfViewModel: PdfViewModel = hiltViewModel()
            val context = LocalContext.current

            val snackbarHostState = remember {
                SnackbarHostState()
            }

            val isImporting by pdfViewModel.isImporting.collectAsStateWithLifecycle()
            val error by pdfViewModel.error.collectAsStateWithLifecycle()
            val successMessage by pdfViewModel.successMessage.collectAsStateWithLifecycle()
            val downloadProgress by pdfViewModel.downloadProgress.collectAsStateWithLifecycle()
            val pdfPickerLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.OpenDocument()
            ) { uri ->
                uri?.let {
                    pdfViewModel.importPdf(it)
                }
            }

            LaunchedEffect(error) {
                error?.let { message ->
                    Toast.makeText(
                        context, message, Toast.LENGTH_LONG
                    ).show()

                    pdfViewModel.clearError()
                }
            }

            LaunchedEffect(successMessage) {
                successMessage?.let { message ->

                    snackbarHostState.showSnackbar(
                        message = message,
                        actionLabel = "OK",
                        duration = SnackbarDuration.Indefinite
                    )

                    pdfViewModel.clearSuccessMessage()
                }
            }

            AddBookScreen(
                onBackClick = {
                    navController.popBackStack()
                },

                onImportPdf = {
                    pdfPickerLauncher.launch(arrayOf("application/pdf"))
                },

                onBrowseDevice = {
                    pdfPickerLauncher.launch(arrayOf("*/*"))
                },

                onAddFromUrl = { url -> pdfViewModel.importPdfFromUrl(url) },

                onScanDocument = {
                    Toast.makeText(
                        context, "Scanner coming soon", Toast.LENGTH_SHORT
                    ).show()
                },

                onExploreLibrary = {
                    // TODO: Library navigation
                },

                onCancelImport = { pdfViewModel.cancelImport() },

                isImporting = isImporting,
                downloadProgress = downloadProgress,
                snackbarHostState = snackbarHostState
            )

        }

        // PDF reader
        composable(
            route = AppRoutes.PdfReader.route, arguments = listOf(
                navArgument("pdfPath") {
                    type = NavType.StringType
                })
        ) { backStackEntry ->

            val encodedPath = backStackEntry.arguments?.getString("pdfPath").orEmpty()

            val pdfPath = Uri.decode(encodedPath)

            PdfReaderScreen(
                pdfPath = pdfPath, onBackClick = {
                    navController.popBackStack()
                })
        }
    }
}