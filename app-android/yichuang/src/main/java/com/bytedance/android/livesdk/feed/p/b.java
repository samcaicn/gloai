package com.bytedance.android.livesdk.feed.p;

import com.bytedance.android.live.core.utils.r;

/* compiled from: CountDisplayUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    public static String a(long j) {
        return b(j);
    }

    public static String b(long j) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        return r.a("%.1f", new Object[]{Double.valueOf((j * 1.0d) / 10000.0d)}) + "w";
    }
}
