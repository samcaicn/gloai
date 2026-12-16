package com.ta.utdid2.device;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class a {
    private String c = "";
    private String d = "";
    private String e = "";
    private String f = "";
    private long a = 0;
    private long b = 0;

    public void a(long j) {
        this.b = j;
    }

    public void b(long j) {
        this.a = j;
    }

    public void c(String str) {
        this.f = str;
    }

    public String getDeviceId() {
        return this.e;
    }

    public String getImei() {
        return this.c;
    }

    public String getImsi() {
        return this.d;
    }

    public String getUtdid() {
        return this.f;
    }

    public void setImei(String str) {
        this.c = str;
    }

    public void setImsi(String str) {
        this.d = str;
    }

    public long a() {
        return this.a;
    }

    public void b(String str) {
        this.e = str;
    }
}
