package com.oplus.wrapper.service.notification;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class NotificationListenerService extends android.service.notification.NotificationListenerService {
    public void registerAsSystemService(Context context, ComponentName componentName, int currentUser) throws RemoteException {
        super.registerAsSystemService(context, componentName, currentUser);
    }
}
