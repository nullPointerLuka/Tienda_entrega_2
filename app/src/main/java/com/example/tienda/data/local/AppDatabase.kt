package com.example.tienda.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [UserEntity::class, ProductEntity::class, HistoryEntity::class],
    version = 5,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun productDao(): ProductDao
    abstract fun historyDao(): HistoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tienda_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = db


                CoroutineScope(Dispatchers.IO).launch {
                    val userDao = db.userDao()
                    if (userDao.countUsers() == 0) {
                        userDao.insert(
                            UserEntity(
                                nombres = "Admin",
                                apellidos = "Principal",
                                tipoDocumento = "CC",
                                numeroDocumento = "0000000000",
                                telefono = "0000000000",
                                email = "admin@tienda.com",
                                password = "admin123",
                                role = "admin"
                            )
                        )
                    }

                    val productDao = db.productDao()
                    if (productDao.getAllProductsList().isEmpty()) {
                        productDao.insertAll(
                            listOf(
                                ProductEntity(
                                    name = "Camisa Oversize",
                                    price = 69900.0,
                                    imageUrl = "https://i.pinimg.com/736x/4b/29/ea/4b29ea1330346683f73e3b543b0e01be.jpg"
                                ),
                                ProductEntity(
                                    name = "Hoodie Street",
                                    price = 129900.0,
                                    imageUrl = "https://i.pinimg.com/736x/4b/29/ea/4b29ea1330346683f73e3b543b0e01be.jpg"
                                ),
                                ProductEntity(
                                    name = "Pantalón Cargo",
                                    price = 149900.0,
                                    imageUrl = "https://i.pinimg.com/736x/4b/29/ea/4b29ea1330346683f73e3b543b0e01be.jpg"
                                )
                            )
                        )
                    }
                }

                db
            }
        }
    }
}
