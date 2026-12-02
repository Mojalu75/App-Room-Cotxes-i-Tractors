package com.mojalu75.approomcotxesitractors.llistatCotxes

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mojalu75.approomcotxesitractors.Repositori
import com.mojalu75.approomcotxesitractors.data.Cotxe
import com.mojalu75.approomcotxesitractors.data.Tractor

class llistarCotxesViewModel:ViewModel() {

    //HAuria de ser MutableLiveData!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    private var _llistat_cotxes: LiveData<List<Cotxe>>?=null
    val llistat_cotxes: LiveData<List<Cotxe>>?
        get()=_llistat_cotxes

    private var _llistat_tractors: LiveData<List<Tractor>>?=null
    val llistat_tractors: LiveData<List<Tractor>>?
        get()=_llistat_tractors


    //funció obtenirCotxes

    fun llistar_cotxes(context: Context) {
        _llistat_cotxes = Repositori.obtenirCotxes(context)
    }

    fun llistar_tractors(context: Context) {
        _llistat_tractors = Repositori.obtenirTractors(context)
    }


}