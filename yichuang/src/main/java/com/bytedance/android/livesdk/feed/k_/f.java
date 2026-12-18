package com.bytedance.android.livesdk.feed.k_;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: ItemTab.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {

    @SerializedName("id")
    private long a;

    @SerializedName("name")
    private String b;

    @SerializedName("default")
    private int c;

    @SerializedName(IHostAction.BUNDLE_URL)
    private String d;

    @SerializedName("inter_url")
    private String e;

    @SerializedName("style")
    private int f;

    @SerializedName("type")
    private int g;

    @SerializedName("umeng_event")
    private String h;

    @SerializedName("umeng_source")
    private int i;

    @SerializedName("event")
    private String j;

    @SerializedName("source")
    private int k;

    @SerializedName("enable_dislike")
    private int l;

    @SerializedName("enable_draw_stream")
    private int m;

    @SerializedName("req_from")
    private String n;

    @SerializedName("inner_req_from")
    private String o;
    private boolean p;

    public int a() {
        return this.l;
    }

    public void a(int i) {
        this.l = i;
    }

    public void b(int i) {
        this.c = i;
    }

    public String b() {
        return this.d;
    }

    public void a(String str) {
        this.d = str;
    }

    public String c() {
        return this.e;
    }

    public void b(String str) {
        this.e = str;
    }

    public int d() {
        int i = this.f;
        if (i < 1 || i > 4) {
            this.f = 2;
        }
        return this.f;
    }

    public void c(int i) {
        this.f = i;
    }

    public int getType() {
        return this.g;
    }

    public void d(int i) {
        this.g = i;
    }

    public String e() {
        return this.b;
    }

    public void c(String str) {
        this.b = str;
    }

    public String f() {
        return this.h;
    }

    public void d(String str) {
        this.h = str;
    }

    public String g() {
        return this.j;
    }

    public long h() {
        return this.a;
    }

    public void a(long j) {
        this.a = j;
    }

    public boolean i() {
        return this.g == 2;
    }

    public boolean j() {
        return this.g == 1;
    }

    public int k() {
        return this.i;
    }

    public void e(int i) {
        this.i = i;
    }

    public boolean l() {
        return (StringUtils.isEmpty(this.b) || StringUtils.isEmpty(this.d)) ? false : true;
    }

    public boolean m() {
        return this.p;
    }

    public void a(boolean z) {
        this.p = z;
    }

    public boolean n() {
        return this.m == 1;
    }

    public String o() {
        return this.n;
    }

    public String p() {
        return this.o;
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
