package com.bytedance.android.livesdk.feed.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RoundIndicatorView extends View {
    private int a;
    private int b;
    private float c;
    private float d;
    private float e;
    private Paint f;
    private int g;
    private float h;
    private float i;
    private int j;
    private ViewPager k;

    public RoundIndicatorView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RoundIndicatorView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r0 = 0
            r2.g = r0
            r2.a(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.banner.RoundIndicatorView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).obtainStyledAttributes((AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), R.styleable.ttlive_RoundIndicatorView, i, 0);
        this.c = obtainStyledAttributes.getDimension(ZeusTransformUtils.mapRes(R.styleable.ttlive_RoundIndicatorView_ri_space, "styleable", "ttlive_RoundIndicatorView_ri_space"), 0.0f);
        float dimension = obtainStyledAttributes.getDimension(ZeusTransformUtils.mapRes(R.styleable.ttlive_RoundIndicatorView_ri_size, "styleable", "ttlive_RoundIndicatorView_ri_size"), 0.0f);
        this.d = dimension;
        this.e = dimension / 2.0f;
        this.b = obtainStyledAttributes.getColor(ZeusTransformUtils.mapRes(R.styleable.ttlive_RoundIndicatorView_ri_default_color, "styleable", "ttlive_RoundIndicatorView_ri_default_color"), -1726079458);
        this.a = obtainStyledAttributes.getColor(ZeusTransformUtils.mapRes(R.styleable.ttlive_RoundIndicatorView_ri_selected_color, "styleable", "ttlive_RoundIndicatorView_ri_selected_color"), -10704);
        this.g = obtainStyledAttributes.getInt(ZeusTransformUtils.mapRes(R.styleable.ttlive_RoundIndicatorView_ri_count, "styleable", "ttlive_RoundIndicatorView_ri_count"), 0);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f = paint;
        paint.setAntiAlias(true);
        this.j = 0;
    }

    public void setLocation(int i) {
        this.j = i;
        invalidate();
    }

    public void setCount(int i) {
        this.g = i;
        measure(0, 0);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.k = viewPager;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(new a());
        }
    }

    public void a(ViewPager.OnPageChangeListener onPageChangeListener) {
        ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite");
        ViewPager viewPager = this.k;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(onPageChangeListener2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a(canvas);
    }

    private void a(Canvas canvas) {
        this.h = getPaddingLeft();
        this.i = getPaddingTop();
        this.f.setColor(this.b);
        float f = this.h;
        for (int i = 0; i < this.g; i++) {
            if (this.j == i) {
                this.f.setColor(this.a);
            } else {
                this.f.setColor(this.b);
            }
            float f2 = this.e;
            canvas.drawCircle(f + f2, this.i + f2, f2, this.f);
            f += this.d + this.c;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            size = getPaddingLeft() + getPaddingRight();
            int i3 = this.g;
            if (i3 > 0) {
                size = (int) (size + (i3 * this.d) + ((i3 - 1) * this.c));
            }
            if (mode == Integer.MIN_VALUE) {
                size = Math.max(size, getSuggestedMinimumWidth());
            }
        }
        if (mode2 != 1073741824) {
            size2 = getPaddingBottom() + getPaddingTop();
            if (this.g > 0) {
                size2 += (int) this.d;
            }
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.max(size2, getSuggestedMinimumHeight());
            }
        }
        setMeasuredDimension(size, size2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    class a implements ViewPager.OnPageChangeListener {
        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        a() {
        }

        public void onPageSelected(int i) {
            if (RoundIndicatorView.this.g > 0) {
                int i2 = i % RoundIndicatorView.this.g;
                if (i2 < RoundIndicatorView.this.g) {
                    RoundIndicatorView.this.setLocation(i2);
                } else {
                    RoundIndicatorView.this.setLocation(0);
                }
            }
        }
    }
}
