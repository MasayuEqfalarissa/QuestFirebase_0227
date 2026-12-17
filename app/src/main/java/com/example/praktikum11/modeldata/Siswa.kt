package com.example.praktikum11.modeldata

data class Siswa(
    val id: Long = 0,
    val nama: String ="",
    val alamat: String ="",
    val telepon: String =""
)

data class DetailSiswa(
    val id: Long = 0,
    val nama: String ="",
    val alamat: String ="",
    val telepon: String =""
)

fun DetailSiswa.toSiswa(): Siswa = Siswa(id, nama, alamat,telepon)
fun Siswa.toDetailSiswa(): DetailSiswa = DetailSiswa(id, nama, alamat,telepon)

data class UIStateSiswa(
    val detailSiswa: DetailSiswa = DetailSiswa(),
    val isEntryValid: Boolean = false
)

fun Siswa.toUiStateSiswa(isEntryValid: Boolean = false): UIStateSiswa = UIStateSiswa(
    detailSiswa = this.toDetailSiswa(),
    isEntryValid = isEntryValid
)