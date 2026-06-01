package com.afproject.rtp.project1.ui.components.atoms

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.afproject.rtp.project1.ui.theme.ProjectTheme
import com.afproject.rtp.project1.ui.theme.Spacing

enum class ButtonVariant { Primary, Secondary, Outlined }
enum class ButtonSize { Small, Medium, Large }

/**
 * ATOM · Button
 *
 * A reusable, production-ready button supporting variants, sizes, loading,
 * and disabled states. The smallest interactive building block.
 */
@Composable
fun AtomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.Primary,
    size: ButtonSize = ButtonSize.Medium,
    enabled: Boolean = true,
    isLoading: Boolean = false,
) {
    val height = when (size) {
        ButtonSize.Small -> 36.dp
        ButtonSize.Medium -> 44.dp
        ButtonSize.Large -> 52.dp
    }
    val sizedModifier = modifier.height(height)

    val content: @Composable () -> Unit = {
        if (isLoading) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                Text(text)
            }
        } else {
            Text(text)
        }
    }

    when (variant) {
        ButtonVariant.Primary -> Button(
            onClick = onClick,
            modifier = sizedModifier,
            enabled = enabled && !isLoading,
        ) { content() }

        ButtonVariant.Secondary -> Button(
            onClick = onClick,
            modifier = sizedModifier,
            enabled = enabled && !isLoading,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary,
            ),
        ) { content() }

        ButtonVariant.Outlined -> OutlinedButton(
            onClick = onClick,
            modifier = sizedModifier,
            enabled = enabled && !isLoading,
        ) { content() }
    }
}

@Preview(showBackground = true)
@Composable
private fun AtomButtonPreview() {
    ProjectTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.SM)) {
            AtomButton(text = "Primary", onClick = {})
            AtomButton(text = "Outlined", onClick = {}, variant = ButtonVariant.Outlined)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AtomButtonLoadingPreview() {
    ProjectTheme {
        AtomButton(text = "Loading", onClick = {}, isLoading = true)
    }
}

