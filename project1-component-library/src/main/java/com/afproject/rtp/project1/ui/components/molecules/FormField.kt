package com.afproject.rtp.project1.ui.components.molecules

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.afproject.rtp.project1.ui.components.atoms.AtomTextField
import com.afproject.rtp.project1.ui.theme.ProjectTheme
import com.afproject.rtp.project1.ui.theme.Spacing

/**
 * MOLECULE · FormField
 *
 * Combines a field label (with optional required marker), an [AtomTextField],
 * and a helper/error message — the building block for complex forms.
 */
@Composable
fun FormField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    helperText: String? = null,
    errorMessage: String? = null,
    required: Boolean = false,
    isPassword: Boolean = false,
    leadingIcon: ImageVector? = null,
    passwordVisible: Boolean = false,
    onTogglePassword: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(Spacing.XS),
    ) {
        Row {
            Text(label, fontWeight = FontWeight.Medium)
            if (required) {
                Text(" *", color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Medium)
            }
        }
        AtomTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = placeholder,
            errorMessage = errorMessage,
            isPassword = isPassword,
            leadingIcon = leadingIcon,
            passwordVisible = passwordVisible,
            onTogglePassword = onTogglePassword,
        )
        if (errorMessage == null && helperText != null) {
            Text(
                helperText,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FormFieldPreview() {
    ProjectTheme {
        FormField(
            value = "",
            onValueChange = {},
            label = "Full name",
            placeholder = "e.g. Abi Farhan",
            helperText = "As shown on your ID card",
            required = true,
        )
    }
}

