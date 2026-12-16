package com.facebook.imagepipeline.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InstrumentedMemoryCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class o<K, V> implements p<K, V> {
    private final p<K, V> a;
    private final r b;

    public o(p<K, V> pVar, r rVar) {
        p<K, V> pVar2 = (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        r rVar2 = (r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = pVar2;
        this.b = rVar2;
    }

    @Override // com.facebook.imagepipeline.c.p
    public com.facebook.common.g.a<V> a(K k) {
        com.facebook.common.g.a<V> a = this.a.a((p<K, V>) k);
        if (a == null) {
            this.b.a();
        } else {
            this.b.a(k);
            V a2 = a.a();
            if (ZeusTransformUtils.instanceOf(a2, com.facebook.imagepipeline.g.h.class)) {
                ((com.facebook.imagepipeline.g.h) ZeusTransformUtils.preCheckCast(a2, com.facebook.imagepipeline.g.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).i();
            }
        }
        return a;
    }

    @Override // com.facebook.imagepipeline.c.p
    public com.facebook.common.g.a<V> a(K k, com.facebook.common.g.a<V> aVar) {
        this.b.b();
        return this.a.a(k, aVar);
    }

    @Override // com.facebook.imagepipeline.c.p
    public int a(com.facebook.common.internal.i<K> iVar) {
        return this.a.a((com.facebook.common.internal.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.internal.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
