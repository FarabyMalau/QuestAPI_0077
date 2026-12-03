package com.example.mydatasiswa.uicontroller.route

object DestinasiDetail: DestinasiNavigasi  {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "idSiswa"
    val routerWithArgs = "$route/{$itemIdArg}"
}