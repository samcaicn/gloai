package com.bytedance.android.livesdk.log.model;

import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* compiled from: LinkCrossRoomLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    private long a;
    private String b;
    private int c;
    private String d;
    private String e;
    private long f;
    private String g;
    private int h;
    private String i;
    private String j;
    private int k;
    private String l;

    public h a(Boolean bool) {
        this.i = bool.booleanValue() ? "1" : Room.USER_FROM_TIMELINE;
        return this;
    }

    public h a(long j) {
        this.a = j;
        return this;
    }

    public long a() {
        return this.a;
    }

    public h a(String str) {
        this.b = str;
        return this;
    }

    public String b() {
        return this.b;
    }

    public h a(int i) {
        this.c = i;
        return this;
    }

    public int c() {
        return this.c;
    }

    public h b(String str) {
        this.d = str;
        return this;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public h b(long j) {
        this.f = j;
        return this;
    }

    public long f() {
        return this.f;
    }

    public String g() {
        return this.i;
    }

    public h c(String str) {
        this.g = str;
        return this;
    }

    public String h() {
        return this.g;
    }

    public h b(int i) {
        this.h = i;
        return this;
    }

    public int i() {
        return this.h;
    }

    public h d(String str) {
        this.j = str;
        return this;
    }

    public String j() {
        return this.j;
    }

    public int k() {
        return this.k;
    }

    public h c(int i) {
        this.k = i;
        return this;
    }

    public h e(String str) {
        this.l = str;
        return this;
    }

    public String l() {
        return this.l;
    }
}
