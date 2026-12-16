package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnchorInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("level")
    long f2267a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("type")
    long f2268b;

    public long a() {
        return this.f2267a;
    }

    public long getType() {
        return this.f2268b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite");
        return this.f2267a == aVar.f2267a && this.f2268b == aVar.f2268b;
    }

    public int hashCode() {
        long j = this.f2267a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.f2268b;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }
}
