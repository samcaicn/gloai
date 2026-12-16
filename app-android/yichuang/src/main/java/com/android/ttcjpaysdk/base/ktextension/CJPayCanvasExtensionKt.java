package com.android.ttcjpaysdk.base.ktextension;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayCanvasExtension.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a\u001a\u0010\t\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b\u001a*\u0010\u000e\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b\u001a\u0014\u0010\u0011\u001a\u00020\u0006*\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u001a\u0012\u0010\u0014\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u0012\u0010\u0017\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0013\u001a\u0012\u0010\u0019\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001b\u001a\u0012\u0010\u001c\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u001d\u001a\u00020\b¨\u0006\u001e"}, d2 = {"drawCenterText", "Landroid/graphics/RectF;", "Landroid/graphics/Canvas;", "content", "", "paint", "Landroid/graphics/Paint;", "textTopY", "", "drawCenterView", "", "view", "Landroid/view/View;", "imageTopY", "drawMultiLineCenterText", "Landroid/text/TextPaint;", "maxWidth", "getMyPaint", "isAntiAlias", "", "setMyColor", "color", "", "setMyFakeBoldText", "isFakeBoldText", "setMyStyle", "style", "Landroid/graphics/Paint$Style;", "setMyTextSize", "textSize", "base-context_release"}, k = 2, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayCanvasExtensionKt {
    public static final RectF drawCenterText(Canvas canvas, String str, Paint paint, float f) {
        l.d(canvas, "receiver$0");
        l.d(str, "content");
        l.d(paint, "paint");
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        int width = rect.width();
        float width2 = (canvas.getWidth() - width) / 2.0f;
        float height = rect.height();
        float f2 = f + height;
        canvas.drawText(str, width2, f2, paint);
        return new RectF(width2, f2 - height, width + width2, f2);
    }

    public static final void drawMultiLineCenterText(Canvas canvas, String str, TextPaint textPaint, float f, float f2) {
        l.d(canvas, "receiver$0");
        l.d(str, "content");
        l.d(textPaint, "paint");
        StaticLayout staticLayout = new StaticLayout((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), textPaint, (int) f, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
        Bitmap createBitmap = Bitmap.createBitmap(staticLayout.getWidth(), staticLayout.getHeight(), Bitmap.Config.ARGB_8888);
        staticLayout.draw(new Canvas(createBitmap));
        canvas.drawBitmap(createBitmap, (canvas.getWidth() - f) / 2.0f, f2, (Paint) null);
        createBitmap.recycle();
    }

    public static final void drawCenterView(Canvas canvas, View view, float f) {
        l.d(canvas, "receiver$0");
        l.d(view, "view");
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(createBitmap));
        canvas.drawBitmap(createBitmap, (canvas.getWidth() - view.getWidth()) / 2.0f, f, (Paint) null);
        createBitmap.recycle();
    }

    public static /* synthetic */ Paint getMyPaint$default(Paint paint, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return getMyPaint(paint, z);
    }

    public static final Paint getMyPaint(Paint paint, boolean z) {
        l.d(paint, "receiver$0");
        paint.setAntiAlias(z);
        return paint;
    }

    public static final Paint setMyColor(Paint paint, int i) {
        l.d(paint, "receiver$0");
        paint.setColor(i);
        return paint;
    }

    public static final Paint setMyTextSize(Paint paint, float f) {
        l.d(paint, "receiver$0");
        paint.setTextSize(f);
        return paint;
    }

    public static final Paint setMyStyle(Paint paint, Paint.Style style) {
        l.d(paint, "receiver$0");
        l.d(style, "style");
        paint.setStyle(style);
        return paint;
    }

    public static final Paint setMyFakeBoldText(Paint paint, boolean z) {
        l.d(paint, "receiver$0");
        paint.setFakeBoldText(z);
        return paint;
    }
}
