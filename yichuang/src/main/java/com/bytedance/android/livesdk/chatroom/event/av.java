package com.bytedance.android.livesdk.chatroom.event;

/* compiled from: ShowRechargeEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class av {
    private int a;
    private String b;
    private String c;
    private String d;
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private String j;
    private boolean k;
    private String l;

    public av(int i, String str) {
        this(i, str, "");
    }

    public av(int i, String str, String str2) {
        this(i, str, str2, "");
    }

    public av(int i, String str, String str2, String str3) {
        this(i, str, str2, str3, 0);
    }

    public av(int i, String str, String str2, String str3, int i2) {
        this.j = "";
        this.k = false;
        this.l = "";
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i2;
    }

    public String a() {
        return this.d;
    }

    public int getType() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public int d() {
        return this.e;
    }

    public void a(int i) {
        this.e = i;
    }

    public void a(long j) {
        this.f = j;
    }

    public void b(long j) {
        this.g = j;
    }

    public void c(long j) {
        this.h = j;
    }

    public void d(long j) {
        this.i = j;
    }

    public void a(String str) {
        this.j = str;
    }

    public void b(String str) {
        this.l = str;
    }
}
