package com.facebook.drawee.d;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import javax.annotation.Nullable;

/* compiled from: RoundedCornersDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m extends g implements j {
    a a;
    final float[] c;
    final Paint d;
    private final RectF e;

    @Nullable
    private RectF f;

    @Nullable
    private Matrix g;
    private final float[] h;
    private boolean i;
    private float j;
    private int k;
    private int l;
    private float m;
    private boolean n;
    private final Path o;
    private final Path p;
    private final RectF q;

    /* compiled from: RoundedCornersDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum a {
        OVERLAY_COLOR,
        CLIPPING;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public m(Drawable drawable) {
        super((Drawable) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(drawable), Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = a.OVERLAY_COLOR;
        this.e = new RectF();
        this.h = new float[8];
        this.c = new float[8];
        this.d = new Paint(1);
        this.i = false;
        this.j = 0.0f;
        this.k = 0;
        this.l = 0;
        this.m = 0.0f;
        this.n = false;
        this.o = new Path();
        this.p = new Path();
        this.q = new RectF();
    }

    @Override // com.facebook.drawee.d.j
    public void a(boolean z) {
        this.i = z;
        b();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.d.j
    public void a(float f) {
        Arrays.fill(this.h, f);
        b();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.d.j
    public void a(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.h, 0.0f);
        } else {
            com.facebook.common.internal.h.a(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.h, 0, 8);
        }
        b();
        invalidateSelf();
    }

    public void a(int i) {
        this.l = i;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.d.j
    public void a(int i, float f) {
        this.k = i;
        this.j = f;
        b();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.d.j
    public void b(float f) {
        this.m = f;
        b();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.d.j
    public void b(boolean z) {
        this.n = z;
        b();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b();
    }

    private void b() {
        float[] fArr;
        this.o.reset();
        this.p.reset();
        this.q.set(getBounds());
        RectF rectF = this.q;
        float f = this.m;
        rectF.inset(f, f);
        this.o.addRect(this.q, Path.Direction.CW);
        if (this.i) {
            this.o.addCircle(this.q.centerX(), this.q.centerY(), Math.min(this.q.width(), this.q.height()) / 2.0f, Path.Direction.CW);
        } else {
            this.o.addRoundRect(this.q, this.h, Path.Direction.CW);
        }
        RectF rectF2 = this.q;
        float f2 = this.m;
        rectF2.inset(-f2, -f2);
        RectF rectF3 = this.q;
        float f3 = this.j;
        rectF3.inset(f3 / 2.0f, f3 / 2.0f);
        if (this.i) {
            this.p.addCircle(this.q.centerX(), this.q.centerY(), Math.min(this.q.width(), this.q.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i = 0;
            while (true) {
                fArr = this.c;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = (this.h[i] + this.m) - (this.j / 2.0f);
                i++;
            }
            this.p.addRoundRect(this.q, fArr, Path.Direction.CW);
        }
        RectF rectF4 = this.q;
        float f4 = this.j;
        rectF4.inset((-f4) / 2.0f, (-f4) / 2.0f);
    }

    /* compiled from: RoundedCornersDrawable.java */
    /* renamed from: com.facebook.drawee.d.m$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            a = iArr;
            try {
                iArr[a.CLIPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[a.OVERLAY_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.e.set(getBounds());
        int i = AnonymousClass1.a[this.a.ordinal()];
        if (i == 1) {
            int save = canvas.save();
            this.o.setFillType(Path.FillType.EVEN_ODD);
            canvas.clipPath(this.o);
            super.draw(canvas);
            canvas.restoreToCount(save);
        } else if (i == 2) {
            if (this.n) {
                RectF rectF = this.f;
                if (rectF == null) {
                    this.f = new RectF(this.e);
                    this.g = new Matrix();
                } else {
                    rectF.set(this.e);
                }
                RectF rectF2 = this.f;
                float f = this.j;
                rectF2.inset(f, f);
                this.g.setRectToRect(this.e, this.f, Matrix.ScaleToFit.FILL);
                int save2 = canvas.save();
                canvas.clipRect(this.e);
                canvas.concat(this.g);
                super.draw(canvas);
                canvas.restoreToCount(save2);
            } else {
                super.draw(canvas);
            }
            this.d.setStyle(Paint.Style.FILL);
            this.d.setColor(this.l);
            this.d.setStrokeWidth(0.0f);
            this.o.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.o, this.d);
            if (this.i) {
                float width = ((this.e.width() - this.e.height()) + this.j) / 2.0f;
                float height = ((this.e.height() - this.e.width()) + this.j) / 2.0f;
                if (width > 0.0f) {
                    canvas.drawRect(this.e.left, this.e.top, this.e.left + width, this.e.bottom, this.d);
                    canvas.drawRect(this.e.right - width, this.e.top, this.e.right, this.e.bottom, this.d);
                }
                if (height > 0.0f) {
                    canvas.drawRect(this.e.left, this.e.top, this.e.right, this.e.top + height, this.d);
                    canvas.drawRect(this.e.left, this.e.bottom - height, this.e.right, this.e.bottom, this.d);
                }
            }
        }
        if (this.k != 0) {
            this.d.setStyle(Paint.Style.STROKE);
            this.d.setColor(this.k);
            this.d.setStrokeWidth(this.j);
            this.o.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.p, this.d);
        }
    }
}
