package com.ss.ugc.live.a.a;

import java.util.Arrays;

/* compiled from: GetResourceRequest.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private final long a;
    private final String[] b;
    private long c;

    /* renamed from: d, reason: collision with root package name */
    private String f1202d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1203e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1204f;

    /* renamed from: g, reason: collision with root package name */
    private int f1205g = -1;

    public c(long j, String[] strArr, String str, long j2, boolean z) {
        this.a = j;
        this.b = strArr;
        this.f1202d = str;
        this.c = j2;
        this.f1203e = z;
    }

    public long a() {
        return this.a;
    }

    public String b() {
        return this.b[0];
    }

    public String c() {
        return this.b[Math.min(this.f1205g, this.b.length - 1)];
    }

    public String[] d() {
        return this.b;
    }

    public String e() {
        return this.f1202d;
    }

    public long f() {
        return this.c;
    }

    public boolean g() {
        return this.f1203e;
    }

    public boolean h() {
        return this.f1204f;
    }

    public void a(boolean z) {
        this.f1204f = z;
    }

    public int i() {
        return this.f1205g;
    }

    public void j() {
        this.f1205g++;
    }

    public String toString() {
        return "GetResourceRequest{mId=" + this.a + ", mUrls='" + Arrays.toString(this.b) + "', mMd5='" + this.f1202d + "', mSourceFrom='" + this.c + "', mNeedToUnzip=" + this.f1203e + '}';
    }
}
