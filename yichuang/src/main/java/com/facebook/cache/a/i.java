package com.facebook.cache.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SimpleCacheKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i implements d {
    final String a;

    public i(String str) {
        this.a = (String) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String toString() {
        return this.a;
    }

    @Override // com.facebook.cache.a.d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, i.class)) {
            return false;
        }
        return this.a.equals(((i) ZeusTransformUtils.preCheckCast(obj, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
    }

    @Override // com.facebook.cache.a.d
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.facebook.cache.a.d
    public String a() {
        return this.a;
    }
}
