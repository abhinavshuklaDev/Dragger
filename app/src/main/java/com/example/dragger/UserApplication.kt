package com.example.dragger

import android.app.Application

class UserApplication : Application() {

    lateinit var userRegisterComponent: UserRegisterComponent

    override fun onCreate() {
        super.onCreate()
        userRegisterComponent = DaggerUserRegisterComponent.factory().create(3)
    }
}