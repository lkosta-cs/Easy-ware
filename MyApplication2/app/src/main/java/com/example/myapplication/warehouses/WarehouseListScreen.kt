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
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberTopAppBarState

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun WarehouseListScreen(
    warehouses: List<Warehouse>,
    onWarehouseNameClick: (Warehouse) -> Unit,
    onItemsListClick: () -> Unit,
    onAddWarehouseClick: () -> Unit,
//    onBackClick: () -> Unit
){
    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text("Warehouse List")

            })

        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddWarehouseClick
            ) {
                Text("+")

            }

        },
        bottomBar = {
            BottomAppBar{
                Button(
                    onClick = onItemsListClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text("Available Items")
                }
            }

        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(16.dp)
                .padding(innerPadding)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)

        ) {
            items(items = warehouses,
                 key = {warehouse -> warehouse.id}
            ) { warehouse ->
                WarehouseCard(
                    warehouse = warehouse,
                    onNameClick = { onWarehouseNameClick(warehouse) })
                }
            }
        }
    }







