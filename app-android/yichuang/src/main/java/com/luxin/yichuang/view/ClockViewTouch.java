package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.meicam.sdk.NvsMakeupEffectInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ClockViewTouch extends View {
    public static int k = 0;
    public static int l = 1;
    public static int m = 4;
    public float a;
    public float b;
    public float c;
    public float d;
    public ZbSettingConfig e;

    /* renamed from: f, reason: collision with root package name */
    public float f165f;
    public int g;
    public ClockView h;
    public float i;
    public float j;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ClockViewTouch.this.c != 0.0f) {
                ClockViewTouch clockViewTouch = ClockViewTouch.this;
                clockViewTouch.setTranslationX(clockViewTouch.c);
            }
            if (ClockViewTouch.this.d != 0.0f) {
                ClockViewTouch clockViewTouch2 = ClockViewTouch.this;
                clockViewTouch2.setTranslationY(clockViewTouch2.d);
            }
        }
    }

    public ClockViewTouch(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (this.h.getVisibility() == 8) {
            return onTouchEvent;
        }
        int action = motionEvent.getAction() & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int i = this.g;
                    if (i == l) {
                        float rawX = motionEvent.getRawX();
                        float rawY = motionEvent.getRawY();
                        float f2 = (rawX - this.a) + this.c;
                        float f3 = (rawY - this.b) + this.d;
                        if (f2 != 0.0f) {
                            this.h.setTranslationX(f2);
                        }
                        if (f3 != 0.0f) {
                            this.h.setTranslationY(f3);
                        }
                    } else {
                        if (i == m) {
                            float x = motionEvent.getX(0) - motionEvent.getX(1);
                            float y = motionEvent.getY(0) - motionEvent.getY(1);
                            float sqrt = (float) Math.sqrt((x * x) + (y * y));
                            float f4 = this.f165f;
                            if (f4 == 0.0f) {
                                this.f165f = sqrt;
                            } else if (Math.abs(sqrt - f4) > 10.0f) {
                                float f5 = sqrt / this.f165f;
                                this.h.setScaleX(f5);
                                this.h.setScaleY(f5);
                            }
                        }
                        return false;
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        float x2 = motionEvent.getX(1);
                        float y2 = motionEvent.getY(1);
                        boolean z2 = x2 < ((float) this.h.getRight()) && x2 > ((float) this.h.getLeft());
                        if (y2 < this.h.getBottom() && y2 > this.h.getTop()) {
                            z = true;
                        }
                        if (!z2 || !z) {
                            return onTouchEvent;
                        }
                        this.g = m;
                    } else if (action != 6) {
                        return onTouchEvent;
                    }
                }
                return true;
            }
            this.c = this.h.getTranslationX();
            this.d = this.h.getTranslationY();
            this.f165f = 0.0f;
            if (this.i == 0.0f) {
                this.i = this.h.getWidth();
            }
            if (this.j == 0.0f) {
                this.j = this.h.getHeight();
            }
            this.h.getScaleX();
            this.h.getScaleY();
            ZbSettingConfig zbSettingConfig = this.e;
            if (zbSettingConfig != null) {
                zbSettingConfig.setTranslationX(this.c);
                this.e.setTranslationY(this.d);
            }
            this.g = k;
            return false;
        }
        this.a = motionEvent.getRawX();
        this.b = motionEvent.getRawY();
        boolean z3 = this.a < ((float) this.h.getRight()) && this.a > ((float) this.h.getLeft());
        boolean z4 = this.b < ((float) this.h.getBottom()) && this.b > ((float) this.h.getTop());
        if (z3 && z4) {
            this.g = l;
            return true;
        }
        return false;
    }

    public void setClockView(ClockView clockView) {
        this.h = clockView;
    }

    public void setZbSettingConfig(ZbSettingConfig zbSettingConfig) {
        this.e = zbSettingConfig;
        this.c = zbSettingConfig.getTranslationX();
        this.d = zbSettingConfig.getTranslationY();
        post(new a());
    }

    public ClockViewTouch(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClockViewTouch(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0.0f;
        this.j = 0.0f;
    }
}
