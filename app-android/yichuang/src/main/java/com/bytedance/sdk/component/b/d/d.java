package com.bytedance.sdk.component.b.d;

import android.util.Log;

/* compiled from: NetLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private static boolean a = false;
    private static int b = 4;

    public static void a(String str, String str2) {
        if (a && str2 != null && b <= 4) {
            Log.i(str, str2);
        }
    }
}
