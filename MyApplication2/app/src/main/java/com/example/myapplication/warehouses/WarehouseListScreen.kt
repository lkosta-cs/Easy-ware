package com.example.myapplication.warehouses

import android.annotation.SuppressLint
import android.service.autofill.OnClickAction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.Warehouse
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun WarehouseListScreen(
    warehouses: List<Warehouse>,
    onWarehouseNameClick: (Warehouse) -> Unit,
    onViewItemsClick: () -> Unit,

//    onBackClick: () -> Unit
){
    Scaffold(
        topBar = {
            Text("Warehouse List")
        },
        bottomBar = {
            Button( onClick = onViewItemsClick) {
                Text("Available Items")
            }
        },
    ) {
        LazyColumn(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)

        ) {
            items(items = warehouses,
                 key = {warehouse -> warehouse.id}
            ) { warehouse ->
                WarehouseCard(
                    warehouse = warehouse,
                    onWarehouseNameClick = { onWarehouseNameClick(warehouse) })
                }
            }
        }
    }







