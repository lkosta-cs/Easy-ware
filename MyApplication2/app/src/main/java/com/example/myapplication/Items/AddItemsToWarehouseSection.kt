package com.example.myapplication.Items

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.*
import com.example.myapplication.data.Item


@Composable
fun AddItemsToWarehouseSection(
    warehouseId: Int,
    allItems: List<Item>,
    onAddItemToWarehouse: (warehouseId: Int, itemId: Int) -> Unit
    ){
        var expanded by rememberSaveable { mutableStateOf(false)}
        var selectedItem by rememberSaveable { mutableStateOf<Item?>(null) }

        Column{
            Text("Add item to warehouse")

            Box{
               Button(onClick = { expanded = true }) {
                   Text(selectedItem?.name ?: "Choose item")
               }


            DropdownMenu(
                expanded = expanded,
                onDismissRequest = {expanded = false}
            ) {
                allItems.forEach { item ->
                    DropdownMenuItem(
                        text = {
                            Text(item.name)
                        },
                        onClick = {
                            selectedItem = item
                            expanded = false
                        }
                    )
                }

                }
            }

        }
    Button(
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