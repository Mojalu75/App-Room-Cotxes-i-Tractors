package com.mojalu75.approomcotxesitractors

import android.content.Context
import androidx.lifecycle.LiveData
import com.mojalu75.approomcotxesitractors.data.Cotxe
import com.mojalu75.approomcotxesitractors.data.Tractor
import com.mojalu75.approomcotxesitractors.data.dataBase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.launch

class Repositori {
    companion object {
        var repositori_database: dataBase? = null

        var cotxes: LiveData<List<Cotxe>>? = null
        var tractors: LiveData<List<Tractor>>? = null

        fun initializeDB(context: Context): dataBase {
            return dataBase.getDatabase(context)
        }

        fun inserirCotxe(context: Context, cotxe: Cotxe) {
            repositori_database = initializeDB(context)
            CoroutineScope(IO).launch {
                repositori_database!!.cotxeDao().afegirCotxe(cotxe)
            }
        }

        fun inserirTractor(context: Context, tractor: Tractor) {
            repositori_database = initializeDB(context)
            CoroutineScope(IO).launch {
                repositori_database!!.tractorDao().afegirTractor(tractor)
            }
        }

        fun obtenirCotxes(context: Context): LiveData<List<Cotxe>>? {
            repositori_database = initializeDB(context)
            cotxes = repositori_database!!.cotxeDao().obtenirCotxes()
            return cotxes
        }

        fun obtenirTractors(context: Context): LiveData<List<Tractor>>? {
            repositori_database = initializeDB(context)
            tractors = repositori_database!!.tractorDao().obtenirTractors()
            return tractors
        }
    }
}
