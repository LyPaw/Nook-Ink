package com.example.nookink.ui

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.nookink.ui.detalle.PantallaDetalle
import com.example.nookink.ui.dialogos.AddEditLibroDialog
import com.example.nookink.ui.dialogos.ConfirmDeleteDialog
import com.example.nookink.ui.estanteria.PantallaEstanteria
import com.example.nookink.ui.formulario.PantallaFormulario
import com.example.nookink.ui.navegacion.Rutas
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import com.example.nookink.ui.acercade.PantallaAcercaDe
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPantallas(viewModel: LibrosViewModel = viewModel()) {

    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var menuAbierto by remember { mutableStateOf(false) }

    val uiState = viewModel.uiState
    val rutaActual = navController.currentBackStackEntryAsState().value?.destination?.route
    val esDetalle = rutaActual == Rutas.DETALLE


    LaunchedEffect(uiState.userMessage) {
        uiState.userMessage?.let { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
            viewModel.onUserMessageShown()
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "Nook & Ink",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.headlineSmall
                )
                NavigationDrawerItem(
                    label = { Text("Estantería") },
                    selected = rutaActual == Rutas.ESTANTERIA,
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.popBackStack(Rutas.ESTANTERIA, inclusive = false)
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Nuevo libro") },
                    selected = rutaActual == Rutas.FORMULARIO,
                    icon = { Icon(Icons.Default.Add, contentDescription = null) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        irAlFormulario(navController)
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Acerca de") },
                    selected = rutaActual == Rutas.ACERCA_DE,
                    icon = { Icon(Icons.Default.Menu, contentDescription = null) },
                    onClick = {
                        scope.launch { drawerState.close() }
                        irAAcercaDe(navController)
                    }
                )
            }
        }
    ){
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = rutaActual == Rutas.ESTANTERIA || esDetalle,
                    onClick = { navController.popBackStack(Rutas.ESTANTERIA, inclusive = false) },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Estantería") }
                )
                NavigationBarItem(
                    selected = rutaActual == Rutas.FORMULARIO,
                    onClick = { irAlFormulario(navController) },
                    icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null) },
                    label = { Text("Libro") }
                )
            }
        } ,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Nook & Ink",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    if (esDetalle) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Volver"
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { irAlFormulario(navController) }) {
                        Icon(Icons.Default.Add, contentDescription = "Nuevo libro")
                    }
                    IconButton(onClick = { menuAbierto = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Más opciones")
                    }
                    DropdownMenu(
                        expanded = menuAbierto,
                        onDismissRequest = { menuAbierto = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Nuevo libro") },
                            onClick = {
                                menuAbierto = false
                                irAlFormulario(navController)
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Acerca de") },
                            onClick = {
                                menuAbierto = false
                                irAAcercaDe(navController)
                            }
                        )
                    }
                }
            )
        },
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ){
        NavHost(
            navController = navController,
            startDestination = Rutas.ESTANTERIA,
            modifier = Modifier.fillMaxSize(),
            enterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300)) },
            exitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300)) },
            popEnterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300)) },
            popExitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300)) }
        ) {

            // El estado se lee DENTRO de cada destino, no fuera del NavHost: si el bloque
            // del NavHost capturara uiState se reconstruiría en cada cambio.
            composable(Rutas.ESTANTERIA) {
                PantallaEstanteria(
                    libros = viewModel.uiState.libroList,
                    onLibroClick = { libro ->
                        navController.navigate(Rutas.detalle(libro.id)) { launchSingleTop = true }
                    },
                    onAddClick = { viewModel.onAddLibroClicked() },
                    onAbrirMenu = { scope.launch { drawerState.open() } }
                )
            }

            composable(
                Rutas.DETALLE,
                arguments = listOf(navArgument("libroId") { type = NavType.StringType })
            ) { entrada ->
                val id = entrada.arguments?.getString("libroId")
                val libro = viewModel.uiState.libroList.find { it.id == id }

                // Tras eliminar, libro es null mientras dura la animación de salida.
                if (libro != null) {
                    PantallaDetalle(
                        libro = libro,
                        onVolver = { volver(navController) },
                        onEditar = { viewModel.onEditLibroClicked(libro) },
                        onBorrar = { viewModel.onDeleteLibroClicked(libro) }
                    )
                }
            }

            // Pestaña del libro: pantalla con el formulario de alta.
            composable(Rutas.FORMULARIO) {
                PantallaFormulario(
                    onCancelar = { volver(navController) },
                    onGuardar = { titulo, lomo, descripcion, color, valoracion, imagen ->
                        viewModel.onInsertLibro(titulo, lomo, descripcion, color, valoracion, imagen)
                        volver(navController)
                    }
                )
            }

            composable(Rutas.ACERCA_DE) {
                PantallaAcercaDe(onVolver = { volver(navController) })
            }
        }
        }
    }
    }

    // Confirmación de borrado, encima de la pantalla actual.
    uiState.libroToDelete?.let { libro ->
        ConfirmDeleteDialog(
            libro = libro,
            onDismiss = { viewModel.onDismissDeleteDialog() },
            onConfirm = {
                viewModel.onConfirmDeleteLibro()
                volver(navController)        // vuelve a la estantería ya actualizada
            }
        )
    }

    if (uiState.isAddDialogOpen) {
        AddEditLibroDialog(
            onDismiss = { viewModel.onDismissAddDialog() },
            onConfirm = { titulo, lomo, descripcion, color, valoracion, imagen ->
                viewModel.onInsertLibro(titulo, lomo, descripcion, color, valoracion, imagen)
            }
        )
    }

    uiState.libroToEdit?.let { libro ->
        AddEditLibroDialog(
            libroToEdit = libro,
            onDismiss = { viewModel.onDismissEditDialog() },
            onConfirm = { titulo, lomo, descripcion, color, valoracion, imagen ->
                viewModel.onUpdateLibro(libro.id, titulo, lomo, descripcion, color, valoracion, imagen)
            }
        )
    }
}



// Se vuelve con popBackStack, no con navigate(ESTANTERIA), que apilaría otra estantería.
// El if evita que, con dos toques rápidos, el segundo pop saque también la estantería.
private fun volver(navController: NavController) {
    if (navController.previousBackStackEntry != null) navController.popBackStack()
}

// Abre la pestaña del libro (alta). Sale de cualquier pantalla y deja la estantería debajo.
private fun irAlFormulario(navController: NavController) {
    navController.navigate(Rutas.FORMULARIO) {
        popUpTo(Rutas.ESTANTERIA)
        launchSingleTop = true
    }
}

// Abre "Acerca de" con el mismo patrón: sin apilar pantallas (UD4.3.7).
private fun irAAcercaDe(navController: NavController) {
    navController.navigate(Rutas.ACERCA_DE) {
        popUpTo(Rutas.ESTANTERIA)
        launchSingleTop = true
    }
}