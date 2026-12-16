package f.m.a.a.a;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: CuePainter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c {
    public int A;
    public int B;
    public int C;
    public StaticLayout D;
    public int E;
    public int F;
    public int G;
    public final RectF a = new RectF();
    public final float b;

    /* renamed from: c, reason: collision with root package name */
    public final float f1447c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1448d;

    /* renamed from: e, reason: collision with root package name */
    public final float f1449e;

    /* renamed from: f, reason: collision with root package name */
    public final float f1450f;
    public final float g;
    public final TextPaint h;
    public final Paint i;
    public CharSequence j;
    public Layout.Alignment k;
    public float l;
    public int m;
    public int n;
    public float o;
    public int p;
    public float q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public float x;
    public float y;
    public int z;

    public c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.g = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f1450f = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.b = round;
        this.f1447c = round;
        this.f1448d = round;
        this.f1449e = round;
        TextPaint textPaint = new TextPaint();
        this.h = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.i = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    public void b(b bVar, boolean z, a aVar, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int round;
        int i8;
        CharSequence charSequence = bVar.a;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        if (!z) {
            charSequence = charSequence.toString();
        }
        if (a(this.j, charSequence) && f.m.a.a.b.a.a(this.k, bVar.b) && this.l == bVar.f1443c && this.m == bVar.f1444d && f.m.a.a.b.a.a(Integer.valueOf(this.n), Integer.valueOf(bVar.f1445e)) && this.o == bVar.f1446f && f.m.a.a.b.a.a(Integer.valueOf(this.p), Integer.valueOf(bVar.g)) && this.q == bVar.h && this.r == z && this.s == aVar.a && this.t == aVar.b && this.u == aVar.f1439c && this.w == aVar.f1440d && this.v == aVar.f1441e && f.m.a.a.b.a.a(this.h.getTypeface(), aVar.f1442f) && this.x == f2 && this.y == f3 && this.z == i && this.A == i2 && this.B == i3 && this.C == i4) {
            c(canvas);
            return;
        }
        this.j = charSequence;
        this.k = bVar.b;
        this.l = bVar.f1443c;
        this.m = bVar.f1444d;
        this.n = bVar.f1445e;
        this.o = bVar.f1446f;
        this.p = bVar.g;
        this.q = bVar.h;
        this.r = z;
        this.s = aVar.a;
        this.t = aVar.b;
        this.u = aVar.f1439c;
        this.w = aVar.f1440d;
        this.v = aVar.f1441e;
        this.h.setTypeface(aVar.f1442f);
        this.x = f2;
        this.y = f3;
        this.z = i;
        this.A = i2;
        this.B = i3;
        this.C = i4;
        int i9 = i3 - i;
        int i10 = i4 - i2;
        this.h.setTextSize(f2);
        int i11 = (int) ((0.125f * f2) + 0.5f);
        int i12 = i11 * 2;
        int i13 = i9 - i12;
        float f4 = this.q;
        if (f4 != Float.MIN_VALUE) {
            i13 = (int) (i13 * f4);
        }
        if (i13 <= 0) {
            Log.w("CuePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        Layout.Alignment alignment = this.k;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, this.h, i13, alignment, this.f1450f, this.g, true);
        this.D = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.D.getLineCount();
        int i14 = 0;
        int i15 = 0;
        while (i14 < lineCount) {
            i15 = Math.max((int) Math.ceil(this.D.getLineWidth(i14)), i15);
            i14++;
            height = height;
        }
        int i16 = height;
        if (this.q == Float.MIN_VALUE || i15 >= i13) {
            i13 = i15;
        }
        int i17 = i13 + i12;
        float f5 = this.o;
        if (f5 != Float.MIN_VALUE) {
            int round2 = Math.round(i9 * f5);
            int i18 = this.z;
            int i19 = round2 + i18;
            int i20 = this.p;
            if (i20 == 2) {
                i19 -= i17;
            } else if (i20 == 1) {
                i19 = ((i19 * 2) - i17) / 2;
            }
            i5 = Math.max(i19, i18);
            i6 = Math.min(i17 + i5, this.B);
        } else {
            i5 = (i9 - i17) / 2;
            i6 = i5 + i17;
        }
        float f6 = this.l;
        if (f6 != Float.MIN_VALUE) {
            if (this.m == 0) {
                round = Math.round(i10 * f6);
                i8 = this.A;
            } else {
                int lineBottom = this.D.getLineBottom(0) - this.D.getLineTop(0);
                float f7 = this.l;
                if (f7 >= 0.0f) {
                    round = Math.round(f7 * lineBottom);
                    i8 = this.A;
                } else {
                    round = Math.round(f7 * lineBottom);
                    i8 = this.C;
                }
            }
            i7 = round + i8;
            int i21 = this.n;
            if (i21 == 2) {
                i7 -= i16;
            } else if (i21 == 1) {
                i7 = ((i7 * 2) - i16) / 2;
            }
            int i22 = i7 + i16;
            int i23 = this.C;
            if (i22 > i23) {
                i7 = i23 - i16;
            } else {
                int i24 = this.A;
                if (i7 < i24) {
                    i7 = i24;
                }
            }
        } else {
            i7 = (this.C - i16) - ((int) (i10 * f3));
        }
        this.D = new StaticLayout(charSequence, this.h, i6 - i5, alignment, this.f1450f, this.g, true);
        this.E = i5;
        this.F = i7;
        this.G = i11;
        c(canvas);
    }

    public final void c(Canvas canvas) {
        StaticLayout staticLayout = this.D;
        if (staticLayout == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(this.E, this.F);
        if (Color.alpha(this.u) > 0) {
            this.i.setColor(this.u);
            canvas.drawRect(-this.G, 0.0f, staticLayout.getWidth() + this.G, staticLayout.getHeight(), this.i);
        }
        if (Color.alpha(this.t) > 0) {
            this.i.setColor(this.t);
            float lineTop = staticLayout.getLineTop(0);
            int lineCount = staticLayout.getLineCount();
            int i = 0;
            while (i < lineCount) {
                this.a.left = staticLayout.getLineLeft(i) - this.G;
                this.a.right = staticLayout.getLineRight(i) + this.G;
                RectF rectF = this.a;
                rectF.top = lineTop;
                rectF.bottom = staticLayout.getLineBottom(i);
                RectF rectF2 = this.a;
                float f2 = rectF2.bottom;
                float f3 = this.b;
                canvas.drawRoundRect(rectF2, f3, f3, this.i);
                i++;
                lineTop = f2;
            }
        }
        int i2 = this.w;
        if (i2 == 1) {
            this.h.setStrokeJoin(Paint.Join.ROUND);
            this.h.setStrokeWidth(this.f1447c);
            this.h.setColor(this.v);
            this.h.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout.draw(canvas);
        } else if (i2 == 2) {
            TextPaint textPaint = this.h;
            float f4 = this.f1448d;
            float f5 = this.f1449e;
            textPaint.setShadowLayer(f4, f5, f5, this.v);
        } else if (i2 == 3 || i2 == 4) {
            boolean z = i2 == 3;
            int i3 = z ? -1 : this.v;
            int i4 = z ? this.v : -1;
            float f6 = this.f1448d / 2.0f;
            this.h.setColor(this.s);
            this.h.setStyle(Paint.Style.FILL);
            float f7 = -f6;
            this.h.setShadowLayer(this.f1448d, f7, f7, i3);
            staticLayout.draw(canvas);
            this.h.setShadowLayer(this.f1448d, f6, f6, i4);
        }
        this.h.setColor(this.s);
        this.h.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.h.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(save);
    }
}
