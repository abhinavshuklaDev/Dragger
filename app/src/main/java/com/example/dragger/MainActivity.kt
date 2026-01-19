package com.example.dragger

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import javax.inject.Inject

class MainActivity : AppCompatActivity() {

    @Inject
    lateinit var userRegisterService: UserRegisterService

    @Inject
    lateinit var emailService: EmailService

    @Inject
    lateinit var emailService2:EmailService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val component = (application as UserApplication).userRegisterComponent
         component.inject(this)
        userRegisterService.registerUser("no-reply@volansys.com","1111")
    }
}