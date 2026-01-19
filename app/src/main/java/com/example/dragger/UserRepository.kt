package com.example.dragger

import android.content.ContentValues
import android.util.Log
import javax.inject.Inject
import javax.inject.Singleton

interface UserRepository{
    fun saveUser(email:String,password:String)
}

@ApplicationScope
class SqlRepository @Inject constructor() : UserRepository {
    override fun saveUser(email:String, password:String){
        Log.i(ContentValues.TAG,"User save in DB")
    }
}

class FirebaseRepository @Inject constructor() : UserRepository{
    override fun saveUser(email: String, password: String) {
        Log.i(ContentValues.TAG,"User save in FireBase")
    }
}