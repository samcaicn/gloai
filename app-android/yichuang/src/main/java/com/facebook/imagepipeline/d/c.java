package com.facebook.imagepipeline.d;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: BaseBitmapReferenceDataSubscriber.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class c extends com.facebook.b.b<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
    public abstract void a(@Nullable com.facebook.common.g.a<Bitmap> aVar);

    @Override // com.facebook.b.b
    public void onNewResultImpl(com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar) {
        com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar2.b()) {
            com.facebook.common.g.a aVar = (com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(cVar2.d(), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.facebook.common.g.a<Bitmap> aVar2 = null;
            if (aVar != null && ZeusTransformUtils.instanceOf(aVar.a(), com.facebook.imagepipeline.g.d.class)) {
                aVar2 = ((com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.imagepipeline.g.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g();
            }
            try {
                a(aVar2);
            } finally {
                com.facebook.common.g.a.c(aVar2);
                com.facebook.common.g.a.c(aVar);
            }
        }
    }
}
