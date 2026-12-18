package com.bytedance.android.livesdk.widget.crop;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PinchImageView extends AppCompatImageView {
    private boolean a;
    private Rect b;
    private View.OnClickListener c;
    private View.OnLongClickListener d;
    private Matrix e;
    private RectF f;
    private int g;
    private List<f> h;
    private List<f> i;
    private int j;
    private b k;
    private PointF l;
    private PointF m;
    private float n;
    private h o;
    private a p;
    private GestureDetector q;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface f {
        void a(PinchImageView pinchImageView);
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
    }

    public void setDisplayWindowRect(Rect rect) {
        this.b = rect;
        if (rect != null) {
            this.a = true;
        }
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.c = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.d = (View.OnLongClickListener) ZeusTransformUtils.wrapperContextForParams(onLongClickListener, View.OnLongClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Matrix a(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        } else {
            matrix.reset();
        }
        if (d()) {
            RectF a2 = c.a(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            RectF a3 = c.a(0.0f, 0.0f, getWidth(), getHeight());
            matrix.setRectToRect(a2, a3, Matrix.ScaleToFit.CENTER);
            c.a(a3);
            c.a(a2);
        }
        return matrix;
    }

    public Matrix b(Matrix matrix) {
        Matrix a2 = a(matrix);
        a2.postConcat(this.e);
        return a2;
    }

    public RectF a(RectF rectF) {
        if (rectF == null) {
            rectF = new RectF();
        } else {
            rectF.setEmpty();
        }
        if (!d()) {
            return rectF;
        }
        Matrix a2 = c.a();
        b(a2);
        rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        a2.mapRect(rectF);
        c.b(a2);
        return rectF;
    }

    public RectF getMask() {
        if (this.f != null) {
            return new RectF(this.f);
        }
        return null;
    }

    public int getPinchMode() {
        return this.g;
    }

    public boolean canScrollHorizontally(int i) {
        if (this.g == 2) {
            return true;
        }
        RectF a2 = a((RectF) null);
        if (a2 == null || a2.isEmpty()) {
            return false;
        }
        return i > 0 ? a2.right > ((float) getWidth()) : a2.left < 0.0f;
    }

    public boolean canScrollVertically(int i) {
        if (this.g == 2) {
            return true;
        }
        RectF a2 = a((RectF) null);
        if (a2 == null || a2.isEmpty()) {
            return false;
        }
        return i > 0 ? a2.bottom > ((float) getHeight()) : a2.top < 0.0f;
    }

    public void a() {
        this.e.reset();
        b();
        this.f = null;
        this.g = 0;
        this.l.set(0.0f, 0.0f);
        this.m.set(0.0f, 0.0f);
        this.n = 0.0f;
        b bVar = this.k;
        if (bVar != null) {
            bVar.cancel();
            this.k = null;
        }
        f();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        List<f> list;
        List<f> list2 = this.h;
        if (list2 == null) {
            return;
        }
        this.j++;
        Iterator<f> it = list2.iterator();
        while (it.hasNext()) {
            ((f) ZeusTransformUtils.preCheckCast(it.next(), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this);
        }
        int i = this.j - 1;
        this.j = i;
        if (i != 0 || (list = this.i) == null) {
            return;
        }
        this.h = list;
        this.i = null;
    }

    public float getMaxScale() {
        float f2;
        float height;
        int intrinsicHeight;
        if (d()) {
            if (getDrawable().getIntrinsicWidth() / getDrawable().getIntrinsicHeight() < getWidth() / getHeight()) {
                height = getWidth();
                intrinsicHeight = getDrawable().getIntrinsicWidth();
            } else {
                height = getHeight();
                intrinsicHeight = getDrawable().getIntrinsicHeight();
            }
            f2 = height / intrinsicHeight;
        } else {
            f2 = 4.0f;
        }
        return Math.max(f2, 4.0f);
    }

    public float a(float f2, float f3) {
        return f3 * f2 < getMaxScale() ? getMaxScale() : f2;
    }

    public PinchImageView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = false;
        this.b = null;
        this.e = new Matrix();
        this.g = 0;
        this.l = new PointF();
        this.m = new PointF();
        this.n = 0.0f;
        this.q = new GestureDetector((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.android.livesdk.widget.crop.PinchImageView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
                if (PinchImageView.this.g != 0) {
                    return true;
                }
                if (PinchImageView.this.o != null && PinchImageView.this.o.isRunning()) {
                    return true;
                }
                PinchImageView.this.d(f2, f3);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                if (PinchImageView.this.d != null) {
                    PinchImageView.this.d.onLongClick(PinchImageView.this);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (PinchImageView.this.g == 1 && (PinchImageView.this.o == null || !PinchImageView.this.o.isRunning())) {
                    PinchImageView.this.c(motionEvent.getX(), motionEvent.getY());
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (PinchImageView.this.c == null) {
                    return true;
                }
                PinchImageView.this.c.onClick(PinchImageView.this);
                return true;
            }
        });
        c();
    }

    private void c() {
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void onDraw(Canvas canvas) {
        if (d()) {
            Matrix a2 = c.a();
            setImageMatrix(b(a2));
            c.b(a2);
        }
        if (this.f != null) {
            canvas.save();
            canvas.clipRect(this.f);
            super.onDraw(canvas);
            canvas.restore();
            return;
        }
        super.onDraw(canvas);
    }

    private boolean d() {
        return getDrawable() != null && getDrawable().getIntrinsicWidth() > 0 && getDrawable().getIntrinsicHeight() > 0 && getWidth() > 0 && getHeight() > 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class b extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ PinchImageView a;
        private float[] b;
        private float[] c;
        private float[] d;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
            for (int i = 0; i < 4; i++) {
                float[] fArr = this.d;
                float[] fArr2 = this.b;
                fArr[i] = fArr2[i] + ((this.c[i] - fArr2[i]) * floatValue);
            }
            if (this.a.f == null) {
                this.a.f = new RectF();
            }
            RectF rectF = this.a.f;
            float[] fArr3 = this.d;
            rectF.set(fArr3[0], fArr3[1], fArr3[2], fArr3[3]);
            this.a.invalidate();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        h hVar;
        super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 1 || action == 3) {
            if (this.g == 2) {
                e();
            }
            this.g = 0;
        } else if (action == 6) {
            if (this.g == 2 && motionEvent.getPointerCount() > 2) {
                if ((motionEvent.getAction() >> 8) == 0) {
                    a(motionEvent.getX(1), motionEvent.getY(1), motionEvent.getX(2), motionEvent.getY(2));
                } else if ((motionEvent.getAction() >> 8) == 1) {
                    a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(2), motionEvent.getY(2));
                }
            }
        } else if (action == 0) {
            h hVar2 = this.o;
            if (hVar2 == null || !hVar2.isRunning()) {
                f();
                this.g = 1;
                this.l.set(motionEvent.getX(), motionEvent.getY());
            }
        } else if (action == 5) {
            f();
            this.g = 2;
            a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
        } else if (action == 2 && ((hVar = this.o) == null || !hVar.isRunning())) {
            int i = this.g;
            if (i == 1) {
                b(motionEvent.getX() - this.l.x, motionEvent.getY() - this.l.y);
                this.l.set(motionEvent.getX(), motionEvent.getY());
            } else if (i == 2 && motionEvent.getPointerCount() > 1) {
                float b2 = c.b(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                float[] c2 = c.c(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                this.l.set(c2[0], c2[1]);
                a(this.m, this.n, b2, this.l);
            }
        }
        this.q.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(float r12, float r13) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.crop.PinchImageView.b(float, float):boolean");
    }

    private void a(float f2, float f3, float f4, float f5) {
        this.n = c.c(this.e)[0] / c.b(f2, f3, f4, f5);
        float[] a2 = c.a(c.c(f2, f3, f4, f5), this.e);
        this.m.set(a2[0], a2[1]);
    }

    private void a(PointF pointF, float f2, float f3, PointF pointF2) {
        if (d()) {
            float f4 = f2 * f3;
            Matrix a2 = c.a();
            a2.postScale(f4, f4, pointF.x, pointF.y);
            a2.postTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
            this.e.set(a2);
            c.b(a2);
            b();
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(float f2, float f3) {
        float f4;
        float f5;
        if (d()) {
            Matrix a2 = c.a();
            a(a2);
            float f6 = c.c(a2)[0];
            float f7 = c.c(this.e)[0];
            float f8 = f6 * f7;
            float f9 = this.a ? this.b.left : 0.0f;
            float width = this.a ? this.b.right : getWidth();
            float f10 = this.a ? this.b.top : 0.0f;
            float height = this.a ? this.b.bottom : getHeight();
            float width2 = this.a ? this.b.width() : getWidth();
            float height2 = this.a ? this.b.height() : getHeight();
            float maxScale = getMaxScale();
            float a3 = a(f6, f7);
            if (a3 <= maxScale) {
                maxScale = a3;
            }
            if (maxScale >= f6) {
                f6 = maxScale;
            }
            Matrix a4 = c.a(this.e);
            float f11 = f6 / f8;
            a4.postScale(f11, f11, f2, f3);
            float f12 = width2 / 2.0f;
            float f13 = height2 / 2.0f;
            a4.postTranslate(f12 - f2, f13 - f3);
            Matrix a5 = c.a(a2);
            a5.postConcat(a4);
            RectF a6 = c.a(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            a5.mapRect(a6);
            if (a6.right - a6.left < width2) {
                f4 = f12 - ((a6.right + a6.left) / 2.0f);
            } else if (a6.left > f9) {
                f4 = f9 - a6.left;
            } else {
                f4 = a6.right < width ? width - a6.right : 0.0f;
            }
            if (a6.bottom - a6.top < height2) {
                f5 = f13 - ((a6.bottom + a6.top) / 2.0f);
            } else if (a6.top > f10) {
                f5 = f10 - a6.top;
            } else {
                f5 = a6.bottom < height ? height - a6.bottom : 0.0f;
            }
            a4.postTranslate(f4, f5);
            f();
            h hVar = new h(this, this.e, a4);
            this.o = hVar;
            hVar.start();
            c.a(a6);
            c.b(a5);
            c.b(a4);
            c.b(a2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e() {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.crop.PinchImageView.e():void");
    }

    private float getMinScale() {
        if (!d() || this.b == null) {
            return 1.0f;
        }
        float intrinsicWidth = getDrawable().getIntrinsicWidth() / getDrawable().getIntrinsicHeight();
        float width = getWidth() / getHeight();
        if (intrinsicWidth < this.b.width() / this.b.height() || intrinsicWidth < width) {
            return (this.b.width() / getWidth()) * (getWidth() / (c.c(a((Matrix) null))[0] * getDrawable().getIntrinsicWidth()));
        }
        return this.b.height() / (getWidth() / intrinsicWidth);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(float f2, float f3) {
        if (d()) {
            f();
            a aVar = new a(f2 / 60.0f, f3 / 60.0f);
            this.p = aVar;
            aVar.start();
        }
    }

    private void f() {
        h hVar = this.o;
        if (hVar != null) {
            hVar.cancel();
            this.o = null;
        }
        a aVar = this.p;
        if (aVar != null) {
            aVar.cancel();
            this.p = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
        private float[] b;

        a(float f, float f2) {
            setFloatValues(0.0f, 1.0f);
            setDuration(1000000L);
            addUpdateListener(this);
            this.b = new float[]{f, f2};
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinchImageView pinchImageView = PinchImageView.this;
            float[] fArr = this.b;
            boolean b = pinchImageView.b(fArr[0], fArr[1]);
            float[] fArr2 = this.b;
            fArr2[0] = fArr2[0] * 0.9f;
            fArr2[1] = fArr2[1] * 0.9f;
            if (!b || c.b(0.0f, 0.0f, fArr2[0], fArr2[1]) < 1.0f) {
                valueAnimator.cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class h extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
        private float[] b;
        private float[] c;
        private float[] d;

        h(PinchImageView pinchImageView, Matrix matrix, Matrix matrix2) {
            this(matrix, matrix2, 200L);
        }

        h(Matrix matrix, Matrix matrix2, long j) {
            this.b = new float[9];
            this.c = new float[9];
            this.d = new float[9];
            setFloatValues(0.0f, 1.0f);
            setDuration(j);
            addUpdateListener(this);
            matrix.getValues(this.b);
            matrix2.getValues(this.c);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.d;
                float[] fArr2 = this.b;
                fArr[i] = fArr2[i] + ((this.c[i] - fArr2[i]) * floatValue);
            }
            PinchImageView.this.e.setValues(this.d);
            PinchImageView.this.b();
            PinchImageView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class e<T> {
        private int a;
        private Queue<T> b = new LinkedList();

        public abstract T a(T t);

        public abstract T b();

        e(int i) {
            this.a = i;
        }

        public T c() {
            if (this.b.size() == 0) {
                return b();
            }
            try {
                return a(this.b.poll());
            } catch (NoSuchElementException unused) {
                return b();
            }
        }

        public void b(T t) {
            if (t == null || this.b.size() >= this.a) {
                return;
            }
            this.b.offer(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class d extends e<Matrix> {
        @Override // com.bytedance.android.livesdk.widget.crop.PinchImageView.e
        public /* synthetic */ Matrix a(Matrix matrix) {
            return a2((Matrix) ZeusTransformUtils.preCheckCast(matrix, Matrix.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        d(int i) {
            super(i);
        }

        @Override // com.bytedance.android.livesdk.widget.crop.PinchImageView.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix b() {
            return new Matrix();
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public Matrix a2(Matrix matrix) {
            if (matrix == null) {
                return b();
            }
            matrix.reset();
            return matrix;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class g extends e<RectF> {
        @Override // com.bytedance.android.livesdk.widget.crop.PinchImageView.e
        public /* synthetic */ RectF a(RectF rectF) {
            return a2((RectF) ZeusTransformUtils.preCheckCast(rectF, RectF.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        g(int i) {
            super(i);
        }

        @Override // com.bytedance.android.livesdk.widget.crop.PinchImageView.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RectF b() {
            return new RectF();
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public RectF a2(RectF rectF) {
            if (rectF == null) {
                return b();
            }
            rectF.setEmpty();
            return rectF;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c {
        private static d a = new d(16);
        private static g b = new g(16);

        public static float[] c(float f, float f2, float f3, float f4) {
            return new float[]{(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        }

        public static Matrix a() {
            return (Matrix) ZeusTransformUtils.preCheckCast(a.c(), Matrix.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public static Matrix a(Matrix matrix) {
            Matrix matrix2 = (Matrix) ZeusTransformUtils.preCheckCast(a.c(), Matrix.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (matrix != null) {
                matrix2.set(matrix);
            }
            return matrix2;
        }

        public static void b(Matrix matrix) {
            a.b(matrix);
        }

        public static RectF b() {
            return (RectF) ZeusTransformUtils.preCheckCast(b.c(), RectF.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public static RectF a(float f, float f2, float f3, float f4) {
            RectF rectF = (RectF) ZeusTransformUtils.preCheckCast(b.c(), RectF.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            rectF.set(f, f2, f3, f4);
            return rectF;
        }

        public static void a(RectF rectF) {
            b.b(rectF);
        }

        public static float b(float f, float f2, float f3, float f4) {
            float f5 = f - f3;
            float f6 = f2 - f4;
            return (float) Math.sqrt((f5 * f5) + (f6 * f6));
        }

        public static float[] c(Matrix matrix) {
            if (matrix == null) {
                return new float[2];
            }
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            return new float[]{fArr[0], fArr[4]};
        }

        public static float[] a(float[] fArr, Matrix matrix) {
            if (fArr == null || matrix == null) {
                return new float[2];
            }
            float[] fArr2 = new float[2];
            Matrix a2 = a();
            matrix.invert(a2);
            a2.mapPoints(fArr2, fArr);
            b(a2);
            return fArr2;
        }
    }
}
