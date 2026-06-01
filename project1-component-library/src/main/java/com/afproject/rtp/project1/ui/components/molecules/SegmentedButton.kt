package com.afproject.rtp.project1.ui.components.molecules

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.afproject.rtp.project1.ui.theme.ProjectTheme
import com.afproject.rtp.project1.ui.theme.Radius
import com.afproject.rtp.project1.ui.theme.Spacing

/**
 * MOLECULE · SegmentedButton
 *
 * A single-selection segmented control. The selected segment is highlighted
 * with the primary color; the rest stay transparent within a bordered track.
 */
@Composable
fun SegmentedButton(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(Radius.MD))
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(Radius.MD)),
    ) {
        options.forEachIndexed { index, label ->
            val selected = index == selectedIndex
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(
                        if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surface
                    )
                    .clickable { onSelect(index) }
                    .padding(vertical = Spacing.SM),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = label,
                    textAlign = TextAlign.Center,
                    color = if (selected) MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SegmentedButtonPreview() {
    ProjectTheme {
        SegmentedButton(
            options = listOf("All", "Sent", "Received"),
            selectedIndex = 0,
            onSelect = {},
        )
    }
}




