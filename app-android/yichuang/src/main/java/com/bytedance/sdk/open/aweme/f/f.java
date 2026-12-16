package com.bytedance.sdk.open.aweme.f;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum a {
        MOBILE(0),
        WIFI(1),
        NONE(2);

        final int d;

        a(int i) {
            this.d = i;
        }

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public int a() {
            return this.d;
        }
    }

    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return true;
        }
        try {
            NetworkInfo[] allNetworkInfo = ((ConnectivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("connectivity"), ConnectivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAllNetworkInfo();
            if (allNetworkInfo != null) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo.isAvailable() && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static a b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("connectivity"), ConnectivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                return 1 == type ? a.WIFI : type == 0 ? a.MOBILE : a.NONE;
            }
            return a.NONE;
        } catch (Exception unused) {
            return a.MOBILE;
        }
    }
}
