package com.bytedance.android.livesdk.live.b;

import android.os.SystemClock;

/* compiled from: EntryInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public final String a;
    private final long b = SystemClock.elapsedRealtime();

    public a(String str) {
        this.a = str;
    }

    public long a() {
        return SystemClock.elapsedRealtime() - this.b;
    }
}
