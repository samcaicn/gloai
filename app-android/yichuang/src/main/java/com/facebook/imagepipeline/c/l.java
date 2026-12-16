package com.facebook.imagepipeline.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EncodedCountingMemoryCacheFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l {
    public static h<com.facebook.cache.a.d, com.facebook.common.f.h> a(com.facebook.common.internal.k<q> kVar, com.facebook.common.f.d dVar) {
        com.facebook.common.internal.k kVar2 = (com.facebook.common.internal.k) ZeusTransformUtils.wrapperContextForParams(kVar, com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.d dVar2 = (com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        h<com.facebook.cache.a.d, com.facebook.common.f.h> hVar = new h<>(new w<com.facebook.common.f.h>() { // from class: com.facebook.imagepipeline.c.l.1
            @Override // com.facebook.imagepipeline.c.w
            public /* synthetic */ int a(com.facebook.common.f.h hVar2) {
                return a2((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(hVar2, com.facebook.common.f.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(com.facebook.common.f.h hVar2) {
                return ((com.facebook.common.f.h) ZeusTransformUtils.wrapperContextForParams(hVar2, com.facebook.common.f.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
        }, new s(), kVar2);
        dVar2.a(hVar);
        return hVar;
    }
}
