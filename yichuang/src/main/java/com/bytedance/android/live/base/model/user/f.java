package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: CoverImageModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("uri")
    String f2280a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("url_list")
    List<String> f2281b;

    /* renamed from: c, reason: collision with root package name */
    private String f2282c;

    public String a() {
        return this.f2280a;
    }

    public void a(String str) {
        this.f2282c = str;
    }

    public List<String> b() {
        return this.f2281b;
    }
}
