package com.afproject.rtp.project1.ui.components.atoms

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import com.afproject.rtp.project1.ui.theme.ProjectTheme
import com.afproject.rtp.project1.ui.theme.Spacing

/**
 * ATOM · Checkbox
 *
 * Labeled checkbox with an accessible, fully-clickable row (label + box).
 */
@Composable
fun AtomCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Row(
        modifier = modifier.toggleable(
            value = checked,
            enabled = enabled,
            role = Role.Checkbox,
            onValueChange = onCheckedChange,
        ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
    ) {
        Checkbox(checked = checked, onCheckedChange = null, enabled = enabled)
        Text(label)
    }
}

@Preview(showBackground = true)
@Composable
private fun AtomCheckboxPreview() {
    ProjectTheme {
        AtomCheckbox(checked = true, onCheckedChange = {}, label = "Accept terms")
    }
}

