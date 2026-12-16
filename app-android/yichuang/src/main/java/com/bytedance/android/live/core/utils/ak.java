package com.bytedance.android.live.core.utils;

import android.os.SystemClock;

/* compiled from: OnSingleTapUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ak {

    /* renamed from: a, reason: collision with root package name */
    private static long f3605a;

    public static boolean a() {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = uptimeMillis - f3605a;
        f3605a = uptimeMillis;
        return j > 500;
    }
}
