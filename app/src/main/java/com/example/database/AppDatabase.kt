package com.example.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [LaunchRequest::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun launchRequestDao(): LaunchRequestDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "maritime_ops_db"
                )
                .addCallback(AppDatabaseCallback(scope))
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class AppDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDatabase(database.launchRequestDao())
                }
            }
        }

        suspend fun populateDatabase(dao: LaunchRequestDao) {
            // Check if already populated just in case
            if (dao.getCount() == 0) {
                dao.insertRequest(
                    LaunchRequest(
                        puerto = "Callao",
                        vesselName = "MS Baltic Carrier",
                        serviceType = "Crew Change",
                        date = "2026-10-24",
                        time = "14:30",
                        observations = "Transbordo de 5 tripulantes de relevo.",
                        status = "Completed",
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 60 * 2 // 2 hours ago
                    )
                )
                dao.insertRequest(
                    LaunchRequest(
                        puerto = "Paita",
                        vesselName = "Oceanic Explorer",
                        serviceType = "Supply Delivery",
                        date = "2026-10-25",
                        time = "08:15",
                        observations = "Envío urgente de víveres frescos y agua potable.",
                        status = "In Progress",
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 60 * 1 // 1 hour ago
                    )
                )
                dao.insertRequest(
                    LaunchRequest(
                        puerto = "Chancay",
                        vesselName = "Evergreen Star",
                        serviceType = "Technical Survey",
                        date = "2026-10-22",
                        time = "11:00",
                        observations = "Inspección técnica anual de sistema de propulsión.",
                        status = "Cancelled",
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 60 * 24 // 1 day ago
                    )
                )
                dao.insertRequest(
                    LaunchRequest(
                        puerto = "Pisco",
                        vesselName = "Pacific Mariner",
                        serviceType = "Emergency Part Delivery",
                        date = "2026-10-20",
                        time = "17:45",
                        observations = "Repuestos para bombas hidráulicas de proa.",
                        status = "Completed",
                        timestamp = System.currentTimeMillis() - (1000 * 60 * 60 * 48) // 2 days ago
                    )
                )
                dao.insertRequest(
                    LaunchRequest(
                        puerto = "Callao",
                        vesselName = "Harbor Guard 04",
                        serviceType = "Security Patrol",
                        date = "2026-10-19",
                        time = "22:15",
                        observations = "Patrullaje preventivo de bahía exterior.",
                        status = "Completed",
                        timestamp = System.currentTimeMillis() - (1000 * 60 * 60 * 60) // ~2.5 days ago
                    )
                )
            }
        }
    }
}
