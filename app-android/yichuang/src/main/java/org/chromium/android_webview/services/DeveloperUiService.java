package org.chromium.android_webview.services;

import J.N;
import WV.AbstractC0721ah;
import WV.BO;
import WV.BinderC1752qj;
import WV.C0109Ef;
import WV.C1693po;
import WV.C1884so;
import WV.ServiceConnectionC1815rj;
import WV.VI;
import WV.VJ;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.IBinder;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DeveloperUiService extends Service {
    public static final Object b = new Object();
    public static HashMap c = new HashMap();
    public static final Map d;
    public static final C1693po[] e;
    public final BinderC1752qj a = new BinderC1752qj(this);

    static {
        Map hashMap;
        HashMap hashMap2 = C0109Ef.d.a;
        if (hashMap2 == null) {
            hashMap = (Map) N.O(13);
        } else {
            hashMap = new HashMap(hashMap2);
        }
        d = hashMap;
        e = VI.a;
    }

    public static void a(DeveloperUiService developerUiService, HashMap hashMap, HashMap hashMap2) {
        for (String str : hashMap.keySet()) {
            Map map = d;
            if (map.containsKey(str)) {
                C0109Ef.d.a(str, (String) map.get(str));
            } else if (C0109Ef.d.c(str)) {
                C0109Ef.d.e(str);
            }
        }
        new C1884so(e).a(hashMap2);
    }

    public static void b(DeveloperUiService developerUiService) {
        synchronized (b) {
            developerUiService.getPackageManager().setComponentEnabledSetting(new ComponentName(developerUiService, "org.chromium.android_webview.devui.DeveloperModeState"), 1, 1);
            try {
                developerUiService.startForegroundService(new Intent(developerUiService, (Class<?>) DeveloperUiService.class));
            } catch (IllegalStateException unused) {
                Log.w("cr_WebViewDevTools", "Unable to create foreground service (client is likely in background). Continuing as a background service.");
            }
        }
    }

    public static void c(HashMap hashMap) {
        synchronized (b) {
            try {
                SharedPreferences.Editor edit = AbstractC0721ah.a.getSharedPreferences("webview_devui_flags", 0).edit();
                edit.clear();
                for (Map.Entry entry : hashMap.entrySet()) {
                    edit.putBoolean((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
                }
                edit.apply();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static HashMap e() {
        HashMap hashMap;
        HashMap hashMap2;
        Object obj = b;
        synchronized (obj) {
            hashMap = new HashMap(c);
        }
        if (hashMap.isEmpty()) {
            synchronized (obj) {
                try {
                    hashMap2 = new HashMap();
                    for (Map.Entry<String, ?> entry : AbstractC0721ah.a.getSharedPreferences("webview_devui_flags", 0).getAll().entrySet()) {
                        String key = entry.getKey();
                        C1693po[] c1693poArr = e;
                        int length = c1693poArr.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                if (c1693poArr[i].a.equals(key)) {
                                    if (!(entry.getValue() instanceof Boolean)) {
                                        Log.e("cr_WebViewDevTools", "Expected value '" + String.valueOf(entry.getValue()) + "' to be type Boolean");
                                    } else {
                                        Boolean bool = (Boolean) entry.getValue();
                                        bool.getClass();
                                        hashMap2.put(key, bool);
                                    }
                                } else {
                                    i++;
                                }
                            } else {
                                Log.w("cr_WebViewDevTools", "Toggling '" + key + "' is no longer supported");
                                break;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Context context = AbstractC0721ah.a;
            if (!BO.a(context, new Intent(context, (Class<?>) DeveloperUiService.class), new ServiceConnectionC1815rj(hashMap2, context))) {
                Log.e("cr_WebViewDevTools", "Failed to bind to Developer UI service");
            }
            return hashMap2;
        }
        return hashMap;
    }

    public final Intent d(boolean z) {
        Intent intent = new Intent("com.android.webview.SHOW_DEV_UI");
        intent.setClassName(getPackageName(), "org.chromium.android_webview.devui.MainActivity");
        intent.putExtra("fragment-id", 2);
        if (z) {
            intent.putExtra("reset-flags", z);
        }
        return intent;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.a;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int onStartCommand = super.onStartCommand(intent, i, i2);
        NotificationChannel notificationChannel = new NotificationChannel("DevUiChannel", "WebView DevTools alerts", 2);
        notificationChannel.enableVibration(false);
        notificationChannel.enableLights(false);
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        PendingIntent activity = PendingIntent.getActivity(this, 0, d(false), 67108864);
        try {
            startForeground(1, new Notification.Builder(this, "DevUiChannel").setContentTitle("Experimental WebView features active").setContentText("Tap to see experimental WebView features.").setSmallIcon(VJ.Z).setContentIntent(activity).setOngoing(true).setVisibility(1).addAction(new Notification.Action.Builder(VJ.Z, "Disable experimental features", PendingIntent.getActivity(this, 1, d(true), 67108864)).build()).setTicker("Experimental WebView features active").build());
            return onStartCommand;
        } catch (IllegalStateException unused) {
            Log.w("cr_WebViewDevTools", "Unable to create foreground service (client is likely in background). Continuing as a background service.");
            return onStartCommand;
        }
    }
}
