package com.example.dragger

import dagger.Module
import dagger.Provides
import javax.inject.Named

@Module
class NotificationServiceModule {

    @MassageQualifier
    @Provides
    fun getMassageService(retryCount:Int):NotificationService{
        return MassageService(retryCount)
    }

    @Named("email")
    @Provides
    fun getEmailService():NotificationService{
        return EmailService()
    }
}