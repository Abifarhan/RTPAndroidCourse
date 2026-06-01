package com.afproject.rtp.project1.ui.components.molecules

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.afproject.rtp.project1.ui.theme.ProjectTheme

/**
 * MOLECULE · SearchBar
 *
 * A search input with a trailing clear action. Emits every query change via
 * [onQueryChange] (debounce belongs in the caller).
 */
@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Search…",
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(placeholder) },
        trailingIcon = {
            if (query.isNotEmpty()) {
                TextButton(onClick = { onQueryChange("") }) {
                    Text("Clear")
                }
            }
        },
        singleLine = true,
    )
}

@Preview(showBackground = true)
@Composable
private fun SearchBarPreview() {
    ProjectTheme {
        SearchBar(query = "transfer", onQueryChange = {})
    }
}


