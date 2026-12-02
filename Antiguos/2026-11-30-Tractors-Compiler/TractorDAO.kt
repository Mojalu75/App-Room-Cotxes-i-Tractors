package com.mojalu75.approomcotxesitractors.data

import androidx.lifecycle.LiveData
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query

interface TractorDAO {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun afegirTractor(tractor: Tractor)


    //select all
    @Query("SELECT * FROM Car ORDER BY year DESC")
    fun obtenirTractors(): LiveData<List<Tractor>>

}