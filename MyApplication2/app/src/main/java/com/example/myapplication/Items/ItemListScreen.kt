package com.example.myapplication.Items

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.Item
import kotlin.coroutines.coroutineContext


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemListScreen(
    items: List<Item>,
    onSaveItemClick: (updatedItem: Item) -> Unit,
    onAddItemClick: () -> Unit,
//    onDeleteItemClick: () -> Unit,
    onBackClick: () -> Unit
){
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Items List")
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddItemClick
            ) {
                Text("+")
            }
        },
        bottomBar = {
            BottomAppBar{
                Button( onClick = onBackClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text("Back to Warehouses")
                }
            }
        }

    ) { innerPadding ->



        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(items){ item ->
                ItemDetailColumn(
                    item = item,
                    onSaveItemClick = {updatedItem ->
                        onSaveItemClick(updatedItem)

                    }
                )

            }

        }
    }





}