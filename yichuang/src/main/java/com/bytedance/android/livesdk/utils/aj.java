package com.bytedance.android.livesdk.utils;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveBlurProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class aj implements com.facebook.imagepipeline.k.d {
    private int a;
    private float b;
    private a c;

    /* compiled from: LiveBlurProcessor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(Object obj);
    }

    @Override // com.facebook.imagepipeline.k.d
    public String a() {
        return "blurProcessor";
    }

    public aj(int i) {
        this.a = i;
    }

    public aj(int i, float f, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = f;
        this.a = i;
        this.c = aVar2;
    }

    @Override // com.facebook.imagepipeline.k.d
    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, com.facebook.imagepipeline.b_.f fVar) {
        int i;
        int i2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (width < 100 || height < 100) ? 0.6f : (width < 200 || height < 200) ? 0.3f : 0.1f;
        int round = Math.round(width * f);
        int round2 = Math.round(height * f);
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, round, round2, false);
        if (this.b != 0.0f) {
            float f2 = round;
            float f3 = round2;
            if (Math.abs((f2 / f3) - this.a) > 0.2f) {
                float f4 = this.b;
                int i3 = (int) (f2 / f4);
                if (i3 > round2) {
                    i2 = (int) (f3 * f4);
                    i = round2;
                } else {
                    i = i3;
                    i2 = round;
                }
                Bitmap createBitmap = Bitmap.createBitmap(createScaledBitmap, (round - i2) >> 1, (round2 - i) >> 1, i2, i);
                createScaledBitmap.recycle();
                createScaledBitmap = createBitmap;
                round = i2;
                round2 = i;
            }
        }
        com.facebook.common.g.a<Bitmap> a2 = fVar.a(round, round2);
        Bitmap bitmap2 = (Bitmap) ZeusTransformUtils.preCheckCast(a2.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        i.a(createScaledBitmap, bitmap2, this.a);
        createScaledBitmap.recycle();
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(bitmap2);
        }
        return a2;
    }

    @Override // com.facebook.imagepipeline.k.d
    public com.facebook.cache.a.d b() {
        return new com.facebook.cache.a.i("blur_bitmap_processor");
    }
}
