package com.example.bottomsheetshowpreferences.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun StartUpScreen(
    viewModel: StartUpViewModel = hiltViewModel()
){
    // 1. Read the necessary state and logic from the viewModel
    // Prepare the data
    val initialShowSheet by viewModel.shouldShowOnboarding.collectAsState()
    val count by viewModel.openCount.collectAsState()

    // Pass the state and event handlers to the stateless UI component
    StartupContent(
        initialShowSheet = initialShowSheet,
        currentOpenCount = count,
        onSheetDismiss = { /* If needed, call viewModel.handleSheetDismissed() */ }
    )
}

// Passing data here that doesn't contain VM param will make it easier to preview
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StartupContent(
    initialShowSheet:Boolean,
    currentOpenCount:Int,
    onSheetDismiss:() -> Unit
){
    val showSheet = rememberSaveable { mutableStateOf(initialShowSheet) }

    Scaffold(
        // Main content
    ) { padding ->

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Screen Content
            Text(
                textAlign = TextAlign.Center,
                text ="The app has been opened $currentOpenCount time(s)",
                fontSize = 30.sp,
                fontStyle = FontStyle.Italic,
                modifier = Modifier.padding(16.dp)
            )
        }
        
        if (showSheet.value) {
            ModalBottomSheet(
                onDismissRequest = {
                    showSheet.value = false
                    onSheetDismiss() // Call the hoisted event handler
                }
            ) {
                SheetContent(openCount = currentOpenCount)
            }
        }
    }

}

@Composable
fun SheetContent(openCount: Int) {
    // This is where you would place the Text, Button, Column, etc.,
    // that make up the visual elements *inside* the bottom sheet.

    // Example:
    Column(Modifier.padding(16.dp)) {
        Text("Welcome message for time #$openCount")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewStartupSheetHidden() {
        StartupContent(
            initialShowSheet = false,
            currentOpenCount = 2,
            onSheetDismiss = {}
        )
}

@Preview(showBackground = true)
@Composable
fun PreviewSheetContentFirstTime() {
        SheetContent(openCount = 1)
}

@Preview(showBackground = true)
@Composable
fun PreviewSheetContentSecondTime() {
    SheetContent(openCount = 2)
}

