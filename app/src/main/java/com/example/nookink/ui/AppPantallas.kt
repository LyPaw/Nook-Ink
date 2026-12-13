package com.example.nookink.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.nookink.data.DecoracionRepository
import com.example.nookink.ui.acercade.PantallaAcercaDe
import com.example.nookink.ui.autenticacion.AuthViewModel
import com.example.nookink.ui.autenticacion.PantallaLogin
import com.example.nookink.ui.autenticacion.PantallaRecuperarClave
import com.example.nookink.ui.autenticacion.PantallaRegistro
import com.example.nookink.ui.detalle.PantallaDetalle
import com.example.nookink.ui.dialogos.AddEditLibroDialog
import com.example.nookink.ui.dialogos.ConfirmDeleteDialog
import com.example.nookink.ui.estanteria.PantallaDecoracion
import com.example.nookink.ui.estanteria.PantallaEstanteria
import com.example.nookink.ui.formulario.PantallaFormulario
import com.example.nookink.ui.navegacion.Rutas
import com.example.nookink.ui.navegacion.irASeccion
import com.example.nookink.ui.perfil.PantallaPerfil
import com.example.nookink.ui.perfil.PantallaPolitica
import com.example.nookink.ui.perfil.PantallaTodosLibros
import kotlinx.coroutines.launch

