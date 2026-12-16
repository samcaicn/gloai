package com.bytedance.lighten.loader;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: CustomPostProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class g extends com.facebook.imagepipeline.k.a {
    private com.bytedance.lighten.a.c.f a;
    private com.bytedance.lighten.a.c.e b;

    public g(com.bytedance.lighten.a.c.f fVar) {
        this.a = (com.bytedance.lighten.a.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.lighten.a.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.imagepipeline.k.a, com.facebook.imagepipeline.k.d
    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, final com.facebook.imagepipeline.b.f fVar) {
        Throwable th;
        w wVar;
        if (this.b == null) {
            this.b = new com.bytedance.lighten.a.c.e() { // from class: com.bytedance.lighten.loader.g.1
            };
        }
        try {
            wVar = (w) ZeusTransformUtils.preCheckCast(this.a.a(bitmap, this.b), w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                com.facebook.common.g.a<Bitmap> b = com.facebook.common.g.a.b(wVar.a());
                if (wVar != null) {
                    com.facebook.common.g.a.c(wVar.a());
                }
                return b;
            } catch (Throwable th2) {
                th = th2;
                if (wVar != null) {
                    com.facebook.common.g.a.c(wVar.a());
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            wVar = null;
        }
    }

    @Override // com.facebook.imagepipeline.k.a, com.facebook.imagepipeline.k.d
    public String a() {
        return this.a.a();
    }

    @Override // com.facebook.imagepipeline.k.a, com.facebook.imagepipeline.k.d
    @Nullable
    public com.facebook.cache.a.d b() {
        return new com.facebook.cache.a.i(this.a.a());
    }
}
