package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout;

import android.R;
import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.AbsListView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PkInviteUserListRefreshLayout extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5221a = SwipeRefreshLayout.class.getSimpleName();
    private static final int[] q = {R.attr.enabled};
    private final Animation.AnimationListener A;
    private final Runnable B;
    private final Runnable C;
    private final Runnable D;

    /* renamed from: b, reason: collision with root package name */
    private View f5222b;

    /* renamed from: c, reason: collision with root package name */
    private int f5223c;
    private b d;
    private int e;
    private boolean f;
    private int g;
    private float h;
    private int i;
    private int j;
    private float k;
    private float l;
    private boolean m;
    private int n;
    private boolean o;
    private final DecelerateInterpolator p;
    private View r;
    private int s;
    private c t;
    private boolean u;
    private boolean v;
    private RecyclerView w;
    private final Animation x;
    private final Animation y;
    private final Animation.AnimationListener z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a();

        void b();

        void c();

        void d();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
    }

    static /* synthetic */ void a(PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout, int i, Animation.AnimationListener animationListener) {
        pkInviteUserListRefreshLayout.a(i, (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void b(PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout, int i, Animation.AnimationListener animationListener) {
        pkInviteUserListRefreshLayout.b(i, (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
    }

    public void setmIsDisable(boolean z) {
        this.v = z;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private enum c {
        NORMAL,
        LOOSEN,
        REFRESHING;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkInviteUserListRefreshLayout(android.content.Context r4, android.util.AttributeSet r5) {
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
            r0 = 0
            r3.f = r0
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.h = r2
            r2 = -1
            r3.n = r2
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$c r2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.c.NORMAL
            r3.t = r2
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$1 r2 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$1
            r2.<init>()
            r3.x = r2
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$2 r2 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$2
            r2.<init>()
            r3.y = r2
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$3 r2 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$3
            r2.<init>()
            r3.z = r2
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$4 r2 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$4
            r2.<init>()
            r3.A = r2
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$5 r2 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$5
            r2.<init>()
            r3.B = r2
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$6 r2 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$6
            r2.<init>()
            r3.C = r2
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$7 r2 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout$7
            r2.<init>()
            r3.D = r2
            android.view.ViewConfiguration r2 = android.view.ViewConfiguration.get(r4)
            int r2 = r2.getScaledTouchSlop()
            r3.g = r2
            android.content.res.Resources r1 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r3, r1)
            r2 = 17694721(0x10e0001, float:2.6081284E-38)
            int r1 = r1.getInteger(r2)
            r3.i = r1
            android.view.animation.DecelerateInterpolator r1 = new android.view.animation.DecelerateInterpolator
            r2 = 1073741824(0x40000000, float:2.0)
            r1.<init>(r2)
            r3.p = r1
            int[] r1 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.q
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1)
            r5 = 1
            boolean r5 = r4.getBoolean(r0, r5)
            r3.setEnabled(r5)
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.D);
        removeCallbacks(this.B);
        removeCallbacks(this.C);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.B);
        removeCallbacks(this.D);
        removeCallbacks(this.C);
    }

    private void a(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.e = i;
        this.x.reset();
        this.x.setDuration(this.i);
        this.x.setAnimationListener(animationListener2);
        this.x.setInterpolator(this.p);
        this.f5222b.startAnimation(this.x);
    }

    private void b(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.e = i;
        this.y.reset();
        this.y.setDuration(this.i);
        this.y.setAnimationListener(animationListener2);
        this.y.setInterpolator(this.p);
        this.f5222b.startAnimation(this.y);
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        this.w = recyclerView;
    }

    public void setOnRefreshListener(b bVar) {
        this.d = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public void setRefreshing(boolean z) {
        if (this.f != z) {
            e();
            this.f = z;
        }
    }

    public boolean a() {
        return this.f;
    }

    private void e() {
        if (this.f5222b == null) {
            if (getChildCount() > 2 && !isInEditMode()) {
                throw new IllegalStateException("SwipeRefreshLayout can only host two children");
            }
            View childAt = getChildAt(1);
            this.f5222b = childAt;
            childAt.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.8
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return PkInviteUserListRefreshLayout.this.u;
                }
            });
            this.f5223c = this.f5222b.getTop() + getPaddingTop();
        }
        if (this.h != -1.0f || getParent() == null || ((View) ZeusTransformUtils.preCheckCast(getParent(), View.class, "com.byted.broadcast.lite")).getHeight() <= 0) {
            return;
        }
        this.h = (int) Math.min(((View) ZeusTransformUtils.preCheckCast(getParent(), View.class, "com.byted.broadcast.lite")).getHeight() * 0.6f, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDisplayMetrics().density * 120.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0 || getChildCount() == 1) {
            return;
        }
        View childAt = getChildAt(1);
        int paddingLeft = getPaddingLeft();
        int paddingTop = this.j + getPaddingTop();
        int paddingLeft2 = ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft;
        childAt.layout(paddingLeft, paddingTop, paddingLeft2, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        this.r.layout(paddingLeft, paddingTop - this.s, paddingLeft2, paddingTop);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getChildCount() <= 1) {
            throw new IllegalStateException("SwipeRefreshLayout must have the headerview and contentview");
        }
        if (getChildCount() > 2 && !isInEditMode()) {
            throw new IllegalStateException("SwipeRefreshLayout can only host two children");
        }
        if (this.r == null) {
            View childAt = getChildAt(0);
            this.r = childAt;
            measureChild(childAt, i, i2);
            int measuredHeight = this.r.getMeasuredHeight();
            this.s = measuredHeight;
            this.h = measuredHeight;
        }
        getChildAt(1).measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
    }

    public boolean b() {
        if (this.w != null && !f()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 14) {
            if (!ZeusTransformUtils.instanceOf(this.f5222b, AbsListView.class)) {
                return this.f5222b.getScrollY() > 0;
            }
            AbsListView absListView = (AbsListView) ZeusTransformUtils.preCheckCast(this.f5222b, AbsListView.class, "com.byted.broadcast.lite");
            return absListView.getChildCount() > 0 && (absListView.getFirstVisiblePosition() > 0 || absListView.getChildAt(0).getTop() < absListView.getPaddingTop());
        }
        return ViewCompat.canScrollVertically(this.f5222b, -1);
    }

    private boolean f() {
        RecyclerView recyclerView = this.w;
        if (recyclerView != null && ZeusTransformUtils.instanceOf(recyclerView.getLayoutManager(), LinearLayoutManager.class)) {
            return ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(this.w.getLayoutManager(), LinearLayoutManager.class, "com.byted.broadcast.lite")).findFirstVisibleItemPosition() == 0 && this.w.getChildAt(0).getY() == 0.0f;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.v) {
            return false;
        }
        e();
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (this.o && actionMasked == 0) {
            this.o = false;
        }
        if (!isEnabled() || this.o || b()) {
            return false;
        }
        if (actionMasked == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            float y = motionEvent.getY();
            this.k = y;
            this.l = y;
            this.n = MotionEventCompat.getPointerId(motionEvent, 0);
            this.m = false;
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = this.n;
                    if (i == -1) {
                        Log.e(f5221a, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
                    if (findPointerIndex < 0) {
                        Log.e(f5221a, "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    float y2 = MotionEventCompat.getY(motionEvent, findPointerIndex);
                    if (y2 - this.k > this.g) {
                        this.l = y2;
                        this.m = true;
                    }
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        a(motionEvent);
                    }
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
            this.m = false;
            this.n = -1;
        }
        return this.m;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.v) {
            return true;
        }
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (this.o && actionMasked == 0) {
            this.o = false;
        }
        if (!isEnabled() || this.o || b()) {
            return false;
        }
        if (actionMasked == 0) {
            float y = motionEvent.getY();
            this.k = y;
            this.l = y;
            this.n = MotionEventCompat.getPointerId(motionEvent, 0);
            this.m = false;
        } else {
            if (actionMasked == 1) {
                if (this.t == c.LOOSEN) {
                    c();
                } else {
                    g();
                }
                this.m = false;
                this.n = -1;
                return false;
            }
            if (actionMasked == 2) {
                int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.n);
                if (findPointerIndex < 0) {
                    Log.e(f5221a, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = MotionEventCompat.getY(motionEvent, findPointerIndex);
                float f = y2 - this.k;
                if (!this.m && f > this.g) {
                    this.m = true;
                }
                if (this.m) {
                    b bVar = this.d;
                    if (bVar != null) {
                        bVar.a();
                    }
                    if (f > this.h) {
                        if (this.t == c.NORMAL) {
                            this.t = c.LOOSEN;
                            b bVar2 = this.d;
                            if (bVar2 != null) {
                                bVar2.b();
                            }
                        }
                        a((int) f);
                    } else {
                        if (this.t == c.LOOSEN) {
                            this.t = c.NORMAL;
                        }
                        a((int) f);
                        if (this.l > y2 && this.f5222b.getTop() == getPaddingTop()) {
                            removeCallbacks(this.D);
                        }
                    }
                    this.l = y2;
                }
            } else {
                if (actionMasked == 3) {
                    g();
                    this.m = false;
                    this.n = -1;
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                    this.l = MotionEventCompat.getY(motionEvent, actionIndex);
                    this.n = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                } else if (actionMasked == 6) {
                    a(motionEvent);
                }
            }
        }
        return true;
    }

    public void c() {
        removeCallbacks(this.D);
        this.C.run();
        setRefreshing(true);
        this.u = true;
        b bVar = this.d;
        if (bVar != null) {
            bVar.c();
        }
    }

    public void d() {
        this.B.run();
    }

    private void a(int i) {
        int top = this.f5222b.getTop();
        float f = i;
        float f2 = this.h;
        if (f > f2) {
            i = ((int) f2) + (((int) (f - f2)) / 2);
        } else if (i < 0) {
            i = 0;
        }
        setTargetOffsetTopAndBottom(i - top);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetOffsetTopAndBottom(int i) {
        this.f5222b.offsetTopAndBottom(i);
        this.r.offsetTopAndBottom(i);
        this.j = this.f5222b.getTop();
        invalidate();
    }

    private void g() {
        removeCallbacks(this.D);
        postDelayed(this.D, 300L);
    }

    private void a(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.n) {
            int i = actionIndex == 0 ? 1 : 0;
            this.l = MotionEventCompat.getY(motionEvent, i);
            this.n = MotionEventCompat.getPointerId(motionEvent, i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private class a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        private a() {
        }
    }
}
