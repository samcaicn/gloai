package com.lynx.tasm.behavior.ui.swiper;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SwiperView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class b extends FrameLayout {
    private final c a;
    private final LinearLayout b;
    private final int c;
    private int d;
    private int e;
    private int f;
    private int g;

    public b(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            r3.<init>(r4, r5)
            int r5 = com.lynx.tasm.behavior.ui.swiper.XSwiperUI.a
            r3.d = r5
            int r5 = com.lynx.tasm.behavior.ui.swiper.XSwiperUI.b
            r3.e = r5
            r5 = 0
            r3.f = r5
            r3.g = r5
            r0 = 1088421888(0x40e00000, float:7.0)
            float r0 = com.lynx.tasm.utils.h.a(r0)
            int r0 = (int) r0
            r3.c = r0
            com.lynx.tasm.behavior.ui.swiper.c r0 = new com.lynx.tasm.behavior.ui.swiper.c
            r0.<init>(r4)
            r3.a = r0
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r2 = -1
            r1.<init>(r2, r2)
            r3.addView(r0, r1)
            android.widget.LinearLayout r0 = new android.widget.LinearLayout
            r0.<init>(r4)
            r3.b = r0
            r3.e(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.swiper.b.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void e(int i) {
        FrameLayout.LayoutParams layoutParams;
        if (i == 1) {
            this.b.setGravity(16);
            this.b.setOrientation(1);
            layoutParams = new FrameLayout.LayoutParams(-2, -1);
            layoutParams.rightMargin = (int) h.a(10.0f);
            layoutParams.gravity = 8388629;
        } else {
            this.b.setGravity(17);
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = (int) h.a(10.0f);
            layoutParams.gravity = 81;
        }
        addView(this.b, layoutParams);
    }

    public c a() {
        return this.a;
    }

    public void b() {
        View view = new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        view.setClickable(false);
        int i = this.c;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        if (this.g == 1) {
            int i2 = this.c / 2;
            layoutParams.bottomMargin = i2;
            layoutParams.topMargin = i2;
        } else {
            int i3 = this.c / 2;
            layoutParams.rightMargin = i3;
            layoutParams.leftMargin = i3;
        }
        this.b.addView(view, layoutParams);
        int childCount = this.b.getChildCount();
        int i4 = this.d;
        if (childCount == i4) {
            view.setBackground(f(i4));
        } else {
            view.setBackground(f(this.e));
        }
    }

    private GradientDrawable f(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public void c() {
        this.b.removeViewAt(0);
        c(this.f);
    }

    public void a(int i) {
        this.d = i;
        int childCount = this.b.getChildCount();
        do {
            childCount--;
            if (childCount <= -1) {
                return;
            }
        } while (childCount != this.f);
        this.b.getChildAt(childCount).setBackground(f(this.d));
    }

    public void b(int i) {
        this.e = i;
        int childCount = this.b.getChildCount();
        while (true) {
            childCount--;
            if (childCount <= -1) {
                return;
            }
            if (childCount != this.f) {
                this.b.getChildAt(childCount).setBackground(f(this.e));
            }
        }
    }

    public void c(int i) {
        this.f = i;
        int childCount = this.b.getChildCount();
        while (true) {
            childCount--;
            if (childCount <= -1) {
                return;
            }
            View childAt = this.b.getChildAt(childCount);
            if (childCount == this.f) {
                childAt.setBackground(f(this.d));
            } else {
                childAt.setBackground(f(this.e));
            }
        }
    }

    public void a(boolean z) {
        this.b.setVisibility(z ? 0 : 8);
    }

    public void b(boolean z) {
        if (z) {
            ViewCompat.setLayoutDirection(this.b, 1);
        } else {
            ViewCompat.setLayoutDirection(this.b, 0);
        }
        this.a.c(z);
    }

    public void d(int i) {
        this.g = i;
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            removeView(linearLayout);
            e(i);
        }
        a().e(i);
    }
}
