package com.example.dragger

import javax.inject.Inject


class UserRegisterService @Inject constructor(
    private  val userRepository:UserRepository,
   @MassageQualifier private  val notificationService: NotificationService
)
{
    fun registerUser(email:String,password:String){
        userRepository.saveUser(email,password)
        notificationService.send(email,"no-reply@volansys.com","User Register")
    }
}