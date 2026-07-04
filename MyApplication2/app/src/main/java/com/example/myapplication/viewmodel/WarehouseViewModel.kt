package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import com.example.myapplication.data.Item
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import com.example.myapplication.data.Warehouse

class WarehouseViewModel : ViewModel(){

    var items by mutableStateOf(
        listOf(
            Item(
                id = 0,
                name = "Pencil",
                quantity = 1000
            ),
            Item(
                id = 1,
                name = "Eraser",
                quantity = 250
            ),
            Item(
                id = 2,
                name = "Pencil sharpener",
                quantity = 100
            )
        )
    )
        private set

    var warehouses by mutableStateOf(
        listOf(
            Warehouse(
                id = 0,
                name = "Lidl",
                capacity = 10000,
                storedItems = listOf(
                    Item(
                        id = 0,
                        name = "Cap",
                        quantity = 30
                    ),
                    Item(
                        id = 1,
                        name = "Ball",
                        quantity = 50
                    ),
                    Item(
                        id = 2,
                        name = "T-shirt",
                        quantity = 100
                    )
                )
            ),
            Warehouse(
                id = 1,
                name = "Idea",
                capacity = 10000,
                storedItems = listOf(
                    Item(
                        id = 0,
                        name = "Tomato",
                        quantity = 30
                    ),
                    Item(
                        id = 1,
                        name = "Cucumber",
                        quantity = 50
                    ),
                    Item(
                        id = 2,
                        name = "Stone",
                        quantity = 100
                    )
                )
            )
        )

    )
        private set

    //Warehouse related logic
    fun addToWarehouse(warehouse: Warehouse){
        warehouses = warehouses + warehouse
    }
    fun removeWarehouse(id: Int){
        warehouses = warehouses.filter{ warehouse ->
            warehouse.id != id
        }
    }
    fun updateWarehouseInfo(updatedWarehouse: Warehouse){
        warehouses = warehouses.map { warehouse ->
            if(warehouse.id == updatedWarehouse.id){
                updatedWarehouse
            } else {
                warehouse
            }
        }
        selectedWarehouse = updatedWarehouse
    }

    var selectedWarehouse by mutableStateOf<Warehouse?>(null)
        private set
    fun selectWarehouse(warehouse: Warehouse){
        selectedWarehouse = warehouse
    }
    fun addItemToWarehouse(warehouseId: Int, itemId: Int){
        val itemToAdd = items.find { item ->
            item.id == itemId
        } ?: return

        warehouses = warehouses.map{ warehouse ->
            if(warehouse.id == warehouseId){
                warehouse.copy(
                    storedItems = warehouse.storedItems + itemToAdd
                )
            } else{
                warehouse
            }
        }

        selectedWarehouse = warehouses.find{ warehouse ->
            warehouseId == warehouse.id
        }
    }



    //Items related logic
    fun addToItems(item: Item){
        items = items + item
    }

    fun removeItem(id: Int){
        items = items.filter{ item ->
            item.id != id
        }
    }

    var selectedItem by mutableStateOf<Item?>(null)
        private set

    fun selectItem(item: Item){
        selectedItem = item
    }

    fun updateItemInfo(updatedItem: Item){
        items = items.map{ item ->
            if(item.id == updatedItem.id)
                updatedItem
            else
                item
        }

        selectedItem = updatedItem

    }

}