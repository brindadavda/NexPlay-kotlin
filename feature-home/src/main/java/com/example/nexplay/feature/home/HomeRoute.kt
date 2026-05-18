package com.example.nexplay.feature.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeRoute() {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("NexPlay 2026")
        Text("Premium media dashboard with video, audio, playlists, favorites, recents, and streaming.")
    }
}
