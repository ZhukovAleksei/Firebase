package com.example.newmedia.service

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.newmedia.R
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.google.gson.Gson
import kotlin.random.Random

class FCMService : FirebaseMessagingService() {

    override fun onCreate() {
        super.onCreate()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = getString(R.string.channel_remote_name)
            val descriptionText = getString(R.string.channel_remote_description)
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }
            val manager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    override fun onMessageReceived(message: RemoteMessage) {
        //println(Gson().toJson(message))
        message.data["actions"]?.let {
            when (Action.valueOf(it)) {
                Action.LIKE -> handleLike(
                    Gson().fromJson(
                        message.data["content"],
                        Like::class.java
                    )
                )
            }
        }
    }

    override fun onNewToken(token: String) {
        println(token)
    }
    //ehH7uSk_SqG6dI6x_kkC5u:APA91bGRvV1hVB5Zu3uVAgmXI5Ka8uRhP0WDYVD8YgFXgQFn6-tcLNSuezWreD71G_4DbtoSrnRhStm_bpJJogR6t2VZCrhZeEbILANt9Q2ThXDMjls4BiM

    private fun handleLike(like: Like) {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            val notification = NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.firebase_cloud_messaging)
                .setContentTitle(
                    getString(
                        R.string.notification_user_liked, like.userName, like.postAuthor
                    )
                )
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .build()
            NotificationManagerCompat.from(this).notify(Random.nextInt(100_000), notification)
        }

    }

    companion object {
        private const val CHANNEL_ID = "notifications"
    }
}

enum class Action {
    LIKE
}

data class Like(
    val userId: Int,
    val userName: String,
    val postId: Int,
    val postAuthor: String
)