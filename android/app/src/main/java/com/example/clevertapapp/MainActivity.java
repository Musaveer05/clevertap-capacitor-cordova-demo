// package com.example.clevertapapp;

// import com.getcapacitor.BridgeActivity;

// public class MainActivity extends BridgeActivity {
//         @Override
//     protected void onNewIntent(Intent intent) {
//         super.onNewIntent(intent);

//         // For Android 12 (API 31) and above
//         if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
//             CleverTapAPI clevertapDefaultInstance = CleverTapAPI.getDefaultInstance(getApplicationContext());
//             if (clevertapDefaultInstance != null && intent != null && intent.getExtras() != null) {
//                 clevertapDefaultInstance.pushNotificationClickedEvent(intent.getExtras());
//             }
//         }
//     }

// }

package com.example.clevertapapp;

import android.content.Intent;
import android.os.Build;
import com.getcapacitor.BridgeActivity;
import com.clevertap.android.sdk.CleverTapAPI;
import android.os.Bundle;
import android.util.Log;
import android.app.NotificationManager;
import android.content.Context;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);

        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                boolean autoCancel = extras.getBoolean("autoCancel", false);
                int notificationId = extras.getInt("notificationId", -1);
                String actionId = extras.getString("actionId");

                Log.d("CLEVERTAP_DEBUG", "autoCancel value from extras: " + autoCancel);
                Log.d("CLEVERTAP_DEBUG", "actionId: " + actionId);
                Log.d("CLEVERTAP_DEBUG", "notificationId: " + notificationId);

                // ✅ Manually cancel the notification if autoCancel = true
                if (autoCancel && notificationId > -1) {
                    NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
                    nm.cancel(notificationId);
                    Log.d("CLEVERTAP_DEBUG", "Notification manually cancelled for ID: " + notificationId);
                }
            }
        }

        // For Android 12 (API 31) and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            CleverTapAPI clevertapDefaultInstance = CleverTapAPI.getDefaultInstance(getApplicationContext());
            if (clevertapDefaultInstance != null && intent != null && intent.getExtras() != null) {
                clevertapDefaultInstance.pushNotificationClickedEvent(intent.getExtras());
            }
        }
    }
}
