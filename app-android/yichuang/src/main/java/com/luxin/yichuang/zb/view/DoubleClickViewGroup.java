package com.luxin.yichuang.zb.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import glide.t_.a.f;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DoubleClickViewGroup extends RelativeLayout implements GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener {
    public GestureDetector a;
    public final int b;
    public final int c;
    public a d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(float f2, float f3);

        void b(int i);
    }

    public DoubleClickViewGroup(Context context) {
        super(context);
        this.b = c.x();
        this.c = c.y();
    }

    public DoubleClickViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = c.x();
        this.c = c.y();
        a();
    }

    public DoubleClickViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = c.x();
        this.c = c.y();
    }

    public final void a() {
        this.a = new GestureDetector(getContext(), this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 2) {
            this.a.onTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        if (this.d != null) {
            int x = c.x() / 4;
            float f2 = this.c / 3.0f;
            if (motionEvent.getRawX() < f2 && motionEvent.getRawY() < x) {
                this.d.b(0);
            }
            if (motionEvent.getRawX() > f2 && motionEvent.getRawX() < f2 * 2.0f && motionEvent.getRawY() < x) {
                this.d.b(1);
            }
            float f3 = 2.0f * f2;
            if (motionEvent.getRawX() > f3 && motionEvent.getRawY() < x) {
                this.d.b(2);
            }
            int i = this.b - x;
            if (motionEvent.getRawX() < f2 && motionEvent.getRawY() > i) {
                this.d.b(4);
            }
            if (motionEvent.getRawX() > f2 && motionEvent.getRawX() < f3 && motionEvent.getRawY() > i) {
                this.d.b(5);
            }
            if (motionEvent.getRawX() > f3 && motionEvent.getRawY() > i) {
                this.d.b(6);
            }
            if (motionEvent.getRawY() < i && motionEvent.getRawY() > x) {
                this.d.b(3);
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        glide.b("onDown");
        this.d.a(motionEvent.getX(), motionEvent.getY());
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        glide.b("onSingleTapConfirmed:");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.a.onTouchEvent(motionEvent);
        return true;
    }

    public void setOnDoubleClickListener(a aVar) {
        this.d = aVar;
    }
}
