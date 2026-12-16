package com.mob.commons.cc;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e implements t<NotificationManager> {
    @Override // com.mob.commons.cc.t
    public boolean a(NotificationManager notificationManager, Class<NotificationManager> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        int i = Build.VERSION.SDK_INT;
        if (com.mob.commons.s.a("025c8dj fdifZegdk)i3diefdi,cdi@didk!e@ed+hdeefg").equals(str) && i >= 26 && objArr.length == 1 && (objArr[0] instanceof NotificationChannel)) {
            notificationManager.createNotificationChannel((NotificationChannel) objArr[0]);
            return true;
        }
        if (com.mob.commons.s.a("006eNdk1i2diefec").equals(str)) {
            if (objArr.length == 2) {
                notificationManager.notify(((Integer) objArr[0]).intValue(), (Notification) objArr[1]);
                return true;
            }
            if (objArr.length == 3) {
                notificationManager.notify((String) objArr[0], ((Integer) objArr[1]).intValue(), (Notification) objArr[2]);
                return true;
            }
        } else {
            if (com.mob.commons.s.a("025BdcQfgfifRegdk4iKdiefdi$cdiNdidk?eUedIhdeefg").equals(str) && i >= 26 && objArr.length == 1) {
                notificationManager.deleteNotificationChannel((String) objArr[0]);
                return true;
            }
            if (com.mob.commons.s.a("006cdecfg").equals(str)) {
                if (objArr.length == 1) {
                    notificationManager.cancel(((Integer) objArr[0]).intValue());
                    return true;
                }
                if (objArr.length == 2) {
                    notificationManager.cancel((String) objArr[0], ((Integer) objArr[1]).intValue());
                    return true;
                }
            }
        }
        return false;
    }
}
