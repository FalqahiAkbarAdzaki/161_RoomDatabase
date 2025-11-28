package com.example.a161_roomdatabase.repositori

import com.example.a161_roomdatabase.room.Siswa
import com.example.a161_roomdatabase.room.SiswaDao
import kotlinx.coroutines.flow.Flow

interface RepositoriSiswa {
    fun getAllSiswaStream(): Flow<List<Siswa>>
    suspend fun insertSiswa(siswa: Siswa)
}

class OfflineRepositoriSiswa(
    private val siswaDao: SiswaDao
): RepositoriSiswa {
    override fun getAllSiswaStream(): Flow<List<Siswa>> = SiswaDao.getAllSiswa(),
    override suspend fun InserSiswa
    }
}