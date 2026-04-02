package com.example.eatik.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface MenuDao {
    @Query("SELECT * FROM menu")
    fun getAllMenu(): Flow<List<MenuEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(menus: List<MenuEntity>)

    @Query("DELETE FROM menu")
    suspend fun deleteAll()
    
    @Delete
    suspend fun delete(menu: MenuEntity)
}
