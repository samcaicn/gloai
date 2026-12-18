package com.bytedance.android.live.base.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;

/* compiled from: NameValuePair.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e implements Serializable, Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private final String f2182a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2183b;

    public e(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.f2182a = str;
        this.f2183b = str2;
    }

    public String a() {
        return this.f2182a;
    }

    public String b() {
        return this.f2183b;
    }

    public String toString() {
        if (this.f2183b == null) {
            return this.f2182a;
        }
        StringBuilder sb = new StringBuilder(this.f2182a.length() + 1 + this.f2183b.length());
        sb.append(this.f2182a);
        sb.append("=");
        sb.append(this.f2183b);
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, e.class)) {
            return false;
        }
        e eVar = (e) ZeusTransformUtils.preCheckCast(obj, e.class, "com.byted.broadcast.lite");
        return this.f2182a.equals(eVar.f2182a) && com.bytedance.android.live.base.b_.a(this.f2183b, eVar.f2183b);
    }

    public int hashCode() {
        return com.bytedance.android.live.base.b_.a(com.bytedance.android.live.base.b_.a(17, this.f2182a), this.f2183b);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
