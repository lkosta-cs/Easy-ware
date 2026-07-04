package com.example.myapplication.navigation

import androidx.compose.animation.core.updateTransition
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.Items.ItemListScreen
import com.example.myapplication.viewmodel.WarehouseViewModel
import com.example.myapplication.warehouses.WarehouseDetailScreen
import com.example.myapplication.warehouses.WarehouseListScreen

@Composable
fun WarehouseNavHost(
    warehouseViewModel: WarehouseViewModel
){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.WAREHOUSE_LIST
    ){
        composable(Routes.WAREHOUSE_LIST) {
            WarehouseListScreen(
                warehouseViewModel.warehouses,
                onWarehouseNameClick = { warehouse ->
                    warehouseViewModel.selectWarehouse(warehouse)
                    navController.navigate(Routes.WAREHOUSE_DETAILS)
                },
                onItemsListClick = {
                    navController.navigate(Routes.ITEM_VIEW)
                },
                onAddWarehouseClick = {
                    navController.navigate(Routes.ADD_WAREHOUSE)
                }
            )
        }


        composable(Routes.WAREHOUSE_DETAILS) {
            WarehouseDetailScreen(
                warehouse = warehouseViewModel.selectedWarehouse!!,
                allItems = warehouseViewModel.items,
                onSaveWarehouseClick = { updateWarehouse ->
                    warehouseViewModel.updateWarehouseInfo(updateWarehouse)
                },
                onAddItemToWarehouse = { warehouseId , itemId ->
                    warehouseViewModel.addItemToWarehouse(warehouseId, itemId)
                },
                onBackClick = {navController.popBackStack()}
            )
        }

        composable(Routes.ADD_WAREHOUSE) {

        }

        composable(Routes.ADD_ITEM) {

        }

        composable(Routes.ITEM_VIEW) {
            ItemListScreen(
                warehouseViewModel.items,
                onSaveItemClick = { updatedItem ->
                    warehouseViewModel.updateItemInfo(updatedItem)
                },
                onAddItemClick = {navController.navigate(Routes.ADD_ITEM)},
//                onDeleteItemClick = {},
                onBackClick = { navController.popBackStack()}
            )

        }



    }




}