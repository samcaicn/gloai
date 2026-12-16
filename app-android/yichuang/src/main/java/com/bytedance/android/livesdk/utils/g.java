package com.bytedance.android.livesdk.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.bytedance.android.livesdk.rank.LiveRankAudienceRightsHelper;

/* compiled from: BadgeUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private static Paint a;

    static {
        Paint paint = new Paint();
        a = paint;
        paint.setColor(-1);
        a.setStyle(Paint.Style.FILL_AND_STROKE);
        a.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
    }

    public static boolean a(int i) {
        return i <= 8 || (i == 23 && LiveRankAudienceRightsHelper.a.a());
    }

    public static void a(String str, int i, Bitmap bitmap, Bitmap bitmap2) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        a.setTextSize(0.53f * height);
        a.setColor(i);
        float measureText = a.measureText(str);
        float f = width - height;
        if (measureText > f) {
            measureText = f;
        }
        Canvas canvas = new Canvas(bitmap2);
        Paint.FontMetrics fontMetrics = a.getFontMetrics();
        canvas.drawText(str, height + ((f - measureText) / 2.0f), ((height - (fontMetrics.descent - fontMetrics.ascent)) / 2.0f) + Math.abs(fontMetrics.ascent), a);
    }
}
