package com.mojalu75.approomcotxesitractors.afegirCotxes

import android.content.Context

import androidx.lifecycle.ViewModel

import com.mojalu75.approomcotxesitractors.Repositori
import com.mojalu75.approomcotxesitractors.data.Cotxe

class afegirCotxeViewModel:ViewModel() {

    //funció cridar repositori fegir cotxes
    fun nouCotxe(context: Context, any:Int, combustible:String, marca:String, cavalls:Int) {

        var cotxeVM= Cotxe(any, combustible, marca, cavalls)
        Repositori.inserirCotxe(context,cotxeVM)
    }
}