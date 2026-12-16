package com.airbnb.lottie.cache;

import android.graphics.Bitmap;
import com.airbnb.lottie.LottieDrawable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;

/* compiled from: LBitmapCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0007R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/airbnb/lottie/cache/LBitmapCache;", "", "()V", "bitmapPool", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/util/ArrayList;", "Landroid/graphics/Bitmap;", "Lkotlin/collections/ArrayList;", "acquire", "lottieDrawable", "Lcom/airbnb/lottie/LottieDrawable;", "config", "Landroid/graphics/Bitmap$Config;", "metrics", "Landroid/util/DisplayMetrics;", "recycle", "", "release", "bitmap", "lottie_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LBitmapCache {
    public static final LBitmapCache INSTANCE = new LBitmapCache();
    private static final ConcurrentHashMap<Integer, ArrayList<Bitmap>> bitmapPool = new ConcurrentHashMap<>();

    private LBitmapCache() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x006c, code lost:
    
        if (((android.graphics.Bitmap) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, android.graphics.Bitmap.class, "com.byted.broadcast.lite")).getHeight() != r1) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap acquire(com.airbnb.lottie.LottieDrawable r11, android.graphics.Bitmap.Config r12, android.util.DisplayMetrics r13) {
        /*
            r10 = this;
            java.lang.String r0 = "lottieDrawable"
            kotlin.jvm.internal.l.d(r11, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.d(r12, r0)
            java.lang.String r0 = "metrics"
            kotlin.jvm.internal.l.d(r13, r0)
            int r0 = r11.layoutWidth
            int r1 = r11.layoutHeight
            r2 = 0
            if (r0 <= 0) goto Ldf
            if (r1 > 0) goto L1a
            goto Ldf
        L1a:
            int r3 = r11.hashCode()
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.ArrayList<android.graphics.Bitmap>> r4 = com.airbnb.lottie.cache.LBitmapCache.bitmapPool
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            java.lang.Object r5 = r4.get(r5)
            java.lang.Class<java.util.ArrayList> r6 = java.util.ArrayList.class
            java.lang.String r7 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r7)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            r6 = 0
            if (r5 == 0) goto L7a
            monitor-enter(r5)
            int r7 = r5.size()     // Catch: java.lang.Throwable -> L77
            if (r7 <= 0) goto L73
            java.lang.Object r7 = r5.get(r6)     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = "cacheTmp[0]"
            kotlin.jvm.internal.l.b(r7, r8)     // Catch: java.lang.Throwable -> L77
            java.lang.Class<android.graphics.Bitmap> r8 = android.graphics.Bitmap.class
            java.lang.String r9 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r9)     // Catch: java.lang.Throwable -> L77
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7     // Catch: java.lang.Throwable -> L77
            int r7 = r7.getWidth()     // Catch: java.lang.Throwable -> L77
            if (r7 != r0) goto L6e
            java.lang.Object r7 = r5.get(r6)     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = "cacheTmp[0]"
            kotlin.jvm.internal.l.b(r7, r8)     // Catch: java.lang.Throwable -> L77
            java.lang.Class<android.graphics.Bitmap> r8 = android.graphics.Bitmap.class
            java.lang.String r9 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r9)     // Catch: java.lang.Throwable -> L77
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7     // Catch: java.lang.Throwable -> L77
            int r7 = r7.getHeight()     // Catch: java.lang.Throwable -> L77
            if (r7 == r1) goto L73
        L6e:
            com.airbnb.lottie.cache.LBitmapCache r7 = com.airbnb.lottie.cache.LBitmapCache.INSTANCE     // Catch: java.lang.Throwable -> L77
            r7.recycle(r11)     // Catch: java.lang.Throwable -> L77
        L73:
            kotlin.ab r11 = kotlin.ab.a     // Catch: java.lang.Throwable -> L77
            monitor-exit(r5)
            goto L7a
        L77:
            r11 = move-exception
            monitor-exit(r5)
            throw r11
        L7a:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r3)
            java.lang.Object r11 = r4.get(r11)
            if (r11 != 0) goto Laf
            java.util.ArrayList r11 = new java.util.ArrayList
            r5 = 2
            r11.<init>(r5)
            java.lang.Class<java.util.Map> r5 = java.util.Map.class
            java.lang.String r7 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r7)
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r5.put(r7, r11)
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r13, r0, r1, r12)
            android.graphics.Bitmap r12 = android.graphics.Bitmap.createBitmap(r13, r0, r1, r12)
            monitor-enter(r11)
            r11.add(r5)     // Catch: java.lang.Throwable -> Lac
            r11.add(r12)     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r11)
            goto Laf
        Lac:
            r12 = move-exception
            monitor-exit(r11)
            throw r12
        Laf:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r3)
            java.lang.Object r11 = r4.get(r11)
            java.lang.Class<java.util.ArrayList> r12 = java.util.ArrayList.class
            java.lang.String r13 = "com.byted.broadcast.lite"
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r12, r13)
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            if (r11 == 0) goto Ldf
            monitor-enter(r11)
            int r12 = r11.size()     // Catch: java.lang.Throwable -> Ldc
            if (r12 != 0) goto Lcb
            goto Lda
        Lcb:
            java.lang.Object r12 = r11.remove(r6)     // Catch: java.lang.Throwable -> Ldc
            java.lang.Class<android.graphics.Bitmap> r13 = android.graphics.Bitmap.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r13, r0)     // Catch: java.lang.Throwable -> Ldc
            r2 = r12
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2     // Catch: java.lang.Throwable -> Ldc
        Lda:
            monitor-exit(r11)
            return r2
        Ldc:
            r12 = move-exception
            monitor-exit(r11)
            throw r12
        Ldf:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.cache.LBitmapCache.acquire(com.airbnb.lottie.LottieDrawable, android.graphics.Bitmap$Config, android.util.DisplayMetrics):android.graphics.Bitmap");
    }

    public final void release(LottieDrawable lottieDrawable, Bitmap bitmap) {
        l.d(lottieDrawable, "lottieDrawable");
        l.d(bitmap, "bitmap");
        ArrayList arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(bitmapPool.get(Integer.valueOf(lottieDrawable.hashCode())), ArrayList.class, "com.byted.broadcast.lite");
        if (arrayList != null) {
            synchronized (arrayList) {
                if (!arrayList.contains(bitmap)) {
                    arrayList.add(bitmap);
                }
                ab abVar = ab.a;
            }
        }
    }

    public final void recycle(LottieDrawable lottieDrawable) {
        l.d(lottieDrawable, "lottieDrawable");
        int hashCode = lottieDrawable.hashCode();
        ConcurrentHashMap<Integer, ArrayList<Bitmap>> concurrentHashMap = bitmapPool;
        if (concurrentHashMap.get(Integer.valueOf(hashCode)) != null) {
            concurrentHashMap.remove(Integer.valueOf(hashCode));
        }
    }
}
