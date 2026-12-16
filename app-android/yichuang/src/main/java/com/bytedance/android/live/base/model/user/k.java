package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UserAttr.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("is_muted")
    boolean f2288a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("is_admin")
    boolean f2289b;

    public boolean a() {
        return this.f2288a;
    }

    public void a(boolean z) {
        this.f2288a = z;
    }

    public boolean b() {
        return this.f2289b;
    }

    public void b(boolean z) {
        this.f2289b = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k kVar = (k) ZeusTransformUtils.preCheckCast(obj, k.class, "com.byted.broadcast.lite");
        return this.f2288a == kVar.f2288a && this.f2289b == kVar.f2289b;
    }

    public int hashCode() {
        return ((this.f2288a ? 1 : 0) * 31) + (this.f2289b ? 1 : 0);
    }
}
