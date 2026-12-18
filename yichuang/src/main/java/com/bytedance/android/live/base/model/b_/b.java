package com.bytedance.android.live.base.model.b_;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: FeedBannerContainer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("banners")
    List<a> f2168a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("total")
    int f2169b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("background")
    ImageModel f2170c;

    @SerializedName("title")
    String d;

    @SerializedName("switch_type")
    int e;

    @SerializedName("banners_type")
    int f;

    public List<a> a() {
        return this.f2168a;
    }
}
