package com.ss.ugc.live.barrage.cache;

import android.graphics.Bitmap;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BitmapProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016¨\u0006\u000f"}, d2 = {"Lcom/ss/ugc/live/barrage/cache/SimpleBitmapProviderImpl;", "Lcom/ss/ugc/live/barrage/cache/BitmapProvider;", "()V", "clearCache", "", "obtain", "Landroid/graphics/Bitmap;", DownloadFileUtils.MODE_WRITE, "", "h", "config", "Landroid/graphics/Bitmap$Config;", "recycle", "bitmap", "release", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class SimpleBitmapProviderImpl implements BitmapProvider {
    @Override // com.ss.ugc.live.barrage.cache.BitmapProvider
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        l.d(config, "config");
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        l.b(createBitmap, "Bitmap.createBitmap(w, h, config)");
        return createBitmap;
    }

    @Override // com.ss.ugc.live.barrage.cache.BitmapProvider
    public void a(Bitmap bitmap) {
        l.d(bitmap, "bitmap");
        bitmap.recycle();
    }
}
