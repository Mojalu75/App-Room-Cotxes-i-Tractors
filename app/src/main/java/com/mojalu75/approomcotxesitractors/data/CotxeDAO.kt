package com.mojalu75.approomcotxesitractors.data

import androidx.lifecycle.LiveData

import androidx.room3.Dao
import androidx.room3.DaoReturnTypeConverters
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.livedata.LiveDataDaoReturnTypeConverter

@Dao
@DaoReturnTypeConverters(LiveDataDaoReturnTypeConverter::class)
interface CotxeDAO {

    //Consultes

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun afegirCotxe(cotxe: Cotxe)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(cotxes: List<Cotxe>)


    //select all
    @Query("SELECT * FROM Car ORDER BY year DESC")
    fun obtenirCotxes(): LiveData<List<Cotxe>>


}