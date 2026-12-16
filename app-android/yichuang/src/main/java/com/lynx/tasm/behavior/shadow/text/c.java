package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Spannable;
import android.text.style.ReplacementSpan;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CustomBaselineShiftSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends ReplacementSpan {
    final int a;
    final int b;
    final float c;
    private final int d;

    public c(int i, int i2, int i3, float f) {
        this.a = i;
        this.b = i2;
        this.d = i3;
        this.c = f;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        paint.getFontMetricsInt();
        return Math.round(paint.measureText(charSequence2, i, i2));
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        float f2;
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        if (ZeusTransformUtils.instanceOf(charSequence2, Spannable.class)) {
            a(canvas, (Spannable) ZeusTransformUtils.preCheckCast(charSequence2, Spannable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, i2, f, i3, i4, i5, paint);
        }
        int i7 = this.d;
        if (i7 == 0) {
            i6 = -Math.round(fontMetrics.top);
        } else if (i7 == 2) {
            i6 = i5 - Math.round(fontMetrics.leading);
        } else if (i7 == 1) {
            i6 = (int) (i3 + Math.round(Math.abs(fontMetrics.ascent)) + (((i5 - i3) - (fontMetrics.descent - fontMetrics.ascent)) / 2.0f));
            if (fontMetrics.leading == 0.0f) {
                f2 = i6 + ((fontMetrics.descent / 2.0f) - paint.getStrokeMiter());
                i6 = (int) f2;
            }
        } else if (i7 == 3) {
            f2 = i4 + this.c;
            i6 = (int) f2;
        } else {
            i6 = i4;
        }
        canvas.drawText(charSequence2, i, i2, f, i6, paint);
    }

    private void a(Canvas canvas, Spannable spannable, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b[] bVarArr = (b[]) spannable2.getSpans(i, i2, b.class);
        if (bVarArr == null || bVarArr.length == 0) {
            return;
        }
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(bVarArr[0].getBackgroundColor());
        Rect rect = new Rect(Math.round(f), i3, Math.round(f + paint.measureText(spannable2, i, i2)), i5);
        rect.offset(0, Math.round(this.c));
        canvas.drawRect(rect, paint2);
    }
}
