package com.example.myapplication.Items

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.Item

@Composable
fun ItemDetailColumn(
    item: Item,
    onSaveItemClick: (updatedItem: Item) -> Unit,


    ) {
    var isEnabledEditing by rememberSaveable { mutableStateOf(false) }
    var nameString by rememberSaveable(item.name) { mutableStateOf(item.name) }
    var quantityString by rememberSaveable(item.quantity) { mutableStateOf(item.quantity.toString()) }


    Column(
        modifier = Modifier.Companion
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        OutlinedTextField(
            value = nameString,
            onValueChange = { nameString = it },
            label = { Text("Item name") },
            readOnly = !isEnabledEditing,
            modifier = Modifier.Companion
                .padding(16.dp)
                .fillMaxWidth()

        )
        OutlinedTextField(
            value = quantityString,
            onValueChange = { quantityString = it },
            label = { Text("Item quantity") },
            readOnly = !isEnabledEditing,
            modifier = Modifier.Companion
                .padding(16.dp)
                .fillMaxWidth()

        )
        if (isEnabledEditing) {
            Row(
                modifier = Modifier.Companion
                    .fillMaxWidth()
                    .padding(16.dp),
                Arrangement.spacedBy(12.dp)

            ) {
                Button(
                    onClick = {

                        val updatedItem = item.copy(
                            name = nameString,
                            quantity = quantityString.toIntOrNull() ?: item.quantity
                        )
                        onSaveItemClick(updatedItem)
                        isEnabledEditing = false

                    },
                    modifier = Modifier.Companion.weight(1f)

                ) {
                    Text("Save")
                }

                Button(
                    onClick = {
                        quantityString = item.quantity.toString()
                        nameString = item.name
                        isEnabledEditing = false
                    },
                    modifier = Modifier.Companion
                        .fillMaxWidth()
                        .weight(1f)

                ) {
                    Text("Cancel")
                }
            }


        } else {
            Box(
                modifier = Modifier.Companion
                    .padding(16.dp)
                    .fillMaxWidth()
            )
            Button({ isEnabledEditing = true }) {
                Text("Enable editing")
            }
        }

    }
}