package com.facebook.drawee.backends.pipeline.info.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.backends.pipeline.info.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImagePerfRequestListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends com.facebook.imagepipeline.h.a {
    private final com.facebook.common.time.b a;
    private final h b;

    public c(com.facebook.common.time.b bVar, h hVar) {
        this.a = (com.facebook.common.time.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.common.time.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = hVar;
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.c
    public void a(com.facebook.imagepipeline.k.b bVar, Object obj, String str, boolean z) {
        this.b.f(this.a.now());
        this.b.a(bVar);
        this.b.a(obj);
        this.b.b(str);
        this.b.a(z);
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.c
    public void a(com.facebook.imagepipeline.k.b bVar, String str, boolean z) {
        this.b.g(this.a.now());
        this.b.a(bVar);
        this.b.b(str);
        this.b.a(z);
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.c
    public void a(com.facebook.imagepipeline.k.b bVar, String str, Throwable th, boolean z) {
        this.b.g(this.a.now());
        this.b.a(bVar);
        this.b.b(str);
        this.b.a(z);
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.c
    public void a(String str) {
        this.b.g(this.a.now());
        this.b.b(str);
    }
}
