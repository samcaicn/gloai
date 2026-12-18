package com.theartofdev.edmodo.cropper;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.theartofdev.edmodo.cropper.CropImageView;
import glide.y_.a.a.e;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CropOverlayView extends View {
    public final Rect A;
    public boolean B;
    public Integer C;
    public ScaleGestureDetector a;
    public boolean b;
    public final e c;
    public b d;
    public final RectF e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f319f;
    public Paint g;
    public Paint h;
    public Paint i;
    public Path j;
    public final float[] k;
    public final RectF l;
    public int m;
    public int n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public CropWindowMoveHandler t;
    public boolean u;
    public int v;
    public int w;
    public float x;
    public CropImageView.Guidelines y;
    public CropImageView.CropShape z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        @TargetApi(11)
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            RectF h = CropOverlayView.this.c.h();
            float focusX = scaleGestureDetector.getFocusX();
            float focusY = scaleGestureDetector.getFocusY();
            float currentSpanY = scaleGestureDetector.getCurrentSpanY() / 2.0f;
            float currentSpanX = scaleGestureDetector.getCurrentSpanX() / 2.0f;
            float f2 = focusY - currentSpanY;
            float f3 = focusX - currentSpanX;
            float f4 = focusX + currentSpanX;
            float f5 = focusY + currentSpanY;
            if (f3 >= f4 || f2 > f5 || f3 < 0.0f || f4 > CropOverlayView.this.c.c() || f2 < 0.0f || f5 > CropOverlayView.this.c.b()) {
                return true;
            }
            h.set(f3, f2, f4, f5);
            CropOverlayView.this.c.t(h);
            CropOverlayView.this.invalidate();
            return true;
        }
    }

    public CropOverlayView(Context context) {
        this(context, null);
    }

    public static Paint j(int i) {
        Paint paint = new Paint();
        paint.setColor(i);
        return paint;
    }

    public static Paint k(float f2, int i) {
        if (f2 <= 0.0f) {
            return null;
        }
        Paint paint = new Paint();
        paint.setColor(i);
        paint.setStrokeWidth(f2);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        return paint;
    }

    public final boolean b(RectF rectF) {
        float u = glide.y_.a.a.c.u(this.k);
        float w = glide.y_.a.a.c.w(this.k);
        float v = glide.y_.a.a.c.v(this.k);
        float p = glide.y_.a.a.c.p(this.k);
        if (!n()) {
            this.l.set(u, w, v, p);
            return false;
        }
        float[] fArr = this.k;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[4];
        float f5 = fArr[5];
        float f6 = fArr[6];
        float f7 = fArr[7];
        if (fArr[7] < fArr[1]) {
            if (fArr[1] < fArr[3]) {
                f2 = fArr[6];
                f3 = fArr[7];
                f4 = fArr[2];
                f5 = fArr[3];
                f6 = fArr[4];
                f7 = fArr[5];
            } else {
                f2 = fArr[4];
                f3 = fArr[5];
                f4 = fArr[0];
                f5 = fArr[1];
                f6 = fArr[2];
                f7 = fArr[3];
            }
        } else if (fArr[1] > fArr[3]) {
            f2 = fArr[2];
            f3 = fArr[3];
            f4 = fArr[6];
            f5 = fArr[7];
            f6 = fArr[0];
            f7 = fArr[1];
        }
        float f8 = (f7 - f3) / (f6 - f2);
        float f9 = (-1.0f) / f8;
        float f10 = f3 - (f8 * f2);
        float f11 = f3 - (f2 * f9);
        float f12 = f5 - (f8 * f4);
        float f13 = f5 - (f4 * f9);
        float centerY = rectF.centerY() - rectF.top;
        float centerX = rectF.centerX();
        float f14 = rectF.left;
        float f15 = centerY / (centerX - f14);
        float f16 = -f15;
        float f17 = rectF.top;
        float f18 = f17 - (f14 * f15);
        float f19 = rectF.right;
        float f20 = f17 - (f16 * f19);
        float f21 = f8 - f15;
        float f22 = (f18 - f10) / f21;
        float max = Math.max(u, f22 < f19 ? f22 : u);
        float f23 = (f18 - f11) / (f9 - f15);
        if (f23 >= rectF.right) {
            f23 = max;
        }
        float max2 = Math.max(max, f23);
        float f24 = f9 - f16;
        float f25 = (f20 - f13) / f24;
        if (f25 >= rectF.right) {
            f25 = max2;
        }
        float max3 = Math.max(max2, f25);
        float f26 = (f20 - f11) / f24;
        if (f26 <= rectF.left) {
            f26 = v;
        }
        float min = Math.min(v, f26);
        float f27 = (f20 - f12) / (f8 - f16);
        if (f27 <= rectF.left) {
            f27 = min;
        }
        float min2 = Math.min(min, f27);
        float f28 = (f18 - f12) / f21;
        if (f28 <= rectF.left) {
            f28 = min2;
        }
        float min3 = Math.min(min2, f28);
        float max4 = Math.max(w, Math.max((f8 * max3) + f10, (f9 * min3) + f11));
        float min4 = Math.min(p, Math.min((f9 * max3) + f13, (f8 * min3) + f12));
        RectF rectF2 = this.l;
        rectF2.left = max3;
        rectF2.top = max4;
        rectF2.right = min3;
        rectF2.bottom = min4;
        return true;
    }

    public final void c(boolean z) {
        try {
            b bVar = this.d;
            if (bVar != null) {
                bVar.a(z);
            }
        } catch (Exception e) {
            Log.e("AIC", "Exception in crop window changed", e);
        }
    }

    public final void d(Canvas canvas) {
        int i = Build.VERSION.SDK_INT;
        RectF h = this.c.h();
        float max = Math.max(glide.y_.a.a.c.u(this.k), 0.0f);
        float max2 = Math.max(glide.y_.a.a.c.w(this.k), 0.0f);
        float min = Math.min(glide.y_.a.a.c.v(this.k), getWidth());
        float min2 = Math.min(glide.y_.a.a.c.p(this.k), getHeight());
        if (this.z == CropImageView.CropShape.RECTANGLE) {
            if (n() && i > 17) {
                this.j.reset();
                Path path = this.j;
                float[] fArr = this.k;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.j;
                float[] fArr2 = this.k;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.j;
                float[] fArr3 = this.k;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.j;
                float[] fArr4 = this.k;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.j.close();
                canvas.save();
                if (i >= 26) {
                    canvas.clipOutPath(this.j);
                } else {
                    canvas.clipPath(this.j, Region.Op.INTERSECT);
                }
                canvas.clipRect(h, Region.Op.XOR);
                canvas.drawRect(max, max2, min, min2, this.i);
                canvas.restore();
                return;
            }
            canvas.drawRect(max, max2, min, h.top, this.i);
            canvas.drawRect(max, h.bottom, min, min2, this.i);
            canvas.drawRect(max, h.top, h.left, h.bottom, this.i);
            canvas.drawRect(h.right, h.top, min, h.bottom, this.i);
            return;
        }
        this.j.reset();
        if (i <= 17 && this.z == CropImageView.CropShape.OVAL) {
            this.e.set(h.left + 2.0f, h.top + 2.0f, h.right - 2.0f, h.bottom - 2.0f);
        } else {
            this.e.set(h.left, h.top, h.right, h.bottom);
        }
        this.j.addOval(this.e, Path.Direction.CW);
        canvas.save();
        if (i >= 26) {
            canvas.clipOutPath(this.j);
        } else {
            canvas.clipPath(this.j, Region.Op.XOR);
        }
        canvas.drawRect(max, max2, min, min2, this.i);
        canvas.restore();
    }

    public final void e(Canvas canvas) {
        Paint paint = this.f319f;
        if (paint != null) {
            float strokeWidth = paint.getStrokeWidth();
            RectF h = this.c.h();
            float f2 = strokeWidth / 2.0f;
            h.inset(f2, f2);
            if (this.z == CropImageView.CropShape.RECTANGLE) {
                canvas.drawRect(h, this.f319f);
            } else {
                canvas.drawOval(h, this.f319f);
            }
        }
    }

    public final void f(Canvas canvas) {
        if (this.g != null) {
            Paint paint = this.f319f;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            float strokeWidth2 = this.g.getStrokeWidth();
            float f2 = strokeWidth2 / 2.0f;
            CropImageView.CropShape cropShape = this.z;
            CropImageView.CropShape cropShape2 = CropImageView.CropShape.RECTANGLE;
            RectF h = this.c.h();
            h.inset(f2, f2);
            float f3 = (strokeWidth2 - strokeWidth) / 2.0f;
            float f4 = f2 + f3;
            float f5 = h.left;
            float f6 = h.top;
            canvas.drawLine(f5 - f3, f6 - f4, f5 - f3, f6 + this.p, this.g);
            float f7 = h.left;
            float f8 = h.top;
            canvas.drawLine(f7 - f4, f8 - f3, f7 + this.p, f8 - f3, this.g);
            float f9 = h.right;
            float f10 = h.top;
            canvas.drawLine(f9 + f3, f10 - f4, f9 + f3, f10 + this.p, this.g);
            float f11 = h.right;
            float f12 = h.top;
            canvas.drawLine(f11 + f4, f12 - f3, f11 - this.p, f12 - f3, this.g);
            float f13 = h.left;
            float f14 = h.bottom;
            canvas.drawLine(f13 - f3, f14 + f4, f13 - f3, f14 - this.p, this.g);
            float f15 = h.left;
            float f16 = h.bottom;
            canvas.drawLine(f15 - f4, f16 + f3, f15 + this.p, f16 + f3, this.g);
            float f17 = h.right;
            float f18 = h.bottom;
            canvas.drawLine(f17 + f3, f18 + f4, f17 + f3, f18 - this.p, this.g);
            float f19 = h.right;
            float f20 = h.bottom;
            canvas.drawLine(f19 + f4, f20 + f3, f19 - this.p, f20 + f3, this.g);
        }
    }

    public final void g(Canvas canvas) {
        if (this.h != null) {
            Paint paint = this.f319f;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            RectF h = this.c.h();
            h.inset(strokeWidth, strokeWidth);
            float width = h.width() / 3.0f;
            float height = h.height() / 3.0f;
            if (this.z == CropImageView.CropShape.OVAL) {
                float width2 = (h.width() / 2.0f) - strokeWidth;
                float height2 = (h.height() / 2.0f) - strokeWidth;
                float f2 = h.left + width;
                float f3 = h.right - width;
                float sin = (float) (height2 * Math.sin(Math.acos((width2 - width) / width2)));
                canvas.drawLine(f2, (h.top + height2) - sin, f2, (h.bottom - height2) + sin, this.h);
                canvas.drawLine(f3, (h.top + height2) - sin, f3, (h.bottom - height2) + sin, this.h);
                float f4 = h.top + height;
                float f5 = h.bottom - height;
                float cos = (float) (width2 * Math.cos(Math.asin((height2 - height) / height2)));
                canvas.drawLine((h.left + width2) - cos, f4, (h.right - width2) + cos, f4, this.h);
                canvas.drawLine((h.left + width2) - cos, f5, (h.right - width2) + cos, f5, this.h);
                return;
            }
            float f6 = h.left + width;
            float f7 = h.right - width;
            canvas.drawLine(f6, h.top, f6, h.bottom, this.h);
            canvas.drawLine(f7, h.top, f7, h.bottom, this.h);
            float f8 = h.top + height;
            float f9 = h.bottom - height;
            canvas.drawLine(h.left, f8, h.right, f8, this.h);
            canvas.drawLine(h.left, f9, h.right, f9, this.h);
        }
    }

    public int getAspectRatioX() {
        return this.v;
    }

    public int getAspectRatioY() {
        return this.w;
    }

    public CropImageView.CropShape getCropShape() {
        return this.z;
    }

    public RectF getCropWindowRect() {
        return this.c.h();
    }

    public CropImageView.Guidelines getGuidelines() {
        return this.y;
    }

    public Rect getInitialCropWindowRect() {
        return this.A;
    }

    public final void h(RectF rectF) {
        if (rectF.width() < this.c.e()) {
            float e = (this.c.e() - rectF.width()) / 2.0f;
            rectF.left -= e;
            rectF.right += e;
        }
        if (rectF.height() < this.c.d()) {
            float d = (this.c.d() - rectF.height()) / 2.0f;
            rectF.top -= d;
            rectF.bottom += d;
        }
        if (rectF.width() > this.c.c()) {
            float width = (rectF.width() - this.c.c()) / 2.0f;
            rectF.left += width;
            rectF.right -= width;
        }
        if (rectF.height() > this.c.b()) {
            float height = (rectF.height() - this.c.b()) / 2.0f;
            rectF.top += height;
            rectF.bottom -= height;
        }
        b(rectF);
        if (this.l.width() > 0.0f && this.l.height() > 0.0f) {
            float max = Math.max(this.l.left, 0.0f);
            float max2 = Math.max(this.l.top, 0.0f);
            float min = Math.min(this.l.right, getWidth());
            float min2 = Math.min(this.l.bottom, getHeight());
            if (rectF.left < max) {
                rectF.left = max;
            }
            if (rectF.top < max2) {
                rectF.top = max2;
            }
            if (rectF.right > min) {
                rectF.right = min;
            }
            if (rectF.bottom > min2) {
                rectF.bottom = min2;
            }
        }
        if (!this.u || Math.abs(rectF.width() - (rectF.height() * this.x)) <= 0.1d) {
            return;
        }
        if (rectF.width() > rectF.height() * this.x) {
            float abs = Math.abs((rectF.height() * this.x) - rectF.width()) / 2.0f;
            rectF.left += abs;
            rectF.right -= abs;
        } else {
            float abs2 = Math.abs((rectF.width() / this.x) - rectF.height()) / 2.0f;
            rectF.top += abs2;
            rectF.bottom -= abs2;
        }
    }

    public void i() {
        RectF cropWindowRect = getCropWindowRect();
        h(cropWindowRect);
        this.c.t(cropWindowRect);
    }

    public final void l() {
        float max = Math.max(glide.y_.a.a.c.u(this.k), 0.0f);
        float max2 = Math.max(glide.y_.a.a.c.w(this.k), 0.0f);
        float min = Math.min(glide.y_.a.a.c.v(this.k), getWidth());
        float min2 = Math.min(glide.y_.a.a.c.p(this.k), getHeight());
        if (min <= max || min2 <= max2) {
            return;
        }
        RectF rectF = new RectF();
        this.B = true;
        float f2 = this.q;
        float f3 = min - max;
        float f4 = f2 * f3;
        float f5 = min2 - max2;
        float f6 = f2 * f5;
        if (this.A.width() > 0 && this.A.height() > 0) {
            rectF.left = (this.A.left / this.c.k()) + max;
            rectF.top = (this.A.top / this.c.j()) + max2;
            rectF.right = rectF.left + (this.A.width() / this.c.k());
            rectF.bottom = rectF.top + (this.A.height() / this.c.j());
            rectF.left = Math.max(max, rectF.left);
            rectF.top = Math.max(max2, rectF.top);
            rectF.right = Math.min(min, rectF.right);
            rectF.bottom = Math.min(min2, rectF.bottom);
        } else if (!this.u || min <= max || min2 <= max2) {
            rectF.left = max + f4;
            rectF.top = max2 + f6;
            rectF.right = min - f4;
            rectF.bottom = min2 - f6;
        } else if (f3 / f5 > this.x) {
            rectF.top = max2 + f6;
            rectF.bottom = min2 - f6;
            float width = getWidth() / 2.0f;
            this.x = this.v / this.w;
            float max3 = Math.max(this.c.e(), rectF.height() * this.x) / 2.0f;
            rectF.left = width - max3;
            rectF.right = width + max3;
        } else {
            rectF.left = max + f4;
            rectF.right = min - f4;
            float height = getHeight() / 2.0f;
            float max4 = Math.max(this.c.d(), rectF.width() / this.x) / 2.0f;
            rectF.top = height - max4;
            rectF.bottom = height + max4;
        }
        h(rectF);
        this.c.t(rectF);
    }

    public boolean m() {
        return this.u;
    }

    public final boolean n() {
        float[] fArr = this.k;
        return (fArr[0] == fArr[6] || fArr[1] == fArr[7]) ? false : true;
    }

    public final void o(float f2, float f3) {
        CropWindowMoveHandler f4 = this.c.f(f2, f3, this.r, this.z);
        this.t = f4;
        if (f4 != null) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
        if (this.c.u()) {
            CropImageView.Guidelines guidelines = this.y;
            if (guidelines == CropImageView.Guidelines.ON) {
                g(canvas);
            } else if (guidelines == CropImageView.Guidelines.ON_TOUCH && this.t != null) {
                g(canvas);
            }
        }
        e(canvas);
        f(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.b) {
            this.a.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    p(motionEvent.getX(), motionEvent.getY());
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
                if (action != 3) {
                    return false;
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
            q();
            return true;
        }
        o(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    public final void p(float f2, float f3) {
        if (this.t != null) {
            float f4 = this.s;
            RectF h = this.c.h();
            this.t.m(h, f2, f3, this.l, this.m, this.n, b(h) ? 0.0f : f4, this.u, this.x);
            this.c.t(h);
            c(true);
            invalidate();
        }
    }

    public final void q() {
        if (this.t != null) {
            this.t = null;
            c(false);
            invalidate();
        }
    }

    public void r() {
        if (this.B) {
            setCropWindowRect(glide.y_.a.a.c.b);
            l();
            invalidate();
        }
    }

    public boolean s(boolean z) {
        if (this.b == z) {
            return false;
        }
        this.b = z;
        if (!z || this.a != null) {
            return true;
        }
        this.a = new ScaleGestureDetector(getContext(), new c());
        return true;
    }

    public void setAspectRatioX(int i) {
        if (i > 0) {
            if (this.v != i) {
                this.v = i;
                this.x = i / this.w;
                if (this.B) {
                    l();
                    invalidate();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
    }

    public void setAspectRatioY(int i) {
        if (i > 0) {
            if (this.w != i) {
                this.w = i;
                this.x = this.v / i;
                if (this.B) {
                    l();
                    invalidate();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
    }

    public void setBounds(float[] fArr, int i, int i2) {
        if (fArr == null || !Arrays.equals(this.k, fArr)) {
            if (fArr == null) {
                Arrays.fill(this.k, 0.0f);
            } else {
                System.arraycopy(fArr, 0, this.k, 0, fArr.length);
            }
            this.m = i;
            this.n = i2;
            RectF h = this.c.h();
            if (h.width() == 0.0f || h.height() == 0.0f) {
                l();
            }
        }
    }

    public void setCropShape(CropImageView.CropShape cropShape) {
        if (this.z != cropShape) {
            this.z = cropShape;
            if (Build.VERSION.SDK_INT <= 17) {
                if (cropShape == CropImageView.CropShape.OVAL) {
                    Integer valueOf = Integer.valueOf(getLayerType());
                    this.C = valueOf;
                    if (valueOf.intValue() != 1) {
                        setLayerType(1, null);
                    } else {
                        this.C = null;
                    }
                } else {
                    Integer num = this.C;
                    if (num != null) {
                        setLayerType(num.intValue(), null);
                        this.C = null;
                    }
                }
            }
            invalidate();
        }
    }

    public void setCropWindowChangeListener(b bVar) {
        this.d = bVar;
    }

    public void setCropWindowLimits(float f2, float f3, float f4, float f5) {
        this.c.p(f2, f3, f4, f5);
    }

    public void setCropWindowRect(RectF rectF) {
        this.c.t(rectF);
    }

    public void setFixedAspectRatio(boolean z) {
        if (this.u != z) {
            this.u = z;
            if (this.B) {
                l();
                invalidate();
            }
        }
    }

    public void setGuidelines(CropImageView.Guidelines guidelines) {
        if (this.y != guidelines) {
            this.y = guidelines;
            if (this.B) {
                invalidate();
            }
        }
    }

    public void setInitialAttributeValues(CropImageOptions cropImageOptions) {
        this.c.q(cropImageOptions);
        setCropShape(cropImageOptions.a);
        setSnapRadius(cropImageOptions.b);
        setGuidelines(cropImageOptions.d);
        setFixedAspectRatio(cropImageOptions.l);
        setAspectRatioX(cropImageOptions.m);
        setAspectRatioY(cropImageOptions.n);
        s(cropImageOptions.i);
        this.r = cropImageOptions.c;
        this.q = cropImageOptions.k;
        this.f319f = k(cropImageOptions.o, cropImageOptions.p);
        this.o = cropImageOptions.r;
        this.p = cropImageOptions.s;
        this.g = k(cropImageOptions.q, cropImageOptions.t);
        this.h = k(cropImageOptions.u, cropImageOptions.v);
        this.i = j(cropImageOptions.w);
    }

    public void setInitialCropWindowRect(Rect rect) {
        Rect rect2 = this.A;
        if (rect == null) {
            rect = glide.y_.a.a.c.a;
        }
        rect2.set(rect);
        if (this.B) {
            l();
            invalidate();
            c(false);
        }
    }

    public void setMaxCropResultSize(int i, int i2) {
        this.c.r(i, i2);
    }

    public void setMinCropResultSize(int i, int i2) {
        this.c.s(i, i2);
    }

    public void setSnapRadius(float f2) {
        this.s = f2;
    }

    public CropOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new e();
        this.e = new RectF();
        this.j = new Path();
        this.k = new float[8];
        this.l = new RectF();
        this.x = this.v / this.w;
        this.A = new Rect();
    }
}
