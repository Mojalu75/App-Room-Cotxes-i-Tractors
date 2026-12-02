package com.mojalu75.approomcotxesitractors.data

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.room3.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL

@Database(
    entities = [Cotxe::class, Tractor::class],
    version = 2,
    exportSchema = false
)
abstract class dataBase : RoomDatabase() {

    abstract fun cotxeDao(): CotxeDAO
    abstract fun tractorDao(): TractorDAO

    companion object {

        @Volatile
        private var INSTANCE: dataBase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override suspend fun migrate(connection: SQLiteConnection) {
                connection.execSQL(
                    "CREATE TABLE IF NOT EXISTS `Truck` (" +
                        "`year` INTEGER NOT NULL, " +
                        "`fuel` TEXT NOT NULL, " +
                        "`brand` TEXT NOT NULL, " +
                        "`hp` INTEGER NOT NULL, " +
                        "`Id` INTEGER PRIMARY KEY AUTOINCREMENT)"
                )
            }
        }

        fun getDatabase(context: Context): dataBase {
            if (INSTANCE == null) {
                synchronized(this) {
                    INSTANCE = buildDatabase(context)
                }
            }
            return INSTANCE!!
        }

        private fun buildDatabase(context: Context): dataBase {
            return Room.databaseBuilder(
                context.applicationContext,
                dataBase::class.java,
                "cotxes_database"
            )
                .addMigrations(MIGRATION_1_2)
                .build()
        }
    }
}
