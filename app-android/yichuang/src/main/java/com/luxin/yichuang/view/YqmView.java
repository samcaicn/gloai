package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.luxin.yichuang.zb.ZbSettingConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YqmView extends LinearLayout {
    public float a;
    public float b;
    public float c;
    public float d;
    public ZbSettingConfig e;

    /* renamed from: f, reason: collision with root package name */
    public int f203f;
    public float g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (YqmView.this.c != 0.0f) {
                YqmView yqmView = YqmView.this;
                yqmView.setTranslationX(yqmView.c);
            }
            if (YqmView.this.d != 0.0f) {
                YqmView yqmView2 = YqmView.this;
                yqmView2.setTranslationY(yqmView2.d);
            }
            YqmView yqmView3 = YqmView.this;
            yqmView3.f203f = yqmView3.getHeight();
            YqmView.this.g = (glide.w_.a.m.c.x() / 2.0f) - (YqmView.this.f203f / 2.0f);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            YqmView.this.c = 0.0f;
            YqmView.this.d = 0.0f;
            YqmView yqmView = YqmView.this;
            yqmView.setTranslationX(yqmView.c);
            YqmView yqmView2 = YqmView.this;
            yqmView2.setTranslationY(yqmView2.d);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                YqmView.this.a = motionEvent.getRawX();
                YqmView.this.b = motionEvent.getRawY();
            } else if (action == 1) {
                YqmView yqmView = YqmView.this;
                yqmView.c = yqmView.getTranslationX();
                YqmView yqmView2 = YqmView.this;
                yqmView2.d = yqmView2.getTranslationY();
                YqmView yqmView3 = YqmView.this;
                ZbSettingConfig zbSettingConfig = yqmView3.e;
                if (zbSettingConfig != null) {
                    zbSettingConfig.setTranslationX(yqmView3.c);
                    YqmView yqmView4 = YqmView.this;
                    yqmView4.e.setTranslationY(yqmView4.d);
                }
            } else if (action == 2) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                YqmView yqmView5 = YqmView.this;
                float f2 = (rawX - yqmView5.a) + yqmView5.c;
                YqmView yqmView6 = YqmView.this;
                float f3 = (rawY - yqmView6.b) + yqmView6.d;
                if (!(Math.abs(f3) <= YqmView.this.g)) {
                    if (f3 < 0.0f) {
                        YqmView yqmView7 = YqmView.this;
                        yqmView7.setTranslationY(-yqmView7.g);
                    }
                    if (f3 > 0.0f) {
                        YqmView yqmView8 = YqmView.this;
                        yqmView8.setTranslationY(yqmView8.g);
                    }
                } else if (f3 != 0.0f) {
                    YqmView.this.setTranslationY(f3);
                }
                if (f2 != 0.0f) {
                    YqmView.this.setTranslationX(f2);
                }
            }
            return true;
        }
    }

    public YqmView(@NonNull Context context) {
        this(context, null);
    }

    public YqmView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YqmView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i();
    }

    public final void i() {
        setOnTouchListener(new c());
    }

    public void j() {
        post(new b());
    }

    public void setZbSettingConfig(ZbSettingConfig zbSettingConfig) {
        this.e = zbSettingConfig;
        this.c = zbSettingConfig.getTranslationX();
        this.d = zbSettingConfig.getTranslationY();
        post(new a());
    }
}
