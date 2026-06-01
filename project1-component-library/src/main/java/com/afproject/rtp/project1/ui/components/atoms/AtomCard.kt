package com.afproject.rtp.project1.ui.components.atoms

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import com.afproject.rtp.project1.ui.theme.Elevation
import com.afproject.rtp.project1.ui.theme.ProjectTheme
import com.afproject.rtp.project1.ui.theme.Radius
import com.afproject.rtp.project1.ui.theme.Spacing

/**
 * ATOM · Card
 *
 * A surface container with configurable elevation, corner radius, and padding.
 * Content is provided via a [ColumnScope] slot for composition flexibility.
 */
@Composable
fun AtomCard(
    modifier: Modifier = Modifier,
    elevation: Dp = Elevation.SM,
    cornerRadius: Dp = Radius.MD,
    contentPadding: Dp = Spacing.MD,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(cornerRadius),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
    ) {
        Column(modifier = Modifier.padding(contentPadding), content = content)
    }
}

@Preview(showBackground = true)
@Composable
private fun AtomCardPreview() {
    ProjectTheme {
        AtomCard {
            Text("Card title")
            Text("Supporting body text inside the card.")
        }
    }
}

