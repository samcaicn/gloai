package com.luxin.yichuang.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RingProgressBar extends View {
    public Paint a;
    public int b;
    public int c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public float f192f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public RectF k;

    public RingProgressBar(Context context) {
        this(context, null);
    }

    public RingProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RingProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RingProgressBar);
        this.g = obtainStyledAttributes.getInteger(1, 100);
        this.e = obtainStyledAttributes.getColor(4, -16711936);
        this.f192f = obtainStyledAttributes.getDimension(6, 40.0f);
        this.c = obtainStyledAttributes.getColor(0, 0);
        this.b = obtainStyledAttributes.getColor(3, 0);
        this.d = obtainStyledAttributes.getColor(2, -16776961);
        this.i = obtainStyledAttributes.getBoolean(5, false);
        this.j = obtainStyledAttributes.getInt(7, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 6.0f;
        float width2 = getWidth() / 2.0f;
        this.a.setStrokeWidth(width);
        this.a.setColor(this.b);
        this.a.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(width2, width2, width2 - (width / 2.0f), this.a);
        this.a.setColor(this.c);
        this.a.setStyle(Paint.Style.FILL);
        canvas.drawCircle(width2, width2, width2, this.a);
        if (this.j == 1) {
            width = 0.0f;
        }
        if (this.k == null) {
            float f2 = width / 2.0f;
            this.k = new RectF(f2, f2, getWidth() - f2, getHeight() - f2);
        }
        this.a.setStrokeWidth(width);
        this.a.setColor(this.d);
        int i = this.j;
        if (i == 0) {
            this.a.setStyle(Paint.Style.STROKE);
            canvas.drawArc(this.k, -90.0f, (this.h * 360.0f) / this.g, false, this.a);
        } else if (i == 1) {
            this.a.setStyle(Paint.Style.FILL);
            int i2 = this.h;
            if (i2 != 0) {
                canvas.drawArc(this.k, -90.0f, (i2 * 360.0f) / this.g, true, this.a);
            }
        }
        if (this.i) {
            this.a.setStrokeWidth(0.0f);
            this.a.setColor(this.e);
            this.a.setTextSize(this.f192f);
            this.a.setTypeface(Typeface.DEFAULT_BOLD);
            int i3 = (int) ((this.h / this.g) * 100.0f);
            canvas.drawText(i3 + "%", width2 - (this.a.measureText(i3 + "%") / 2.0f), width2 + (this.f192f / 2.0f), this.a);
        }
    }

    public synchronized void setProgress(int i) {
        if (i < 0) {
            return;
        }
        int i2 = this.g;
        if (i >= i2) {
            return;
        }
        if (i <= i2) {
            this.h = i;
            postInvalidate();
        }
    }
}
