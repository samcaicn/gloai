package com.yunke.whats4b.util;
public class FrontNotificationHelper {
    private static final String CHANNEL_ID = "front_service";
    private static final CharSequence CHANNEL_NAME;
    private androidx.core.app.NotificationCompat$Builder mBuilder;
    private final android.content.Context mContext;
    private android.app.NotificationManager mNotificationManager;

    static FrontNotificationHelper()
    {
        com.yunke.whats4b.util.FrontNotificationHelper.CHANNEL_NAME = "front_service_channel";
        return;
    }

    private FrontNotificationHelper(android.content.Context p2)
    {
        this.mContext = p2;
        this.mNotificationManager = ((android.app.NotificationManager) p2.getSystemService("notification"));
        this.setUpNotification();
        return;
    }

    public static com.yunke.whats4b.util.FrontNotificationHelper getIstance(android.content.Context p1)
    {
        return new com.yunke.whats4b.util.FrontNotificationHelper(p1);
    }

    private void setUpNotification()
    {
        if (android.os.Build$VERSION.SDK_INT >= 26) {
            this.mNotificationManager.createNotificationChannel(new android.app.NotificationChannel("front_service", com.yunke.whats4b.util.FrontNotificationHelper.CHANNEL_NAME, 4));
        }
        this.mBuilder = new androidx.core.app.NotificationCompat$Builder(this.mContext, "front_service");
        return;
    }

    public android.app.Notification getNotification()
    {
        android.app.Notification v0_1;
        android.app.Notification v0_0 = this.mBuilder;
        if (v0_0 != null) {
            v0_1 = v0_0.build();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }
}
