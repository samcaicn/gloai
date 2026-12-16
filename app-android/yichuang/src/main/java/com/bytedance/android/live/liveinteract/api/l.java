package com.bytedance.android.live.liveinteract.api;

/* compiled from: ModeUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class l {
    public static int a(int i, int i2) {
        return i | i2;
    }

    public static boolean b(int i, int i2) {
        return (i & i2) == i2;
    }

    public static int c(int i, int i2) {
        return b(i, i2) ? i ^ i2 : i;
    }
}
