package com.bytedance.android.openbroadcast.plugin;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class NetWorkUtilsHook {
    public static long NETWORK_INFO_EXPIRED_TIME_MS = Long.MAX_VALUE;
    private static NetworkInfo sNetworkInfo;
    private static long sNetworkInfoUpdateTimeMS;
    private static boolean sRegistered;

    public static void init(Context context) {
        resister(context);
    }

    public static NetworkInfo getActiveNetworkInfo(ConnectivityManager connectivityManager, String str) {
        NetworkInfo networkInfo;
        if (connectivityManager == null) {
            return null;
        }
        synchronized (NetWorkUtilsHook.class) {
            networkInfo = sNetworkInfo;
        }
        if (networkInfo != null && !isNetworkInfoCacheExpired()) {
            return networkInfo;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        Log.d("NetWorkUtilsHook", "update NetworkInfo from ConnectivityManager...");
        updateNetworkInfoCache(activeNetworkInfo);
        return activeNetworkInfo;
    }

    private static boolean isNetworkInfoCacheExpired() {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        synchronized (NetWorkUtilsHook.class) {
            z = uptimeMillis - sNetworkInfoUpdateTimeMS > NETWORK_INFO_EXPIRED_TIME_MS;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateNetworkInfoCache(NetworkInfo networkInfo) {
        long uptimeMillis = SystemClock.uptimeMillis();
        synchronized (NetWorkUtilsHook.class) {
            sNetworkInfo = networkInfo;
            sNetworkInfoUpdateTimeMS = uptimeMillis;
        }
    }

    private static void resister(Context context) {
        if (context == null) {
            return;
        }
        synchronized (NetWorkUtilsHook.class) {
            if (sRegistered) {
                return;
            }
            sRegistered = true;
            context.registerReceiver(new BroadcastReceiver() { // from class: com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    if (isInitialStickyBroadcast() || intent == null || !TextUtils.equals(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
                        return;
                    }
                    NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                    if (networkInfo == null) {
                        networkInfo = NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) context2.getSystemService("connectivity"), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                    NetWorkUtilsHook.updateNetworkInfoCache(networkInfo);
                    SystemHookUtils.clearSSIDCache();
                    SystemHookUtils.clearBSSIDCache();
                    Log.d("NetWorkUtilsHook", "update NetworkInfo from Broadcast...");
                }
            }, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }
}
