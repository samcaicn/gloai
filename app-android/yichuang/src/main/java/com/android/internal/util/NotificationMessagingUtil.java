package com.android.internal.util;

import android.app.Notification;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.util.SparseArray;
import java.util.Collection;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class NotificationMessagingUtil {
    private static final String DEFAULT_SMS_APP_SETTING = "sms_default_application";
    private final Context mContext;
    private final SparseArray<String> mDefaultSmsApp = new SparseArray<>();
    private final ContentObserver mSmsContentObserver = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.android.internal.util.NotificationMessagingUtil.1
        public void onChange(boolean selfChange, Collection<Uri> uris, int flags, int userId) {
            if (uris.contains(Settings.Secure.getUriFor(NotificationMessagingUtil.DEFAULT_SMS_APP_SETTING))) {
                NotificationMessagingUtil.this.cacheDefaultSmsApp(userId);
            }
        }
    };
    private final Object mStateLock;

    public NotificationMessagingUtil(Context context, Object stateLock) {
        this.mContext = context;
        this.mStateLock = stateLock != null ? stateLock : new Object();
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(DEFAULT_SMS_APP_SETTING), false, this.mSmsContentObserver);
    }

    public boolean isImportantMessaging(StatusBarNotification sbn, int importance) {
        if (importance < 2) {
            return false;
        }
        return hasMessagingStyle(sbn) || (isCategoryMessage(sbn) && isDefaultMessagingApp(sbn));
    }

    public boolean isMessaging(StatusBarNotification sbn) {
        return hasMessagingStyle(sbn) || isDefaultMessagingApp(sbn) || isCategoryMessage(sbn);
    }

    private boolean isDefaultMessagingApp(StatusBarNotification sbn) {
        boolean equals;
        int userId = sbn.getUserId();
        if (userId == -10000 || userId == -1) {
            return false;
        }
        synchronized (this.mStateLock) {
            if (this.mDefaultSmsApp.get(userId) == null) {
                cacheDefaultSmsApp(userId);
            }
            equals = Objects.equals(this.mDefaultSmsApp.get(userId), sbn.getPackageName());
        }
        return equals;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cacheDefaultSmsApp(int userId) {
        String smsApp = Settings.Secure.getStringForUser(this.mContext.getContentResolver(), DEFAULT_SMS_APP_SETTING, userId);
        synchronized (this.mStateLock) {
            this.mDefaultSmsApp.put(userId, smsApp);
        }
    }

    private boolean hasMessagingStyle(StatusBarNotification sbn) {
        return sbn.getNotification().isStyle(Notification.MessagingStyle.class);
    }

    private boolean isCategoryMessage(StatusBarNotification sbn) {
        return "msg".equals(sbn.getNotification().category);
    }
}
