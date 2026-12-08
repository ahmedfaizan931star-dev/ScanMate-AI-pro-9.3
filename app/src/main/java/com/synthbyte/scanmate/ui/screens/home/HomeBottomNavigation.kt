package com.synthbyte.scanmate.ui.screens.home

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

class HomeNavItem(val label: String, val icon: ImageVector, val onClick: () -> Unit)

@Composable
fun HomeBottomNavigation(selected: String, onScan: () -> Unit, items: List<HomeNavItem>) {
    NavigationBar(containerColor = MaterialTheme.colorScheme.surface, tonalElevation = 0.dp) {
        items.take(2).forEach { NavItem(selected, it) }
        NavigationBarItem(
            selected = false,
            onClick = onScan,
            icon = { Icon(Icons.Default.CameraAlt, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
            label = { Text("Scan") }
        )
        items.drop(2).forEach { NavItem(selected, it) }
    }
}

@Composable
private fun RowScope.NavItem(selected: String, item: HomeNavItem) {
    NavigationBarItem(
        selected = selected == item.label,
        onClick = item.onClick,
        icon = { Icon(item.icon, contentDescription = null) },
        label = { Text(item.label) },
        colors = NavigationBarItemDefaults.colors(
            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
            selectedIconColor = MaterialTheme.colorScheme.primary,
            selectedTextColor = MaterialTheme.colorScheme.primary
        )
    )
}
