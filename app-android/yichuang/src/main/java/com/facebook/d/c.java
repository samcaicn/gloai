package com.facebook.d;

import javax.annotation.Nullable;

/* compiled from: ImageFormat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    public static final c a = new c("UNKNOWN", null);
    private final String b;
    private final String c;

    /* compiled from: ImageFormat.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        int a();

        @Nullable
        c a(byte[] bArr, int i);
    }

    public c(String str, @Nullable String str2) {
        this.c = str;
        this.b = str2;
    }

    public String toString() {
        return a();
    }

    public String a() {
        return this.c;
    }
}
