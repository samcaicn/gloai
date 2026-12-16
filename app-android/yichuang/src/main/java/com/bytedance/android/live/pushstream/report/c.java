package com.bytedance.android.live.pushstream.report;

import android.util.Log;

/* compiled from: LiveStreamLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    private static boolean a = false;

    public static void a(String str) {
        if (a) {
            Log.d("live-stream-sdk", str);
        }
    }
}
