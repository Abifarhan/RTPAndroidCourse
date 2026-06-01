package com.afproject.rtp.project1.ui.components.atoms

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.afproject.rtp.project1.ui.theme.ProjectTheme

enum class SpinnerType { Circular, Linear }

/**
 * ATOM · Spinner / Loader
 *
 * A loading indicator that can render as a circular or linear progress bar.
 */
@Composable
fun AtomSpinner(
    modifier: Modifier = Modifier,
    type: SpinnerType = SpinnerType.Circular,
    size: Dp = 32.dp,
) {
    when (type) {
        SpinnerType.Circular -> CircularProgressIndicator(modifier = modifier.size(size))
        SpinnerType.Linear -> LinearProgressIndicator(modifier = modifier.fillMaxWidth())
    }
}

@Preview(showBackground = true)
@Composable
private fun AtomSpinnerPreview() {
    ProjectTheme {
        AtomSpinner()
    }
}

