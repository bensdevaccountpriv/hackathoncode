package ch.bensrep.hackathonbase

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ch.bensrep.hackathonbase.components.ControllPanel
import ch.bensrep.hackathonbase.components.Map
import org.jetbrains.compose.resources.painterResource
import javax.naming.ldap.Control

@Composable
@Preview
fun App() {
    MaterialTheme {
        Row {
            ControllPanel()
        }
        Row {
            Map()
        }
    }
}