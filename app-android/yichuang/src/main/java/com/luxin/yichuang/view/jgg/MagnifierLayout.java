package com.luxin.yichuang.view.jgg;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MagnifierLayout extends FrameLayout {
    public Bitmap a;
    public Paint b;
    public Paint c;
    public long d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public Path f238f;
    public float g;
    public float h;
    public float i;
    public float j;
    public Handler k;
    public Runnable l;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MagnifierLayout.this.e = true;
            MagnifierLayout.this.postInvalidate();
        }
    }

    public MagnifierLayout(@NonNull Context context) {
        this(context, null);
    }

    public final void b() {
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setShadowLayer(20.0f, 6.0f, 6.0f, -16777216);
        this.c = new Paint(1);
        this.f238f = new Path();
    }

    public final void c() {
        d();
        this.k.postDelayed(this.l, 1000L);
    }

    public final void d() {
        this.k.removeCallbacks(this.l);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.e) {
            this.a = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            super.dispatchDraw(new Canvas(this.a));
            canvas.drawBitmap(this.a, 0.0f, 0.0f, this.c);
            canvas.drawCircle(this.g, this.h, this.i, this.b);
            canvas.save();
            this.f238f.reset();
            this.f238f.addCircle(this.g, this.h, this.i, Path.Direction.CW);
            canvas.clipPath(this.f238f);
            getBackground().draw(canvas);
            float f2 = this.i;
            float f3 = (f2 * 2.0f) / this.j;
            float f4 = this.g - f2;
            float f5 = f3 / 2.0f;
            int max = Math.max((int) (f4 - f5), 0);
            int min = Math.min(Math.max((int) ((this.h + this.i) - f5), 0), this.a.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap(this.a, max, min, ((float) max) + f3 > ((float) this.a.getWidth()) ? this.a.getWidth() - max : (int) f3, ((float) min) + f3 > ((float) this.a.getHeight()) ? this.a.getHeight() - min : (int) f3);
            this.a = createBitmap;
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, (int) (createBitmap.getWidth() * this.j), (int) (this.a.getHeight() * this.j), true);
            this.a = createScaledBitmap;
            float f6 = this.g;
            float f7 = this.i;
            canvas.drawBitmap(createScaledBitmap, f6 - f7, this.h - f7, this.c);
            canvas.restore();
            this.a.recycle();
            this.a = null;
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.d = System.currentTimeMillis();
            this.g = motionEvent.getX() + this.i;
            this.h = motionEvent.getY() - this.i;
            c();
        } else if (action == 1) {
            d();
            this.e = false;
            postInvalidate();
        } else if (action == 2 && System.currentTimeMillis() - this.d >= 1000) {
            d();
            this.e = true;
            this.g = motionEvent.getX() + this.i;
            this.h = motionEvent.getY() - this.i;
            postInvalidate();
        }
        return true;
    }

    public MagnifierLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MagnifierLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = 0L;
        this.e = false;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 200.0f;
        this.j = 3.0f;
        this.k = new Handler();
        this.l = new a();
        b();
    }
}
