package com.ss.videoarch.a.d;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: NetUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    public static NetworkInfo a(Context context) {
        try {
            return NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int b(Context context) {
        try {
            NetworkInfo a = a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
            if (a != null && a.isAvailable()) {
                return a.getType();
            }
        } catch (Throwable unused) {
        }
        return -1;
    }
}
