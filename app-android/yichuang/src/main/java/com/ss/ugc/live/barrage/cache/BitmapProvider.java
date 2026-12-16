package com.ss.ugc.live.barrage.cache;

import android.graphics.Bitmap;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import kotlin.Metadata;

/* compiled from: BitmapProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H'J\b\u0010\r\u001a\u00020\u0003H'¨\u0006\u000e"}, d2 = {"Lcom/ss/ugc/live/barrage/cache/BitmapProvider;", "", "clearCache", "", "obtain", "Landroid/graphics/Bitmap;", DownloadFileUtils.MODE_WRITE, "", "h", "config", "Landroid/graphics/Bitmap$Config;", "recycle", "bitmap", "release", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface BitmapProvider {
    Bitmap a(int i, int i2, Bitmap.Config config);

    void a(Bitmap bitmap);
}
