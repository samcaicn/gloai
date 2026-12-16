package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BorderInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("icon")
    ImageModel f2275a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("level")
    long f2276b;

    public ImageModel a() {
        return this.f2275a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite");
        if (this.f2276b != dVar.f2276b) {
            return false;
        }
        ImageModel imageModel = this.f2275a;
        ImageModel imageModel2 = dVar.f2275a;
        return imageModel != null ? imageModel.equals(imageModel2) : imageModel2 == null;
    }

    public int hashCode() {
        ImageModel imageModel = this.f2275a;
        int hashCode = imageModel != null ? imageModel.hashCode() : 0;
        long j = this.f2276b;
        return (hashCode * 31) + ((int) (j ^ (j >>> 32)));
    }
}
