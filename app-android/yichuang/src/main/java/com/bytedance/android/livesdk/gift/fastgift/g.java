package com.bytedance.android.livesdk.gift.fastgift;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FastGiftViewV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"grey", "Landroid/graphics/Bitmap;", "bitmap", "bright", "", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class g {
    public static final Bitmap a(Bitmap bitmap, float f) {
        l.d(bitmap, "bitmap");
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColorFilter((ColorFilter) ZeusTransformUtils.preCheckCast(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.3f, 0.5f, 0.2f, 0.0f, f, 0.3f, 0.5f, 0.2f, 0.0f, f, 0.3f, 0.5f, 0.2f, 0.0f, f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})), ColorFilter.class, "com.byted.broadcast.lite"));
        float f2 = 0;
        canvas.drawBitmap(bitmap, f2, f2, paint);
        l.b(createBitmap, "faceIconGreyBitmap");
        return createBitmap;
    }
}
