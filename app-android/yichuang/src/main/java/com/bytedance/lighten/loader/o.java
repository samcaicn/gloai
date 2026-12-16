package com.bytedance.lighten.loader;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.af;
import com.facebook.imagepipeline.producers.ak;
import com.optimize.statistics.FrescoTraceListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FrescoFetcherAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class o extends com.facebook.imagepipeline.producers.c<a> {
    private com.bytedance.lighten.a.l a;

    @Override // com.facebook.imagepipeline.producers.c, com.facebook.imagepipeline.producers.af
    public /* synthetic */ Map a(com.facebook.imagepipeline.producers.s sVar, int i) {
        return b((a) ZeusTransformUtils.preCheckCast(sVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
    }

    @Override // com.facebook.imagepipeline.producers.af
    public /* synthetic */ void a(com.facebook.imagepipeline.producers.s sVar, af.a aVar) {
        a((a) ZeusTransformUtils.preCheckCast(sVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (af.a) ZeusTransformUtils.wrapperContextForParams(aVar, af.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.producers.af
    public /* synthetic */ com.facebook.imagepipeline.producers.s b(Consumer consumer, ak akVar) {
        return a((Consumer<com.facebook.imagepipeline.g.e>) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.producers.c, com.facebook.imagepipeline.producers.af
    public /* synthetic */ void b(com.facebook.imagepipeline.producers.s sVar, int i) {
        a((a) ZeusTransformUtils.preCheckCast(sVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
    }

    /* compiled from: FrescoFetcherAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends com.facebook.imagepipeline.producers.s {
        public com.bytedance.lighten.a.g a;

        public a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
            super((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public o(com.bytedance.lighten.a.l lVar) {
        this.a = (com.bytedance.lighten.a.l) ZeusTransformUtils.wrapperContextForParams(lVar, com.bytedance.lighten.a.l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public a a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        a aVar = new a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        aVar.a = new com.bytedance.lighten.a.g();
        return aVar;
    }

    public void a(a aVar, af.a aVar2) {
        af.a aVar3 = (af.a) ZeusTransformUtils.wrapperContextForParams(aVar2, af.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            return;
        }
        m mVar = new m(aVar3);
        aVar.a.h = aVar.d();
        aVar.a.i = new n(aVar.getContext());
        aVar.a.f = aVar.b();
        aVar.a.l = aVar.e();
        FrescoTraceListener a2 = r.a();
        if (a2 != null) {
            aVar.a.k = a2.getImageNetworkCallback();
        }
        com.bytedance.lighten.a.c.k a3 = this.a.a();
        a3.a(aVar.a, mVar);
        aVar.getContext().a(new com.facebook.imagepipeline.producers.e(this, a3) { // from class: com.bytedance.lighten.loader.o.1
            final /* synthetic */ com.bytedance.lighten.a.c.k a;
            final /* synthetic */ o b;

            {
                com.bytedance.lighten.a.c.k kVar = (com.bytedance.lighten.a.c.k) ZeusTransformUtils.wrapperContextForParams(a3, com.bytedance.lighten.a.c.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = kVar;
            }

            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
            public void a() {
                this.a.a();
            }
        });
        a3.b(aVar.a, mVar);
    }

    public void a(a aVar, int i) {
        if (aVar.a.j != null) {
            aVar.a.j.run();
        }
    }

    public Map<String, String> b(a aVar, int i) {
        HashMap hashMap = new HashMap(5);
        if (aVar.a.b == 0 || aVar.a.a == 0) {
            hashMap.put("queue_time", Long.toString(-1L));
        } else {
            hashMap.put("queue_time", Long.toString(aVar.a.b - aVar.a.a));
        }
        if (aVar.a.d == 0 || aVar.a.b == 0) {
            hashMap.put("fetch_time", Long.toString(-1L));
        } else {
            hashMap.put("fetch_time", Long.toString(aVar.a.d - aVar.a.b));
        }
        if (aVar.a.d == 0 || aVar.a.a == 0) {
            hashMap.put(ICronetClient.KEY_TOTAL_TIME, Long.toString(-1L));
        } else {
            hashMap.put(ICronetClient.KEY_TOTAL_TIME, Long.toString(aVar.a.d - aVar.a.a));
        }
        hashMap.put("image_size", Integer.toString(i));
        hashMap.put("hit_cdn_cache", aVar.a.g ? "1" : Room.USER_FROM_TIMELINE);
        hashMap.put("content_length", Long.toString(aVar.a.m));
        return hashMap;
    }
}
