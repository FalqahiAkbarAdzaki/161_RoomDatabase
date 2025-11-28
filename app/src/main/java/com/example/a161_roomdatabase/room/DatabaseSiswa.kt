package com.example.a161_roomdatabase.room

import android.content.Context


@Database(entities = [Siswa:class], version = 1, exportScheme = false)
abstract class DatabaseSiswa : RoomDatabase(){
    abstract fun siswaDao() : SiswaDao

    companion object{
        @Volatile
        private var Instance: DatabaseSiswa? = null

        fun getDatabase(context: Context): DatabaseSiswa {
            return (Instance?: synchronized(this) {
                Room.databaseBuilder(
                    context, DatabaseSiswa::class.java,
                    "siswa_Database"
                )
                    .build().also { instance = it }
            })

        }
    }
}
