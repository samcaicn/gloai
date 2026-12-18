package com.luxin.yichuang.view.jgg;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CenterSeekBar extends View {
    public Drawable a;
    public Drawable b;
    public Drawable c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f233f;
    public int g;
    public int h;
    public a i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(CenterSeekBar centerSeekBar, int i, boolean z);

        void b(CenterSeekBar centerSeekBar);

        void c(CenterSeekBar centerSeekBar);
    }

    public CenterSeekBar(Context context) {
        this(context, null);
    }

    public CenterSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CenterSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = 0;
        this.m = 12;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.t = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CenterSeekBar, i, i);
        Drawable drawable = obtainStyledAttributes.getDrawable(5);
        this.a = drawable;
        if (drawable == null) {
            this.a = getResources().getDrawable(R.drawable.seek_zb_thumb);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(4);
        this.c = drawable2;
        if (drawable2 == null) {
            this.c = getResources().getDrawable(R.drawable.seek_progress_gress);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(0);
        this.b = drawable3;
        if (drawable3 == null) {
            this.b = getResources().getDrawable(R.drawable.seek_progress_bg);
        }
        this.u = obtainStyledAttributes.getInt(3, 0);
        this.t = obtainStyledAttributes.getInt(2, 0);
        this.s = obtainStyledAttributes.getInt(1, 0);
        this.e = this.b.getIntrinsicHeight();
        this.d = this.b.getIntrinsicWidth();
        this.g = this.a.getIntrinsicHeight();
        this.f233f = this.a.getIntrinsicWidth();
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.a;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidateDrawable(drawable);
        }
    }

    public int getMaxProgress() {
        return this.s;
    }

    public int getMinProgress() {
        return this.t;
    }

    public int getProgress() {
        return this.u;
    }

    @Override // android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Drawable drawable = this.b;
        int i = this.f233f;
        int i2 = this.e;
        int i3 = this.m;
        drawable.setBounds(i / 2, (i2 / 2) - (i3 / 2), this.d - (i / 2), (i2 / 2) + (i3 / 2));
        this.b.draw(canvas);
        int i4 = this.h;
        int i5 = this.d;
        if (i4 > i5 / 2) {
            int i6 = this.e;
            int i7 = this.m;
            this.c.setBounds(i5 / 2, (i6 / 2) - (i7 / 2), i4, (i6 / 2) + (i7 / 2));
        } else if (i4 < i5 / 2) {
            Drawable drawable2 = this.c;
            int i8 = this.e;
            int i9 = this.m;
            drawable2.setBounds(i4, (i8 / 2) - (i9 / 2), i5 / 2, (i8 / 2) + (i9 / 2));
        } else {
            Drawable drawable3 = this.c;
            int i10 = i4 + (this.f233f / 2);
            int i11 = this.e;
            int i12 = this.m;
            drawable3.setBounds(i10, (i11 / 2) - (i12 / 2), i5 / 2, (i11 / 2) + (i12 / 2));
        }
        this.c.draw(canvas);
        Drawable drawable4 = this.a;
        int i13 = this.h;
        int i14 = this.f233f;
        drawable4.setBounds(i13 - (i14 / 2), 0, i13 + (i14 / 2), this.g);
        this.a.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        Drawable drawable = this.c;
        Drawable drawable2 = this.a;
        int intrinsicHeight = drawable2 == null ? 0 : drawable2.getIntrinsicHeight();
        if (drawable != null) {
            i4 = Math.max(this.k, Math.min(this.l, drawable.getIntrinsicWidth()));
            i3 = Math.max(intrinsicHeight, Math.max(this.m, Math.min(this.n, drawable.getIntrinsicHeight())));
        } else {
            i3 = 0;
            i4 = 0;
        }
        int i5 = i4 + this.o + this.p;
        int i6 = i3 + this.q + this.r;
        this.d = View.resolveSizeAndState(i5, i, 0);
        int resolveSizeAndState = View.resolveSizeAndState(i6, i2, 0);
        this.e = resolveSizeAndState;
        int i7 = this.d;
        this.h = i7 / 2;
        setMeasuredDimension(i7 + this.f233f, resolveSizeAndState);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.j = 1;
            setPressed(true);
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            a aVar = this.i;
            if (aVar != null) {
                aVar.b(this);
            }
        } else if (action == 1) {
            setPressed(false);
            invalidate();
            a aVar2 = this.i;
            if (aVar2 != null) {
                aVar2.c(this);
            }
        } else if (action == 2) {
            if (this.j == 1) {
                float abs = motionEvent.getX() <= ((float) (this.f233f / 2)) ? 0.0f : motionEvent.getX() >= ((float) (this.d - (this.f233f / 2))) ? 1.0f : Math.abs(motionEvent.getX() - (this.f233f / 2)) / (this.d - this.f233f);
                int i = this.s;
                int i2 = this.t;
                int i3 = (int) ((i - i2) * abs);
                int i4 = this.d;
                int i5 = this.f233f;
                this.h = (((i4 - i5) * i3) / (i - i2)) + (i5 / 2);
                this.u = i2 + i3;
                glide.w_.a.m.a.b("aaae", "this.progress：" + this.u);
                int i6 = this.s;
                if (i3 <= i6) {
                    int i7 = this.u;
                    int i8 = this.t;
                    if (i7 < i8) {
                        this.u = i8;
                    }
                } else if (this.u > i6) {
                    this.u = i6;
                }
                a aVar3 = this.i;
                if (aVar3 != null) {
                    aVar3.a(this, this.u, true);
                }
            }
            invalidate();
        }
        return true;
    }

    public void setMaxProgress(int i) {
        this.s = i;
    }

    public void setMinProgress(int i) {
        this.t = i;
    }

    public void setOnSeekBarChangeListener(a aVar) {
        this.i = aVar;
    }

    public void setProgress(int i) {
        int i2 = this.s;
        if (i > i2 || i <= this.t) {
            this.u = this.t;
        } else {
            this.u = i;
        }
        int i3 = this.t;
        this.h = ((i - i3) * this.d) / (i2 - i3);
        invalidate();
    }
}
