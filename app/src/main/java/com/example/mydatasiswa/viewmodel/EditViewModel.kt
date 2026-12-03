package com.example.mydatasiswa.viewmodel

class EditViewModel(savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiwa): ViewModel() {

    var uiStateSiswa by mutableStateof( UIStateSiswa())
        private set

    private val idSiswa: Int = checkNotNull(savedStatehandle[DestinasiDetail.itemidArg])
    init {
        viewModelScope.launch {
            uiStateSiswa = repositoryDataSiswa.getSatuSiswa(idSiswa)
                .toUiStateSiswa(true)
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(
                detailSiswa = detailSiswa,
                isEntryValid = validasiInput(detailSiswa))
            )
    }

    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa ): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    suspend fun editSatuSiswa(){
        if (validasiInput(uiStateSiswa.detailSiswa)){
            val call: Response<Void> = repositoryDataSiswa.editSatuSiswa(
                idSiswa,
                uiStateSiswa.detailSiswa.toDataSiswa()
            )
            if (call.isSuccessful){
                println("Update Sukses : ${call.message()}")
            }else{
                println("Update Error ; ${call.errorBody()}")
            }
        }
    }
}