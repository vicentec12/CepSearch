package com.vicentec12.cepsearch.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag

const val TAG_CENTER_CIRCULAR_PROGRESS_INDICATOR = "TAG_CENTER_CIRCULAR_PROGRESS_INDICATOR"

@Composable
fun CenterCircularProgressIndicator(
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .testTag(TAG_CENTER_CIRCULAR_PROGRESS_INDICATOR),
    ) {
        CircularProgressIndicator()
    }
}
