package com.luxin.yichuang.view.page;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.VerticalViewPager;
import f.r.a.q.w.a;
import java.lang.reflect.Field;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class InfiniteCycleManager implements a.InterfaceC0209a {
    public boolean A;
    public int B;
    public int C;
    public Interpolator D;
    public boolean E;
    public boolean F;
    public final Handler G;
    public final Runnable H;
    public final ViewPager.OnPageChangeListener I;
    public Context a;
    public f.r.a.q.w.e b;
    public View c;
    public f.r.a.q.w.a d;
    public PageScrolledState e;

    /* renamed from: f, reason: collision with root package name */
    public PageScrolledState f246f;
    public float g;
    public float h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final Rect o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public f.r.a.q.w.c t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public boolean z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class InfiniteCyclePageTransformer implements ViewPager.PageTransformer {
        public InfiniteCyclePageTransformer() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:113:0x040e, code lost:
        
            if (r22 <= 0.0f) goto L159;
         */
        /* JADX WARN: Code restructure failed: missing block: B:121:0x042b, code lost:
        
            if (r20.a.b.getChildCount() > 3) goto L159;
         */
        /* JADX WARN: Code restructure failed: missing block: B:127:0x0440, code lost:
        
            if (r22 < 0.5f) goto L159;
         */
        /* JADX WARN: Code restructure failed: missing block: B:140:0x0474, code lost:
        
            if (r22 < 0.5f) goto L159;
         */
        /* JADX WARN: Code restructure failed: missing block: B:148:0x0494, code lost:
        
            if (r20.a.b.getChildCount() > 3) goto L159;
         */
        /* JADX WARN: Code restructure failed: missing block: B:155:0x04aa, code lost:
        
            if (r22 <= 0.0f) goto L159;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x03db, code lost:
        
            if (r22 == 0.0f) goto L159;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void transformPage(android.view.View r21, float r22) {
            /*
                Method dump skipped, instructions count: 1231
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.page.InfiniteCycleManager.InfiniteCyclePageTransformer.transformPage(android.view.View, float):void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum PageScrolledState {
        IDLE,
        GOING_LEFT,
        GOING_RIGHT
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (InfiniteCycleManager.this.E) {
                InfiniteCycleManager.this.b.setCurrentItem(InfiniteCycleManager.this.e0() + (InfiniteCycleManager.this.F ? 1 : -1));
                InfiniteCycleManager.this.G.postDelayed(this, InfiniteCycleManager.this.C);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InfiniteCycleManager.this.h0();
            InfiniteCycleManager.this.r = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends ViewPager.SimpleOnPageChangeListener {
        public c() {
        }

        public void onPageScrollStateChanged(int i) {
            InfiniteCycleManager.this.s = i;
        }

        public void onPageScrolled(int i, float f2, int i2) {
            InfiniteCycleManager.this.i = 0;
            if (InfiniteCycleManager.this.s != 2 || InfiniteCycleManager.this.p) {
                if (InfiniteCycleManager.this.f246f == PageScrolledState.IDLE && f2 > 0.0f) {
                    InfiniteCycleManager.this.h = r7.b.getCurrentItem();
                    InfiniteCycleManager infiniteCycleManager = InfiniteCycleManager.this;
                    infiniteCycleManager.f246f = ((float) i) == infiniteCycleManager.h ? PageScrolledState.GOING_LEFT : PageScrolledState.GOING_RIGHT;
                }
                boolean z = ((float) i) == InfiniteCycleManager.this.h;
                PageScrolledState pageScrolledState = InfiniteCycleManager.this.f246f;
                PageScrolledState pageScrolledState2 = PageScrolledState.GOING_LEFT;
                if (pageScrolledState != pageScrolledState2 || z) {
                    if (InfiniteCycleManager.this.f246f == PageScrolledState.GOING_RIGHT && z) {
                        InfiniteCycleManager.this.f246f = pageScrolledState2;
                    }
                } else {
                    InfiniteCycleManager.this.f246f = PageScrolledState.GOING_RIGHT;
                }
            }
            if (InfiniteCycleManager.this.g <= f2) {
                InfiniteCycleManager.this.e = PageScrolledState.GOING_LEFT;
            } else {
                InfiniteCycleManager.this.e = PageScrolledState.GOING_RIGHT;
            }
            InfiniteCycleManager.this.g = f2;
            if (InfiniteCycleManager.this.i0(f2)) {
                f2 = 0.0f;
            }
            if (f2 == 0.0f) {
                InfiniteCycleManager.this.T();
                InfiniteCycleManager infiniteCycleManager2 = InfiniteCycleManager.this;
                PageScrolledState pageScrolledState3 = PageScrolledState.IDLE;
                infiniteCycleManager2.e = pageScrolledState3;
                InfiniteCycleManager.this.f246f = pageScrolledState3;
                InfiniteCycleManager.this.m = false;
                InfiniteCycleManager.this.n = false;
                InfiniteCycleManager.this.k = false;
                InfiniteCycleManager.this.l = false;
                InfiniteCycleManager.this.p = false;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PageScrolledState.values().length];
            a = iArr;
            try {
                iArr[PageScrolledState.GOING_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PageScrolledState.GOING_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public final class e implements Interpolator {
        public e(InfiniteCycleManager infiniteCycleManager) {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            return (float) ((Math.pow(2.0d, (-10.0f) * f2) * Math.sin(((f2 - 0.125f) * 6.283185307179586d) / 0.5d)) + 1.0d);
        }

        public /* synthetic */ e(InfiniteCycleManager infiniteCycleManager, a aVar) {
            this(infiniteCycleManager);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfiniteCycleManager(Context context, f.r.a.q.w.e eVar, AttributeSet attributeSet) {
        PageScrolledState pageScrolledState = PageScrolledState.IDLE;
        this.e = pageScrolledState;
        this.f246f = pageScrolledState;
        this.o = new Rect();
        this.z = false;
        this.G = new Handler();
        this.H = new a();
        ViewPager.OnPageChangeListener cVar = new c();
        this.I = cVar;
        this.a = context;
        this.A = eVar instanceof VerticalViewPager;
        this.b = eVar;
        this.c = (View) eVar;
        eVar.setPageTransformer(false, X());
        this.b.addOnPageChangeListener(cVar);
        this.b.setClipChildren(false);
        this.b.setDrawingCacheEnabled(false);
        this.b.setWillNotCacheDrawing(true);
        this.b.setPageMargin(0);
        this.b.setOffscreenPageLimit(2);
        this.b.setOverScrollMode(2);
        q0();
        n0(attributeSet);
    }

    public static /* synthetic */ int f(InfiniteCycleManager infiniteCycleManager) {
        int i = infiniteCycleManager.i;
        infiniteCycleManager.i = i + 1;
        return i;
    }

    public void A0(int i) {
        this.C = i;
        q0();
    }

    public void B0(int i) {
        this.B = i;
        q0();
    }

    public void C0() {
        if (this.E) {
            this.E = false;
            this.G.removeCallbacks(this.H);
        }
    }

    public final void S(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.o.set(this.c.getLeft(), this.c.getTop(), this.c.getRight(), this.c.getBottom());
        } else {
            if (motionEvent.getAction() != 2 || this.o.contains(this.c.getLeft() + ((int) motionEvent.getX()), this.c.getTop() + ((int) motionEvent.getY()))) {
                return;
            }
            motionEvent.setAction(1);
        }
    }

    public final void T() {
        if (Build.VERSION.SDK_INT > 19) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt.getLayerType() != 0) {
                childAt.setLayerType(0, null);
            }
        }
    }

    public final void U(View view) {
        int i = Build.VERSION.SDK_INT > 19 ? 0 : 2;
        if (view.getLayerType() != i) {
            view.setLayerType(i, null);
        }
    }

    public float V() {
        return this.v;
    }

    public f.r.a.q.w.a W() {
        return this.d;
    }

    public InfiniteCyclePageTransformer X() {
        return new InfiniteCyclePageTransformer();
    }

    public Interpolator Y() {
        return this.D;
    }

    public float Z() {
        return this.x;
    }

    @Override // f.r.a.q.w.a.InterfaceC0209a
    public void a() {
        this.r = true;
    }

    public float a0() {
        return this.w;
    }

    public float b0() {
        return this.u;
    }

    public f.r.a.q.w.c c0() {
        return this.t;
    }

    public int d0() {
        return this.C;
    }

    public int e0() {
        if (this.b.getAdapter() != null && this.b.getAdapter().getCount() >= 3) {
            return this.d.b(this.b.getCurrentItem());
        }
        return this.b.getCurrentItem();
    }

    public int f0() {
        return this.B;
    }

    public int g0() {
        return this.s;
    }

    public void h0() {
        if (this.b.getAdapter() == null || this.b.getAdapter().getCount() == 0 || this.b.getChildCount() == 0 || !this.b.beginFakeDrag()) {
            return;
        }
        this.b.fakeDragBy(0.0f);
        this.b.endFakeDrag();
    }

    public final boolean i0(float f2) {
        return Math.abs(f2) < 1.0E-4f;
    }

    public boolean j0(MotionEvent motionEvent) {
        return k0(motionEvent);
    }

    public boolean k0(MotionEvent motionEvent) {
        boolean z = false;
        if (this.b.getAdapter() != null && this.b.getAdapter().getCount() != 0 && !this.E && !this.p && !this.b.isFakeDragging()) {
            z = true;
            if (motionEvent.getPointerCount() > 1 || !this.b.hasWindowFocus()) {
                motionEvent.setAction(1);
            }
            S(motionEvent);
        }
        return z;
    }

    public void l0(boolean z) {
        if (z) {
            h0();
        }
    }

    public void m0() {
        this.b.post(new b());
    }

    public void n0(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(attributeSet, this.A ? R.styleable.VerticalInfiniteCycleViewPager : R.styleable.HorizontalInfiniteCycleViewPager);
        try {
            boolean z = this.A;
            y0(obtainStyledAttributes.getDimension(5, 30.0f));
            boolean z2 = this.A;
            s0(obtainStyledAttributes.getDimension(0, 50.0f));
            boolean z3 = this.A;
            x0(obtainStyledAttributes.getFloat(4, 0.55f));
            boolean z4 = this.A;
            v0(obtainStyledAttributes.getFloat(2, 0.8f));
            boolean z5 = this.A;
            w0(obtainStyledAttributes.getBoolean(3, true));
            boolean z6 = this.A;
            B0(obtainStyledAttributes.getInteger(7, 500));
            boolean z7 = this.A;
            A0(obtainStyledAttributes.getInteger(6, 500));
            Interpolator interpolator = null;
            try {
                try {
                    boolean z8 = this.A;
                    int resourceId = obtainStyledAttributes.getResourceId(1, 0);
                    if (resourceId != 0) {
                        interpolator = AnimationUtils.loadInterpolator(this.a, resourceId);
                    }
                } catch (Resources.NotFoundException e2) {
                    e2.printStackTrace();
                }
            } finally {
                u0(null);
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public void o0() {
        this.q = true;
        this.b.setCurrentItem(0);
        m0();
    }

    public final void p0() {
        this.y = (this.x - this.w) * 0.5f;
    }

    public final void q0() {
        if (this.b == null) {
            return;
        }
        try {
            Field declaredField = this.A ? VerticalViewPager.class.getDeclaredField("mScroller") : ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            f.r.a.q.w.b bVar = new f.r.a.q.w.b(this.a, this.D);
            bVar.a(this.B);
            declaredField.set(this.b, bVar);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public PagerAdapter r0(PagerAdapter pagerAdapter) {
        if (pagerAdapter != null && pagerAdapter.getCount() >= 3) {
            this.j = pagerAdapter.getCount();
            f.r.a.q.w.a aVar = new f.r.a.q.w.a(pagerAdapter);
            this.d = aVar;
            aVar.c(this);
            return this.d;
        }
        f.r.a.q.w.a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.c(null);
            this.d = null;
        }
        return pagerAdapter;
    }

    public void s0(float f2) {
        this.v = f2;
    }

    public int t0(int i) {
        this.p = true;
        if (this.b.getAdapter() == null || this.b.getAdapter().getCount() < 3) {
            return i;
        }
        int count = this.b.getAdapter().getCount();
        if (this.q) {
            this.q = false;
            return ((this.d.getCount() / 2) / count) * count;
        }
        return (this.b.getCurrentItem() + Math.min(count, i)) - e0();
    }

    public void u0(Interpolator interpolator) {
        if (interpolator == null) {
            interpolator = new e(this, null);
        }
        this.D = interpolator;
        q0();
    }

    public void v0(float f2) {
        this.x = f2;
        p0();
    }

    public void w0(boolean z) {
        this.z = z;
    }

    public void x0(float f2) {
        this.w = f2;
        p0();
    }

    public void y0(float f2) {
        this.u = f2;
    }

    public void z0(f.r.a.q.w.c cVar) {
        this.t = cVar;
    }
}
