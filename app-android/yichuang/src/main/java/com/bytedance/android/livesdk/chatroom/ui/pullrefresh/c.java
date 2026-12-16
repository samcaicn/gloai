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
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SwipeRefreshLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends ViewGroup implements NestedScrollingChild, NestedScrollingParent {
    private static final int[] G = {R.attr.enabled};
    private static final String n = "c";
    private static final String o = "c";
    private float A;
    private float B;
    private boolean C;
    private int D;
    private boolean E;
    private final DecelerateInterpolator F;
    private int H;
    private Animation I;
    private Animation J;
    private Animation K;
    private Animation L;
    private Animation M;
    private int N;
    private a O;
    private Animation.AnimationListener P;
    private final Animation Q;
    private final Animation R;
    b a;
    boolean b;
    int c;
    boolean d;
    com.bytedance.android.livesdk.chatroom.ui.pullrefresh.a e;
    protected int f;
    float g;
    protected int h;
    int i;
    MaterialProgressDrawable j;
    boolean k;
    boolean l;
    com.bytedance.android.livesdk.chatroom.ui.pullrefresh.b m;
    private View p;
    private int q;
    private float r;
    private boolean s;
    private float t;
    private final NestedScrollingParentHelper u;
    private final NestedScrollingChildHelper v;
    private final int[] w;
    private final int[] x;
    private boolean y;
    private int z;

    /* compiled from: SwipeRefreshLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        boolean a(c cVar, View view);
    }

    /* compiled from: SwipeRefreshLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a();
    }

    /* compiled from: SwipeRefreshLayout.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0074c {
        void a();

        void a(float f, float f2);

        void b();

        void c();

        void d();
    }

    public void setOnSwipeChangeListener(InterfaceC0074c interfaceC0074c) {
    }

    public void setDoNotCatchException(boolean z) {
        this.s = z;
    }

    void a() {
        this.m.a();
        this.e.clearAnimation();
        this.j.stop();
        this.e.setVisibility(8);
        setColorViewAlpha(NormalGiftView.ALPHA_255);
        if (this.d) {
            setAnimationProgress(0.0f);
        } else {
            a(this.h - this.c, true);
        }
        this.c = this.e.getTop();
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
        this.e.getBackground().setAlpha(i);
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
                this.N = (int) (displayMetrics.density * 56.0f);
            } else {
                this.N = (int) (displayMetrics.density * 40.0f);
            }
            this.e.setImageDrawable(null);
            this.j.a(i);
            this.e.setImageDrawable(this.j);
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        int i3 = this.H;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    public void setOnRefreshListener(b bVar) {
        this.a = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    private boolean c() {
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
            b(this.P);
            return;
        }
        a(z, false);
    }

    private void b(Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.e.setVisibility(0);
        if (Build.VERSION.SDK_INT >= 11) {
            this.j.setAlpha(NormalGiftView.ALPHA_255);
        }
        Animation animation = new Animation() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.c.1
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                c.this.setAnimationProgress(f);
            }
        };
        this.I = animation;
        animation.setDuration(this.z);
        if (animationListener2 != null) {
            this.e.a(animationListener2);
        }
        this.e.clearAnimation();
        this.e.startAnimation(this.I);
    }

    void setAnimationProgress(float f) {
        if (c()) {
            setColorViewAlpha((int) (f * 255.0f));
        } else {
            ViewCompat.setScaleX(this.e, f);
            ViewCompat.setScaleY(this.e, f);
        }
    }

    private void a(boolean z, boolean z2) {
        this.m.a(z, z2);
        if (this.b != z) {
            this.k = z2;
            f();
            this.b = z;
            if (z) {
                a(this.c, this.P);
            } else {
                a(this.P);
            }
        }
    }

    void a(Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        Animation animation = new Animation() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.c.2
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                c.this.setAnimationProgress(1.0f - f);
            }
        };
        this.J = animation;
        animation.setDuration(150L);
        this.e.a(animationListener2);
        this.e.clearAnimation();
        this.e.startAnimation(this.J);
    }

    private void d() {
        this.K = a(this.j.getAlpha(), 76);
    }

    private void e() {
        this.L = a(this.j.getAlpha(), NormalGiftView.ALPHA_255);
    }

    private Animation a(final int i, final int i2) {
        if (this.d && c()) {
            return null;
        }
        Animation animation = new Animation() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.c.3
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                c.this.j.setAlpha((int) (i + ((i2 - r0) * f)));
            }
        };
        animation.setDuration(300L);
        this.e.a(null);
        this.e.clearAnimation();
        this.e.startAnimation(animation);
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
        this.e.setBackgroundColor(i);
        this.j.b(i);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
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
        f();
        this.j.a(iArr);
    }

    private void f() {
        if (this.p == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.e)) {
                    this.p = childAt;
                    return;
                }
            }
        }
    }

    public void setDistanceToTriggerSync(int i) {
        this.r = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.p == null) {
            f();
        }
        View view = this.p;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        try {
            view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        } catch (Exception e) {
            if (this.s) {
                throw e;
            }
        }
        int measuredWidth2 = this.e.getMeasuredWidth();
        int measuredHeight2 = this.e.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.c;
        this.e.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.p == null) {
            f();
        }
        View view = this.p;
        if (view == null) {
            return;
        }
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        } catch (IllegalStateException e) {
            if (this.s) {
                throw e;
            }
        }
        this.e.measure(View.MeasureSpec.makeMeasureSpec(this.N, 1073741824), View.MeasureSpec.makeMeasureSpec(this.N, 1073741824));
        this.H = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) == this.e) {
                this.H = i3;
                return;
            }
        }
    }

    public int getProgressCircleDiameter() {
        return this.N;
    }

    public boolean b() {
        a aVar = this.O;
        if (aVar != null) {
            return aVar.a(this, this.p);
        }
        if (Build.VERSION.SDK_INT < 14) {
            if (!ZeusTransformUtils.instanceOf(this.p, AbsListView.class)) {
                return ViewCompat.canScrollVertically(this.p, -1) || this.p.getScrollY() > 0;
            }
            AbsListView absListView = (AbsListView) ZeusTransformUtils.preCheckCast(this.p, AbsListView.class, "com.byted.broadcast.lite");
            return absListView.getChildCount() > 0 && (absListView.getFirstVisiblePosition() > 0 || absListView.getChildAt(0).getTop() < absListView.getPaddingTop());
        }
        return ViewCompat.canScrollVertically(this.p, -1);
    }

    public void setOnChildScrollUpCallback(a aVar) {
        this.O = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f();
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (this.E && actionMasked == 0) {
            this.E = false;
        }
        if (!isEnabled() || this.E || b() || this.b || this.y) {
            return false;
        }
        if (actionMasked == 0) {
            a(this.h - this.e.getTop(), true);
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
                        Log.e(o, "Got ACTION_MOVE event but don't have an active pointer id.");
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
        if (this.l && i2 > 0 && this.t == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.e.setVisibility(8);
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
        this.j.a(true);
        float min = Math.min(1.0f, Math.abs(f / this.r));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.r;
        float f2 = this.l ? this.i - this.h : this.i;
        double max2 = Math.max(0.0f, Math.min(abs, f2 * 2.0f) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i = this.h + ((int) ((f2 * min) + (f2 * pow * 2.0f)));
        if (this.e.getVisibility() != 0) {
            this.e.setVisibility(0);
        }
        if (!this.d) {
            ViewCompat.setScaleX(this.e, 1.0f);
            ViewCompat.setScaleY(this.e, 1.0f);
        }
        if (this.d) {
            setAnimationProgress(Math.min(1.0f, f / this.r));
        }
        if (f < this.r) {
            if (this.j.getAlpha() > 76 && !a(this.K)) {
                d();
            }
        } else if (this.j.getAlpha() < 255 && !a(this.L)) {
            e();
        }
        this.j.a(0.0f, Math.min(0.8f, max * 0.8f));
        this.j.a(Math.min(1.0f, max));
        this.j.b((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        a(i - this.c, true);
        this.m.a(min);
    }

    private void c(float f) {
        if (f > this.r) {
            a(true, true);
            return;
        }
        this.b = false;
        this.j.a(0.0f, 0.0f);
        b(this.c, this.m.a(this.d ? null : new Animation.AnimationListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.c.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (c.this.d) {
                    return;
                }
                c.this.a((Animation.AnimationListener) null);
            }
        }));
        this.j.a(false);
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
                    int findPointerIndex = motionEvent.findPointerIndex(this.D);
                    if (findPointerIndex < 0) {
                        Log.e(o, "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    float y = motionEvent.getY(findPointerIndex);
                    d(y);
                    if (this.C) {
                        float f = (y - this.A) * 0.5f;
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
                            Log.e(o, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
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
                Log.e(o, "Got ACTION_UP event but don't have an active pointer id.");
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
        int i = this.q;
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
        this.Q.reset();
        this.Q.setDuration(200L);
        this.Q.setInterpolator(this.F);
        if (animationListener2 != null) {
            this.e.a(animationListener2);
        }
        this.e.clearAnimation();
        this.e.startAnimation(this.Q);
    }

    private void b(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.m.b(i, animationListener2);
        if (this.d) {
            c(i, animationListener2);
            return;
        }
        this.f = i;
        this.R.reset();
        this.R.setDuration(200L);
        this.R.setInterpolator(this.F);
        if (animationListener2 != null) {
            this.e.a(animationListener2);
        }
        this.e.clearAnimation();
        this.e.startAnimation(this.R);
    }

    void a(float f) {
        a((this.f + ((int) ((this.h - r0) * f))) - this.e.getTop(), false);
    }

    private void c(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.f = i;
        if (c()) {
            this.g = this.j.getAlpha();
        } else {
            this.g = ViewCompat.getScaleX(this.e);
        }
        Animation animation = new Animation() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.c.5
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                c.this.setAnimationProgress(c.this.g + ((-c.this.g) * f));
                c.this.a(f);
            }
        };
        this.M = animation;
        animation.setDuration(150L);
        if (animationListener2 != null) {
            this.e.a(animationListener2);
        }
        this.e.clearAnimation();
        this.e.startAnimation(this.M);
    }

    void a(int i, boolean z) {
        this.e.bringToFront();
        ViewCompat.offsetTopAndBottom(this.e, i);
        this.c = this.e.getTop();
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
