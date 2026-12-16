package com.bytedance.android.live.network.impl.utils;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.bytedance.android.live.m.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PermissionStateUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    public static int a() {
        return (a("android.permission.ACCESS_FINE_LOCATION") || a("android.permission.ACCESS_COARSE_LOCATION")) ? 1 : 2;
    }

    private static boolean a(String str) {
        try {
            return ContextCompat.checkSelfPermission((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str) == 0;
        } catch (RuntimeException e) {
            Log.e("PermissionStateUtils", e.getLocalizedMessage(), e);
            return false;
        }
    }
}
