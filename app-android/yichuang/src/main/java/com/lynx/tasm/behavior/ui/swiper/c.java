package com.lynx.tasm.behavior.ui.swiper;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Scroller;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewPager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends ViewGroup {
    private boolean A;
    private int B;
    private int C;
    private float D;
    private float E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private boolean K;
    private final GestureDetector L;
    private int a;
    private boolean b;
    private int c;
    private final Scroller d;
    private boolean e;
    private int f;
    private int g;
    private boolean h;
    private final int i;
    private final int j;
    private final float k;
    private int l;
    private int m;
    private float n;
    private b o;
    private com.lynx.tasm.behavior.ui.swiper.a p;
    private final List<d> q;
    private int r;
    private boolean s;
    private boolean t;
    private boolean u;
    private InterfaceC0160c v;
    private boolean w;
    private Boolean x;
    private Boolean y;
    private boolean z;

    /* compiled from: ViewPager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(int i, int i2);
    }

    /* compiled from: ViewPager.java */
    /* renamed from: com.lynx.tasm.behavior.ui.swiper.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface InterfaceC0160c {
        void a(View view);

        void a(View view, int i);
    }

    public c(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            r4.<init>(r5, r6)
            r6 = -1
            r4.a = r6
            r0 = 1
            r4.b = r0
            r2 = 300(0x12c, float:4.2E-43)
            r4.c = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            r4.n = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r4.q = r2
            r4.t = r0
            r0 = 0
            r4.u = r0
            r4.w = r0
            r4.z = r0
            r4.A = r0
            r4.B = r0
            r4.C = r6
            r4.F = r6
            r4.G = r6
            r4.H = r6
            r4.I = r6
            r4.J = r6
            r4.K = r0
            android.view.GestureDetector r6 = new android.view.GestureDetector
            com.lynx.tasm.behavior.ui.swiper.c$1 r0 = new com.lynx.tasm.behavior.ui.swiper.c$1
            r0.<init>()
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r2.<init>(r3)
            r6.<init>(r0, r2)
            r4.L = r6
            android.content.res.Resources r6 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r4, r1)
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            float r6 = r6.density
            r0 = 1142292480(0x44160000, float:600.0)
            float r6 = r6 * r0
            int r6 = (int) r6
            r4.j = r6
            r4.i = r6
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r5)
            int r6 = r6.getScaledTouchSlop()
            float r6 = (float) r6
            r4.k = r6
            android.widget.Scroller r6 = new android.widget.Scroller
            android.view.animation.LinearInterpolator r0 = new android.view.animation.LinearInterpolator
            r0.<init>()
            r6.<init>(r5, r0)
            r4.d = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.swiper.c.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public void a(int i) {
        this.c = i;
    }

    public void a(b bVar) {
        this.o = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(d dVar) {
        this.q.add(dVar);
    }

    public void b(int i) {
        if (i < 0) {
            i = 0;
        }
        this.f = i;
        a(this.p);
    }

    public void a(int i, boolean z) {
        int i2;
        if (this.r < 1 || getChildCount() < 1) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        int b2 = b();
        int r = r() + (b2 / 2);
        int s = s();
        View l = l();
        int i3 = ((a) ZeusTransformUtils.preCheckCast(l.getLayoutParams(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
        if (i == i3) {
            return;
        }
        int i4 = this.f;
        int i5 = (i - i3) * (b2 + i4);
        if (this.z && this.e && !this.A && (i2 = this.r) > 2) {
            if (i == 0 && i3 == i2 - 1) {
                i += i2;
            } else if (i == i2 - 1 && i3 == 0) {
                i -= i2;
            }
            i5 = (i - i3) * (b2 + i4);
        }
        int e = (((e(l) - s) + f(l)) - s) / 2;
        Iterator<d> it = this.q.iterator();
        while (it.hasNext()) {
            ((d) ZeusTransformUtils.preCheckCast(it.next(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(getScrollX(), getScrollY());
        }
        if (q()) {
            this.d.startScroll(s, 0, (e - r) - i5, 0, z ? this.c : 0);
        } else if (e()) {
            this.d.startScroll(0, s, 0, (e - r) + i5, z ? this.c : 0);
        } else {
            this.d.startScroll(s, 0, i5 + (e - r), 0, z ? this.c : 0);
        }
        invalidate();
    }

    public void a(boolean z) {
        this.t = z;
    }

    public int a() {
        return this.a;
    }

    public void b(boolean z) {
        this.e = z;
    }

    public void c(int i) {
        this.n = -1.0f;
        this.l = i;
        a(this.p);
    }

    public void a(float f) {
        this.l = -1;
        this.n = f;
        a(this.p);
    }

    public void d(int i) {
        int i2 = this.m;
        this.m = i;
        if (e()) {
            scrollBy(0, i2 - i);
        } else {
            scrollBy(i2 - i, 0);
        }
    }

    public void a(com.lynx.tasm.behavior.ui.swiper.a aVar) {
        if (this.p != null) {
            int childCount = getChildCount();
            while (true) {
                childCount--;
                if (childCount <= -1) {
                    break;
                } else {
                    a(getChildAt(childCount));
                }
            }
        } else {
            removeAllViews();
        }
        this.p = aVar;
        if (aVar == null) {
            return;
        }
        this.r = aVar.a();
        if (e()) {
            setScrollY((-c()) - getPaddingTop());
        } else {
            setScrollX((-c()) - getPaddingLeft());
        }
        requestLayout();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        super.setPadding(i, i2, i3, i4);
        if (e()) {
            scrollBy(0, paddingLeft - i);
        } else {
            scrollBy(paddingLeft - i, 0);
        }
    }

    private void a(View view) {
        removeView(view);
        InterfaceC0160c interfaceC0160c = this.v;
        if (interfaceC0160c != null) {
            interfaceC0160c.a(view);
        }
        this.p.a(this, ((a) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a, view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public int b() {
        int g;
        int i = this.l;
        if (i > 0) {
            return i;
        }
        if (e()) {
            g = t();
        } else {
            g = g();
        }
        return this.n > 0.0f ? (int) Math.ceil(g * r1) : g;
    }

    public int c() {
        return this.m;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalStateException();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
    }

    private int g() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        h();
        i();
    }

    private void h() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (childCount <= -1) {
                return;
            } else {
                b(getChildAt(childCount));
            }
        }
    }

    private void b(View view) {
        int makeMeasureSpec;
        int c;
        if (e()) {
            makeMeasureSpec = d(view);
            c = View.MeasureSpec.makeMeasureSpec(b(), 1073741824);
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(b(), 1073741824);
            c = c(view);
        }
        view.measure(makeMeasureSpec, c);
    }

    private int c(View view) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar.height >= 0) {
            return View.MeasureSpec.makeMeasureSpec(aVar.height, 1073741824);
        }
        int max = Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (aVar.height == -1) {
            return View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        }
        if (aVar.height == -2) {
            return View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(0, 1073741824);
    }

    private int d(View view) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar.width >= 0) {
            return View.MeasureSpec.makeMeasureSpec(aVar.width, 1073741824);
        }
        int max = Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight());
        if (aVar.width == -1) {
            return View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        }
        if (aVar.width == -2) {
            return View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(0, 1073741824);
    }

    private void i() {
        int b2;
        int i;
        int i2;
        int i3;
        int i4;
        int measuredHeight;
        int i5;
        int i6;
        int i7;
        int i8;
        int width;
        if (this.r >= 1 && (b2 = b()) > 0) {
            int s = s();
            int i9 = this.f + b2;
            if (i9 <= 0) {
                return;
            }
            List<View> j = j();
            int i10 = s / i9;
            int i11 = s % i9;
            if (q()) {
                if (this.e) {
                    if (s > 0) {
                        i10 = i11 != 0 ? i10 + 1 : i10 % this.r;
                        width = ((getWidth() + s) - i11) + (i11 == 0 ? 0 : this.f + b2);
                    } else {
                        width = (getWidth() + s) - i11;
                    }
                    int i12 = this.r;
                    i = (i12 - i10) % i12;
                    if (i < 0) {
                        i += i12;
                    }
                    i3 = width;
                } else {
                    int paddingRight = getPaddingRight() - this.m;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= this.r - 1) {
                            i13 = 0;
                            break;
                        }
                        int i14 = i13 + 1;
                        if (s < ((this.G - paddingRight) + getWidth()) - (i14 * i9)) {
                            break;
                        } else {
                            i13 = i14;
                        }
                    }
                    i3 = ((this.G - paddingRight) + getWidth()) - (i9 * i13);
                    i = i13;
                }
                i2 = 0;
            } else {
                if (!this.e) {
                    int paddingLeft = getPaddingLeft() + this.m;
                    i = 0;
                    while (true) {
                        if (i >= this.r) {
                            i = 0;
                            break;
                        }
                        int i15 = i + 1;
                        if (s < this.F + paddingLeft + (i15 * i9)) {
                            break;
                        } else {
                            i = i15;
                        }
                    }
                    i2 = this.F + paddingLeft + (i9 * i);
                } else if (s < 0) {
                    if (i11 != 0) {
                        i10--;
                    }
                    int i16 = this.r;
                    i = ((i10 % i16) + i16) % i16;
                    i2 = ((s - (i11 == 0 ? -this.f : b2)) - i11) - this.f;
                } else {
                    i = i10 % this.r;
                    i2 = s - i11;
                }
                i3 = 0;
            }
            int max = Math.max(0, u()) + s;
            while (true) {
                View f = f(i);
                j.remove(f);
                if (q()) {
                    i2 = i3 - b2;
                } else {
                    i3 = i2 + b2;
                }
                if (e()) {
                    i6 = getPaddingLeft();
                    measuredHeight = i3;
                    i4 = glide.getMeasuredWidth() + i6;
                    i5 = i2;
                } else {
                    int paddingTop = getPaddingTop();
                    i4 = i3;
                    measuredHeight = glide.getMeasuredHeight() + paddingTop;
                    i5 = paddingTop;
                    i6 = i2;
                }
                glide.layout(i6, i5, i4, measuredHeight);
                m();
                if (q()) {
                    if (i2 > s) {
                        i3 = i2 - this.f;
                        i7 = i + 1;
                        i8 = this.r;
                        if (i7 < i8 && !this.e) {
                            break;
                        } else {
                            i = i7 % i8;
                        }
                    } else {
                        break;
                    }
                } else {
                    if (i3 >= max) {
                        break;
                    }
                    i2 = this.f + i3;
                    i7 = i + 1;
                    i8 = this.r;
                    if (i7 < i8) {
                    }
                    i = i7 % i8;
                }
            }
            Iterator<View> it = j.iterator();
            while (it.hasNext()) {
                a((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    private List<View> j() {
        int childCount = getChildCount();
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < childCount; i++) {
            linkedList.add(getChildAt(i));
        }
        return linkedList;
    }

    private View f(int i) {
        for (int childCount = getChildCount() - 1; childCount > -1; childCount--) {
            View childAt = getChildAt(childCount);
            if (((a) ZeusTransformUtils.preCheckCast(childAt.getLayoutParams(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a == i) {
                return childAt;
            }
        }
        View a2 = this.p.a(this, i);
        a aVar = new a();
        aVar.a = i;
        addViewInLayout(a2, 0, aVar, true);
        b(a2);
        return a2;
    }

    @Override // android.view.View
    public void computeScroll() {
        b bVar;
        if (this.d.computeScrollOffset()) {
            if (e()) {
                scrollTo(getScrollX(), this.d.getCurrY());
            } else {
                scrollTo(this.d.getCurrX(), getScrollY());
            }
            invalidate();
            return;
        }
        if (getChildCount() >= 1 && !this.s) {
            int i = this.a;
            int i2 = ((a) ZeusTransformUtils.preCheckCast(l().getLayoutParams(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
            this.a = i2;
            if (i != i2 && (bVar = this.o) != null) {
                bVar.a(i, i2);
            }
            Iterator<d> it = this.q.iterator();
            while (it.hasNext()) {
                ((d) ZeusTransformUtils.preCheckCast(it.next(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
            if (i != -1 || this.a == -1) {
                return;
            }
            this.b = false;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return g(i) || this.K;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(int i) {
        int i2;
        int i3;
        if (e() || this.p == null || (i2 = this.r) <= 1 || (i3 = this.a) == -1) {
            return false;
        }
        if (!this.e && (i <= 0 || (!this.w ? i3 >= i2 - 1 : i3 <= 0))) {
            if (i >= 0) {
                return false;
            }
            if (this.w) {
                if (i3 >= i2 - 1) {
                    return false;
                }
            } else if (i3 <= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return h(i) || this.K;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(int i) {
        int i2;
        int i3;
        if (!e() || this.p == null || (i2 = this.r) <= 1 || (i3 = this.a) == -1) {
            return false;
        }
        return this.e || (i > 0 && i3 < i2 - 1) || (i < 0 && i3 > 0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (!this.t) {
            return onInterceptTouchEvent;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.D = motionEvent.getX();
            this.E = motionEvent.getY();
            this.C = motionEvent.getPointerId(0);
            this.g = 0;
            this.u = false;
            this.s = false;
            this.h = false;
            g(true);
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.C);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    float f = x - this.D;
                    float f2 = y - this.E;
                    this.u = true;
                    this.s = true;
                    if (!e() && Math.abs(f) > Math.abs(f2)) {
                        float abs = Math.abs(f);
                        float f3 = this.k;
                        if (abs > f3) {
                            this.D = f > 0.0f ? this.D + f3 : this.D - f3;
                            this.E = y;
                            this.x = true;
                            return true;
                        }
                    }
                    if (e() && Math.abs(f2) > Math.abs(f)) {
                        float abs2 = Math.abs(f2);
                        float f4 = this.k;
                        if (abs2 > f4) {
                            this.D = x;
                            this.E = f2 > 0.0f ? this.E + f4 : this.E - f4;
                            this.y = true;
                            return true;
                        }
                    }
                    this.u = false;
                    this.s = false;
                } else if (actionMasked != 3) {
                    return onInterceptTouchEvent;
                }
            }
            this.u = false;
            this.s = false;
            this.C = -1;
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            this.x = null;
            this.y = null;
            this.s = false;
            if (!this.h) {
                k();
            }
        }
        if (this.t) {
            return this.L.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    private void k() {
        if (getChildCount() < 1) {
            return;
        }
        int r = r() + (b() / 2);
        int s = s();
        View l = l();
        int e = (((e(l) - s) + f(l)) - s) / 2;
        if (e()) {
            this.d.startScroll(0, s, 0, e - r, this.c);
        } else {
            this.d.startScroll(s, 0, e - r, 0, this.c);
        }
        invalidate();
    }

    private View l() {
        int r = r() + (b() / 2);
        int s = s();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int e = e(childAt) - s;
            int f = f(childAt) - s;
            int i2 = this.g;
            if (i2 > 0) {
                f += this.f;
            } else if (i2 < 0) {
                e -= this.f;
            }
            if (e <= r && f >= r) {
                return childAt;
            }
        }
        return getChildAt(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f, float f2) {
        if (getChildCount() < 1) {
            return;
        }
        if (e()) {
            f = f2;
        }
        int r = r();
        int s = s();
        int i = 0;
        if (f < 0.0f) {
            int childCount = getChildCount();
            int i2 = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            while (i < childCount) {
                int e = e(getChildAt(i)) - s;
                if (e > r && e < i2) {
                    i2 = e;
                }
                i++;
            }
            if (i2 != Integer.MAX_VALUE) {
                if (e()) {
                    this.d.startScroll(0, s, 0, i2 - r, this.c);
                } else {
                    this.d.startScroll(s, 0, i2 - r, 0, this.c);
                }
            }
        } else {
            int childCount2 = getChildCount();
            int i3 = Integer.MIN_VALUE;
            while (i < childCount2) {
                int e2 = e(getChildAt(i)) - s;
                if (e2 < r && e2 > i3) {
                    i3 = e2;
                }
                i++;
            }
            if (i3 != Integer.MIN_VALUE) {
                if (e()) {
                    this.d.startScroll(0, s, 0, i3 - r, this.c);
                } else {
                    this.d.startScroll(s, 0, i3 - r, 0, this.c);
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        o();
        if (!this.e) {
            if (e()) {
                int i3 = this.F;
                if (i2 < i3) {
                    i2 = i3;
                }
                int i4 = this.G;
                if (i2 > i4) {
                    i2 = i4;
                }
            } else {
                int i5 = this.F;
                if (i < i5) {
                    i = i5;
                }
                int i6 = this.G;
                if (i > i6) {
                    i = i6;
                }
            }
        }
        super.scrollTo(i, i2);
        p();
        i();
        Iterator<d> it = this.q.iterator();
        while (it.hasNext()) {
            ((d) ZeusTransformUtils.preCheckCast(it.next(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(getScrollX(), getScrollY());
        }
    }

    public void a(InterfaceC0160c interfaceC0160c) {
        InterfaceC0160c interfaceC0160c2 = (InterfaceC0160c) ZeusTransformUtils.wrapperContextForParams(interfaceC0160c, InterfaceC0160c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.v != null) {
            int childCount = getChildCount();
            while (true) {
                childCount--;
                if (childCount <= -1) {
                    break;
                }
                this.v.a(getChildAt(childCount));
            }
        }
        this.v = interfaceC0160c2;
        m();
    }

    private void m() {
        int left;
        int paddingLeft;
        if (this.v == null) {
            return;
        }
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (childCount <= -1) {
                return;
            }
            View childAt = getChildAt(childCount);
            if (q()) {
                left = (childAt.getLeft() - getScrollX()) + c();
                paddingLeft = getPaddingLeft();
            } else if (e()) {
                left = (childAt.getTop() - getScrollY()) - c();
                paddingLeft = getPaddingTop();
            } else {
                left = (childAt.getLeft() - getScrollX()) - c();
                paddingLeft = getPaddingLeft();
            }
            this.v.a(childAt, left - paddingLeft);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private boolean n() {
        int b2 = b() + this.f;
        int i = this.r * b2;
        int paddingLeft = getPaddingLeft() + this.m;
        boolean z = ((this.F != -1 || this.G != -1) && this.H == b2 && this.I == i && this.J == paddingLeft) ? false : true;
        this.H = b2;
        this.I = i;
        this.J = paddingLeft;
        return z;
    }

    private void o() {
        if (n()) {
            if (q()) {
                int paddingRight = getPaddingRight() - this.m;
                this.F = ((-(this.r - 1)) * (b() + this.f)) + paddingRight;
                this.G = paddingRight;
            } else {
                int paddingTop = (e() ? getPaddingTop() : getPaddingLeft()) + this.m;
                this.F = -paddingTop;
                this.G = ((this.r - 1) * (b() + this.f)) - paddingTop;
            }
        }
    }

    private void p() {
        int b2 = b() + this.f;
        int i = this.r * b2;
        if (!this.e || i <= 0 || b2 <= 0) {
            return;
        }
        int s = s();
        if (this.w) {
            int paddingRight = getPaddingRight() - this.m;
            int i2 = s - (b2 / 2);
            if (i2 >= 0) {
                int i3 = i2 / i;
                this.F = (i3 * i) + b2 + paddingRight;
                this.G = ((i3 + 1) * i) + paddingRight;
                return;
            } else {
                this.F = ((-((Math.abs(i2) / i) + 1)) * i) + b2 + paddingRight;
                this.G = ((-(Math.abs(i2) / i)) * i) + paddingRight;
                return;
            }
        }
        int paddingTop = (e() ? getPaddingTop() : getPaddingLeft()) + this.m;
        int i4 = s + (b2 / 2);
        if (i4 >= 0) {
            int i5 = i4 / i;
            this.F = (i5 * i) - paddingTop;
            this.G = (((i5 + 1) * i) - b2) - paddingTop;
        } else {
            this.F = ((-((Math.abs(i4) / i) + 1)) * i) - paddingTop;
            this.G = (((-(Math.abs(i4) / i)) * i) - b2) - paddingTop;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewPager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class d {
        boolean a = false;

        void b() {
        }

        void c(float f, float f2) {
        }

        void d(float f, float f2) {
        }

        final void a(float f, float f2) {
            if (this.a) {
                return;
            }
            this.a = true;
            c(f, f2);
        }

        final void a() {
            if (this.a) {
                this.a = false;
                b();
            }
        }

        final void b(float f, float f2) {
            d(f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ViewPager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends ViewGroup.LayoutParams {
        int a;

        public a() {
            super(-1, -1);
        }
    }

    private boolean q() {
        return this.w;
    }

    public void c(boolean z) {
        this.w = z;
    }

    public void d(boolean z) {
        this.A = z;
    }

    public void e(boolean z) {
        this.z = z;
    }

    private int r() {
        if (e()) {
            return getPaddingTop() + c();
        }
        if (q()) {
            return ((getPaddingLeft() + c()) + getWidth()) - b();
        }
        return getPaddingLeft() + c();
    }

    public int d() {
        return this.r;
    }

    public void e(int i) {
        this.B = i;
    }

    private int e(View view) {
        return e() ? view.getTop() : view.getLeft();
    }

    private int f(View view) {
        return e() ? view.getBottom() : view.getRight();
    }

    private int s() {
        return e() ? getScrollY() : getScrollX();
    }

    private int t() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int u() {
        int width;
        int i;
        if (e()) {
            width = getHeight() - getPaddingBottom();
            i = this.f;
        } else {
            width = getWidth() - getPaddingRight();
            i = this.f;
        }
        return width - i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.B == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return this.b;
    }

    public void f(boolean z) {
        this.K = z;
    }
}
