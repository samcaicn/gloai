package com.facebook.cache.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: MultiCacheKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f implements d {
    final List<d> a;

    public f(List<d> list) {
        this.a = (List) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public List<d> b() {
        return this.a;
    }

    public String toString() {
        return "MultiCacheKey:" + this.a.toString();
    }

    @Override // com.facebook.cache.a.d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, f.class)) {
            return false;
        }
        return this.a.equals(((f) ZeusTransformUtils.preCheckCast(obj, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
    }

    @Override // com.facebook.cache.a.d
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.facebook.cache.a.d
    public String a() {
        return ((d) ZeusTransformUtils.preCheckCast(this.a.get(0), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
    }
}
