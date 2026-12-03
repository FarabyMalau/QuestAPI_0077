package com.example.mydatasiswa.viewmodel

class EditViewModel(savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiwa): ViewModel() {

    var uiStateSiswa by mutableStateof( UIStateSiswa())
        private set


}