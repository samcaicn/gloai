package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScalableImageView extends AppCompatImageView implements ScaleGestureDetector.OnScaleGestureListener, ViewTreeObserver.OnGlobalLayoutListener {
    public int a;
    public float b;
    public Matrix c;
    public ScaleGestureDetector d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f193f;
    public Drawable g;
    public final float[] h;
    public float i;
    public float j;
    public boolean k;
    public boolean l;
    public RectF m;
    public boolean n;

    public ScalableImageView(Context context) {
        this(context, null);
    }

    private float getScale() {
        this.c.getValues(this.h);
        return this.h[0];
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0053, code lost:
    
        if ((r0 + r8) < r2) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        r8 = r2 - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if ((r0 + r8) > r2) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0036, code lost:
    
        r7 = r2 - r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0034, code lost:
    
        if ((r1 + r7) > r2) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0020, code lost:
    
        if ((r1 + r7) < r2) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.PointF a(float r7, float r8) {
        /*
            r6 = this;
            android.graphics.RectF r0 = r6.getRectF()
            float r1 = r0.width()
            int r2 = r6.e
            float r3 = (float) r2
            r4 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L23
            float r1 = r0.left
            float r3 = r1 + r7
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L19
            goto L2b
        L19:
            float r1 = r0.right
            float r3 = r1 + r7
            float r5 = (float) r2
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L38
            goto L36
        L23:
            float r1 = r0.left
            float r3 = r1 + r7
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L2d
        L2b:
            float r7 = -r1
            goto L38
        L2d:
            float r1 = r0.right
            float r3 = r1 + r7
            float r5 = (float) r2
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L38
        L36:
            float r7 = (float) r2
            float r7 = r7 - r1
        L38:
            float r1 = r0.height()
            int r2 = r6.f193f
            float r3 = (float) r2
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L56
            float r1 = r0.top
            float r3 = r1 + r8
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L4c
            goto L5e
        L4c:
            float r0 = r0.bottom
            float r1 = r0 + r8
            float r3 = (float) r2
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L6b
            goto L69
        L56:
            float r1 = r0.top
            float r3 = r1 + r8
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L60
        L5e:
            float r8 = -r1
            goto L6b
        L60:
            float r0 = r0.bottom
            float r1 = r0 + r8
            float r3 = (float) r2
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L6b
        L69:
            float r8 = (float) r2
            float r8 = r8 - r0
        L6b:
            android.graphics.PointF r0 = new android.graphics.PointF
            r0.<init>(r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.ScalableImageView.a(float, float):android.graphics.PointF");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RectF getRectF() {
        if (this.g == null) {
            this.g = getDrawable();
        }
        if (this.m == null) {
            this.m = new RectF();
        }
        if (this.g != null) {
            this.m.set(0.0f, 0.0f, r0.getIntrinsicWidth(), this.g.getIntrinsicHeight());
            this.c.mapRect(this.m);
        }
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.widget.ImageView*/.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 16) {
            getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Drawable drawable;
        if (!this.n || (drawable = getDrawable()) == null) {
            return;
        }
        this.n = false;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.e = getWidth();
        int height = getHeight();
        this.f193f = height;
        int i = this.e;
        if (intrinsicWidth > i || intrinsicHeight > height) {
            this.b = Math.min((i * 1.0f) / intrinsicWidth, (height * 1.0f) / intrinsicHeight);
        }
        this.c.postTranslate((this.e - intrinsicWidth) / 2, (this.f193f - intrinsicHeight) / 2);
        Matrix matrix = this.c;
        float f2 = this.b;
        matrix.postScale(f2, f2, this.e / 2, this.f193f / 2);
        setImageMatrix(this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMeasure(int i, int i2) {
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        super/*android.widget.ImageView*/.onMeasure(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scale = getScale();
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (this.k) {
            scaleFactor = 1.0f;
            this.k = false;
        }
        if (getDrawable() != null) {
            float f2 = scale * scaleFactor;
            if (f2 <= 4.0f && f2 >= this.b) {
                this.c.postScale(scaleFactor, scaleFactor, getWidth() / 2, getHeight() / 2);
                setImageMatrix(this.c);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.a = 1;
        } else if (actionMasked == 1) {
            PointF a = a(0.0f, 0.0f);
            this.c.postTranslate(a.x, a.y);
            setImageMatrix(this.c);
        } else if (actionMasked == 2) {
            int i = this.a;
            if (i != 1) {
                if (i == 2) {
                    this.d.onTouchEvent(motionEvent);
                }
            } else if (this.l) {
                this.l = false;
            } else {
                PointF a2 = a(x - this.i, y - this.j);
                this.c.postTranslate(a2.x, a2.y);
                setImageMatrix(this.c);
            }
        } else if (actionMasked == 5) {
            this.a = 2;
            this.k = true;
        } else if (actionMasked == 6) {
            this.a = 1;
            this.l = true;
        }
        this.i = x;
        this.j = y;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScalableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 1.0f;
        this.c = new Matrix();
        this.h = new float[9];
        this.n = true;
        super/*android.widget.ImageView*/.setScaleType(ImageView.ScaleType.MATRIX);
        this.d = new ScaleGestureDetector(context, this);
    }
}
