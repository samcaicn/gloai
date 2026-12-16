package com.lynx.tasm.behavior.ui.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AbsInlineImageSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a extends ReplacementSpan {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private Drawable.Callback k;
    private int i = 0;
    private float j = 0.0f;
    private int g = 0;
    private float h = 0.0f;

    public abstract Drawable a();

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public a(int i, int i2, int[] iArr) {
        this.b = i;
        this.a = i2;
        this.c = iArr[0];
        this.d = iArr[1];
        this.e = iArr[0] + iArr[2];
        this.f = iArr[1] + iArr[3];
    }

    public void a(int i, float f) {
        this.g = i;
        this.h = f;
    }

    public void a(int i) {
        this.i = i;
    }

    public void a(float f) {
        this.j = f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        if (a((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, i2) || a() == null) {
            return;
        }
        Drawable a = a();
        canvas.save();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i7 = this.g;
        if (i7 == 0) {
            i6 = i4 + ((((fontMetricsInt.ascent + fontMetricsInt.descent) - this.a) - this.f) / 2);
        } else if (i7 == 4) {
            i6 = i3;
        } else if (i7 == 6) {
            i6 = (((i5 + i3) - this.a) - this.f) / 2;
        } else if (i7 == 7) {
            i6 = (i5 - this.a) - this.f;
        } else {
            i6 = i4 + a(fontMetricsInt);
        }
        if (this.i != 0) {
            Rect rect = new Rect(Math.round(f), Math.round(i3 + this.j), Math.round(a.getBounds().width() + f), Math.round(i5 + this.j));
            Paint paint2 = new Paint();
            paint2.setStyle(Paint.Style.FILL);
            paint2.setColor(this.i);
            canvas.drawRect(rect, paint2);
        }
        canvas.translate(f + this.c, i6 + this.d + this.j);
        a.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (a((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, i2)) {
            return 0;
        }
        if (fontMetricsInt != null) {
            if (fontMetricsInt.descent == fontMetricsInt.ascent) {
                fontMetricsInt.ascent = paint.getFontMetricsInt().ascent;
                fontMetricsInt.descent = paint.getFontMetricsInt().descent;
            }
            int a = a(fontMetricsInt);
            if (fontMetricsInt.ascent > a) {
                fontMetricsInt.ascent = a;
            }
            int i3 = fontMetricsInt.descent;
            int i4 = this.a;
            int i5 = this.f;
            if (i3 < a + i4 + i5) {
                fontMetricsInt.descent = a + i4 + i5;
            }
            if (fontMetricsInt.top > fontMetricsInt.ascent) {
                fontMetricsInt.top = fontMetricsInt.ascent;
            }
            if (fontMetricsInt.bottom < fontMetricsInt.descent) {
                fontMetricsInt.bottom = fontMetricsInt.descent;
            }
        }
        return this.b + this.e;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000f. Please report as an issue. */
    private int a(Paint.FontMetricsInt fontMetricsInt) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = fontMetricsInt.descent - fontMetricsInt.ascent;
        int i6 = this.a + this.f;
        switch (this.g) {
            case 1:
                return -i6;
            case 2:
                i = fontMetricsInt.descent - i6;
                i2 = (int) (i5 * 0.1f);
                return i - i2;
            case 3:
                i3 = fontMetricsInt.ascent;
                i4 = (int) (i5 * 0.1f);
                return i3 + i4;
            case 4:
            case 5:
                return fontMetricsInt.ascent;
            case 6:
            case 9:
            default:
                i3 = fontMetricsInt.ascent;
                i4 = (i5 - i6) / 2;
                return i3 + i4;
            case 7:
            case 8:
                return fontMetricsInt.descent - i6;
            case 10:
                i = -i6;
                i2 = (int) ((this.h * i5) / 100.0f);
                return i - i2;
        }
    }

    public static void a(Spanned spanned, Drawable.Callback callback) {
        Spanned spanned2 = (Spanned) ZeusTransformUtils.wrapperContextForParams(spanned, Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Drawable.Callback callback2 = (Drawable.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Drawable.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (a aVar : (a[]) spanned2.getSpans(0, spanned2.length(), a.class)) {
            aVar.d();
            aVar.a(callback2);
        }
    }

    public void a(Drawable.Callback callback) {
        this.k = (Drawable.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Drawable.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Drawable.Callback f() {
        return this.k;
    }

    public int g() {
        return this.b;
    }

    public int h() {
        return this.a;
    }

    private boolean a(CharSequence charSequence, int i, int i2) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (ZeusTransformUtils.instanceOf(charSequence2, SpannableStringBuilder.class) || charSequence2.charAt(i) == "I".charAt(0)) ? false : true;
    }
}
