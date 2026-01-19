package com.example.dragger

import android.content.ContentValues
import android.util.Log
import javax.inject.Inject
import javax.inject.Singleton

interface NotificationService{
    fun send(to:String,from:String,body:String)
}

@ApplicationScope
class EmailService @Inject constructor():NotificationService {
    override fun send(to:String, from:String, body:String){
        Log.i(ContentValues.TAG,"Email sent")
    }
}

class MassageService(private val retryCount:Int) : NotificationService{
    override fun send(to: String, from: String, body: String) {
        Log.i(ContentValues.TAG,"Massage sent ->> retryCount $retryCount")
    }
}