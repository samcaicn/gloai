package com.luxin.yichuang.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.meicam.sdk.NvsMakeupEffectInfo;
import glide.w_.a.m.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DragFloatActionRelativeLayout extends RelativeLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public float f168f;
    public float g;

    public DragFloatActionRelativeLayout(@NonNull Context context) {
        super(context);
    }

    public DragFloatActionRelativeLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DragFloatActionRelativeLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public final boolean a() {
        a.f("testooo", "buttton---parentWidth=" + this.b + ",getWidth()=" + getWidth());
        StringBuilder sb = new StringBuilder();
        sb.append("!isDrag=");
        sb.append(this.e ^ true);
        a.f("testooo", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getX() == 0");
        sb2.append(getX() == 0.0f);
        a.f("testooo", sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(" (getX() == parentWidth - getWidth())=");
        sb3.append(getX() == ((float) (this.b - getWidth())));
        a.f("testooo", sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(" !isDrag && (getX() == 0|| (getX() == parentWidth - getWidth()))=");
        sb4.append(!this.e && (getX() == 0.0f || getX() == ((float) (this.b - getWidth()))));
        a.f("testooo", sb4.toString());
        return !this.e && (getX() == 0.0f || getX() == ((float) (this.b - getWidth())));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (action != 0) {
            float f2 = 0.0f;
            if (action == 1) {
                a.b("ddd", "event.getRawY():" + motionEvent.getRawY());
                if (!a()) {
                    setPressed(false);
                    if (rawX >= this.b / 2) {
                        animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).xBy((this.b - getWidth()) - getX()).start();
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "x", getX(), 0.0f);
                        ofFloat.setInterpolator(new DecelerateInterpolator());
                        ofFloat.setDuration(500L);
                        ofFloat.start();
                    }
                }
                a.b("ddd", "moveX:" + Math.abs(motionEvent.getRawX() - this.f168f));
                a.b("ddd", "moveY:" + Math.abs(motionEvent.getRawY() - this.g));
            } else if (action == 2) {
                if (this.a <= 0 || this.b == 0) {
                    this.e = false;
                } else {
                    this.e = true;
                    int i = rawX - this.c;
                    int i2 = rawY - this.d;
                    if (((int) Math.sqrt((i * i) + (i2 * i2))) == 0) {
                        this.e = false;
                    } else {
                        float x = getX() + i;
                        float y = getY() + i2;
                        if (x < 0.0f) {
                            x = 0.0f;
                        } else if (x > this.b - getWidth()) {
                            x = this.b - getWidth();
                        }
                        if (getY() >= 0.0f) {
                            f2 = getY() + getHeight() > ((float) this.a) ? r6 - getHeight() : y;
                        }
                        setX(x);
                        setY(f2);
                        this.c = rawX;
                        this.d = rawY;
                    }
                }
            }
        } else {
            setPressed(true);
            this.e = false;
            getParent().requestDisallowInterceptTouchEvent(true);
            this.c = rawX;
            this.d = rawY;
            this.f168f = rawX;
            this.g = rawY;
            a.b("ddd", "lastY:" + this.d);
            if (getParent() != null) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                this.a = viewGroup.getHeight();
                this.b = viewGroup.getWidth();
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
