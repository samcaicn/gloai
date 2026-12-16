package com.bytedance.android.livesdk.chatroom.ui.pullrefresh;

import android.R;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import android.widget.Scroller;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.bytedance.android.livesdk.chatroom.ui.DoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.c;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DoubleBallSwipeRefreshLayout extends ViewGroup implements NestedScrollingChild, NestedScrollingParent {
    private static final int[] G = {R.attr.enabled};
    private static final String n = "DoubleBallSwipeRefreshLayout";
    private float A;
    private float B;
    private boolean C;
    private int D;
    private boolean E;
    private final DecelerateInterpolator F;
    private Animation H;
    private Animation I;
    private Animation J;
    private Animation K;
    private Animation L;
    private int M;
    private int N;
    private int O;
    private a P;
    private c.InterfaceC0074c Q;
    private Animation.AnimationListener R;
    private final Animation S;
    private final Animation T;
    c.b a;
    boolean b;
    int c;
    boolean d;
    DoubleColorBallAnimationView e;
    protected int f;
    float g;
    protected int h;
    int i;
    MaterialProgressDrawable j;
    boolean k;
    boolean l;
    b m;
    private View o;
    private int p;
    private float q;
    private boolean r;
    private Scroller s;
    private float t;
    private final NestedScrollingParentHelper u;
    private final NestedScrollingChildHelper v;
    private final int[] w;
    private final int[] x;
    private boolean y;
    private int z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        boolean a(DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout, View view);
    }

    void a(float f) {
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
    }

    public void setDoNotCatchException(boolean z) {
        this.r = z;
    }

    void a() {
        this.m.a();
        this.j.stop();
        setColorViewAlpha(NormalGiftView.ALPHA_255);
        if (this.d) {
            setAnimationProgress(0.0f);
        } else {
            a(this.h - this.c, true);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    private void setColorViewAlpha(int i) {
        this.j.setAlpha(i);
    }

    public int getProgressViewStartOffset() {
        return this.h;
    }

    public int getProgressViewEndOffset() {
        return this.i;
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDisplayMetrics();
            if (i == 0) {
                this.M = (int) (displayMetrics.density * 56.0f);
            } else {
                this.M = (int) (displayMetrics.density * 40.0f);
            }
            this.j.a(i);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DoubleBallSwipeRefreshLayout(android.content.Context r6, android.util.AttributeSet r7) {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            android.util.AttributeSet r7 = (android.util.AttributeSet) r7
            r5.<init>(r6, r7)
            r0 = 0
            r5.b = r0
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5.q = r2
            r5.r = r0
            r2 = 2
            int[] r3 = new int[r2]
            r5.w = r3
            int[] r2 = new int[r2]
            r5.x = r2
            r2 = -1
            r5.D = r2
            com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout$1 r2 = new com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout$1
            r2.<init>()
            r5.R = r2
            com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout$6 r2 = new com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout$6
            r2.<init>()
            r5.S = r2
            com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout$7 r2 = new com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout$7
            r2.<init>()
            r5.T = r2
            com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout$9 r2 = new com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout$9
            r2.<init>()
            r5.m = r2
            android.view.ViewConfiguration r2 = android.view.ViewConfiguration.get(r6)
            int r2 = r2.getScaledTouchSlop()
            r5.p = r2
            android.widget.Scroller r2 = new android.widget.Scroller
            android.view.animation.AccelerateDecelerateInterpolator r3 = new android.view.animation.AccelerateDecelerateInterpolator
            r3.<init>()
            r2.<init>(r6, r3)
            r5.s = r2
            android.content.res.Resources r2 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r5, r1)
            r3 = 17694721(0x10e0001, float:2.6081284E-38)
            int r2 = r2.getInteger(r3)
            r5.z = r2
            r5.setWillNotDraw(r0)
            android.view.animation.DecelerateInterpolator r2 = new android.view.animation.DecelerateInterpolator
            r3 = 1073741824(0x40000000, float:2.0)
            r2.<init>(r3)
            r5.F = r2
            android.content.res.Resources r1 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r5, r1)
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r2 = r1.density
            r3 = 1109393408(0x42200000, float:40.0)
            float r2 = r2 * r3
            int r2 = (int) r2
            r5.M = r2
            float r2 = r1.density
            r3 = 1113587712(0x42600000, float:56.0)
            float r2 = r2 * r3
            int r2 = (int) r2
            r5.N = r2
            float r2 = r1.density
            r4 = 1107296256(0x42000000, float:32.0)
            float r2 = r2 * r4
            int r2 = (int) r2
            r5.O = r2
            r5.c()
            r2 = 1
            androidx.core.view.ViewCompat.setChildrenDrawingOrderEnabled(r5, r2)
            float r1 = r1.density
            float r1 = r1 * r3
            int r1 = (int) r1
            r5.i = r1
            float r1 = (float) r1
            r5.q = r1
            androidx.core.view.NestedScrollingParentHelper r1 = new androidx.core.view.NestedScrollingParentHelper
            r1.<init>(r5)
            r5.u = r1
            androidx.core.view.NestedScrollingChildHelper r1 = new androidx.core.view.NestedScrollingChildHelper
            r1.<init>(r5)
            r5.v = r1
            r5.setNestedScrollingEnabled(r2)
            int r1 = r5.M
            int r1 = -r1
            r5.c = r1
            r5.h = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r5.a(r1)
            int[] r1 = com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout.G
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r1)
            boolean r7 = r6.getBoolean(r0, r2)
            r5.setEnabled(r7)
            r6.recycle()
            r5.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void c() {
        MaterialProgressDrawable materialProgressDrawable = new MaterialProgressDrawable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this);
        this.j = materialProgressDrawable;
        materialProgressDrawable.b(-328966);
    }

    private void d() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.e = doubleColorBallAnimationView;
        addView(doubleColorBallAnimationView);
    }

    public void setOnRefreshListener(c.b bVar) {
        this.a = (c.b) ZeusTransformUtils.wrapperContextForParams(bVar, c.b.class, "com.byted.broadcast.lite");
    }

    private boolean e() {
        return Build.VERSION.SDK_INT < 11;
    }

    public void setRefreshing(boolean z) {
        int i;
        if (z && this.b != z) {
            this.b = z;
            if (!this.l) {
                i = this.i + this.h;
            } else {
                i = this.i;
            }
            a(i - this.c, true);
            this.k = false;
            c.InterfaceC0074c interfaceC0074c = this.Q;
            if (interfaceC0074c != null) {
                interfaceC0074c.c();
                return;
            }
            b(this.R);
            this.e.b();
            this.s.startScroll(0, getScrollY(), 0, (int) (-this.q));
            return;
        }
        a(z, false);
    }

    private void b(Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 11) {
            this.j.setAlpha(NormalGiftView.ALPHA_255);
        }
        Animation animation = new Animation() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout.2
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = DoubleBallSwipeRefreshLayout.this;
                doubleBallSwipeRefreshLayout.scrollTo(0, (int) (doubleBallSwipeRefreshLayout.q * f));
            }
        };
        this.H = animation;
        animation.setDuration(this.z);
        if (animationListener2 != null) {
            animationListener2.onAnimationEnd(this.H);
        }
    }

    void setAnimationProgress(float f) {
        if (e()) {
            setColorViewAlpha((int) (f * 255.0f));
        }
    }

    private void a(boolean z, boolean z2) {
        this.m.a(z, z2);
        if (this.b != z) {
            this.k = z2;
            h();
            this.b = z;
            if (z) {
                a(this.c, this.R);
                return;
            }
            c.InterfaceC0074c interfaceC0074c = this.Q;
            if (interfaceC0074c == null) {
                this.s.forceFinished(true);
                this.s.startScroll(0, getScrollY(), 0, -getScrollY(), Math.abs(getScrollY() * 2));
                invalidate();
                this.e.c();
                return;
            }
            interfaceC0074c.d();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.s.computeScrollOffset()) {
            scrollTo(this.s.getCurrX(), this.s.getCurrY());
            invalidate();
        }
    }

    void a(Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        Animation animation = new Animation() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout.3
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                DoubleBallSwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
            }
        };
        this.I = animation;
        animation.setDuration(150L);
        if (animationListener2 != null) {
            animationListener2.onAnimationEnd(this.I);
        }
    }

    private void f() {
        this.J = a(this.j.getAlpha(), 76);
    }

    private void g() {
        this.K = a(this.j.getAlpha(), NormalGiftView.ALPHA_255);
    }

    private Animation a(final int i, final int i2) {
        if (this.d && e()) {
            return null;
        }
        Animation animation = new Animation() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout.4
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                DoubleBallSwipeRefreshLayout.this.j.setAlpha((int) (i + ((i2 - r0) * f)));
            }
        };
        animation.setDuration(300L);
        return animation;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i));
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.j.b(i);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = ContextCompat.getColor(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setColorSchemeColors(int... iArr) {
        h();
        this.j.a(iArr);
    }

    private void h() {
        if (this.o == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.e)) {
                    this.o = childAt;
                    return;
                }
            }
        }
    }

    public void setDistanceToTriggerSync(int i) {
        this.q = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.o == null) {
            h();
        }
        View view = this.o;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        try {
            view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        } catch (Exception e) {
            if (this.r) {
                throw e;
            }
        }
        int measuredWidth2 = this.e.getMeasuredWidth();
        int i5 = (measuredWidth - measuredWidth2) / 2;
        this.e.layout(i5, -((this.N + this.e.getMeasuredHeight()) / 2), measuredWidth2 + i5, 0);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.o == null) {
            h();
        }
        View view = this.o;
        if (view == null) {
            return;
        }
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        } catch (IllegalStateException e) {
            if (this.r) {
                throw e;
            }
        }
        this.e.measure(View.MeasureSpec.makeMeasureSpec(this.O, 1073741824), View.MeasureSpec.makeMeasureSpec(this.O, 1073741824));
    }

    public int getProgressCircleDiameter() {
        return this.M;
    }

    public boolean b() {
        a aVar = this.P;
        if (aVar != null) {
            return aVar.a(this, this.o);
        }
        if (Build.VERSION.SDK_INT < 14) {
            if (!ZeusTransformUtils.instanceOf(this.o, AbsListView.class)) {
                return ViewCompat.canScrollVertically(this.o, -1) || this.o.getScrollY() > 0;
            }
            AbsListView absListView = (AbsListView) ZeusTransformUtils.preCheckCast(this.o, AbsListView.class, "com.byted.broadcast.lite");
            return absListView.getChildCount() > 0 && (absListView.getFirstVisiblePosition() > 0 || absListView.getChildAt(0).getTop() < absListView.getPaddingTop());
        }
        return ViewCompat.canScrollVertically(this.o, -1);
    }

    public void setOnChildScrollUpCallback(a aVar) {
        this.P = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void setOnSwipeChangeListener(c.InterfaceC0074c interfaceC0074c) {
        this.Q = (c.InterfaceC0074c) ZeusTransformUtils.wrapperContextForParams(interfaceC0074c, c.InterfaceC0074c.class, "com.byted.broadcast.lite");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h();
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (this.E && actionMasked == 0) {
            this.E = false;
        }
        if (!isEnabled() || this.E || b() || this.b || this.y) {
            return false;
        }
        if (actionMasked == 0) {
            int pointerId = motionEvent.getPointerId(0);
            this.D = pointerId;
            this.C = false;
            int findPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex < 0) {
                return false;
            }
            this.B = motionEvent.getY(findPointerIndex);
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = this.D;
                    if (i == -1) {
                        Log.e(n, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex2 = motionEvent.findPointerIndex(i);
                    if (findPointerIndex2 < 0) {
                        return false;
                    }
                    d(motionEvent.getY(findPointerIndex2));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        a(motionEvent);
                    }
                }
            }
            this.C = false;
            this.D = -1;
        }
        return this.C;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (!isEnabled() || this.E || this.b || (i & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.u.onNestedScrollAccepted(view, view2, i);
        startNestedScroll(i & 2);
        this.t = 0.0f;
        this.y = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.t;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.t = 0.0f;
                } else {
                    this.t = f - f2;
                    iArr[1] = i2;
                }
                b(this.t);
            }
        }
        int[] iArr2 = this.w;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.u.getNestedScrollAxes();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.u.onStopNestedScroll(view);
        this.y = false;
        float f = this.t;
        if (f > 0.0f) {
            c(f);
            this.t = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dispatchNestedScroll(i, i2, i3, i4, this.x);
        if (i4 + this.x[1] >= 0 || b()) {
            return;
        }
        float abs = this.t + Math.abs(r11);
        this.t = abs;
        b(abs);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.v.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.v.isNestedScrollingEnabled();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.v.startNestedScroll(i);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.v.stopNestedScroll();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.v.hasNestedScrollingParent();
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.v.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.v.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.v.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.v.dispatchNestedPreFling(f, f2);
    }

    private boolean a(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void b(float f) {
        Log.i("haha", "move Spinner -- overscrollTop:" + f);
        this.j.a(true);
        float f2 = f / this.q;
        float min = Math.min(1.0f, Math.abs(f2));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.q;
        float f3 = this.l ? this.i - this.h : this.i;
        double max2 = Math.max(0.0f, Math.min(abs, f3 * 2.0f) / f3) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i = this.h + ((int) ((f3 * min) + (f3 * pow * 2.0f)));
        if (this.d) {
            setAnimationProgress(Math.min(1.0f, f / this.q));
        }
        if (f < this.q) {
            if (this.j.getAlpha() > 76 && !a(this.J)) {
                f();
            }
        } else if (this.j.getAlpha() < 255 && !a(this.K)) {
            g();
        }
        c.InterfaceC0074c interfaceC0074c = this.Q;
        if (interfaceC0074c == null) {
            float atan = (float) Math.atan(f2);
            scrollTo(0, (int) ((-this.q) * atan));
            this.e.setProgress(Math.max(0.0f, Math.min(1.0f, atan - 0.5f)));
        } else {
            interfaceC0074c.a(Math.min(f, this.q), Math.min(f2, 1.0f));
        }
        this.j.a(0.0f, Math.min(0.8f, max * 0.8f));
        this.j.a(Math.min(1.0f, max));
        this.j.b((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        a(i - this.c, true);
        this.m.a(min);
    }

    private void c(float f) {
        if (f > this.q) {
            a(true, true);
            return;
        }
        this.b = false;
        this.j.a(0.0f, 0.0f);
        b(this.c, this.m.a(this.d ? null : new Animation.AnimationListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout.5
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (DoubleBallSwipeRefreshLayout.this.d) {
                    return;
                }
                DoubleBallSwipeRefreshLayout.this.a((Animation.AnimationListener) null);
            }
        }));
        this.j.a(false);
        c.InterfaceC0074c interfaceC0074c = this.Q;
        if (interfaceC0074c == null) {
            this.s.startScroll(0, getScrollY(), 0, -getScrollY(), Math.abs(getScrollY() * 2));
            invalidate();
            this.e.c();
            return;
        }
        interfaceC0074c.b();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (this.E && actionMasked == 0) {
            this.E = false;
        }
        if (!isEnabled() || this.E || b() || this.b || this.y) {
            return false;
        }
        if (actionMasked == 0) {
            this.D = motionEvent.getPointerId(0);
            this.C = false;
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    Log.i("haha", "===move===");
                    int findPointerIndex = motionEvent.findPointerIndex(this.D);
                    if (findPointerIndex < 0) {
                        Log.e(n, "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    float y = motionEvent.getY(findPointerIndex);
                    d(y);
                    Log.i("haha", "move " + y);
                    if (this.C) {
                        float f = (y - this.A) * 0.5f;
                        Log.i("haha", "move " + f);
                        if (f > 0.0f) {
                            b(f);
                        } else {
                            b(0.0f);
                            return false;
                        }
                    }
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                        if (actionIndex < 0) {
                            Log.e(n, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                            return false;
                        }
                        this.D = motionEvent.getPointerId(actionIndex);
                    } else if (actionMasked == 6) {
                        a(motionEvent);
                    }
                }
            }
            int findPointerIndex2 = motionEvent.findPointerIndex(this.D);
            if (findPointerIndex2 < 0) {
                Log.e(n, "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.C) {
                float y2 = (motionEvent.getY(findPointerIndex2) - this.A) * 0.5f;
                this.C = false;
                c(y2);
            }
            this.D = -1;
            return false;
        }
        return true;
    }

    private void d(float f) {
        float f2 = this.B;
        float f3 = f - f2;
        int i = this.p;
        if (f3 <= i || this.C) {
            return;
        }
        this.A = f2 + i;
        this.C = true;
        this.j.setAlpha(76);
    }

    private void a(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.m.a(i, animationListener2);
        this.f = i;
        this.S.reset();
        this.S.setDuration(200L);
        this.S.setInterpolator(this.F);
        c.InterfaceC0074c interfaceC0074c = this.Q;
        if (interfaceC0074c == null) {
            this.e.setCycleBias(1);
            this.e.b();
            this.s.startScroll(0, getScrollY(), 0, (-getScrollY()) - this.N, Math.abs(((-getScrollY()) - this.N) * 2));
            invalidate();
        } else {
            interfaceC0074c.a();
        }
        if (animationListener2 != null) {
            animationListener2.onAnimationEnd(this.S);
        }
    }

    private void b(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.m.b(i, animationListener2);
        if (this.d) {
            c(i, animationListener2);
            return;
        }
        this.f = i;
        this.T.reset();
        this.T.setDuration(200L);
        this.T.setInterpolator(this.F);
        if (animationListener2 != null) {
            animationListener2.onAnimationEnd(this.S);
        }
    }

    private void c(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.f = i;
        if (e()) {
            this.g = this.j.getAlpha();
        }
        Animation animation = new Animation() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout.8
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                DoubleBallSwipeRefreshLayout.this.setAnimationProgress(DoubleBallSwipeRefreshLayout.this.g + ((-DoubleBallSwipeRefreshLayout.this.g) * f));
                DoubleBallSwipeRefreshLayout.this.a(f);
            }
        };
        this.L = animation;
        animation.setDuration(150L);
        if (animationListener2 != null) {
            animationListener2.onAnimationEnd(this.L);
        }
    }

    void a(int i, boolean z) {
        if (!z || Build.VERSION.SDK_INT >= 11) {
            return;
        }
        invalidate();
    }

    private void a(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (motionEvent.getPointerId(actionIndex) == this.D) {
            this.D = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }
}
