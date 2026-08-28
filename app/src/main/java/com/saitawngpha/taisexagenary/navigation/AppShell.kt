package com.saitawngpha.taisexagenary.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import cafe.adriel.voyager.navigator.CurrentScreen
import cafe.adriel.voyager.navigator.Navigator
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import kotlinx.coroutines.launch

/**
 * Root shell: a single content area driven by the side menu (a Material3
 * navigation drawer), replacing a TabView. Voyager owns the content screen;
 * selecting a menu item swaps it with [Navigator.replaceAll].
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppShell() {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var selected by remember { mutableStateOf(Destination.TAI_NEW_YEAR) }

    Navigator(selected.screen()) { navigator ->
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                SideMenu(selected = selected) { dest ->
                    if (dest != selected) {
                        selected = dest
                        navigator.replaceAll(dest.screen())
                    }
                    scope.launch { drawerState.close() }
                }
            },
        ) {
            Scaffold(
                containerColor = Color.Transparent,
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                selected.title,
                                fontWeight = FontWeight.SemiBold,
                                color = AppTheme.textPrimary,
                            )
                        },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(
                                    Icons.Filled.Menu,
                                    contentDescription = "Open menu",
                                    tint = AppTheme.gold,
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent,
                        ),
                    )
                },
            ) { padding ->
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(AppTheme.background)
                        .padding(padding),
                ) {
                    CurrentScreen()
                }
            }
        }
    }
}