@Composable
fun AppPantallas(
    viewModel: LibrosViewModel = viewModel(),
    authViewModel: AuthViewModel = viewModel()
) {
    val uiState = viewModel.uiState
    val authUiState = authViewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // Pantalla actual
    val entrada by navController.currentBackStackEntryAsState()
    val destino = entrada?.destination
    val enAreaPrincipal = destino?.hierarchy?.any { it.route == Rutas.PRINCIPAL } == true

    val esNivelSuperior = when (destino?.route) {
        Rutas.ESTANTERIA,
        Rutas.FORMULARIO,
        Rutas.PERFIL,
        Rutas.ACERCA_DE -> true
        else -> false
    }

    val colorFondoEstanteria = uiState.colorFondo ?: MaterialTheme.colorScheme.background

    val titulo = when (destino?.route) {
        Rutas.ESTANTERIA -> "Estantería"
        Rutas.FORMULARIO -> "Nuevo libro"
        Rutas.ACERCA_DE -> "Acerca de"
        Rutas.PERFIL -> "Usuario"
        Rutas.TODOS_LIBROS -> "Todos los libros"
        Rutas.POLITICA -> "Política"
        Rutas.DECORACION -> "Decoración"
        Rutas.DETALLE -> uiState.libroList.find { it.id == entrada?.arguments?.getString("libroId") }?.titulo
            ?: "Detalle"
        else -> "Nook & Ink"
    }

    // La sesión se decide una sola vez al arrancar
    val destinoInicial = remember {
        if (authViewModel.uiState.usuario != null) Rutas.PRINCIPAL else Rutas.AUTH
    }

    // Mensajes del Snackbar
    LaunchedEffect(uiState.userMessage) {
        uiState.userMessage?.let { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
            viewModel.onUserMessageShown()
        }
    }

    // Navegación al entrar y al salir
    LaunchedEffect(authUiState.sesionIniciada) {
        if (authUiState.sesionIniciada) {
            navController.navigate(Rutas.PRINCIPAL) {
                popUpTo(Rutas.AUTH) { inclusive = true }
            }
            authViewModel.onNavegado()
        }
    }
    LaunchedEffect(authUiState.sesionCerrada) {
        if (authUiState.sesionCerrada) {
            navController.navigate(Rutas.AUTH) {
                popUpTo(Rutas.PRINCIPAL) { inclusive = true }
            }
            authViewModel.onNavegado()
        }
    }

    // Menú lateral
    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = enAreaPrincipal,
        drawerContent = {
            ContenidoMenuLateral(
                usuario = authUiState.usuario,
                esInvitado = authUiState.esInvitado,
                destino = destino,
                colorFondo = uiState.colorFondo,
                onColorFondoChange = { viewModel.onColorFondoCambiado(it) },
                onCerrarMenu = { scope.launch { drawerState.close() } },
                onSeccionClick = { seccion ->
                    scope.launch { drawerState.close() }
                    if (seccion.ruta == Rutas.FORMULARIO && authUiState.esInvitado) {
                        sesion(navController, authViewModel)
                    } else {
                        navController.irASeccion(seccion.ruta)
                    }
                },

                onCerrarSesion = {
                    scope.launch { drawerState.close() }
                    if (authUiState.esInvitado) {
                        authViewModel.prepararLogin()
                    } else {
                        authViewModel.cerrarSesion()
                    }
                }
            )

        }
    ) {
        Scaffold(
            topBar = {
                if (enAreaPrincipal) {
                    BarraSuperior(
                        titulo = titulo,
                        esNivelSuperior = esNivelSuperior,
                        esInvitado = authUiState.esInvitado,
                        mostrarNuevoLibro = destino?.route == Rutas.ESTANTERIA ||
                                destino?.route == Rutas.FORMULARIO,
                        mostrarMenuOpciones = //Estas pantallas son las que no tienen los 3 puntitos en la barra superior
                                destino?.route != Rutas.DECORACION &&
                                destino?.route != Rutas.TODOS_LIBROS &&
                                destino?.route != Rutas.POLITICA,
                        onVolver = { navController.navigateUp() },

                        onAcercaDe = { navController.irASeccion(Rutas.ACERCA_DE) },
                        onNuevoLibro = {
                            if (authUiState.esInvitado) {
                                sesion(navController, authViewModel)
                            } else {
                                viewModel.onAddLibroClicked()
                            }
                        },
                        onCerrarSesion = {
                            if (authUiState.esInvitado) {
                                authViewModel.prepararLogin()
                            } else {
                                authViewModel.cerrarSesion()
                            }
                        }
                    )
                }
            },
            bottomBar = {
                if (enAreaPrincipal) {
                    BarraInferior(
                        destino = destino,
                        onSeccionClick = { seccion ->
                            if (seccion.ruta == Rutas.FORMULARIO && authUiState.esInvitado) {
                                sesion(navController, authViewModel)
                            } else {
                                navController.irASeccion(seccion.ruta)
                            }
                        }
                    )

                }
            },
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = destinoInicial,
                modifier = Modifier.padding(innerPadding),
                enterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300)) },
                exitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300)) },
                popEnterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300)) },
                popExitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300)) }
            ) {
                // GRAFO DE ACCESO
                navigation(route = Rutas.AUTH, startDestination = Rutas.LOGIN) {
                    composable(Rutas.LOGIN) {
                        val context = LocalContext.current

                        PantallaLogin(
                            cargando = authUiState.cargando,
                            error = authUiState.error,
                            onEntrar = { email, clave -> authViewModel.iniciarSesion(email, clave) },
                            onEntrarConGoogle = { authViewModel.entrarConGoogle(context) },
                            onEntrarComoInvitado = { authViewModel.entrarComoInvitado() },
                            onIrARegistro = {
                                authViewModel.onMensajeMostrado()
                                navController.navigate(Rutas.REGISTRO)
                            },
                            onIrARecuperar = {
                                authViewModel.onMensajeMostrado()
                                navController.navigate(Rutas.RECUPERAR_CLAVE)
                            }
                        )
                    }
                    composable(Rutas.REGISTRO) {
                        PantallaRegistro(
                            cargando = authUiState.cargando,
                            error = authUiState.error,
                            onRegistrar = { nombre, email, clave -> authViewModel.registrar(nombre, email, clave) },
                            onVolver = { navController.popBackStack() }
                        )
                    }
                    composable(Rutas.RECUPERAR_CLAVE) {
                        PantallaRecuperarClave(
                            cargando = authUiState.cargando,
                            mensaje = authUiState.mensaje,
                            error = authUiState.error,
                            onEnviar = { email -> authViewModel.recuperarClave(email) },
                            onVolver = { navController.popBackStack() }
                        )
                    }
                }

                // GRAFO PRINCIPAL
                navigation(route = Rutas.PRINCIPAL, startDestination = Rutas.ESTANTERIA) {
                    composable(Rutas.ESTANTERIA) {
                        PantallaEstanteria(
                            libros = uiState.libroList,
                            colorFondo = colorFondoEstanteria,
                            decoraciones = uiState.decoraciones,
                            onLibroClick = { libro ->
                                navController.navigate(Rutas.detalle(libro.id)) { launchSingleTop = true }
                            },
                            onAddClick = {
                                if (authUiState.esInvitado) {
                                    sesion(navController, authViewModel)
                                } else {
                                    viewModel.onAddLibroClicked()
                                }
                            },
                            onAbrirMenu = { scope.launch { drawerState.open() } },
                            onDecoracionClick = { baldaId ->
                                navController.navigate(Rutas.decoracion(baldaId))
                            }
                        )
                    }
                    composable(
                        Rutas.DETALLE,
                        arguments = listOf(navArgument("libroId") { type = NavType.StringType })
                    ) { entrada ->
                        val id = entrada.arguments?.getString("libroId")
                        val libro = uiState.libroList.find { it.id == id }
                        if (libro != null) {
                            PantallaDetalle(
                                libro = libro,
                                onVolver = { navController.popBackStack() },
                                onEditar = {
                                    if (authUiState.esInvitado) {
                                        sesion(navController, authViewModel)
                                    } else {
                                        viewModel.onEditLibroClicked(libro)
                                    }
                                },
                                onQuitarDeEstanteria = {
                                    if (authUiState.esInvitado) {
                                        sesion(navController, authViewModel)
                                    } else {
                                        viewModel.onMostrarEnPrincipalCambiado(libro, false)
                                        navController.popBackStack()
                                    }
                                }

                            )
                        } else {
                            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text("El libro no existe")
                            }
                        }
                    }
                    composable(
                        Rutas.DECORACION,
                        arguments = listOf(navArgument("baldaId") { type = NavType.IntType })
                    ) { entrada ->
                        val baldaId = entrada.arguments?.getInt("baldaId") ?: 1
                        PantallaDecoracion(
                            baldaId = baldaId,
                            publicas = uiState.decoracionesPublicas,
                            propias = uiState.misDecoraciones,
                            navidad = if (uiState.esNavidad) uiState.decoracionesNavidad else emptyList(),
                            hueco = DecoracionRepository.hueco,
                            seleccionada = uiState.decoraciones[baldaId],
                            nuevaUrl = uiState.nuevaDecoracionUrl,
                            onUrlCambiada = { viewModel.onNuevaDecoracionUrlCambiada(it) },
                            onAnadir = { viewModel.onAnadirDecoracion() },
                            onBorrar = { viewModel.onBorrarDecoracion(it) },
                            onSeleccionar = { decoracion ->
                                viewModel.onDecoracionCambiada(baldaId, decoracion)
                                navController.popBackStack()
                            },
                        )
                    }
                    composable(Rutas.FORMULARIO) {
                        PantallaFormulario(
                            onCancelar = { navController.popBackStack() },
                            onGuardar = { titulo, lomo, descripcion, color, valoracion, imagen ->
                                viewModel.onInsertLibro(titulo, lomo, descripcion, color, valoracion, imagen)
                                navController.popBackStack()
                            }
                        )
                    }
                    composable(Rutas.ACERCA_DE) {
                        PantallaAcercaDe(onVolver = { navController.popBackStack() })
                    }
                    composable(Rutas.PERFIL) {
                        PantallaPerfil(
                            usuario = authUiState.usuario,
                            esInvitado = authUiState.esInvitado,
                            onCerrarSesion = {
                                if (authUiState.esInvitado) {
                                    authViewModel.prepararLogin()
                                } else {
                                    authViewModel.cerrarSesion()
                                }
                            },
                            onTodosLosLibros = { navController.navigate(Rutas.TODOS_LIBROS) },
                            onPolitica = { navController.navigate(Rutas.POLITICA) }
                        )
                    }
                    composable(Rutas.TODOS_LIBROS) {
                        PantallaTodosLibros(
                            libros = uiState.todosLosLibros,
                            onMostrarCambiado = { libro, mostrar ->
                                if (authUiState.esInvitado) {
                                    sesion(navController, authViewModel)
                                } else {
                                    viewModel.onMostrarEnPrincipalCambiado(libro, mostrar)
                                }
                            },
                            onBorrar = {
                                if (authUiState.esInvitado) {
                                    sesion(navController, authViewModel)
                                } else {
                                    viewModel.onDeleteLibroClicked(it)
                                }
                            },
                            onEditar = {
                                if (authUiState.esInvitado) {
                                    sesion(navController, authViewModel)
                                } else {
                                    viewModel.onEditLibroClicked(it)
                                }
                            }
                        )
                    }
                    composable(Rutas.POLITICA) {
                        PantallaPolitica()
                    }
                }
            }

            // Atrás cierra el menú lateral si está abierto
            BackHandler(enabled = drawerState.isOpen) {
                scope.launch { drawerState.close() }
            }
        }
    }

    // Diálogos
    uiState.libroToDelete?.let { libro ->
        ConfirmDeleteDialog(
            libro = libro,
            onDismiss = { viewModel.onDismissDeleteDialog() },
            onConfirm = {
                viewModel.onConfirmDeleteLibro()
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

private fun sesion(
    navController: NavController,
    authViewModel: AuthViewModel
) {
    if (authViewModel.uiState.esInvitado) {
        authViewModel.prepararLogin()
        navController.navigate(Rutas.AUTH) {
            popUpTo(Rutas.PRINCIPAL) { inclusive = true }
        }
        authViewModel.onNavegado()
    }
}
