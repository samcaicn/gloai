package com.luxin.yichuang.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import java.lang.ref.SoftReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SliderLayout extends LinearLayout {
    public int a;
    public Drawable b;
    public TabLayout c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class SliderOnPageChangeListener extends TabLayout.TabLayoutOnPageChangeListener {
        public final SoftReference<SliderLayout> a;

        public void onPageScrollStateChanged(int i) {
            super.onPageScrollStateChanged(i);
        }

        public void onPageScrolled(int i, float f2, int i2) {
            super.onPageScrolled(i, f2, i2);
            SliderLayout sliderLayout = this.a.get();
            if (sliderLayout != null) {
                sliderLayout.c(i, f2);
            }
        }
    }

    public SliderLayout(Context context) {
        this(context, null);
    }

    private LinearLayout getTabStrip() {
        TabLayout tabLayout = this.c;
        if (tabLayout == null) {
            return null;
        }
        return (LinearLayout) tabLayout.getChildAt(0);
    }

    public final int b(int i, float f2) {
        LinearLayout tabStrip;
        if (this.c == null || (tabStrip = getTabStrip()) == null) {
            return 0;
        }
        View childAt = tabStrip.getChildAt(i);
        int i2 = i + 1;
        int i3 = -((childAt != null ? childAt.getLeft() : 0) + ((int) (((childAt != null ? childAt.getWidth() : 0) + ((i2 < tabStrip.getChildCount() ? tabStrip.getChildAt(i2) : null) != null ? r5.getWidth() : 0)) * f2 * 0.5f)));
        return this.c.getTabMode() == 0 ? i3 + this.c.getScrollX() : i3;
    }

    public final void c(int i, float f2) {
        int round = Math.round(i + f2);
        if (round < 0 || round >= this.a) {
            return;
        }
        scrollTo(b(i, f2), 0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        LinearLayout tabStrip = getTabStrip();
        if (tabStrip == null) {
            return;
        }
        int childCount = tabStrip.getChildCount();
        this.a = childCount;
        if (childCount > 0) {
            this.b.setBounds(0, 0, tabStrip.getChildAt(0).getMeasuredWidth(), getHeight());
            this.b.draw(canvas);
        }
    }

    public void setSliderImage(Drawable drawable) {
        this.b = drawable;
        invalidate();
    }

    public void setupWithTabLayout(TabLayout tabLayout) {
        this.c = tabLayout;
    }

    public SliderLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SliderLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0;
        setWillNotDraw(false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SliderLayout);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        this.b = drawable;
        if (drawable == null) {
            this.b = context.getResources().getDrawable(R.drawable.slider);
        }
        obtainStyledAttributes.recycle();
    }
}
