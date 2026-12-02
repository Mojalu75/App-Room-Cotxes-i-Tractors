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
interface TractorDAO {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun afegirTractor(tractor: Tractor)

    //select all
    @Query("SELECT * FROM Truck ORDER BY year DESC")
    fun obtenirTractors(): LiveData<List<Tractor>>
}
