package com.bytedance.android.live.base.model.b_;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: FeedBanner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements com.bytedance.android.live.base.model.d {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("id")
    long f2165a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("title")
    String f2166b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("url_list")
    List<String> f2167c;

    @SerializedName("uri")
    String d;

    @SerializedName("height")
    int e;

    @SerializedName("width")
    int f;

    @SerializedName("schema_url")
    String g;

    @SerializedName("text")
    String h;

    @SerializedName("extra")
    String i;

    @SerializedName("avg_color")
    String j;

    @SerializedName("banner_type")
    int k;
    private ImageModel l;

    public ImageModel a() {
        List<String> list;
        String str;
        if (this.l == null && (list = this.f2167c) != null && (str = this.d) != null) {
            this.l = new ImageModel(str, list);
        }
        return this.l;
    }

    public String b() {
        return this.g;
    }

    public String c() {
        return this.f2166b;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.f;
    }

    @Override // com.bytedance.android.live.base.model.d
    public long getId() {
        return this.f2165a;
    }

    @Override // com.bytedance.android.live.base.model.d
    public String getMixId() {
        return String.valueOf(getId());
    }

    public String f() {
        return this.h;
    }

    public boolean a(a aVar) {
        if (this == aVar) {
            return true;
        }
        if (aVar == null || this.f2165a != aVar.f2165a || !com.bytedance.android.live.base.f.a_.a(this.f2166b, aVar.f2166b) || !com.bytedance.android.live.base.f.a_.a(this.d, aVar.d) || !com.bytedance.android.live.base.f.a_.a(this.g, aVar.g) || !com.bytedance.android.live.base.f.a_.a(this.h, aVar.h) || this.f != aVar.f || this.e != aVar.e) {
            return false;
        }
        List<String> list = this.f2167c;
        if (list == null && aVar.f2167c != null) {
            return false;
        }
        if (list != null && aVar.f2167c == null) {
            return false;
        }
        if (list == null && aVar.f2167c == null) {
            return true;
        }
        if (list.size() != aVar.f2167c.size()) {
            return false;
        }
        for (int i = 0; i < this.f2167c.size(); i++) {
            if (!com.bytedance.android.live.base.f.a_.a((String) ZeusTransformUtils.preCheckCast(this.f2167c.get(i), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(aVar.f2167c.get(i), String.class, "com.byted.broadcast.lite"))) {
                return false;
            }
        }
        return com.bytedance.android.live.base.f.a_.a(this.i, aVar.i);
    }
}
