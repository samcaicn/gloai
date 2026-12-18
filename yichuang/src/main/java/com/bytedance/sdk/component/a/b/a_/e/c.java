package com.bytedance.sdk.component.a.b.a_.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Header.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c {
    public static final com.bytedance.sdk.component.a.a.f a = com.bytedance.sdk.component.a.a.f.a(":");
    public static final com.bytedance.sdk.component.a.a.f b = com.bytedance.sdk.component.a.a.f.a(":status");
    public static final com.bytedance.sdk.component.a.a.f c = com.bytedance.sdk.component.a.a.f.a(":method");
    public static final com.bytedance.sdk.component.a.a.f d = com.bytedance.sdk.component.a.a.f.a(":path");
    public static final com.bytedance.sdk.component.a.a.f e = com.bytedance.sdk.component.a.a.f.a(":scheme");
    public static final com.bytedance.sdk.component.a.a.f f = com.bytedance.sdk.component.a.a.f.a(":authority");
    public final com.bytedance.sdk.component.a.a.f g;
    public final com.bytedance.sdk.component.a.a.f h;
    final int i;

    public c(String str, String str2) {
        this(com.bytedance.sdk.component.a.a.f.a(str), com.bytedance.sdk.component.a.a.f.a(str2));
    }

    public c(com.bytedance.sdk.component.a.a.f fVar, String str) {
        this(fVar, com.bytedance.sdk.component.a.a.f.a(str));
    }

    public c(com.bytedance.sdk.component.a.a.f fVar, com.bytedance.sdk.component.a.a.f fVar2) {
        this.g = fVar;
        this.h = fVar2;
        this.i = fVar.g() + 32 + fVar2.g();
    }

    public boolean equals(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, c.class)) {
            return false;
        }
        c cVar = (c) ZeusTransformUtils.preCheckCast(obj, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.g.equals(cVar.g) && this.h.equals(cVar.h);
    }

    public int hashCode() {
        return ((527 + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return com.bytedance.sdk.component.a.b.a_.c_.a("%s: %s", this.g.a(), this.h.a());
    }
}
