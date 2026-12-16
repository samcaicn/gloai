package com.bytedance.android.live.base.model;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: UrlModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("uri")
    String f2214a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("url_list")
    List<String> f2215b;

    public String a() {
        return this.f2214a;
    }

    public void a(String str) {
        this.f2214a = str;
    }

    public List<String> b() {
        return this.f2215b;
    }

    public void a(List<String> list) {
        this.f2215b = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public String toString() {
        return "UrlStruct{uri='" + this.f2214a + "', urlList=" + this.f2215b + '}';
    }

    public ImageModel c() {
        return new ImageModel(this.f2214a, this.f2215b);
    }
}
