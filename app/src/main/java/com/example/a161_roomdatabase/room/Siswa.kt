package com.example.a161_roomdatabase.room

import


@entity(tableName = "tblSiswa")
data class Siswa(
    @PrimaryKey(autoGenerate = true)
    val id : Int = 0,
    val name : String,
    val alamat : String,
    val telpon : String
)