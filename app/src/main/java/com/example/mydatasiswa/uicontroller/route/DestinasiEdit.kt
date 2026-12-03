package com.example.mydatasiswa.uicontroller.route

object DestinasiEdit: DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "idSiwa"
    val routeWithArgs = "$route/{$itemIdArg}"
}