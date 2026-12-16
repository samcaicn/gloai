package com.bytedance.android.livesdk.widget;

import android.R;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.bk;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveVerticalViewPager extends ViewGroup implements com.bytedance.android.livesdk.chatroom.widget.a.b {
    static Field e;
    private static float f;
    private float A;
    private int B;
    private int C;
    private boolean D;
    private boolean E;
    private boolean F;
    private int G;
    private boolean H;
    private boolean I;
    private int J;
    private int K;
    private int L;
    private float M;
    private float N;
    private float O;
    private float P;
    private int Q;
    private VelocityTracker R;
    private int S;
    private int T;
    private int U;
    private int V;
    private boolean W;
    protected int a;
    private long aa;
    private boolean ab;
    private boolean ac;
    private EdgeEffectCompat ad;
    private EdgeEffectCompat ae;
    private boolean af;
    private boolean ag;
    private f ah;
    private boolean ai;
    private boolean aj;
    private boolean ak;
    private boolean al;
    private int am;
    private ViewPager.OnPageChangeListener an;
    private ViewPager.OnPageChangeListener ao;
    private e ap;
    private ViewPager.PageTransformer aq;
    private Method ar;
    private int as;
    private ArrayList<View> at;
    private final Runnable av;
    private int aw;
    private int ax;
    protected float b;
    protected float c;
    protected int d;
    private int h;
    private final ArrayList<b> k;
    private final b l;
    private final Rect m;
    private PagerAdapter n;
    private int o;
    private int p;
    private Parcelable q;
    private ClassLoader r;
    private Scroller s;
    private boolean t;
    private g u;
    private int v;
    private Drawable w;
    private int x;
    private int y;
    private float z;
    private static final int[] g = {R.attr.layout_gravity};
    private static final Comparator<b> i = new Comparator<b>() { // from class: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.1
        @Override // java.util.Comparator
        public /* synthetic */ int compare(b bVar, b bVar2) {
            return a((b) ZeusTransformUtils.preCheckCast(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (b) ZeusTransformUtils.preCheckCast(bVar2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public int a(b bVar, b bVar2) {
            return bVar.b - bVar2.b;
        }
    };
    private static final Interpolator j = new Interpolator() { // from class: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    };
    private static final i au = new i();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    interface a {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    interface e {
        void a(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface f {
        void a();

        void b();
    }

    public ViewGroup getViewGroup() {
        return this;
    }

    static {
        try {
            Field declaredField = PagerAdapter.class.getDeclaredField("mViewPagerObserver");
            e = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        Object a;
        int b;
        boolean c;
        float d;
        float e;

        b() {
        }
    }

    public void setOverScrollListener(f fVar) {
        this.ah = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public int getScrollSource() {
        return this.a;
    }

    public LiveVerticalViewPager(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.k = new ArrayList<>();
        this.l = new b();
        this.m = new Rect();
        this.p = -1;
        this.q = null;
        this.r = null;
        this.z = -3.4028235E38f;
        this.A = Float.MAX_VALUE;
        this.G = 1;
        this.Q = -1;
        this.ab = true;
        this.ac = true;
        this.af = false;
        this.ag = false;
        this.ah = null;
        this.ai = false;
        this.aj = true;
        this.ak = false;
        this.av = new Runnable() { // from class: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.3
            @Override // java.lang.Runnable
            public void run() {
                LiveVerticalViewPager.this.setScrollState(0);
                LiveVerticalViewPager.this.d();
            }
        };
        this.aw = 0;
        this.a = 0;
        this.ax = 0;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0;
        b();
    }

    void b() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.s = new Scroller(context, j);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f2 = ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density;
        this.L = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.S = (int) (200.0f * f2);
        this.T = viewConfiguration.getScaledMaximumFlingVelocity();
        this.ad = new EdgeEffectCompat(context);
        this.ae = new EdgeEffectCompat(context);
        this.U = (int) (25.0f * f2);
        this.V = (int) (2.0f * f2);
        this.J = (int) (f2 * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new d());
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.4
            private final Rect b = new Rect();

            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat onApplyWindowInsets = ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
                if (onApplyWindowInsets.isConsumed()) {
                    return onApplyWindowInsets;
                }
                Rect rect = this.b;
                rect.left = onApplyWindowInsets.getSystemWindowInsetLeft();
                rect.top = onApplyWindowInsets.getSystemWindowInsetTop();
                rect.right = onApplyWindowInsets.getSystemWindowInsetRight();
                rect.bottom = onApplyWindowInsets.getSystemWindowInsetBottom();
                int childCount = LiveVerticalViewPager.this.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    WindowInsetsCompat dispatchApplyWindowInsets = ViewCompat.dispatchApplyWindowInsets(LiveVerticalViewPager.this.getChildAt(i2), onApplyWindowInsets);
                    rect.left = Math.min(dispatchApplyWindowInsets.getSystemWindowInsetLeft(), rect.left);
                    rect.top = Math.min(dispatchApplyWindowInsets.getSystemWindowInsetTop(), rect.top);
                    rect.right = Math.min(dispatchApplyWindowInsets.getSystemWindowInsetRight(), rect.right);
                    rect.bottom = Math.min(dispatchApplyWindowInsets.getSystemWindowInsetBottom(), rect.bottom);
                }
                return onApplyWindowInsets.replaceSystemWindowInsets(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.av);
        Scroller scroller = this.s;
        if (scroller != null && !scroller.isFinished()) {
            this.s.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i2) {
        if (this.aw == i2) {
            return;
        }
        this.aw = i2;
        if (this.aq != null) {
            b(i2 != 0);
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.an;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i2);
        }
    }

    public void setCanScrollByRecord(boolean z) {
        this.ac = z;
    }

    public void setCanScroll(boolean z) {
        this.ab = z;
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.n;
        if (pagerAdapter2 != null) {
            a(pagerAdapter2, (g) null);
            this.n.startUpdate(this);
            for (int i2 = 0; i2 < this.k.size(); i2++) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(this.k.get(i2), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.n.destroyItem(this, bVar.b, bVar.a);
            }
            this.n.finishUpdate(this);
            this.k.clear();
            m();
            this.o = 0;
            scrollTo(0, 0);
        }
        PagerAdapter pagerAdapter3 = this.n;
        this.n = pagerAdapter;
        this.h = 0;
        if (pagerAdapter != null) {
            if (this.u == null) {
                this.u = new g();
            }
            a(this.n, this.u);
            this.F = false;
            boolean z = this.aj;
            this.aj = true;
            this.h = this.n.getCount();
            if (this.p >= 0) {
                this.n.restoreState(this.q, this.r);
                a(this.p, false, true);
                this.p = -1;
                this.q = null;
                this.r = null;
            } else if (!z) {
                d();
            } else {
                requestLayout();
            }
        }
        e eVar = this.ap;
        if (eVar == null || pagerAdapter3 == pagerAdapter) {
            return;
        }
        eVar.a(pagerAdapter3, pagerAdapter);
    }

    private void m() {
        int i2 = 0;
        while (i2 < getChildCount()) {
            if (!((c) ZeusTransformUtils.preCheckCast(getChildAt(i2).getLayoutParams(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a) {
                removeViewAt(i2);
                i2--;
            }
            i2++;
        }
    }

    public PagerAdapter getAdapter() {
        return this.n;
    }

    void setOnAdapterChangeListener(e eVar) {
        this.ap = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public void setCurrentItem(int i2) {
        this.F = false;
        a(i2, !this.aj, false);
    }

    public void a(int i2, boolean z) {
        this.F = false;
        a(i2, z, false);
    }

    public void setCurrentItemWithDefaultVelocity(int i2) {
        this.F = false;
        a(i2, true, true, 1);
    }

    public void a(int i2, int i3) {
        this.ax = i3;
        a(i2, true);
        this.ax = 0;
    }

    public int getCurrentItem() {
        return this.o;
    }

    void a(int i2, boolean z, boolean z2) {
        a(i2, z, z2, 0);
    }

    void a(int i2, boolean z, boolean z2, int i3) {
        ViewPager.OnPageChangeListener onPageChangeListener;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        PagerAdapter pagerAdapter = this.n;
        if (pagerAdapter == null || pagerAdapter.getCount() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.o == i2 && this.k.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 >= this.n.getCount()) {
            i2 = this.n.getCount() - 1;
        }
        int i4 = this.G;
        int i5 = this.o;
        if (i2 > i5 + i4 || i2 < i5 - i4) {
            for (int i6 = 0; i6 < this.k.size(); i6++) {
                ((b) ZeusTransformUtils.preCheckCast(this.k.get(i6), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c = true;
            }
        }
        boolean z3 = this.o != i2;
        if (this.aj) {
            this.o = i2;
            if (z3 && (onPageChangeListener2 = this.an) != null) {
                onPageChangeListener2.onPageSelected(i2);
            }
            if (z3 && (onPageChangeListener = this.ao) != null) {
                onPageChangeListener.onPageSelected(i2);
            }
            requestLayout();
            return;
        }
        a(i2);
        a(i2, z, i3, z3);
    }

    private void a(int i2, boolean z, int i3, boolean z2) {
        ViewPager.OnPageChangeListener onPageChangeListener;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        ViewPager.OnPageChangeListener onPageChangeListener3;
        ViewPager.OnPageChangeListener onPageChangeListener4;
        if (((bk) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_VBOOST_OPT.getValue(), bk.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a) {
            ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).startVBoost(1, ((bk) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_VBOOST_OPT.getValue(), bk.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c);
        }
        b b2 = b(i2);
        int clientHeight = b2 != null ? (int) (getClientHeight() * Math.max(this.z, Math.min(b2.e, this.A))) : 0;
        if (z) {
            a(0, clientHeight, i3);
            if (z2 && (onPageChangeListener4 = this.an) != null) {
                onPageChangeListener4.onPageSelected(i2);
            }
            if (!z2 || (onPageChangeListener3 = this.ao) == null) {
                return;
            }
            onPageChangeListener3.onPageSelected(i2);
            return;
        }
        if (z2 && (onPageChangeListener2 = this.an) != null) {
            onPageChangeListener2.onPageSelected(i2);
        }
        if (z2 && (onPageChangeListener = this.ao) != null) {
            onPageChangeListener.onPageSelected(i2);
        }
        a(false);
        scrollTo(0, clientHeight);
        d(clientHeight);
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.an = (ViewPager.OnPageChangeListener) ZeusTransformUtils.wrapperContextForParams(onPageChangeListener, ViewPager.OnPageChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (Build.VERSION.SDK_INT >= 7) {
            if (this.ar == null) {
                try {
                    this.ar = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
                } catch (NoSuchMethodException e2) {
                    Log.e("LiveVerticalViewPager", "Can't find setChildrenDrawingOrderEnabled", e2);
                }
            }
            try {
                this.ar.invoke(this, Boolean.valueOf(z));
            } catch (Exception e3) {
                Log.e("LiveVerticalViewPager", "Error changing children drawing order", e3);
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        if (this.as == 2) {
            i3 = (i2 - 1) - i3;
        }
        return ((c) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(this.at.get(i3), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLayoutParams(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f;
    }

    public int getOffscreenPageLimit() {
        return this.G;
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w("LiveVerticalViewPager", "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.G) {
            this.G = i2;
            d();
        }
    }

    public void setPageMargin(int i2) {
        int i3 = this.v;
        this.v = i2;
        int height = getHeight();
        a(height, height, i2, i3);
        requestLayout();
    }

    public int getPageMargin() {
        return this.v;
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.w = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageMarginDrawable(int i2) {
        setPageMarginDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDrawable(i2));
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.w;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.w;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    float a(float f2) {
        return (float) Math.sin((float) ((f2 - 0.5f) * 0.4712389167638204d));
    }

    void a(int i2, int i3, int i4) {
        int scrollY;
        int abs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.s;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            scrollY = this.t ? this.s.getCurrY() : this.s.getStartY();
            this.s.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollY = getScrollY();
        }
        int i5 = scrollY;
        int scrollX = getScrollX();
        int i6 = i2 - scrollX;
        int i7 = i3 - i5;
        if (i6 == 0 && i7 == 0) {
            a(false);
            d();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientHeight = getClientHeight();
        int i8 = clientHeight / 2;
        float f2 = clientHeight;
        float f3 = i8;
        float a2 = f3 + (a(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f2)) * f3);
        int abs2 = Math.abs(i4);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(a2 / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i6) / ((f2 * this.n.getPageWidth(this.o)) + this.v)) + 1.0f) * 100.0f);
        }
        int min = Math.min(abs, 600);
        this.t = false;
        int i9 = this.ax;
        this.s.startScroll(scrollX, i5, i6, i7, i9 > 0 ? i9 : min);
        ViewCompat.postInvalidateOnAnimation(this);
    }

    b b(int i2, int i3) {
        b bVar = new b();
        bVar.b = i2;
        bVar.a = this.n.instantiateItem(this, i2);
        bVar.d = this.n.getPageWidth(i2);
        if (i3 < 0 || i3 >= this.k.size()) {
            this.k.add(bVar);
        } else {
            this.k.add(i3, bVar);
        }
        return bVar;
    }

    void c() {
        int count = this.n.getCount();
        this.h = count;
        boolean z = this.k.size() < (this.G * 2) + 1 && this.k.size() < count;
        int i2 = this.o;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < this.k.size()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.k.get(i3), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int itemPosition = this.n.getItemPosition(bVar.a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.k.remove(i3);
                    i3--;
                    if (!z2) {
                        this.n.startUpdate(this);
                        z2 = true;
                    }
                    this.n.destroyItem(this, bVar.b, bVar.a);
                    if (this.o == bVar.b) {
                        i2 = Math.max(0, Math.min(this.o, count - 1));
                    }
                } else if (bVar.b != itemPosition) {
                    if (bVar.b == this.o) {
                        i2 = itemPosition;
                    }
                    bVar.b = itemPosition;
                }
                z = true;
            }
            i3++;
        }
        if (z2) {
            this.n.finishUpdate(this);
        }
        Collections.sort(this.k, i);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(getChildAt(i4).getLayoutParams(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!cVar.a) {
                    cVar.c = 0.0f;
                }
            }
            a(i2, false, true);
            requestLayout();
        }
    }

    void d() {
        a(this.o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
    
        if (r10.b == r17.o) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        r10 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a(int r18) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.a(int):void");
    }

    private void n() {
        if (this.as != 0) {
            ArrayList<View> arrayList = this.at;
            if (arrayList == null) {
                this.at = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                this.at.add(getChildAt(i2));
            }
            Collections.sort(this.at, au);
        }
    }

    private void a(b bVar, int i2, b bVar2) {
        b bVar3;
        b bVar4;
        int count = this.n.getCount();
        int clientHeight = getClientHeight();
        float f2 = clientHeight > 0 ? this.v / clientHeight : 0.0f;
        if (bVar2 != null) {
            int i3 = bVar2.b;
            if (i3 < bVar.b) {
                float f3 = bVar2.e + bVar2.d + f2;
                int i4 = i3 + 1;
                int i5 = 0;
                while (i4 <= bVar.b && i5 < this.k.size()) {
                    Object preCheckCast = ZeusTransformUtils.preCheckCast(this.k.get(i5), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    while (true) {
                        bVar4 = (b) preCheckCast;
                        if (i4 <= bVar4.b || i5 >= this.k.size() - 1) {
                            break;
                        }
                        i5++;
                        preCheckCast = ZeusTransformUtils.preCheckCast(this.k.get(i5), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                    while (i4 < bVar4.b) {
                        f3 += this.n.getPageWidth(i4) + f2;
                        i4++;
                    }
                    bVar4.e = f3;
                    f3 += bVar4.d + f2;
                    i4++;
                }
            } else if (i3 > bVar.b) {
                int size = this.k.size() - 1;
                float f4 = bVar2.e;
                while (true) {
                    i3--;
                    if (i3 < bVar.b || size < 0) {
                        break;
                    }
                    Object preCheckCast2 = ZeusTransformUtils.preCheckCast(this.k.get(size), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    while (true) {
                        bVar3 = (b) preCheckCast2;
                        if (i3 >= bVar3.b || size <= 0) {
                            break;
                        }
                        size--;
                        preCheckCast2 = ZeusTransformUtils.preCheckCast(this.k.get(size), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                    while (i3 > bVar3.b) {
                        f4 -= this.n.getPageWidth(i3) + f2;
                        i3--;
                    }
                    f4 -= bVar3.d + f2;
                    bVar3.e = f4;
                }
            }
        }
        int size2 = this.k.size();
        float f5 = bVar.e;
        int i6 = bVar.b - 1;
        this.z = bVar.b == 0 ? bVar.e : -3.4028235E38f;
        int i7 = count - 1;
        this.A = bVar.b == i7 ? (bVar.e + bVar.d) - 1.0f : Float.MAX_VALUE;
        int i8 = i2 - 1;
        while (i8 >= 0) {
            b bVar5 = (b) ZeusTransformUtils.preCheckCast(this.k.get(i8), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            while (i6 > bVar5.b) {
                f5 -= this.n.getPageWidth(i6) + f2;
                i6--;
            }
            f5 -= bVar5.d + f2;
            bVar5.e = f5;
            if (bVar5.b == 0) {
                this.z = f5;
            }
            i8--;
            i6--;
        }
        float f6 = bVar.e + bVar.d + f2;
        int i9 = bVar.b + 1;
        int i10 = i2 + 1;
        while (i10 < size2) {
            b bVar6 = (b) ZeusTransformUtils.preCheckCast(this.k.get(i10), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            while (i9 < bVar6.b) {
                f6 += this.n.getPageWidth(i9) + f2;
                i9++;
            }
            if (bVar6.b == i7) {
                this.A = (bVar6.d + f6) - 1.0f;
            }
            bVar6.e = f6;
            f6 += bVar6.d + f2;
            i10++;
            i9++;
        }
        this.ak = false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class h extends View.BaseSavedState {
        public static final Parcelable.Creator<h> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<h>() { // from class: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.h.1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i) {
                return new h[i];
            }
        });
        int a;
        Parcelable b;
        ClassLoader c;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeParcelable(this.b, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.a + "}";
        }

        h(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.a = parcel.readInt();
            this.b = parcel.readParcelable(classLoader);
            this.c = classLoader;
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2 = (Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(parcelable2, h.class)) {
            super.onRestoreInstanceState(parcelable2);
            return;
        }
        h hVar = (h) ZeusTransformUtils.preCheckCast(parcelable2, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onRestoreInstanceState(hVar.getSuperState());
        PagerAdapter pagerAdapter = this.n;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(hVar.b, hVar.c);
            a(hVar.a, false, true);
        } else {
            this.p = hVar.a;
            this.q = hVar.b;
            this.r = hVar.c;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        c cVar = (c) ZeusTransformUtils.preCheckCast(layoutParams, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        cVar.a |= ZeusTransformUtils.instanceOf(view, a.class);
        if (this.D) {
            if (cVar != null && cVar.a) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            cVar.d = true;
            addViewInLayout(view, i2, layoutParams);
            return;
        }
        super.addView(view, i2, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        try {
            if (this.D) {
                removeViewInLayout(view);
            } else {
                super.removeView(view);
            }
        } catch (NullPointerException e2) {
            com.bytedance.android.live.core.b.a.b("ttlive_exception", e2);
        }
    }

    b a(View view) {
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.k.get(i2), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (this.n.isViewFromObject(view, bVar.a)) {
                return bVar;
            }
        }
        return null;
    }

    b b(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent == null || !ZeusTransformUtils.instanceOf(parent, View.class)) {
                    return null;
                }
                view = (View) ZeusTransformUtils.preCheckCast(parent, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } else {
                return a(view);
            }
        }
    }

    b b(int i2) {
        for (int i3 = 0; i3 < this.k.size(); i3++) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.k.get(i3), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar.b == i2) {
                return bVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.aj = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i3 != i5) {
            int i6 = this.v;
            a(i3, i5, i6, i6);
        }
    }

    private void a(int i2, int i3, int i4, int i5) {
        if (i3 > 0 && !this.k.isEmpty()) {
            if (!this.s.isFinished()) {
                this.s.setFinalY(getCurrentItem() * getClientHeight());
                return;
            } else {
                scrollTo(getScrollX(), (int) ((getScrollY() / (((i3 - getPaddingTop()) - getPaddingBottom()) + i5)) * (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)));
                return;
            }
        }
        b b2 = b(this.o);
        int min = (int) ((b2 != null ? Math.min(b2.e, this.A) : 0.0f) * ((i2 - getPaddingTop()) - getPaddingBottom()));
        if (min != getScrollY()) {
            a(false);
            scrollTo(getScrollX(), min);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void computeScroll() {
        this.t = true;
        if (!this.s.isFinished() && this.s.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.s.getCurrX();
            int currY = this.s.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!d(currY)) {
                    this.s.abortAnimation();
                    scrollTo(currX, 0);
                }
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        a(true);
    }

    private boolean d(int i2) {
        if (this.k.size() == 0) {
            if (this.aj) {
                return false;
            }
            this.al = false;
            a(0, 0.0f, 0);
            if (this.al) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        b p = p();
        int clientHeight = getClientHeight();
        int i3 = this.v;
        int i4 = clientHeight + i3;
        float f2 = clientHeight;
        int i5 = p.b;
        float f3 = ((i2 / f2) - p.e) / (p.d + (i3 / f2));
        this.al = false;
        a(i5, f3, (int) (i4 * f3));
        if (this.al) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.am
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = 0
            if (r0 <= 0) goto L76
            int r0 = r12.getScrollY()
            int r3 = r12.getPaddingTop()
            int r4 = r12.getPaddingBottom()
            int r5 = r12.getHeight()
            int r6 = r12.getChildCount()
            r7 = 0
        L1c:
            if (r7 >= r6) goto L76
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            java.lang.Class<com.bytedance.android.livesdk.widget.LiveVerticalViewPager$c> r10 = com.bytedance.android.livesdk.widget.LiveVerticalViewPager.c.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r10, r1)
            com.bytedance.android.livesdk.widget.LiveVerticalViewPager$c r9 = (com.bytedance.android.livesdk.widget.LiveVerticalViewPager.c) r9
            boolean r10 = r9.a
            if (r10 != 0) goto L33
            goto L73
        L33:
            int r9 = r9.b
            r9 = r9 & 112(0x70, float:1.57E-43)
            r10 = 16
            if (r9 == r10) goto L58
            r10 = 48
            if (r9 == r10) goto L52
            r10 = 80
            if (r9 == r10) goto L45
            r9 = r3
            goto L67
        L45:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredHeight()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredHeight()
            int r4 = r4 + r10
            goto L64
        L52:
            int r9 = r8.getHeight()
            int r9 = r9 + r3
            goto L67
        L58:
            int r9 = r8.getMeasuredHeight()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L64:
            r11 = r9
            r9 = r3
            r3 = r11
        L67:
            int r3 = r3 + r0
            int r10 = r8.getTop()
            int r3 = r3 - r10
            if (r3 == 0) goto L72
            r8.offsetTopAndBottom(r3)
        L72:
            r3 = r9
        L73:
            int r7 = r7 + 1
            goto L1c
        L76:
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = r12.an
            if (r0 == 0) goto L7d
            r0.onPageScrolled(r13, r14, r15)
        L7d:
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = r12.ao
            if (r0 == 0) goto L84
            r0.onPageScrolled(r13, r14, r15)
        L84:
            androidx.viewpager.widget.ViewPager$PageTransformer r13 = r12.aq
            if (r13 == 0) goto Lbb
            int r13 = r12.getScrollY()
            int r14 = r12.getChildCount()
        L90:
            if (r2 >= r14) goto Lbb
            android.view.View r15 = r12.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            java.lang.Class<com.bytedance.android.livesdk.widget.LiveVerticalViewPager$c> r3 = com.bytedance.android.livesdk.widget.LiveVerticalViewPager.c.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            com.bytedance.android.livesdk.widget.LiveVerticalViewPager$c r0 = (com.bytedance.android.livesdk.widget.LiveVerticalViewPager.c) r0
            boolean r0 = r0.a
            if (r0 == 0) goto La7
            goto Lb8
        La7:
            int r0 = r15.getTop()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.ViewPager$PageTransformer r3 = r12.aq
            r3.transformPage(r15, r0)
        Lb8:
            int r2 = r2 + 1
            goto L90
        Lbb:
            r13 = 1
            r12.al = r13
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.a(int, float, int):void");
    }

    private void a(boolean z) {
        boolean z2 = this.aw == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.s.isFinished()) {
                this.s.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.s.getCurrX();
                int currY = this.s.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currY != scrollY) {
                        d(currY);
                    }
                }
            }
        }
        this.F = false;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.k.get(i2), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar.c) {
                bVar.c = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.postOnAnimation(this, this.av);
            } else {
                this.av.run();
            }
        }
    }

    private boolean a(float f2, float f3) {
        return (f2 < ((float) this.K) && f3 > 0.0f) || (f2 > ((float) (getHeight() - this.K)) && f3 < 0.0f);
    }

    private void b(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ViewCompat.setLayerType(getChildAt(i2), z ? 2 : 0, (Paint) null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!isEnabled() || !this.ab || !this.ac) {
            return false;
        }
        try {
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        }
        if (this.W) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.H) {
                    return true;
                }
                if (this.I) {
                    return false;
                }
            }
            if (action == 0) {
                this.M = motionEvent.getX();
                this.O = motionEvent.getX();
                this.N = motionEvent.getY();
                this.P = motionEvent.getY();
                this.Q = MotionEventCompat.getPointerId(motionEvent, 0);
                this.I = false;
                this.t = true;
                this.s.computeScrollOffset();
                if (this.aw == 2 && Math.abs(this.s.getFinalY() - this.s.getCurrY()) > this.V) {
                    this.s.abortAnimation();
                    this.F = false;
                    d();
                    this.H = true;
                    c(true);
                    setScrollState(1);
                } else {
                    a(false);
                    this.H = false;
                }
            } else if (action == 2) {
                int i2 = this.Q;
                if (i2 != -1) {
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i2);
                    float y = MotionEventCompat.getY(motionEvent, findPointerIndex);
                    float f2 = y - this.N;
                    float abs = Math.abs(f2);
                    float x = MotionEventCompat.getX(motionEvent, findPointerIndex);
                    float abs2 = Math.abs(x - this.O);
                    if (f2 != 0.0f && !a(this.N, f2) && a(this, false, (int) f2, (int) x, (int) y)) {
                        this.M = x;
                        this.N = y;
                        this.I = true;
                        return false;
                    }
                    int i3 = this.L;
                    if (abs > i3 && ((!(z = this.ai) && 0.5f * abs > abs2) || (z && abs > abs2))) {
                        this.H = true;
                        c(true);
                        setScrollState(1);
                        this.N = f2 > 0.0f ? this.P + this.L : this.P - this.L;
                        this.M = x;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > i3) {
                        this.I = true;
                    }
                    if (this.H && c(y)) {
                        ViewCompat.postInvalidateOnAnimation(this);
                    }
                }
            } else if (action == 6) {
                b(motionEvent);
            }
            if (this.R == null) {
                this.R = VelocityTracker.obtain();
            }
            this.R.addMovement(motionEvent);
            return this.H;
        }
        o();
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter pagerAdapter;
        if (!isEnabled() || !this.ab || !this.ac) {
            return false;
        }
        try {
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        }
        if (this.W) {
            return true;
        }
        if ((motionEvent.getAction() != 0 || motionEvent.getEdgeFlags() == 0) && (pagerAdapter = this.n) != null && pagerAdapter.getCount() != 0) {
            if (this.R == null) {
                this.R = VelocityTracker.obtain();
            }
            this.R.addMovement(motionEvent);
            int action = motionEvent.getAction() & 255;
            if (action == 0) {
                this.s.abortAnimation();
                this.F = false;
                d();
                this.O = motionEvent.getX();
                this.M = motionEvent.getX();
                this.N = motionEvent.getY();
                this.P = motionEvent.getY();
                this.Q = MotionEventCompat.getPointerId(motionEvent, 0);
                com.bytedance.android.livesdk.ao.b.bt.setValue(false);
            } else if (action == 1) {
                if (this.H) {
                    VelocityTracker velocityTracker = this.R;
                    velocityTracker.computeCurrentVelocity(1000, this.T);
                    int yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.Q);
                    this.F = true;
                    int clientHeight = getClientHeight();
                    int scrollY = getScrollY();
                    b p = p();
                    float f2 = clientHeight;
                    a(a(p.b, ((scrollY / f2) - p.e) / (p.d + (this.v / f2)), yVelocity, (int) (MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.Q)) - this.P)), true, true, yVelocity);
                    r1 = o();
                }
                com.bytedance.android.livesdk.ao.b.bt.setValue(true);
            } else if (action == 2) {
                if (!this.H) {
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.Q);
                    if (findPointerIndex == -1) {
                        r1 = o();
                    } else {
                        float y = MotionEventCompat.getY(motionEvent, findPointerIndex);
                        float abs = Math.abs(y - this.N);
                        float x = MotionEventCompat.getX(motionEvent, findPointerIndex);
                        float abs2 = Math.abs(x - this.M);
                        if (abs > this.L && abs > abs2) {
                            this.H = true;
                            c(true);
                            float f3 = this.P;
                            this.N = y - f3 > 0.0f ? f3 + this.L : f3 - this.L;
                            this.M = x;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                r1 = this.H ? c(MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.Q))) | false : false;
                com.bytedance.android.livesdk.ao.b.bt.setValue(false);
            } else if (action == 3) {
                if (this.H) {
                    a(this.o, true, 0, false);
                    r1 = o();
                }
                com.bytedance.android.livesdk.ao.b.bt.setValue(true);
            } else if (action == 5) {
                int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                this.N = MotionEventCompat.getY(motionEvent, actionIndex);
                this.Q = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            } else if (action == 6) {
                b(motionEvent);
                this.N = MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.Q));
            }
            if (r1) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
            return true;
        }
        return false;
    }

    private boolean o() {
        this.Q = -1;
        q();
        return this.ad.onRelease() | this.ae.onRelease();
    }

    private void c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private boolean c(float f2) {
        boolean z;
        float f3 = this.N - f2;
        this.N = f2;
        float scrollY = getScrollY() + f3;
        float clientHeight = getClientHeight();
        float f4 = this.z * clientHeight;
        float f5 = this.A * clientHeight;
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.k.get(0), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList<b> arrayList = this.k;
        boolean z2 = true;
        b bVar2 = (b) ZeusTransformUtils.preCheckCast(arrayList.get(arrayList.size() - 1), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar.b != 0) {
            f4 = bVar.e * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (bVar2.b != this.n.getCount() - 1) {
            f5 = bVar2.e * clientHeight;
            z2 = false;
        }
        if (scrollY < f4) {
            r4 = z ? this.ad.onPull(Math.abs(f4 - scrollY) / clientHeight) : false;
            scrollY = f4;
        } else if (scrollY > f5) {
            r4 = z2 ? this.ae.onPull(Math.abs(scrollY - f5) / clientHeight) : false;
            scrollY = f5;
        }
        int i2 = (int) scrollY;
        this.M += scrollY - i2;
        scrollTo(getScrollX(), i2);
        d(i2);
        return r4;
    }

    private b p() {
        int i2;
        int clientHeight = getClientHeight();
        float f2 = 0.0f;
        float scrollY = clientHeight > 0 ? getScrollY() / clientHeight : 0.0f;
        float f3 = clientHeight > 0 ? this.v / clientHeight : 0.0f;
        b bVar = null;
        float f4 = 0.0f;
        int i3 = -1;
        int i4 = 0;
        boolean z = true;
        while (i4 < this.k.size()) {
            b bVar2 = (b) ZeusTransformUtils.preCheckCast(this.k.get(i4), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!z && bVar2.b != (i2 = i3 + 1)) {
                bVar2 = this.l;
                bVar2.e = f2 + f4 + f3;
                bVar2.b = i2;
                bVar2.d = this.n.getPageWidth(bVar2.b);
                i4--;
            }
            f2 = bVar2.e;
            float f5 = bVar2.d + f2 + f3;
            if (!z && scrollY < f2) {
                return bVar;
            }
            if (scrollY < f5 || i4 == this.k.size() - 1) {
                return bVar2;
            }
            i3 = bVar2.b;
            f4 = bVar2.d;
            i4++;
            bVar = bVar2;
            z = false;
        }
        return bVar;
    }

    public void e() {
        f = 0.2f;
    }

    public void f() {
        this.ai = true;
    }

    private int a(int i2, float f2, int i3, int i4) {
        if (Math.abs(i4) <= this.U || Math.abs(i3) <= this.S) {
            i2 = (int) (i2 + f2 + (i2 >= this.o ? f + 0.6f : 0.4f));
        } else if (i3 <= 0) {
            i2++;
        }
        if (this.k.size() <= 0) {
            return i2;
        }
        return Math.max(((b) ZeusTransformUtils.preCheckCast(this.k.get(0), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b, Math.min(i2, ((b) ZeusTransformUtils.preCheckCast(this.k.get(r4.size() - 1), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00cc A[Catch: all -> 0x00dd, TryCatch #0 {all -> 0x00dd, blocks: (B:2:0x0000, B:5:0x000d, B:7:0x0011, B:10:0x0018, B:12:0x00cc, B:15:0x00d0, B:17:0x00d4, B:18:0x00d6, B:20:0x00da, B:23:0x0025, B:25:0x002d, B:27:0x0063, B:29:0x0069, B:30:0x0073, B:32:0x007b, B:34:0x00bc, B:36:0x00c2), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d0 A[Catch: all -> 0x00dd, TryCatch #0 {all -> 0x00dd, blocks: (B:2:0x0000, B:5:0x000d, B:7:0x0011, B:10:0x0018, B:12:0x00cc, B:15:0x00d0, B:17:0x00d4, B:18:0x00d6, B:20:0x00da, B:23:0x0025, B:25:0x002d, B:27:0x0063, B:29:0x0069, B:30:0x0073, B:32:0x007b, B:34:0x00bc, B:36:0x00c2), top: B:1:0x0000 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r10) {
        /*
            r9 = this;
            super.draw(r10)     // Catch: java.lang.Throwable -> Ldd
            int r0 = androidx.core.view.ViewCompat.getOverScrollMode(r9)     // Catch: java.lang.Throwable -> Ldd
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L25
            if (r0 != r2) goto L18
            androidx.viewpager.widget.PagerAdapter r0 = r9.n     // Catch: java.lang.Throwable -> Ldd
            if (r0 == 0) goto L18
            int r0 = r0.getCount()     // Catch: java.lang.Throwable -> Ldd
            if (r0 <= r2) goto L18
            goto L25
        L18:
            androidx.core.widget.EdgeEffectCompat r10 = r9.ad     // Catch: java.lang.Throwable -> Ldd
            r10.finish()     // Catch: java.lang.Throwable -> Ldd
            androidx.core.widget.EdgeEffectCompat r10 = r9.ae     // Catch: java.lang.Throwable -> Ldd
            r10.finish()     // Catch: java.lang.Throwable -> Ldd
            r3 = 0
            goto Lca
        L25:
            androidx.core.widget.EdgeEffectCompat r0 = r9.ad     // Catch: java.lang.Throwable -> Ldd
            boolean r0 = r0.isFinished()     // Catch: java.lang.Throwable -> Ldd
            if (r0 != 0) goto L72
            int r0 = r10.save()     // Catch: java.lang.Throwable -> Ldd
            int r3 = r9.getHeight()     // Catch: java.lang.Throwable -> Ldd
            int r4 = r9.getWidth()     // Catch: java.lang.Throwable -> Ldd
            int r5 = r9.getPaddingLeft()     // Catch: java.lang.Throwable -> Ldd
            int r4 = r4 - r5
            int r5 = r9.getPaddingRight()     // Catch: java.lang.Throwable -> Ldd
            int r4 = r4 - r5
            int r5 = r9.getPaddingLeft()     // Catch: java.lang.Throwable -> Ldd
            float r5 = (float) r5     // Catch: java.lang.Throwable -> Ldd
            float r6 = r9.z     // Catch: java.lang.Throwable -> Ldd
            float r7 = (float) r3     // Catch: java.lang.Throwable -> Ldd
            float r6 = r6 * r7
            r10.translate(r5, r6)     // Catch: java.lang.Throwable -> Ldd
            androidx.core.widget.EdgeEffectCompat r5 = r9.ad     // Catch: java.lang.Throwable -> Ldd
            r5.setSize(r4, r3)     // Catch: java.lang.Throwable -> Ldd
            androidx.core.widget.EdgeEffectCompat r3 = r9.ad     // Catch: java.lang.Throwable -> Ldd
            boolean r3 = r3.draw(r10)     // Catch: java.lang.Throwable -> Ldd
            r3 = r3 | r1
            r10.restoreToCount(r0)     // Catch: java.lang.Throwable -> Ldd
            boolean r0 = r9.af     // Catch: java.lang.Throwable -> Ldd
            if (r0 != 0) goto L73
            r9.af = r2     // Catch: java.lang.Throwable -> Ldd
            com.bytedance.android.livesdk.widget.LiveVerticalViewPager$f r0 = r9.ah     // Catch: java.lang.Throwable -> Ldd
            if (r0 == 0) goto L73
            com.bytedance.android.livesdk.widget.LiveVerticalViewPager$5 r0 = new com.bytedance.android.livesdk.widget.LiveVerticalViewPager$5     // Catch: java.lang.Throwable -> Ldd
            r0.<init>()     // Catch: java.lang.Throwable -> Ldd
            r9.post(r0)     // Catch: java.lang.Throwable -> Ldd
            goto L73
        L72:
            r3 = 0
        L73:
            androidx.core.widget.EdgeEffectCompat r0 = r9.ae     // Catch: java.lang.Throwable -> Ldd
            boolean r0 = r0.isFinished()     // Catch: java.lang.Throwable -> Ldd
            if (r0 != 0) goto Lca
            int r0 = r10.save()     // Catch: java.lang.Throwable -> Ldd
            int r4 = r9.getHeight()     // Catch: java.lang.Throwable -> Ldd
            int r5 = r9.getWidth()     // Catch: java.lang.Throwable -> Ldd
            int r6 = r9.getPaddingLeft()     // Catch: java.lang.Throwable -> Ldd
            int r5 = r5 - r6
            int r6 = r9.getPaddingRight()     // Catch: java.lang.Throwable -> Ldd
            int r5 = r5 - r6
            r6 = 1127481344(0x43340000, float:180.0)
            r10.rotate(r6)     // Catch: java.lang.Throwable -> Ldd
            int r6 = -r5
            int r7 = r9.getPaddingLeft()     // Catch: java.lang.Throwable -> Ldd
            int r6 = r6 - r7
            float r6 = (float) r6     // Catch: java.lang.Throwable -> Ldd
            float r7 = r9.A     // Catch: java.lang.Throwable -> Ldd
            r8 = 1065353216(0x3f800000, float:1.0)
            float r7 = r7 + r8
            float r7 = -r7
            float r8 = (float) r4     // Catch: java.lang.Throwable -> Ldd
            float r7 = r7 * r8
            r10.translate(r6, r7)     // Catch: java.lang.Throwable -> Ldd
            androidx.core.widget.EdgeEffectCompat r6 = r9.ae     // Catch: java.lang.Throwable -> Ldd
            r6.setSize(r5, r4)     // Catch: java.lang.Throwable -> Ldd
            androidx.core.widget.EdgeEffectCompat r4 = r9.ae     // Catch: java.lang.Throwable -> Ldd
            boolean r4 = r4.draw(r10)     // Catch: java.lang.Throwable -> Ldd
            r3 = r3 | r4
            r10.restoreToCount(r0)     // Catch: java.lang.Throwable -> Ldd
            boolean r10 = r9.ag     // Catch: java.lang.Throwable -> Ldd
            if (r10 != 0) goto Lca
            r9.ag = r2     // Catch: java.lang.Throwable -> Ldd
            com.bytedance.android.livesdk.widget.LiveVerticalViewPager$f r10 = r9.ah     // Catch: java.lang.Throwable -> Ldd
            if (r10 == 0) goto Lca
            com.bytedance.android.livesdk.widget.LiveVerticalViewPager$6 r10 = new com.bytedance.android.livesdk.widget.LiveVerticalViewPager$6     // Catch: java.lang.Throwable -> Ldd
            r10.<init>()     // Catch: java.lang.Throwable -> Ldd
            r9.post(r10)     // Catch: java.lang.Throwable -> Ldd
        Lca:
            if (r3 == 0) goto Ld0
            androidx.core.view.ViewCompat.postInvalidateOnAnimation(r9)     // Catch: java.lang.Throwable -> Ldd
            goto Le3
        Ld0:
            boolean r10 = r9.af     // Catch: java.lang.Throwable -> Ldd
            if (r10 == 0) goto Ld6
            r9.af = r1     // Catch: java.lang.Throwable -> Ldd
        Ld6:
            boolean r10 = r9.ag     // Catch: java.lang.Throwable -> Ldd
            if (r10 == 0) goto Le3
            r9.ag = r1     // Catch: java.lang.Throwable -> Ldd
            goto Le3
        Ldd:
            r10 = move-exception
            java.lang.String r0 = "LiveVerticalViewPager"
            com.bytedance.android.live.core.b.a.b(r0, r10)
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.draw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f2;
        float f3;
        float f4;
        float f5;
        super.onDraw(canvas);
        if (this.v <= 0 || this.w == null || this.k.size() <= 0 || this.n == null) {
            return;
        }
        int scrollY = getScrollY();
        float height = getHeight();
        float f6 = this.v / height;
        int i2 = 0;
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.k.get(0), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        float f7 = bVar.e;
        int size = this.k.size();
        int i3 = bVar.b;
        int i4 = ((b) ZeusTransformUtils.preCheckCast(this.k.get(size - 1), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b;
        while (i3 < i4) {
            while (i3 > bVar.b && i2 < size) {
                i2++;
                bVar = (b) ZeusTransformUtils.preCheckCast(this.k.get(i2), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (i3 == bVar.b) {
                f3 = (bVar.e + bVar.d) * height;
                f2 = bVar.e + bVar.d + f6;
            } else {
                float pageWidth = this.n.getPageWidth(i3);
                float f8 = (f7 + pageWidth) * height;
                f2 = f7 + pageWidth + f6;
                f3 = f8;
            }
            int i5 = this.v;
            if (i5 + f3 > scrollY) {
                f4 = f6;
                f5 = height;
                this.w.setBounds(this.x, (int) f3, this.y, (int) (i5 + f3 + 0.5f));
                this.w.draw(canvas);
            } else {
                f4 = f6;
                f5 = height;
            }
            if (f3 > scrollY + r2) {
                return;
            }
            i3++;
            f7 = f2;
            f6 = f4;
            height = f5;
        }
    }

    public boolean g() {
        if (this.H) {
            return false;
        }
        this.W = true;
        setScrollState(1);
        this.N = 0.0f;
        this.P = 0.0f;
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker == null) {
            this.R = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.R.addMovement(obtain);
        obtain.recycle();
        this.aa = uptimeMillis;
        return true;
    }

    public void h() {
        if (!this.W) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.n != null) {
            VelocityTracker velocityTracker = this.R;
            velocityTracker.computeCurrentVelocity(1000, this.T);
            int yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.Q);
            this.F = true;
            int clientHeight = getClientHeight();
            int scrollY = getScrollY();
            b p = p();
            a(a(p.b, ((scrollY / clientHeight) - p.e) / p.d, yVelocity, (int) (this.N - this.P)), true, true, yVelocity);
        }
        q();
        this.W = false;
    }

    public void b(float f2) {
        if (!this.W) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.n == null) {
            return;
        }
        this.N += f2;
        float scrollY = getScrollY() - f2;
        float clientHeight = getClientHeight();
        float f3 = this.z * clientHeight;
        float f4 = this.A * clientHeight;
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.k.get(0), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b bVar2 = (b) ZeusTransformUtils.preCheckCast(this.k.get(r4.size() - 1), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar.b != 0) {
            f3 = bVar.e * clientHeight;
        }
        if (bVar2.b != this.n.getCount() - 1) {
            f4 = bVar2.e * clientHeight;
        }
        if (scrollY < f3) {
            scrollY = f3;
        } else if (scrollY > f4) {
            scrollY = f4;
        }
        int i2 = (int) scrollY;
        this.N += scrollY - i2;
        scrollTo(getScrollX(), i2);
        d(i2);
        MotionEvent obtain = MotionEvent.obtain(this.aa, SystemClock.uptimeMillis(), 2, 0.0f, this.N, 0);
        this.R.addMovement(obtain);
        obtain.recycle();
    }

    public boolean i() {
        return this.W;
    }

    private void b(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.Q) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.N = MotionEventCompat.getY(motionEvent, i2);
            this.Q = MotionEventCompat.getPointerId(motionEvent, i2);
            VelocityTracker velocityTracker = this.R;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void q() {
        this.H = false;
        this.I = false;
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.R = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.E != z) {
            this.E = z;
        }
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i2) {
        if (this.n == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int scrollY = getScrollY();
        return i2 < 0 ? scrollY > ((int) (((float) clientHeight) * this.z)) : i2 > 0 && scrollY < ((int) (((float) clientHeight) * this.A));
    }

    public boolean a(View view, boolean z, int i2, int i3, int i4) {
        int i5;
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i4 + scrollY;
                if (i6 >= childAt.getTop() && i6 < childAt.getBottom() && (i5 = i3 + scrollX) >= childAt.getLeft() && i5 < childAt.getRight() && a(childAt, true, i2, i5 - childAt.getLeft(), i6 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && ViewCompat.canScrollVertically(view, -i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.b = motionEvent.getX();
        this.c = motionEvent.getY();
        this.d = motionEvent.getAction();
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.a = 0;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean a(MotionEvent motionEvent) {
        this.a = 1;
        return dispatchTouchEvent(motionEvent);
    }

    @Nullable
    public MotionEvent a() {
        return MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), this.d, this.b, this.c, 0);
    }

    public float getViewTouchSlop() {
        return this.L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || a(keyEvent);
    }

    public boolean a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return c(17);
            }
            if (keyCode == 22) {
                return c(66);
            }
            if (keyCode == 61 && Build.VERSION.SDK_INT >= 11) {
                if (keyEvent.hasNoModifiers()) {
                    return c(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return c(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.findFocus()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != r6) goto Lb
        L9:
            r0 = r3
            goto L71
        Lb:
            if (r0 == 0) goto L71
            android.view.ViewParent r4 = r0.getParent()
        L11:
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            boolean r5 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r5)
            if (r5 == 0) goto L22
            if (r4 != r6) goto L1d
            r4 = 1
            goto L23
        L1d:
            android.view.ViewParent r4 = r4.getParent()
            goto L11
        L22:
            r4 = 0
        L23:
            if (r4 != 0) goto L71
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
        L39:
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            boolean r5 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r5)
            if (r5 == 0) goto L56
            java.lang.String r5 = " => "
            r4.append(r5)
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
            goto L39
        L56:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.append(r5)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "LiveVerticalViewPager"
            android.util.Log.e(r4, r0)
            goto L9
        L71:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r3.findNextFocus(r6, r0, r7)
            r4 = 130(0x82, float:1.82E-43)
            r5 = 33
            if (r3 == 0) goto Lc2
            if (r3 == r0) goto Lc2
            if (r7 != r5) goto La2
            android.graphics.Rect r1 = r6.m
            android.graphics.Rect r1 = r6.a(r1, r3)
            int r1 = r1.top
            android.graphics.Rect r2 = r6.m
            android.graphics.Rect r2 = r6.a(r2, r0)
            int r2 = r2.top
            if (r0 == 0) goto L9c
            if (r1 < r2) goto L9c
            boolean r0 = r6.j()
            goto La0
        L9c:
            boolean r0 = r3.requestFocus()
        La0:
            r2 = r0
            goto Ld5
        La2:
            if (r7 != r4) goto Ld5
            android.graphics.Rect r1 = r6.m
            android.graphics.Rect r1 = r6.a(r1, r3)
            int r1 = r1.bottom
            android.graphics.Rect r2 = r6.m
            android.graphics.Rect r2 = r6.a(r2, r0)
            int r2 = r2.bottom
            if (r0 == 0) goto Lbd
            if (r1 > r2) goto Lbd
            boolean r0 = r6.k()
            goto La0
        Lbd:
            boolean r0 = r3.requestFocus()
            goto La0
        Lc2:
            if (r7 == r5) goto Ld1
            if (r7 != r1) goto Lc7
            goto Ld1
        Lc7:
            if (r7 == r4) goto Lcc
            r0 = 2
            if (r7 != r0) goto Ld5
        Lcc:
            boolean r2 = r6.k()
            goto Ld5
        Ld1:
            boolean r2 = r6.j()
        Ld5:
            if (r2 == 0) goto Lde
            int r7 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r7)
        Lde:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.c(int):boolean");
    }

    private Rect a(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while (ZeusTransformUtils.instanceOf(parent, ViewGroup.class) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    boolean j() {
        int i2 = this.o;
        if (i2 <= 0) {
            return false;
        }
        a(i2 - 1, true);
        return true;
    }

    boolean k() {
        PagerAdapter pagerAdapter = this.n;
        if (pagerAdapter == null || this.o >= pagerAdapter.getCount() - 1) {
            return false;
        }
        a(this.o + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        b a2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (a2 = a(childAt)) != null && a2.b == this.o) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if (((i3 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) || arrayList == null) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        b a2;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (a2 = a(childAt)) != null && a2.b == this.o) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        b a2;
        int childCount = getChildCount();
        int i5 = -1;
        if ((i2 & 2) != 0) {
            i5 = childCount;
            i3 = 0;
            i4 = 1;
        } else {
            i3 = childCount - 1;
            i4 = -1;
        }
        while (i3 != i5) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (a2 = a(childAt)) != null && a2.b == this.o && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i3 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        b a2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (a2 = a(childAt)) != null && a2.b == this.o && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return ZeusTransformUtils.instanceOf(layoutParams, c.class) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class d extends AccessibilityDelegateCompat {
        d() {
        }

        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            AccessibilityRecordCompat obtain = AccessibilityRecordCompat.obtain();
            obtain.setScrollable(a());
            if (accessibilityEvent.getEventType() != 4096 || LiveVerticalViewPager.this.n == null) {
                return;
            }
            obtain.setItemCount(LiveVerticalViewPager.this.n.getCount());
            obtain.setFromIndex(LiveVerticalViewPager.this.o);
            obtain.setToIndex(LiveVerticalViewPager.this.o);
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName(ViewPager.class.getName());
            accessibilityNodeInfoCompat.setScrollable(a());
            if (LiveVerticalViewPager.this.canScrollVertically(1)) {
                accessibilityNodeInfoCompat.addAction(4096);
            }
            if (LiveVerticalViewPager.this.canScrollVertically(-1)) {
                accessibilityNodeInfoCompat.addAction(8192);
            }
        }

        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i == 4096) {
                if (!LiveVerticalViewPager.this.canScrollVertically(1)) {
                    return false;
                }
                LiveVerticalViewPager liveVerticalViewPager = LiveVerticalViewPager.this;
                liveVerticalViewPager.setCurrentItem(liveVerticalViewPager.o + 1);
                return true;
            }
            if (i != 8192 || !LiveVerticalViewPager.this.canScrollVertically(-1)) {
                return false;
            }
            LiveVerticalViewPager liveVerticalViewPager2 = LiveVerticalViewPager.this;
            liveVerticalViewPager2.setCurrentItem(liveVerticalViewPager2.o - 1);
            return true;
        }

        private boolean a() {
            return LiveVerticalViewPager.this.n != null && LiveVerticalViewPager.this.n.getCount() > 1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class g extends DataSetObserver {
        private g() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            LiveVerticalViewPager.this.c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            LiveVerticalViewPager.this.c();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c extends ViewGroup.LayoutParams {
        public boolean a;
        public int b;
        float c;
        boolean d;
        int e;
        int f;

        public c() {
            super(-1, -1);
            this.c = 0.0f;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public c(android.content.Context r3, android.util.AttributeSet r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                android.content.Context r3 = (android.content.Context) r3
                java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.util.AttributeSet r4 = (android.util.AttributeSet) r4
                r2.<init>(r3, r4)
                r0 = 0
                r2.c = r0
                int[] r0 = com.bytedance.android.livesdk.widget.LiveVerticalViewPager.l()
                android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0)
                r4 = 0
                r0 = 48
                int r4 = r3.getInteger(r4, r0)
                r2.b = r4
                r3.recycle()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.c.<init>(android.content.Context, android.util.AttributeSet):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class i implements Comparator<View> {
        i() {
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(View view, View view2) {
            return a((View) ZeusTransformUtils.preCheckCast(view, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (View) ZeusTransformUtils.preCheckCast(view2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public int a(View view, View view2) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            c cVar2 = (c) ZeusTransformUtils.preCheckCast(view2.getLayoutParams(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar.a != cVar2.a) {
                return cVar.a ? 1 : -1;
            }
            return cVar.e - cVar2.e;
        }
    }

    void a(PagerAdapter pagerAdapter, g gVar) {
        try {
            e.set(pagerAdapter, gVar);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        }
    }
}
