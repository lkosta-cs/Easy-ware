package com.example.myapplication.Items

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.Item

@Composable
fun AddItemsToWarehouseSection(
    warehouseId: Int,
    allItems: List<Item>,
    onAddItemToWarehouse: (warehouseId: Int, itemId: Int) -> Unit
    ){
        var expanded by rememberSaveable { mutableStateOf(false)}
        var selectedItemId by rememberSaveable { mutableStateOf<Int?>(null) }
        val selectedItem = allItems.find{ item ->
            item.id == selectedItemId
        }

        Column{
            Text("Add item to warehouse")

            Box{
               Button(
                   modifier = Modifier
                       .fillMaxWidth()
                       .padding(16.dp),
                   onClick = { expanded = true }) {
                   Text(selectedItem?.name ?: "Choose item")
               }


            DropdownMenu(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                expanded = expanded,
                onDismissRequest = {expanded = false}
            ) {
                allItems.forEach { item ->
                    DropdownMenuItem(
                        text = {
                            Text(item.name)
                        },
                        onClick = {
                            selectedItemId = item.id
                            expanded = false
                        }
                    )
                }

                }
            }

        }
    Button(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        onClick = {
            selectedItem?.let {item ->
                onAddItemToWarehouse(warehouseId, item.id)
            }
        },
        enabled = selectedItem != null
    ) {
        Text("Add item")
    }



}