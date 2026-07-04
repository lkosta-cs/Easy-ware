package com.example.myapplication.warehouses

import android.graphics.Outline
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.Items.AddItemsToWarehouseSection
import com.example.myapplication.data.Item
import com.example.myapplication.data.Warehouse

@Composable
fun WarehouseDetailScreen(
    warehouse: Warehouse,
    allItems: List<Item>,
    onSaveWarehouseClick: (Warehouse) -> Unit,
    onAddItemToWarehouse: (warehouseId: Int, itemId: Int) -> Unit,
    onBackClick: () -> Unit
){
    var isEditing by rememberSaveable { mutableStateOf(false) }
    var nameText by rememberSaveable(warehouse.id) { mutableStateOf(warehouse.name)}
    var capacityText by rememberSaveable(warehouse.id) { mutableStateOf(warehouse.capacity.toString()) }


    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {

        Spacer(modifier = Modifier.height(16.dp))

        if(isEditing){
            OutlinedTextField(
                value = nameText,
                onValueChange = {nameText = it},
                label = {Text("Warehouse name")}
            )
            OutlinedTextField(
                value = capacityText,
                onValueChange = { capacityText = it },
                label = { Text("Capacity") }
            )

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                onClick = {
                    val updatedWarehouse = warehouse.copy(
                        name = nameText,
                        capacity = capacityText.toIntOrNull() ?: warehouse.capacity
                    )

                    onSaveWarehouseClick(updatedWarehouse)
                    isEditing = false
                }

            ) {
                Text("Save")
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                onClick = {
                    nameText = warehouse.name
                    capacityText = warehouse.capacity.toString()
                    isEditing = false
                }
            ) {
                Text("Cancel")
            }
        }
        else{
            Text("Name: ${warehouse.name}")
            Text("ID: ${warehouse.id}")
            Text("Capacity: ${warehouse.capacity}")

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                onClick = {isEditing = true}){
                Text("Edit")
            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        AddItemsToWarehouseSection(
            warehouseId = warehouse.id,
            allItems = allItems,
            onAddItemToWarehouse = onAddItemToWarehouse
        )

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),onClick = onBackClick) {
            Text("Back to warehouses")
        }


    }
}