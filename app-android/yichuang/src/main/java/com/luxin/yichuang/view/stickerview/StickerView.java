package com.luxin.yichuang.view.stickerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.luxin.yichuang.R;
import com.meicam.sdk.NvsMakeupEffectInfo;
import f.r.a.q.x.b;
import f.r.a.q.x.c;
import f.r.a.q.x.e;
import f.r.a.q.x.f;
import f.r.a.q.x.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class StickerView extends FrameLayout {
    public a A;
    public long B;
    public int C;
    public boolean a;
    public boolean b;
    public final boolean c;
    public final List<f> d;
    public final List<b> e;

    /* renamed from: f, reason: collision with root package name */
    public final List<b> f247f;
    public final Paint g;
    public final RectF h;
    public final Matrix i;
    public final Matrix j;
    public final float[] k;
    public final float[] l;
    public final float[] m;
    public final PointF n;
    public final float[] o;
    public PointF p;
    public final int q;
    public b r;
    public float s;
    public float t;
    public float u;
    public float v;
    public int w;
    public f x;
    public boolean y;
    public boolean z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(@NonNull f fVar);

        void b(@NonNull f fVar);

        void c(@NonNull f fVar);

        void d(@NonNull f fVar);

        void e(@NonNull f fVar);

        void f(@NonNull f fVar);

        void g();

        void h(@NonNull f fVar);

        void i(@NonNull f fVar);
    }

    public StickerView(Context context) {
        this(context, null);
    }

    public float a(float f2, float f3, float f4, float f5) {
        double d = f2 - f4;
        double d2 = f3 - f5;
        return (float) Math.sqrt((d * d) + (d2 * d2));
    }

    public float b(@Nullable MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getPointerCount() < 2) {
            return 0.0f;
        }
        return a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
    }

    @NonNull
    public PointF c() {
        f fVar = this.x;
        if (fVar == null) {
            this.p.set(0.0f, 0.0f);
            return this.p;
        }
        fVar.j(this.p, this.m, this.o);
        return this.p;
    }

    @NonNull
    public PointF d(@Nullable MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getPointerCount() >= 2) {
            this.p.set((motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f, (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f);
            return this.p;
        }
        this.p.set(0.0f, 0.0f);
        return this.p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        j(canvas);
    }

    public float e(float f2, float f3, float f4, float f5) {
        return (float) Math.toDegrees(Math.atan2(f3 - f5, f2 - f4));
    }

    public float f(@Nullable MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getPointerCount() < 2) {
            return 0.0f;
        }
        return e(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
    }

    public void g() {
        b bVar = new b(ContextCompat.getDrawable(getContext(), R.drawable.sticker_ic_close_white_18dp), 0);
        bVar.C(new c());
        b bVar2 = new b(ContextCompat.getDrawable(getContext(), R.drawable.sticker_ic_scale_white_18dp), 3);
        bVar2.C(new i());
        b bVar3 = new b(ContextCompat.getDrawable(getContext(), R.drawable.sticker_ic_flip_white_18dp), 1);
        bVar3.C(new e());
        this.e.clear();
        this.e.add(bVar);
        this.e.add(bVar2);
        this.e.add(bVar3);
        this.f247f.clear();
        this.f247f.add(bVar);
        this.f247f.add(bVar2);
        this.f247f.add(bVar3);
    }

    @Nullable
    public f getCurrentSticker() {
        return this.x;
    }

    public int getMinClickDelayTime() {
        return this.C;
    }

    @Nullable
    public a getOnStickerOperationListener() {
        return this.A;
    }

    public int getStickerCount() {
        return this.d.size();
    }

    public void h(@NonNull b bVar, float f2, float f3, float f4) {
        bVar.D(f2);
        bVar.E(f3);
        bVar.l().reset();
        bVar.l().postRotate(f4, bVar.q() / 2, bVar.i() / 2);
        bVar.l().postTranslate(f2 - (bVar.q() / 2), f3 - (bVar.i() / 2));
    }

    public void i(@NonNull f fVar) {
        int width = getWidth();
        int height = getHeight();
        fVar.j(this.n, this.m, this.o);
        PointF pointF = this.n;
        float f2 = pointF.x;
        float f3 = f2 < 0.0f ? -f2 : 0.0f;
        float f4 = width;
        if (f2 > f4) {
            f3 = f4 - f2;
        }
        float f5 = pointF.y;
        float f6 = f5 < 0.0f ? -f5 : 0.0f;
        float f7 = height;
        if (f5 > f7) {
            f6 = f7 - f5;
        }
        fVar.l().postTranslate(f3, f6);
    }

    public void j(Canvas canvas) {
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            f fVar = this.d.get(i2);
            if (fVar != null) {
                fVar.e(canvas);
            }
        }
        f fVar2 = this.x;
        if (fVar2 == null || this.y) {
            return;
        }
        if (this.b || this.a) {
            o(fVar2, this.k);
            float[] fArr = this.k;
            float f6 = fArr[0];
            int i3 = 1;
            float f7 = fArr[1];
            int i4 = 2;
            float f8 = fArr[2];
            float f9 = fArr[3];
            float f10 = fArr[4];
            float f11 = fArr[5];
            float f12 = fArr[6];
            float f13 = fArr[7];
            if (this.b) {
                f2 = f13;
                f3 = f12;
                f4 = f11;
                f5 = f10;
                i = 4;
                canvas.drawLine(f6, f7, f8, f9, this.g);
                canvas.drawLine(f6, f7, f5, f4, this.g);
                canvas.drawLine(f8, f9, f3, f2, this.g);
                canvas.drawLine(f3, f2, f5, f4, this.g);
            } else {
                f2 = f13;
                f3 = f12;
                f4 = f11;
                f5 = f10;
                i = 4;
            }
            if (this.a) {
                float f14 = f2;
                float f15 = f3;
                float f16 = f4;
                float f17 = f5;
                float e = e(f15, f14, f17, f16);
                if (this.x.r()) {
                    int i5 = 0;
                    while (i5 < this.e.size()) {
                        b bVar = this.e.get(i5);
                        int z = bVar.z();
                        if (z == 0) {
                            h(bVar, f6, f7, e);
                        } else if (z == 1) {
                            h(bVar, f8, f9, e);
                        } else if (z == i4) {
                            h(bVar, f17, f16, e);
                        } else if (z == 3) {
                            h(bVar, f15, f14, e);
                        }
                        bVar.x(canvas, this.g);
                        i5++;
                        i4 = 2;
                    }
                    return;
                }
                int i6 = 0;
                while (i6 < this.f247f.size()) {
                    b bVar2 = this.f247f.get(i6);
                    int z2 = bVar2.z();
                    if (z2 == 0) {
                        h(bVar2, f6, f7, e);
                    } else if (z2 == i3) {
                        h(bVar2, f8, f9, e);
                    } else if (z2 == 2) {
                        h(bVar2, f17, f16, e);
                    } else if (z2 == 3) {
                        h(bVar2, f15, f14, e);
                    } else if (z2 == i) {
                        h(bVar2, f15, (f9 + f14) / 2.0f, e);
                    }
                    bVar2.x(canvas, this.g);
                    i6++;
                    i3 = 1;
                }
            }
        }
    }

    @Nullable
    public b k() {
        f fVar = this.x;
        if (fVar == null) {
            return null;
        }
        if (fVar.r()) {
            for (b bVar : this.e) {
                float A = bVar.A() - this.s;
                float B = bVar.B() - this.t;
                if ((A * A) + (B * B) <= Math.pow(bVar.y() + bVar.y(), 2.0d)) {
                    return bVar;
                }
            }
            return null;
        }
        for (b bVar2 : this.f247f) {
            float A2 = bVar2.A() - this.s;
            float B2 = bVar2.B() - this.t;
            if ((A2 * A2) + (B2 * B2) <= Math.pow(bVar2.y() + bVar2.y(), 2.0d)) {
                return bVar2;
            }
        }
        return null;
    }

    @Nullable
    public f l() {
        for (int size = this.d.size() - 1; size >= 0; size--) {
            if (q(this.d.get(size), this.s, this.t)) {
                return this.d.get(size);
            }
        }
        return null;
    }

    public void m(@Nullable f fVar, int i) {
        if (fVar != null) {
            fVar.g(this.p);
            if ((i & 1) > 0) {
                Matrix l = fVar.l();
                PointF pointF = this.p;
                l.preScale(-1.0f, 1.0f, pointF.x, pointF.y);
                fVar.u(!fVar.s());
            }
            if ((i & 2) > 0) {
                Matrix l2 = fVar.l();
                PointF pointF2 = this.p;
                l2.preScale(1.0f, -1.0f, pointF2.x, pointF2.y);
                fVar.v(!fVar.t());
            }
            a aVar = this.A;
            if (aVar != null) {
                aVar.a(fVar);
            }
            invalidate();
        }
    }

    public void n(int i) {
        m(this.x, i);
    }

    public void o(@Nullable f fVar, @NonNull float[] fArr) {
        if (fVar == null) {
            Arrays.fill(fArr, 0.0f);
        } else {
            fVar.f(this.l);
            fVar.k(fArr, this.l);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.y) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.s = motionEvent.getX();
        this.t = motionEvent.getY();
        return (k() == null && l() == null) ? false : true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            RectF rectF = this.h;
            rectF.left = i;
            rectF.top = i2;
            rectF.right = i3;
            rectF.bottom = i4;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        f fVar;
        a aVar;
        if (this.y) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction() & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (action != 0) {
            if (action == 1) {
                s(motionEvent);
            } else if (action == 2) {
                p(motionEvent);
                invalidate();
            } else if (action == 5) {
                this.u = b(motionEvent);
                this.v = f(motionEvent);
                this.p = d(motionEvent);
                f fVar2 = this.x;
                if (fVar2 != null && q(fVar2, motionEvent.getX(1), motionEvent.getY(1)) && k() == null) {
                    this.w = 2;
                }
            } else if (action == 6) {
                if (this.w == 2 && (fVar = this.x) != null && (aVar = this.A) != null) {
                    aVar.h(fVar);
                }
                this.w = 0;
            }
        } else if (!r(motionEvent)) {
            return false;
        }
        return true;
    }

    public void p(@NonNull MotionEvent motionEvent) {
        b bVar;
        int i = this.w;
        if (i == 1) {
            if (this.x != null) {
                this.j.set(this.i);
                this.j.postTranslate(motionEvent.getX() - this.s, motionEvent.getY() - this.t);
                this.x.w(this.j);
                if (this.z) {
                    i(this.x);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            if (i != 3 || this.x == null || (bVar = this.r) == null) {
                return;
            }
            bVar.a(this, motionEvent);
            return;
        }
        if (this.x != null) {
            float b = b(motionEvent);
            float f2 = f(motionEvent);
            this.j.set(this.i);
            Matrix matrix = this.j;
            float f3 = this.u;
            float f4 = b / f3;
            float f5 = b / f3;
            PointF pointF = this.p;
            matrix.postScale(f4, f5, pointF.x, pointF.y);
            Matrix matrix2 = this.j;
            float f6 = f2 - this.v;
            PointF pointF2 = this.p;
            matrix2.postRotate(f6, pointF2.x, pointF2.y);
            if (this.x.q() * this.x.n(this.j) < this.x.p()) {
                return;
            }
            this.x.w(this.j);
        }
    }

    public boolean q(@NonNull f fVar, float f2, float f3) {
        float[] fArr = this.o;
        fArr[0] = f2;
        fArr[1] = f3;
        return fVar.d(fArr);
    }

    public boolean r(@NonNull MotionEvent motionEvent) {
        this.w = 1;
        this.s = motionEvent.getX();
        this.t = motionEvent.getY();
        PointF c = c();
        this.p = c;
        this.u = a(c.x, c.y, this.s, this.t);
        PointF pointF = this.p;
        this.v = e(pointF.x, pointF.y, this.s, this.t);
        b k = k();
        this.r = k;
        if (k != null) {
            this.w = 3;
            k.c(this, motionEvent);
        } else {
            this.x = l();
        }
        f fVar = this.x;
        if (fVar != null) {
            this.i.set(fVar.l());
            if (this.c) {
                this.d.remove(this.x);
                this.d.add(this.x);
            }
            a aVar = this.A;
            if (aVar != null) {
                aVar.i(this.x);
            }
        }
        if (this.r == null && this.x == null) {
            a aVar2 = this.A;
            if (aVar2 == null) {
                return false;
            }
            aVar2.g();
            return false;
        }
        invalidate();
        return true;
    }

    public void s(@NonNull MotionEvent motionEvent) {
        f fVar;
        a aVar;
        f fVar2;
        a aVar2;
        b bVar;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.w == 3 && (bVar = this.r) != null && this.x != null) {
            bVar.b(this, motionEvent);
        }
        if (this.w == 1 && Math.abs(motionEvent.getX() - this.s) < this.q && Math.abs(motionEvent.getY() - this.t) < this.q && (fVar2 = this.x) != null) {
            this.w = 4;
            a aVar3 = this.A;
            if (aVar3 != null) {
                aVar3.e(fVar2);
            }
            if (uptimeMillis - this.B < this.C && (aVar2 = this.A) != null) {
                aVar2.b(this.x);
            }
        }
        if (this.w == 1 && (fVar = this.x) != null && (aVar = this.A) != null) {
            aVar.f(fVar);
        }
        this.w = 0;
        this.B = uptimeMillis;
    }

    public void setDrawableStickerIcons(@NonNull List<b> list) {
        this.e.clear();
        this.e.addAll(list);
        invalidate();
    }

    public void setScreenWidthAndHeight(int i, int i2) {
    }

    public void setShowBorder(boolean z) {
        this.b = z;
        invalidate();
    }

    public void setShowIcons(boolean z) {
        this.a = z;
        invalidate();
    }

    public void setTextStickerIcons(@NonNull List<b> list) {
        this.f247f.clear();
        this.f247f.addAll(list);
        invalidate();
    }

    public boolean t(@Nullable f fVar) {
        if (this.d.contains(fVar)) {
            this.d.remove(fVar);
            a aVar = this.A;
            if (aVar != null) {
                aVar.c(fVar);
            }
            if (this.x == fVar) {
                this.x = null;
            }
            invalidate();
            return true;
        }
        Log.d("StickerView", "remove: the sticker is not in this StickerView");
        return false;
    }

    public boolean u() {
        return t(this.x);
    }

    public void v(@NonNull MotionEvent motionEvent) {
        w(this.x, motionEvent);
    }

    public void w(@Nullable f fVar, @NonNull MotionEvent motionEvent) {
        if (fVar != null) {
            PointF pointF = this.p;
            float a2 = a(pointF.x, pointF.y, motionEvent.getX(), motionEvent.getY());
            PointF pointF2 = this.p;
            float e = e(pointF2.x, pointF2.y, motionEvent.getX(), motionEvent.getY());
            this.j.set(this.i);
            Matrix matrix = this.j;
            float f2 = this.u;
            float f3 = a2 / f2;
            float f4 = a2 / f2;
            PointF pointF3 = this.p;
            matrix.postScale(f3, f4, pointF3.x, pointF3.y);
            Matrix matrix2 = this.j;
            float f5 = e - this.v;
            PointF pointF4 = this.p;
            matrix2.postRotate(f5, pointF4.x, pointF4.y);
            if (fVar.q() * fVar.n(this.j) < fVar.p()) {
                return;
            }
            this.x.w(this.j);
        }
    }

    public StickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new ArrayList();
        this.e = new ArrayList(4);
        this.f247f = new ArrayList(4);
        Paint paint = new Paint();
        this.g = paint;
        this.h = new RectF();
        new Matrix();
        this.i = new Matrix();
        this.j = new Matrix();
        this.k = new float[8];
        this.l = new float[8];
        this.m = new float[2];
        this.n = new PointF();
        this.o = new float[2];
        this.p = new PointF();
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = 0;
        this.B = 0L;
        this.C = 200;
        this.q = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray typedArray = null;
        try {
            typedArray = context.obtainStyledAttributes(attributeSet, R.styleable.StickerView);
            this.a = typedArray.getBoolean(4, true);
            this.b = typedArray.getBoolean(3, true);
            this.c = typedArray.getBoolean(2, false);
            paint.setAntiAlias(true);
            paint.setColor(typedArray.getColor(1, -1));
            paint.setAlpha(typedArray.getInteger(0, 128));
            paint.setStrokeWidth(3.0f);
            g();
        } finally {
            if (typedArray != null) {
                typedArray.recycle();
            }
        }
    }
}
