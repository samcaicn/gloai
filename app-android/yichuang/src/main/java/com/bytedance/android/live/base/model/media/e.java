package com.bytedance.android.live.base.model.media;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* compiled from: VideoInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("cover")
    private ImageModel f2242a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("raw")
    private String f2243b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("type")
    private int f2244c;

    public ImageModel a() {
        return this.f2242a;
    }

    public String b() {
        return this.f2243b;
    }

    public int getType() {
        return this.f2244c;
    }
}
