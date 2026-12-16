package com.facebook.imagepipeline.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BitmapMemoryCacheFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static o<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> a(h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> hVar, n nVar) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        nVar2.a(hVar);
        return new o<>(hVar, new r<com.facebook.cache.a.d>(nVar2) { // from class: com.facebook.imagepipeline.c.b.1
            final /* synthetic */ n a;

            {
                this.a = (n) ZeusTransformUtils.wrapperContextForParams(nVar2, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // com.facebook.imagepipeline.c.r
            public /* synthetic */ void a(com.facebook.cache.a.d dVar) {
                a2((com.facebook.cache.a.d) ZeusTransformUtils.preCheckCast(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(com.facebook.cache.a.d dVar) {
                this.a.a((com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.facebook.imagepipeline.c.r
            public void a() {
                this.a.b();
            }

            @Override // com.facebook.imagepipeline.c.r
            public void b() {
                this.a.a();
            }
        });
    }
}
