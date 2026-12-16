package com.bytedance.android.livesdk.ap.utils;

import android.graphics.Bitmap;
import com.bytedance.android.livesdk.ap.core.renders.ImagePieceRender;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ImageParamUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/utils/ImageParamUtils;", "", "()V", "getDefaultHeight", "", "bitmap", "Landroid/graphics/Bitmap;", "getDefaultWidth", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ImageParamUtils {
    public static final ImageParamUtils a = new ImageParamUtils();

    private ImageParamUtils() {
    }

    public final int a(Bitmap bitmap) {
        l.d(bitmap, "bitmap");
        if (bitmap.getHeight() > ImagePieceRender.a.b()) {
            return (ImagePieceRender.a.b() * bitmap.getWidth()) / bitmap.getHeight();
        }
        return bitmap.getWidth();
    }

    public final int b(Bitmap bitmap) {
        l.d(bitmap, "bitmap");
        if (bitmap.getHeight() > ImagePieceRender.a.b()) {
            return ImagePieceRender.a.b();
        }
        return bitmap.getHeight();
    }
}
