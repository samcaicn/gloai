package com.facebook.imagepipeline.b_;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ArtBitmapFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends f {
    private final com.facebook.imagepipeline.memory.d a;

    public a(com.facebook.imagepipeline.memory.d dVar) {
        this.a = (com.facebook.imagepipeline.memory.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.memory.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.imagepipeline.b_.f
    public com.facebook.common.g.a<Bitmap> a(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.a.a(com.facebook.imageutils.a.a(i, i2, config)), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        h.a(bitmap.getAllocationByteCount() >= (i * i2) * com.facebook.imageutils.a.a(config));
        bitmap.reconfigure(i, i2, config);
        return com.facebook.common.g.a.a(bitmap, this.a);
    }
}
