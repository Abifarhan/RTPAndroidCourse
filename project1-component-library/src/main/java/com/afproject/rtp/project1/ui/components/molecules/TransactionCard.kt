package com.afproject.rtp.project1.ui.components.molecules

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.afproject.rtp.project1.ui.components.atoms.AtomBadge
import com.afproject.rtp.project1.ui.components.atoms.AtomCard
import com.afproject.rtp.project1.ui.theme.ProjectTheme
import com.afproject.rtp.project1.ui.theme.Spacing
import com.afproject.rtp.project1.ui.theme.StatusType

/**
 * MOLECULE · TransactionCard
 *
 * Displays a single transaction by composing [AtomCard] + [AtomBadge].
 */
@Composable
fun TransactionCard(
    title: String,
    subtitle: String,
    amount: String,
    statusText: String,
    status: StatusType,
    modifier: Modifier = Modifier,
) {
    AtomCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.XS)) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                AtomBadge(text = statusText, status = status)
            }
            Text(amount, fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TransactionCardPreview() {
    ProjectTheme {
        TransactionCard(
            title = "Transfer to Budi",
            subtitle = "01 Jun 2026 · 14:32",
            amount = "- Rp 250.000",
            statusText = "Completed",
            status = StatusType.Success,
        )
    }
}

