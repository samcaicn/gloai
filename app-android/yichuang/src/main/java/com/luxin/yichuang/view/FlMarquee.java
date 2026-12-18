package com.luxin.yichuang.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import glide.r_.a.g.e;
import glide.t_.a.f;
import glide.w_.a.m.c;
import glide.w_.a.m.i;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FlMarquee extends FrameLayout {
    public float a;
    public float b;
    public int c;
    public int d;
    public final Handler e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f169f;
    public Runnable g;
    public int h;
    public int i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Vibrator vibrator = (Vibrator) FlMarquee.this.getContext().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
                FlMarquee.this.performHapticFeedback(0, 2);
            }
            if (glide.w_.a.b.b.A()) {
                FlMarquee.this.f169f = true;
            } else {
                e.l();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FlMarquee flMarquee = FlMarquee.this;
            flMarquee.h = flMarquee.getHeight();
            glide.w_.a.m.a.b("ddd", "minShow：" + FlMarquee.this.h);
            int d = i.d("pmd_margin", -1);
            glide.w_.a.m.a.b("ddd", "saveMargin：" + d);
            int i = glide.r_.a.g.a.b;
            if (d > i) {
                d = i - c.i(50.0f);
            }
            if (d != -1) {
                ((RelativeLayout.LayoutParams) FlMarquee.this.getLayoutParams()).topMargin = d;
            }
        }
    }

    public FlMarquee(@NonNull Context context) {
        this(context, null);
    }

    public FlMarquee(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlMarquee(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = c.x();
        c.y();
        this.e = new Handler(Looper.myLooper());
        this.h = 0;
        this.i = c.i(80.0f);
    }

    public void d() {
        i.k("pmd_margin", this.i);
        ((RelativeLayout.LayoutParams) getLayoutParams()).topMargin = this.i;
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            glide.b("dispatchTouchEvent_ACTION_UP");
            this.e.removeCallbacks(this.g);
            this.f169f = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e() {
    }

    public void f(boolean z) {
        float f2 = z ? -20.0f : 20.0f;
        if (f2 > 0.0f && this.d - getTop() > this.h) {
            offsetTopAndBottom((int) f2);
        }
        if (f2 < 0.0f && getBottom() > this.h) {
            offsetTopAndBottom((int) f2);
        }
        this.c = getBottom();
        glide.w_.a.m.a.b("ddd", "bottom:" + this.c);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        int topMargin = getTopMargin();
        layoutParams.topMargin = topMargin;
        i.k("pmd_margin", topMargin);
    }

    public int getTopMargin() {
        int i = this.d;
        int i2 = this.c;
        int i3 = i - i2;
        int i4 = 0;
        if (i2 == 0) {
            i3 = 0;
        }
        if (i3 < 0) {
            offsetTopAndBottom(i3);
        } else {
            i4 = i3;
        }
        int top = getTop();
        if (top < 0) {
            offsetTopAndBottom(Math.abs(top));
            i4 = this.d - this.h;
        }
        glide.w_.a.m.a.b("ddd", "bottomMargin:" + i4);
        return (this.d - i4) - this.h;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.d = glide.r_.a.g.a.b;
            this.a = motionEvent.getX();
            this.b = motionEvent.getY();
            if (this.g == null) {
                this.g = new a();
            }
            this.e.removeCallbacks(this.g);
            this.e.postDelayed(this.g, 600L);
        } else if (action == 1) {
            glide.b("onInterceptTouchEvent_ACTION_UP");
            this.e.removeCallbacks(this.g);
            this.f169f = false;
        } else if (action == 2 && Math.abs(motionEvent.getY() - this.b) > Math.abs(motionEvent.getX() - this.a)) {
            glide.b("return true");
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.h = 0;
            glide.b("MoveGroup_MotionEvent.ACTION_DOWN");
            this.a = motionEvent.getX();
            this.b = motionEvent.getY();
        } else if (action == 1) {
            glide.b("onTouchEvent_ACTION_UP");
            this.e.removeCallbacks(this.g);
            this.f169f = false;
            if (glide.w_.a.b.b.A()) {
                this.c = getBottom();
                glide.w_.a.m.a.b("ddd", "bottom:" + this.c);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
                int topMargin = getTopMargin();
                layoutParams.topMargin = topMargin;
                i.k("pmd_margin", topMargin);
            }
        } else if (action == 2 && this.f169f) {
            motionEvent.getX();
            float y = motionEvent.getY();
            float f2 = y - this.b;
            if (this.h <= 0) {
                this.h = getHeight();
            }
            glide.b("downY:" + this.b + ",moveY:" + y + ",offY:" + f2);
            if (f2 > 0.0f && this.d - getTop() > this.h) {
                offsetTopAndBottom((int) f2);
            }
            if (f2 < 0.0f && getBottom() > this.h) {
                offsetTopAndBottom((int) f2);
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (this.h == 0) {
            post(new b());
        }
    }
}
