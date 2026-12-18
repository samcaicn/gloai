package com.facebook.imagepipeline.k;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.nativecode.Bitmaps;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: BasePostprocessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a implements d {
    public static final Bitmap.Config e = Bitmap.Config.ARGB_8888;

    @Override // com.facebook.imagepipeline.k.d
    public String a() {
        return "Unknown postprocessor";
    }

    public void a(Bitmap bitmap) {
    }

    @Override // com.facebook.imagepipeline.k.d
    @Nullable
    public com.facebook.cache.a.d b() {
        return null;
    }

    @Override // com.facebook.imagepipeline.k.d
    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, com.facebook.imagepipeline.b_.f fVar) {
        Bitmap.Config config = bitmap.getConfig();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (config == null) {
            config = e;
        }
        com.facebook.common.g.a<Bitmap> a = fVar.a(width, height, config);
        try {
            a((Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bitmap);
            return com.facebook.common.g.a.b(a);
        } finally {
            com.facebook.common.g.a.c(a);
        }
    }

    public void a(Bitmap bitmap, Bitmap bitmap2) {
        b(bitmap, bitmap2);
        a(bitmap);
    }

    private static void b(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap.getConfig() == bitmap2.getConfig()) {
            Bitmaps.a(bitmap, bitmap2);
        } else {
            new Canvas(bitmap).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }
}
