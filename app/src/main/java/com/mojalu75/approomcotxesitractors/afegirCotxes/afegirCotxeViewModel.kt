package com.mojalu75.approomcotxesitractors.afegirCotxes

import android.content.Context
import androidx.lifecycle.ViewModel
import com.mojalu75.approomcotxesitractors.Repositori
import com.mojalu75.approomcotxesitractors.data.Cotxe
import com.mojalu75.approomcotxesitractors.data.Tractor

class afegirCotxeViewModel : ViewModel() {

    fun nouCotxe(context: Context, any: Int, combustible: String, marca: String, cavalls: Int) {
        val cotxeVM = Cotxe(any, combustible, marca, cavalls)
        Repositori.inserirCotxe(context, cotxeVM)
    }

    fun nouTractor(context: Context, any: Int, combustible: String, marca: String, cavalls: Int) {
        val tractorVM = Tractor(any, combustible, marca, cavalls)
        Repositori.inserirTractor(context, tractorVM)
    }
}
