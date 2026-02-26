package com.example.studentmanagement

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData

class ProfileViewModel(application: Application):AndroidViewModel(application) {
    private val repository:Repository
    val profileLiveData=MutableLiveData<List<Profile>>()
    init {
        val dao = ProfileDatabase.getdata(application).profileDao()
        repository =Repository(dao)
        loadProfile()
    }
    fun loadProfile(){
        profileLiveData.value = repository.getAllNoteFromRepo()
    }
    fun insertView(profile: Profile){
            repository.insert(profile)
        loadProfile()
    } fun updateView(profile: Profile){
            repository.update(profile)
        loadProfile()
    } fun deleteView(profile: Profile){
            repository.delete(profile)
        loadProfile()
    }

}