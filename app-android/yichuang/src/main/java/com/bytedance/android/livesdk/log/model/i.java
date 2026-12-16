package com.bytedance.android.livesdk.log.model;

import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* compiled from: LinkInfoLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private long g;
    private String h;
    private String i;
    private int j;
    private String k;

    public i a(String str) {
        this.d = str;
        return this;
    }

    public String a() {
        return this.f;
    }

    public i a(Boolean bool) {
        this.f = bool.booleanValue() ? "1" : Room.USER_FROM_TIMELINE;
        return this;
    }

    public i a(long j) {
        int i = ((int) j) - 1;
        this.e = (i >= 7 || i < 0) ? "" : new String[]{"mutual_follow", "recommend", "recent", "other_follow", "search", "search_hourly", "search_regional"}[i];
        return this;
    }

    public i b(String str) {
        this.i = str;
        return this;
    }

    public i a(int i) {
        this.j = i;
        return this;
    }

    public i c(String str) {
        this.a = str;
        return this;
    }

    public i d(String str) {
        this.b = str;
        return this;
    }

    public i e(String str) {
        this.c = str;
        return this;
    }

    public long b() {
        return this.g;
    }

    public String getType() {
        return this.h;
    }

    public String c() {
        return this.i;
    }

    public int d() {
        return this.j;
    }

    public String e() {
        return this.a;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.k;
    }

    public String h() {
        return this.c;
    }

    public String i() {
        return this.d;
    }

    public String j() {
        return this.e;
    }
}
