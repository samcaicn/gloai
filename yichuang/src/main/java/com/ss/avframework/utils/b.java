package com.ss.avframework.utils;

import android.util.Log;

/* compiled from: EarlyAVLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private static a a;

    /* compiled from: EarlyAVLog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(int i, String str, String str2, Throwable th);
    }

    public static a a() {
        return a;
    }

    public static void a(int i, String str, String str2, Throwable th) {
        a aVar = a;
        if (aVar != null) {
            aVar.a(i, str + "-EarlyAVLog", str2, th);
            return;
        }
        Log.w(str + "-EarlyAVLog", "[" + i + "] " + str2, th);
    }
}
