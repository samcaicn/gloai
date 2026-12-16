package com.facebook.imagepipeline.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.c.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BitmapCountingMemoryCacheFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> a(com.facebook.common.internal.k<q> kVar, com.facebook.common.f.d dVar, h.a aVar) {
        com.facebook.common.internal.k kVar2 = (com.facebook.common.internal.k) ZeusTransformUtils.wrapperContextForParams(kVar, com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.d dVar2 = (com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> hVar = new h<>(new w<com.facebook.imagepipeline.g.c>() { // from class: com.facebook.imagepipeline.c.a.1
            @Override // com.facebook.imagepipeline.c.w
            public /* synthetic */ int a(com.facebook.imagepipeline.g.c cVar) {
                return a2((com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(cVar, com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(com.facebook.imagepipeline.g.c cVar) {
                return cVar.d();
            }
        }, (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), kVar2);
        dVar2.a(hVar);
        return hVar;
    }
}
