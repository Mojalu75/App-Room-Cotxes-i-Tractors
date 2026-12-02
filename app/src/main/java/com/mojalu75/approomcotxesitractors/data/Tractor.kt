package com.mojalu75.approomcotxesitractors.data

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "Truck")
data class Tractor(
    @ColumnInfo(name = "year")
    var any: Int,
    @ColumnInfo(name = "fuel")
    var combustible: String,
    @ColumnInfo(name = "brand")
    var marca: String,
    @ColumnInfo(name = "hp")
    var cavalls: Int
){
    @PrimaryKey(autoGenerate = true)
    var Id: Int? = null
}
