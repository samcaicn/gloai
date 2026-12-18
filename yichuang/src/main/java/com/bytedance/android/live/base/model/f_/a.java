package com.bytedance.android.live.base.model.f_;

import com.google.gson.annotations.SerializedName;

/* compiled from: CertificationStatus.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("is_verified")
    public boolean f2189a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("certification_step")
    int f2190b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("cert_id")
    String f2191c;

    @SerializedName("real_name")
    String d;

    @SerializedName("hotsoon_certification_status")
    int e;

    @SerializedName("under_reviewing")
    boolean f;

    public boolean a() {
        return this.f2189a;
    }

    public int b() {
        return this.f2190b;
    }

    public String c() {
        return this.d;
    }

    public int d() {
        return this.e;
    }
}
