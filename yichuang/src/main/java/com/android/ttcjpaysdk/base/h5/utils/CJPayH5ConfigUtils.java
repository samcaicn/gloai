package com.android.ttcjpaysdk.base.h5.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayH5ConfigUtils {
    public static String TITLE_LEFT_ICON_ARROW = "arrow";
    public static String TITLE_LEFT_ICON_CLOSE = "close";

    private static Bitmap drawColourfulArrowBg(Context context, String str, int i, int i2) {
        return drawColourBg((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, i, i2, ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_titlebar_left_arrow, "drawable", "cj_pay_icon_titlebar_left_arrow"));
    }

    private static Bitmap drawColourfulCloseBg(Context context, String str, int i, int i2) {
        return drawColourBg((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, i, i2, ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_titlebar_left_close, "drawable", "cj_pay_icon_titlebar_left_close"));
    }

    private static Bitmap drawColourBg(Context context, String str, int i, int i2, int i3) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint(1);
            paint.setColor(Color.parseColor(str));
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, i, i2), 0.0f, 0.0f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(BitmapFactory.decodeResource(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite"), i3), 0.0f, 0.0f, paint);
            return createBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Bitmap drawTitleBarLeftIcon(Context context, String str, String str2, int i, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (TITLE_LEFT_ICON_CLOSE.equals(str)) {
            return drawColourfulCloseBg(context2, str2, i, i2);
        }
        return drawColourfulArrowBg(context2, str2, i, i2);
    }
}
