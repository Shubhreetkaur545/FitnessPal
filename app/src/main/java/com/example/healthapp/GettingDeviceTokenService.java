package com.example.healthapp;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingService;


public class GettingDeviceTokenService extends FirebaseMessagingService {
    @Override
    public void onNewToken(@NonNull String token) {
        String DeviceToken = String.valueOf(FirebaseMessaging.getInstance().getToken());
        Log.d("DEVICE TOKEN:",DeviceToken);

    }
}





