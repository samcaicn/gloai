package com.android.ttcjpaysdk.base.imageloader;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.LruCache;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MemoryCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\r"}, d2 = {"Lcom/android/ttcjpaysdk/base/imageloader/MemoryCache;", "Lcom/android/ttcjpaysdk/base/imageloader/Cache;", "()V", "lruCache", "com/android/ttcjpaysdk/base/imageloader/MemoryCache$lruCache$1", "Lcom/android/ttcjpaysdk/base/imageloader/MemoryCache$lruCache$1;", "getBitmap", "Landroid/graphics/Bitmap;", "key", "", "setBitmap", "", "value", "base-image-loader_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MemoryCache implements Cache {
    private final MemoryCache$lruCache$1 lruCache;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.ttcjpaysdk.base.imageloader.MemoryCache$lruCache$1] */
    public MemoryCache() {
        final int maxMemory = ((int) (Runtime.getRuntime().maxMemory() / 1024)) / 8;
        this.lruCache = new LruCache<String, Bitmap>(maxMemory) { // from class: com.android.ttcjpaysdk.base.imageloader.MemoryCache$lruCache$1
            @Override // android.util.LruCache
            public /* synthetic */ int sizeOf(String str, Bitmap bitmap) {
                return sizeOf2((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"), (Bitmap) ZeusTransformUtils.preCheckCast(bitmap, Bitmap.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: sizeOf, reason: avoid collision after fix types in other method */
            public int sizeOf2(String key, Bitmap value) {
                l.d(key, "key");
                l.d(value, "value");
                return value.getByteCount() / 1024;
            }
        };
    }

    @Override // com.android.ttcjpaysdk.base.imageloader.Cache
    public void setBitmap(String key, Bitmap value) {
        if (this.lruCache != null) {
            if (l.a(value != null ? Boolean.valueOf(value.isRecycled()) : null, false)) {
                put(key, value);
            }
        }
    }

    @Override // com.android.ttcjpaysdk.base.imageloader.Cache
    public Bitmap getBitmap(String key) {
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(key, CharSequence.class, "com.byted.broadcast.lite"))) {
            Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(get(key), Bitmap.class, "com.byted.broadcast.lite");
            if (l.a(bitmap != null ? Boolean.valueOf(bitmap.isRecycled()) : null, false)) {
                return bitmap;
            }
        }
        return null;
    }
}
