package com.bytedance.android.livesdk.log.model;

/* compiled from: LiveAdLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j {
    private static j a;
    private String b = "";
    private String c;
    private String d;

    private j() {
    }

    public static j a() {
        if (a == null) {
            a = new j();
        }
        return a;
    }

    public String b() {
        return this.c;
    }

    public void a(String str) {
        this.c = str;
    }

    public String c() {
        return this.d;
    }

    public void b(String str) {
        this.d = str;
    }

    public String d() {
        return this.b;
    }

    public void c(String str) {
        if (str == null) {
            return;
        }
        this.b = str;
    }

    public void e() {
        this.c = "";
        this.d = "";
    }
}
