package com.afproject.rtp.project1.ui.components.atoms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.afproject.rtp.project1.ui.theme.ProjectTheme
import com.afproject.rtp.project1.ui.theme.Radius
import com.afproject.rtp.project1.ui.theme.Spacing
import com.afproject.rtp.project1.ui.theme.StatusPalette
import com.afproject.rtp.project1.ui.theme.StatusType

/**
 * ATOM · Badge
 *
 * Small status label using the semantic [StatusPalette] from design tokens.
 */
@Composable
fun AtomBadge(
    text: String,
    modifier: Modifier = Modifier,
    status: StatusType = StatusType.Neutral,
) {
    val colors = StatusPalette.colors(status)
    Text(
        text = text,
        modifier = modifier
            .clip(RoundedCornerShape(Radius.Pill))
            .background(colors.container)
            .padding(horizontal = Spacing.SM, vertical = Spacing.XS),
        color = colors.content,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
    )
}

@Preview(showBackground = true)
@Composable
private fun AtomBadgePreview() {
    ProjectTheme {
        AtomBadge(text = "Completed", status = StatusType.Success)
    }
}

