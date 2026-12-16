package com.facebook.imagepipeline.i;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import androidx.core.util.Pools;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* compiled from: DefaultDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b implements g {
    private static final Class<?> b = b.class;
    private static final byte[] d = {-1, -39};
    final Pools.SynchronizedPool<ByteBuffer> a;
    private final com.facebook.imagepipeline.memory.d c;

    public abstract int a(int i, int i2, BitmapFactory.Options options);

    public b(com.facebook.imagepipeline.memory.d dVar, int i, Pools.SynchronizedPool synchronizedPool) {
        this.c = (com.facebook.imagepipeline.memory.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.memory.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = synchronizedPool;
        for (int i2 = 0; i2 < i; i2++) {
            this.a.release(ByteBuffer.allocate(16384));
        }
    }

    @Override // com.facebook.imagepipeline.i.g
    public com.facebook.common.g.a<Bitmap> a(com.facebook.imagepipeline.g.e eVar, Bitmap.Config config, @Nullable Rect rect, int i) {
        return a(eVar, config, rect, i, false);
    }

    @Override // com.facebook.imagepipeline.i.g
    public com.facebook.common.g.a<Bitmap> a(com.facebook.imagepipeline.g.e eVar, Bitmap.Config config, @Nullable Rect rect, boolean z) {
        BitmapFactory.Options a = a(eVar, config);
        boolean z2 = a.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return a(eVar.d(), a, rect, z);
        } catch (RuntimeException e) {
            if (z2) {
                return a(eVar, Bitmap.Config.ARGB_8888, rect, z);
            }
            throw e;
        }
    }

    @Override // com.facebook.imagepipeline.i.g
    public com.facebook.common.g.a<Bitmap> a(com.facebook.imagepipeline.g.e eVar, Bitmap.Config config, @Nullable Rect rect, int i, boolean z) {
        boolean f = eVar.f(i);
        BitmapFactory.Options a = a(eVar, config);
        InputStream d2 = eVar.d();
        h.a(d2);
        if (eVar.s() > i) {
            d2 = new com.facebook.common.i.a(d2, i);
        }
        if (!f) {
            d2 = new com.facebook.common.i.b(d2, d);
        }
        boolean z2 = a.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return a(d2, a, rect, z);
        } catch (RuntimeException e) {
            if (z2) {
                return a(eVar, Bitmap.Config.ARGB_8888, rect, i, z);
            }
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0097 A[Catch: all -> 0x00bb, RuntimeException -> 0x00bd, IllegalArgumentException -> 0x00c4, TRY_LEAVE, TryCatch #7 {IllegalArgumentException -> 0x00c4, RuntimeException -> 0x00bd, blocks: (B:13:0x005c, B:31:0x0073, B:18:0x0097, B:36:0x0089, B:42:0x0090, B:43:0x0093), top: B:12:0x005c, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ad  */
    /* JADX WARN: Type inference failed for: r2v2, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.facebook.common.g.a<android.graphics.Bitmap> a(java.io.InputStream r11, android.graphics.BitmapFactory.Options r12, @javax.annotation.Nullable android.graphics.Rect r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.i.b.a(java.io.InputStream, android.graphics.BitmapFactory$Options, android.graphics.Rect, boolean):com.facebook.common.g.a");
    }

    public Bitmap a(InputStream inputStream, BitmapFactory.Options options, int i, int i2, Bitmap bitmap) {
        return BitmapFactory.decodeStream(inputStream, null, options);
    }

    private static BitmapFactory.Options a(com.facebook.imagepipeline.g.e eVar, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = eVar.q();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(eVar.d(), null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            throw new IllegalArgumentException();
        }
        options.inJustDecodeBounds = false;
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inMutable = true;
        return options;
    }
}
