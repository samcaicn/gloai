package com.bytedance.android.livesdk.live.model;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.google.gson.annotations.SerializedName;

/* compiled from: LiveDrawerUrl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {

    @SerializedName("key")
    private String a;

    @SerializedName(IHostAction.BUNDLE_URL)
    private String b;

    @SerializedName("inner_url")
    private String c;

    @SerializedName("req_from")
    private String d;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    private String e;

    @SerializedName("enable_replace_recommend")
    private boolean f;

    @SerializedName("enable_multi_tab")
    private boolean g;

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public void a(String str) {
        this.b = str;
    }

    public void b(String str) {
        this.c = str;
    }

    public boolean f() {
        return this.f;
    }

    public boolean g() {
        return this.g;
    }
}
