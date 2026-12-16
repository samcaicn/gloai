package com.facebook.imagepipeline.d;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.producers.aj;
import com.facebook.imagepipeline.producers.at;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: CloseableProducerToDataSourceAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d<T> extends a<com.facebook.common.g.a<T>> {
    @Override // com.facebook.b.a
    public /* synthetic */ void a(Object obj) {
        a((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.d.a
    public /* synthetic */ void a(Object obj, int i) {
        a((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
    }

    public static <T> com.facebook.b.c<com.facebook.common.g.a<T>> a(aj<com.facebook.common.g.a<T>> ajVar, at atVar, com.facebook.imagepipeline.h.c cVar) {
        aj ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.h.c cVar2 = (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("CloseableProducerToDataSourceAdapter#create");
        }
        d dVar = new d(ajVar2, atVar, cVar2);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return dVar;
    }

    private d(aj<com.facebook.common.g.a<T>> ajVar, at atVar, com.facebook.imagepipeline.h.c cVar) {
        super((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), atVar, (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.b.a, com.facebook.b.c
    @Nullable
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public com.facebook.common.g.a<T> d() {
        return com.facebook.common.g.a.b((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(super.d(), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(com.facebook.common.g.a<T> aVar) {
        com.facebook.common.g.a.c(aVar);
    }

    public void a(com.facebook.common.g.a<T> aVar, int i) {
        super.a((d<T>) com.facebook.common.g.a.b(aVar), i);
    }
}
