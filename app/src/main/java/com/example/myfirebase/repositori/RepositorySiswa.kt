package com.example.myfirebase.repositori

import kotlin.to
import com.example.myfirebase.modeldata.Siswa
import com.google.myfirebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
}
