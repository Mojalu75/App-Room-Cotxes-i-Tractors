package com.mojalu75.approomcotxesitractors.data

import androidx.lifecycle.LiveData

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query

@Dao
interface CotxeDAO {

    //Consultes

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun afegirCotxe(cotxe: Cotxe)


    //select all
    @Query("SELECT * FROM Car ORDER BY year DESC")
    fun obtenirCotxes(): LiveData<List<Cotxe>>


}