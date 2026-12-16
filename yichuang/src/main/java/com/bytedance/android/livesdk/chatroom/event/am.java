package com.bytedance.android.livesdk.chatroom.event;

/* compiled from: PopHalfWebDialogEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class am {
    private final String a;
    private final String b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private boolean h;
    private int i;
    private boolean j;

    public am(String str, String str2) {
        this(str, str2, 17, 0, 0, 0);
    }

    public am(String str, String str2, int i, int i2, int i3, int i4) {
        this(str, str2, i, i2, i3, i4, 0);
    }

    public am(String str, String str2, int i, int i2, int i3, int i4, int i5) {
        this(str, str2, i, i2, i3, i4, i5, -1);
    }

    public am(String str, String str2, int i, int i2, int i3, int i4, int i5, int i6) {
        this.h = false;
        this.j = true;
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.i = i6;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public int e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public boolean h() {
        return this.h;
    }

    public void a(boolean z) {
        this.h = z;
    }

    public int i() {
        return this.i;
    }

    public boolean j() {
        return this.j;
    }
}
