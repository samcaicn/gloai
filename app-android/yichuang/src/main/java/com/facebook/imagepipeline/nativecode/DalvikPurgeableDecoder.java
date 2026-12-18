package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.f.h_;
import com.facebook.common.internal.m;
import com.facebook.imagepipeline.i.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class DalvikPurgeableDecoder implements g {
    protected static final byte[] a;
    private final com.facebook.imagepipeline.memory.b b = com.facebook.imagepipeline.memory.c.a();

    private static native void nativePinBitmap(Bitmap bitmap);

    public abstract Bitmap a(com.facebook.common.g.a<h> aVar, int i, BitmapFactory.Options options);

    public abstract Bitmap a(com.facebook.common.g.a<h> aVar, BitmapFactory.Options options);

    static {
        a.a();
        a = new byte[]{-1, -39};
    }

    @Override // com.facebook.imagepipeline.i.g
    public com.facebook.common.g.a<Bitmap> a(com.facebook.imagepipeline.g.e eVar, Bitmap.Config config, @Nullable Rect rect, int i) {
        return a(eVar, config, rect, i, false);
    }

    @Override // com.facebook.imagepipeline.i.g
    public com.facebook.common.g.a<Bitmap> a(com.facebook.imagepipeline.g.e eVar, Bitmap.Config config, @Nullable Rect rect, boolean z) {
        BitmapFactory.Options a2 = a(eVar.q(), config);
        com.facebook.common.g.a<h> c = eVar.c();
        com.facebook.common.internal.h.a(c);
        try {
            return a(a(c, a2));
        } finally {
            com.facebook.common.g.a.c(c);
        }
    }

    @Override // com.facebook.imagepipeline.i.g
    public com.facebook.common.g.a<Bitmap> a(com.facebook.imagepipeline.g.e eVar, Bitmap.Config config, @Nullable Rect rect, int i, boolean z) {
        BitmapFactory.Options a2 = a(eVar.q(), config);
        com.facebook.common.g.a<h> c = eVar.c();
        com.facebook.common.internal.h.a(c);
        try {
            return a(a(c, i, a2));
        } finally {
            com.facebook.common.g.a.c(c);
        }
    }

    public static BitmapFactory.Options a(int i, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i;
        if (Build.VERSION.SDK_INT >= 11) {
            options.inMutable = true;
        }
        return options;
    }

    public static boolean a(com.facebook.common.g.a<h> aVar, int i) {
        h hVar = (h) ZeusTransformUtils.preCheckCast(aVar.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return i >= 2 && hVar.a(i + (-2)) == -1 && hVar.a(i - 1) == -39;
    }

    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap) {
        com.facebook.common.internal.h.a(bitmap);
        try {
            nativePinBitmap(bitmap);
            if (!this.b.a(bitmap)) {
                int a2 = com.facebook.imageutils.a.a(bitmap);
                bitmap.recycle();
                throw new com.facebook.imagepipeline.common.e(String.format(Locale.US, "Attempted to pin a bitmap of size %d bytes. The current pool count is %d, the current pool size is %d bytes. The current pool max count is %d, the current pool max size is %d bytes.", Integer.valueOf(a2), Integer.valueOf(this.b.a()), Long.valueOf(this.b.b()), Integer.valueOf(this.b.c()), Integer.valueOf(this.b.d())));
            }
            return com.facebook.common.g.a.a(bitmap, this.b.e());
        } catch (Exception e) {
            bitmap.recycle();
            throw m.b(e);
        }
    }
}
