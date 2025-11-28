package com.example.a161_roomdatabase.room

import






@Dao
interface SiswaDao {
    @Query("Select * from tblSiswa ORDER BY name ASC")
    fun getAllSiswa(): Flow<List<Siswa>>

    @Insert(onConflict = onConflictStrategy.Ignore)
    suspend fun insert (siswa: Siswa)
}