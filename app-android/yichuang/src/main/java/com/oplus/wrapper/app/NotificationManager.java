package com.oplus.wrapper.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NotificationManager {
    private final android.app.NotificationManager mNotificationManager;

    public NotificationManager(android.app.NotificationManager notificationManager) {
        this.mNotificationManager = notificationManager;
    }

    public int getZenMode() {
        return this.mNotificationManager.getZenMode();
    }
}
