package com.ss.ugc.live.barrage.cache;

import android.graphics.Bitmap;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BitmapProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004H\u0097\u0001J!\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0097\u0001J\u0011\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0097\u0001J\t\u0010\u000e\u001a\u00020\u0004H\u0097\u0001¨\u0006\u000f"}, d2 = {"Lcom/ss/ugc/live/barrage/cache/SimpleBitmapProvider;", "Lcom/ss/ugc/live/barrage/cache/BitmapProvider;", "()V", "clearCache", "", "obtain", "Landroid/graphics/Bitmap;", DownloadFileUtils.MODE_WRITE, "", "h", "config", "Landroid/graphics/Bitmap$Config;", "recycle", "bitmap", "release", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class SimpleBitmapProvider implements BitmapProvider {
    public static final SimpleBitmapProvider a = new SimpleBitmapProvider();
    private final /* synthetic */ SimpleBitmapProviderImpl b = new SimpleBitmapProviderImpl();

    @Override // com.ss.ugc.live.barrage.cache.BitmapProvider
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        l.d(config, "config");
        return this.b.a(i, i2, config);
    }

    @Override // com.ss.ugc.live.barrage.cache.BitmapProvider
    public void a(Bitmap bitmap) {
        l.d(bitmap, "bitmap");
        this.b.a(bitmap);
    }

    private SimpleBitmapProvider() {
    }
}
