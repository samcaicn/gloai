package com.facebook.imagepipeline.b_;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.f.h_;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: HoneycombBitmapFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends f {
    private static final String a = "e";
    private final b b;
    private final com.facebook.imagepipeline.i.g c;
    private boolean d;

    public e(b bVar, com.facebook.imagepipeline.i.g gVar) {
        com.facebook.imagepipeline.i.g gVar2 = (com.facebook.imagepipeline.i.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.facebook.imagepipeline.i.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = bVar;
        this.c = gVar2;
    }

    @Override // com.facebook.imagepipeline.b_.f
    public com.facebook.common.g.a<Bitmap> a(int i, int i2, Bitmap.Config config) {
        if (this.d) {
            return c(i, i2, config);
        }
        com.facebook.common.g.a<h> a2 = this.b.a((short) i, (short) i2);
        try {
            com.facebook.imagepipeline.g.e eVar = new com.facebook.imagepipeline.g.e(a2);
            eVar.a(com.facebook.d.b.a);
            try {
                com.facebook.common.g.a<Bitmap> a3 = this.c.a(eVar, config, (Rect) null, ((h) ZeusTransformUtils.preCheckCast(a2.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
                if (!((Bitmap) ZeusTransformUtils.preCheckCast(a3.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isMutable()) {
                    com.facebook.common.g.a.c(a3);
                    this.d = true;
                    com.facebook.common.d.a_.c(a, "Immutable bitmap returned by decoder");
                    return c(i, i2, config);
                }
                ((Bitmap) ZeusTransformUtils.preCheckCast(a3.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setHasAlpha(true);
                ((Bitmap) ZeusTransformUtils.preCheckCast(a3.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).eraseColor(0);
                return a3;
            } finally {
                com.facebook.imagepipeline.g.e.d(eVar);
            }
        } finally {
            a2.close();
        }
    }

    private static com.facebook.common.g.a<Bitmap> c(int i, int i2, Bitmap.Config config) {
        return com.facebook.common.g.a.a(Bitmap.createBitmap(i, i2, config), g.a());
    }
}
