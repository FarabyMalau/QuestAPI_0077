package com.example.mydatasiswa.viewmodel

import com.example.mydatasiswa.modeldata.DataSiswa

sealed interface StatusUIDetail {
    data class Success(val satusiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(private val repositoryDataSiswa: RepositoryDataSiswa) :
    savedStateHandle: SavedStateHandle,
private val repositoryDataSiswa: RepositoryDataSiswa): ViewModel(){
    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])
    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
    private set
            init {
                getSatuSiswa()
            }
}

