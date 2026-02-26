package com.example.studentmanagement

class Repository(private val profileDao: ProfileDao) {
    fun insert(profile: Profile){
        profileDao.insert(profile)
    }fun update(profile: Profile){
        profileDao.update(profile)
    }fun delete(profile: Profile){
        profileDao.delete(profile)
    }
    fun getAllNoteFromRepo():List<Profile>{
        return profileDao.getAllProfile()
    }
}