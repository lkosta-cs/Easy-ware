package com.example.myapplication.warehouses

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.Warehouse
import com.example.myapplication.viewmodel.WarehouseViewModel

@Composable
fun WarehouseCard(
    warehouse: Warehouse,
    onNameClick: (Warehouse) -> Unit,

    ){
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = warehouse.name,
                modifier = Modifier.clickable {
                    onNameClick(warehouse)
                }
            )
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "ID: ${warehouse.id}"
            )

            Text(
                text = "Capacity ${warehouse.capacity}"
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Stored Items:"
            )

            warehouse.storedItems.take(3).forEach { item ->
                Text(
                    text = "- ${item.name}: ${item.quantity}"
                )
            }

            if (warehouse.storedItems.size > 3){
                Text(
                    text = "... ${warehouse.storedItems.size - 3} more"
                )

            }
        }



    }

}