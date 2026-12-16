package com.ss.android.ugc.aweme.live.alphaplayer.f;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: BitmapUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    public static Bitmap a(com.ss.android.ugc.aweme.live.alphaplayer.c.b bVar) {
        if (TextUtils.isEmpty(bVar.b())) {
            return null;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setStyle(Paint.Style.FILL);
        if (bVar.e()) {
            textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        }
        if (bVar.d() <= 0) {
            bVar.a(36);
        }
        textPaint.setTextSize(bVar.d() * 0.6f);
        if (TextUtils.isEmpty(bVar.c())) {
            bVar.a("#FF000000");
        }
        textPaint.setColor(Color.parseColor(bVar.c()));
        Rect rect = new Rect();
        textPaint.getTextBounds(bVar.b(), 0, bVar.b().length(), rect);
        int width = rect.width();
        int height = rect.height();
        rect.set(0, 0, width, height);
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        createBitmap.eraseColor(0);
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        canvas.drawText(bVar.b(), rect.centerX(), (rect.centerY() + ((fontMetricsInt.bottom - fontMetricsInt.top) / 2)) - fontMetricsInt.bottom, textPaint);
        return createBitmap;
    }
}
