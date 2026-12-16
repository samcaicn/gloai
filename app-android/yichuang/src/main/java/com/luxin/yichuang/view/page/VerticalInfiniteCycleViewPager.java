package com.luxin.yichuang.view.page;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.luxin.yichuang.view.VerticalViewPager;
import f.r.a.q.w.c;
import f.r.a.q.w.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VerticalInfiniteCycleViewPager extends VerticalViewPager implements e {
    public InfiniteCycleManager a;

    public VerticalInfiniteCycleViewPager(Context context) {
        super(context);
        b(context, null);
    }

    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, 0, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        return super/*android.view.ViewGroup*/.addViewInLayout(view, 0, layoutParams);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        this.a = new InfiniteCycleManager(context, this, attributeSet);
    }

    @Override // f.r.a.q.w.e
    public PagerAdapter getAdapter() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null && infiniteCycleManager.W() != null) {
            return this.a.W().a();
        }
        return super.getAdapter();
    }

    public float getCenterPageScaleOffset() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager == null) {
            return 0.0f;
        }
        return infiniteCycleManager.V();
    }

    public Interpolator getInterpolator() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager == null) {
            return null;
        }
        return infiniteCycleManager.Y();
    }

    public float getMaxPageScale() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager == null) {
            return 0.0f;
        }
        return infiniteCycleManager.Z();
    }

    public float getMinPageScale() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager == null) {
            return 0.0f;
        }
        return infiniteCycleManager.a0();
    }

    public float getMinPageScaleOffset() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager == null) {
            return 0.0f;
        }
        return infiniteCycleManager.b0();
    }

    public c getOnInfiniteCyclePageTransformListener() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager == null) {
            return null;
        }
        return infiniteCycleManager.c0();
    }

    public int getPageDuration() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager == null) {
            return 0;
        }
        return infiniteCycleManager.d0();
    }

    public int getRealItem() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        return infiniteCycleManager == null ? getCurrentItem() : infiniteCycleManager.e0();
    }

    public int getScrollDuration() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager == null) {
            return 0;
        }
        return infiniteCycleManager.f0();
    }

    public int getState() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager == null) {
            return 0;
        }
        return infiniteCycleManager.g0();
    }

    public void onDetachedFromWindow() {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.C0();
        }
        super.onDetachedFromWindow();
    }

    @Override // com.luxin.yichuang.view.VerticalViewPager
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = true;
        try {
            InfiniteCycleManager infiniteCycleManager = this.a;
            if (infiniteCycleManager == null) {
                z = super.onInterceptTouchEvent(motionEvent);
            } else if (!infiniteCycleManager.j0(motionEvent) || !super.onInterceptTouchEvent(motionEvent)) {
                z = false;
            }
        } catch (IllegalArgumentException unused) {
        }
        return z;
    }

    @Override // com.luxin.yichuang.view.VerticalViewPager
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = true;
        try {
            InfiniteCycleManager infiniteCycleManager = this.a;
            if (infiniteCycleManager == null) {
                z = super.onTouchEvent(motionEvent);
            } else if (!infiniteCycleManager.k0(motionEvent) || !super.onTouchEvent(motionEvent)) {
                z = false;
            }
        } catch (IllegalArgumentException unused) {
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean z) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.l0(z);
        }
        super/*android.view.ViewGroup*/.onWindowFocusChanged(z);
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager == null) {
            super.setAdapter(pagerAdapter);
        } else {
            super.setAdapter(infiniteCycleManager.r0(pagerAdapter));
            this.a.o0();
        }
    }

    public void setCenterPageScaleOffset(float f2) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.s0(f2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setChildrenDrawingCacheEnabled(boolean z) {
        super/*android.view.ViewGroup*/.setChildrenDrawingCacheEnabled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setChildrenDrawingOrderEnabled(boolean z) {
        super/*android.view.ViewGroup*/.setChildrenDrawingOrderEnabled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.r.a.q.w.e
    public void setClipChildren(boolean z) {
        super/*android.view.ViewGroup*/.setClipChildren(false);
    }

    @Override // f.r.a.q.w.e
    public void setCurrentItem(int i) {
        setCurrentItem(i, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.r.a.q.w.e
    public void setDrawingCacheEnabled(boolean z) {
        super/*android.view.ViewGroup*/.setDrawingCacheEnabled(false);
    }

    public void setInterpolator(Interpolator interpolator) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.u0(interpolator);
        }
    }

    public void setMaxPageScale(float f2) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.v0(f2);
        }
    }

    public void setMediumScaled(boolean z) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.w0(z);
        }
    }

    public void setMinPageScale(float f2) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.x0(f2);
        }
    }

    public void setMinPageScaleOffset(float f2) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.y0(f2);
        }
    }

    @Override // f.r.a.q.w.e
    public void setOffscreenPageLimit(int i) {
        super.setOffscreenPageLimit(2);
    }

    public void setOnInfiniteCyclePageTransformListener(c cVar) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.z0(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.r.a.q.w.e
    public void setOverScrollMode(int i) {
        super/*android.view.ViewGroup*/.setOverScrollMode(2);
    }

    public void setPageDuration(int i) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.A0(i);
        }
    }

    @Override // f.r.a.q.w.e
    public void setPageMargin(int i) {
        super.setPageMargin(0);
    }

    @Override // f.r.a.q.w.e
    public void setPageTransformer(boolean z, ViewPager.PageTransformer pageTransformer) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            pageTransformer = infiniteCycleManager.X();
        }
        super.setPageTransformer(false, pageTransformer);
    }

    public void setScrollDuration(int i) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            infiniteCycleManager.B0(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.r.a.q.w.e
    public void setWillNotCacheDrawing(boolean z) {
        super/*android.view.ViewGroup*/.setWillNotCacheDrawing(true);
    }

    public void setCurrentItem(int i, boolean z) {
        InfiniteCycleManager infiniteCycleManager = this.a;
        if (infiniteCycleManager != null) {
            super.setCurrentItem(infiniteCycleManager.t0(i), true);
        }
    }

    public VerticalInfiniteCycleViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }
}
