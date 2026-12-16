package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout;

import android.R;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: BaseRefreshLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!*\u0004\u0013\u001615\u0018\u0000 d2\u00020\u0001:\u0004cdefB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@H\u0002J\u0018\u0010A\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@H\u0002J\u0006\u0010B\u001a\u00020\u000bJ\b\u0010C\u001a\u00020=H\u0002J\u0010\u0010D\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020FH\u0002J\b\u0010G\u001a\u00020=H\u0016J\b\u0010H\u001a\u00020=H\u0016J\u0010\u0010I\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020FH\u0016J0\u0010J\u001a\u00020=2\u0006\u0010K\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020\u00112\u0006\u0010M\u001a\u00020\u00112\u0006\u0010N\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u0011H\u0014J\u0018\u0010P\u001a\u00020=2\u0006\u0010Q\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\u0011H\u0016J\u0010\u0010S\u001a\u00020=2\u0006\u0010E\u001a\u00020FH\u0002J\u0010\u0010T\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020FH\u0016J \u0010U\u001a\u00020=2\u0006\u0010E\u001a\u00020F2\u0006\u0010V\u001a\u00020\b2\u0006\u0010W\u001a\u00020\u000bH\u0002J\u0010\u0010X\u001a\u00020=2\u0006\u0010Y\u001a\u00020\u000bH\u0016J\u000e\u0010Z\u001a\u00020=2\u0006\u0010?\u001a\u00020,J\u0010\u0010[\u001a\u00020=2\u0006\u0010\\\u001a\u00020\u0011H\u0002J\u000e\u0010]\u001a\u00020=2\u0006\u0010'\u001a\u00020\u000bJ\b\u0010^\u001a\u00020=H\u0002J\u0006\u0010_\u001a\u00020=J\u0010\u0010`\u001a\u00020=2\u0006\u0010a\u001a\u00020\u0011H\u0002J\b\u0010b\u001a\u00020=H\u0002R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0004\n\u0002\u00102R\u000e\u00103\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0004\n\u0002\u00106R\u000e\u00107\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "TAG", "", "kotlin.jvm.PlatformType", "refreshing", "", "isRefreshing", "()Z", "setRefreshing", "(Z)V", "mActivePointerId", "", "mAnimateToHeaderPosition", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mAnimateToHeaderPosition$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mAnimateToHeaderPosition$1;", "mAnimateToStartPosition", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mAnimateToStartPosition$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mAnimateToStartPosition$1;", "mCancel", "Ljava/lang/Runnable;", "mCurrentTargetOffsetTop", "mDecelerateInterpolator", "Landroid/view/animation/DecelerateInterpolator;", "mDisable", "mDistanceToTriggerSync", "", "mFrom", "mHeaderHeight", "mHeaderView", "Landroid/view/View;", "mInitialMotionX", "mInitialMotionY", "mIsBeingDragged", "mIsDisable", "mLastMotionY", "mLastX", "mLastY", "mListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$OnRefreshListener;", "mMediumAnimationDuration", "mOriginalOffsetTop", "mReturnToHeaderPosition", "mReturnToHeaderPositionListener", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mReturnToHeaderPositionListener$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mReturnToHeaderPositionListener$1;", "mReturnToStartPosition", "mReturnToStartPositionListener", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mReturnToStartPositionListener$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mReturnToStartPositionListener$1;", "mReturningToStart", "mStatus", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$STATUS;", "mTarget", "mTouchSlop", "animateOffsetToHeaderPosition", "", "from", "listener", "Landroid/view/animation/Animation$AnimationListener;", "animateOffsetToStartPosition", "canChildScrollUp", "ensureTarget", "needEvent", "ev", "Landroid/view/MotionEvent;", "onAttachedToWindow", "onDetachedFromWindow", "onInterceptTouchEvent", "onLayout", "changed", "left", "top", "right", "bottom", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onSecondaryPointerUp", "onTouchEvent", "printEvent", "method", "returnBoolean", "requestDisallowInterceptTouchEvent", "b", "setOnRefreshListener", "setTargetOffsetTopAndBottom", "offset", "setmIsDisable", "startRefresh", "stopRefresh", "updateContentOffsetTop", "targetTop", "updatePositionTimeout", "BaseAnimationListener", "Companion", "OnRefreshListener", "STATUS", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BaseRefreshLayout extends ViewGroup {
    private final f A;
    private final l B;
    private final j C;
    private final Runnable D;
    private final Runnable E;
    private final Runnable F;

    /* renamed from: b, reason: collision with root package name */
    private final String f5207b;

    /* renamed from: c, reason: collision with root package name */
    private View f5208c;
    private int d;
    private c e;
    private int f;
    private boolean g;
    private final int h;
    private float i;
    private final int j;
    private int k;
    private float l;
    private float m;
    private float n;
    private boolean o;
    private int p;
    private boolean q;
    private final DecelerateInterpolator r;
    private View s;
    private int t;
    private d u;
    private boolean v;
    private boolean w;
    private float x;
    private float y;
    private final g z;

    /* renamed from: a, reason: collision with root package name */
    public static final b f5206a = new b(null);
    private static final String G = SwipeRefreshLayout.class.getSimpleName();
    private static final long H = H;
    private static final long H = H;
    private static final float I = I;
    private static final float I = I;
    private static final float J = J;
    private static final float J = J;
    private static final int K = K;
    private static final int K = K;
    private static final int L = -1;
    private static final int[] M = {R.attr.enabled};

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$OnRefreshListener;", "", "onFinish", "", "onLoose", "onNormal", "onRefresh", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a();

        void b();

        void c();

        void d();
    }

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$STATUS;", "", "(Ljava/lang/String;I)V", "NORMAL", "LOOSEN", "REFRESHING", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private enum d {
        NORMAL,
        LOOSEN,
        REFRESHING;

        public static d valueOf(String str) {
            return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, "com.byted.broadcast.lite");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean b2) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BaseRefreshLayout(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r3.<init>(r4, r5)
            java.lang.Class<com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout> r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.class
            java.lang.String r0 = r0.getSimpleName()
            r3.f5207b = r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.i = r0
            int r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.L
            r3.p = r0
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$d r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.d.NORMAL
            r3.u = r0
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$g r0 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$g
            r0.<init>()
            r3.z = r0
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$f r0 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$f
            r0.<init>()
            r3.A = r0
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$l r0 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$l
            r0.<init>()
            r3.B = r0
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$j r0 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$j
            r0.<init>()
            r3.C = r0
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$k r0 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$k
            r0.<init>()
            java.lang.Class<java.lang.Runnable> r2 = java.lang.Runnable.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r3.D = r0
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$i r0 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$i
            r0.<init>()
            java.lang.Class<java.lang.Runnable> r2 = java.lang.Runnable.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r3.E = r0
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$h r0 = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout$h
            r0.<init>()
            java.lang.Class<java.lang.Runnable> r2 = java.lang.Runnable.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r3.F = r0
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r4)
            java.lang.String r2 = "ViewConfiguration.get(context)"
            kotlin.jvm.internal.l.b(r0, r2)
            int r0 = r0.getScaledTouchSlop()
            r3.h = r0
            android.content.res.Resources r0 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r3, r1)
            r1 = 17694721(0x10e0001, float:2.6081284E-38)
            int r0 = r0.getInteger(r1)
            r3.j = r0
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            float r1 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.I
            r0.<init>(r1)
            r3.r = r0
            int[] r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.M
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r0)
            r5 = 0
            r0 = 1
            boolean r5 = r4.getBoolean(r5, r0)
            r3.setEnabled(r5)
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static final /* synthetic */ void a(BaseRefreshLayout baseRefreshLayout, int i2, Animation.AnimationListener animationListener) {
        baseRefreshLayout.a(i2, (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void b(BaseRefreshLayout baseRefreshLayout, int i2, Animation.AnimationListener animationListener) {
        baseRefreshLayout.b(i2, (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    public final void setRefreshing(boolean z) {
        if (this.g != z) {
            d();
            this.g = z;
        }
    }

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mAnimateToStartPosition$1", "Landroid/view/animation/Animation;", "applyTransformation", "", "interpolatedTime", "", "t", "Landroid/view/animation/Transformation;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float interpolatedTime, Transformation t) {
            kotlin.jvm.internal.l.d(t, "t");
            int i = BaseRefreshLayout.this.f != BaseRefreshLayout.this.d ? BaseRefreshLayout.this.f + ((int) ((BaseRefreshLayout.this.d - BaseRefreshLayout.this.f) * interpolatedTime)) : 0;
            View view = BaseRefreshLayout.this.f5208c;
            if (view == null) {
                kotlin.jvm.internal.l.a();
            }
            int top = i - view.getTop();
            View view2 = BaseRefreshLayout.this.f5208c;
            if (view2 == null) {
                kotlin.jvm.internal.l.a();
            }
            int top2 = view2.getTop();
            if (top + top2 < 0) {
                top = 0 - top2;
            }
            BaseRefreshLayout.this.setTargetOffsetTopAndBottom(top);
        }
    }

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mAnimateToHeaderPosition$1", "Landroid/view/animation/Animation;", "applyTransformation", "", "interpolatedTime", "", "t", "Landroid/view/animation/Transformation;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float interpolatedTime, Transformation t) {
            kotlin.jvm.internal.l.d(t, "t");
            int i = BaseRefreshLayout.this.f != BaseRefreshLayout.this.t ? BaseRefreshLayout.this.f + ((int) ((BaseRefreshLayout.this.t - BaseRefreshLayout.this.f) * interpolatedTime)) : 0;
            View view = BaseRefreshLayout.this.f5208c;
            if (view == null) {
                kotlin.jvm.internal.l.a();
            }
            int top = i - view.getTop();
            View view2 = BaseRefreshLayout.this.f5208c;
            if (view2 == null) {
                kotlin.jvm.internal.l.a();
            }
            int top2 = view2.getTop();
            if (top + top2 < 0) {
                top = 0 - top2;
            }
            BaseRefreshLayout.this.setTargetOffsetTopAndBottom(top);
        }
    }

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00060\u0001R\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mReturnToStartPositionListener$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$BaseAnimationListener;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class l extends a {
        l() {
            super();
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            BaseRefreshLayout.this.k = 0;
            BaseRefreshLayout.this.u = d.NORMAL;
            BaseRefreshLayout.this.v = false;
            c cVar = BaseRefreshLayout.this.e;
            if (cVar == null) {
                kotlin.jvm.internal.l.a();
            }
            cVar.d();
        }
    }

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00060\u0001R\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$mReturnToHeaderPositionListener$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$BaseAnimationListener;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j extends a {
        j() {
            super();
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.BaseRefreshLayout.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            BaseRefreshLayout baseRefreshLayout = BaseRefreshLayout.this;
            baseRefreshLayout.k = baseRefreshLayout.t;
            BaseRefreshLayout.this.u = d.REFRESHING;
        }
    }

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseRefreshLayout.this.q = true;
            BaseRefreshLayout baseRefreshLayout = BaseRefreshLayout.this;
            BaseRefreshLayout.a(baseRefreshLayout, baseRefreshLayout.k + BaseRefreshLayout.this.getPaddingTop(), (Animation.AnimationListener) ZeusTransformUtils.preCheckCast(BaseRefreshLayout.this.B, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseRefreshLayout.this.q = true;
            BaseRefreshLayout baseRefreshLayout = BaseRefreshLayout.this;
            BaseRefreshLayout.b(baseRefreshLayout, baseRefreshLayout.k + BaseRefreshLayout.this.getPaddingTop(), (Animation.AnimationListener) ZeusTransformUtils.preCheckCast(BaseRefreshLayout.this.C, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseRefreshLayout.this.q = true;
            BaseRefreshLayout baseRefreshLayout = BaseRefreshLayout.this;
            BaseRefreshLayout.a(baseRefreshLayout, baseRefreshLayout.k + BaseRefreshLayout.this.getPaddingTop(), (Animation.AnimationListener) ZeusTransformUtils.preCheckCast(BaseRefreshLayout.this.B, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        }
    }

    public final void setmIsDisable(boolean mIsDisable) {
        this.w = mIsDisable;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.F);
        removeCallbacks(this.D);
        removeCallbacks(this.E);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.D);
        removeCallbacks(this.F);
        removeCallbacks(this.E);
    }

    private final void a(int i2, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.f = i2;
        this.z.reset();
        this.z.setDuration(this.j);
        this.z.setAnimationListener(animationListener2);
        this.z.setInterpolator((Interpolator) ZeusTransformUtils.preCheckCast(this.r, Interpolator.class, "com.byted.broadcast.lite"));
        View view = this.f5208c;
        if (view == null) {
            kotlin.jvm.internal.l.a();
        }
        view.startAnimation((Animation) ZeusTransformUtils.preCheckCast(this.z, Animation.class, "com.byted.broadcast.lite"));
    }

    private final void b(int i2, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.f = i2;
        this.A.reset();
        this.A.setDuration(this.j);
        this.A.setAnimationListener(animationListener2);
        this.A.setInterpolator((Interpolator) ZeusTransformUtils.preCheckCast(this.r, Interpolator.class, "com.byted.broadcast.lite"));
        View view = this.f5208c;
        if (view == null) {
            kotlin.jvm.internal.l.a();
        }
        view.startAnimation((Animation) ZeusTransformUtils.preCheckCast(this.A, Animation.class, "com.byted.broadcast.lite"));
    }

    public final void setOnRefreshListener(c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(cVar2, "listener");
        this.e = cVar2;
    }

    private final void d() {
        if (this.f5208c == null) {
            if (!(getChildCount() <= 2 || isInEditMode())) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("SwipeRefreshLayout can only host two children".toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            View childAt = getChildAt(1);
            this.f5208c = childAt;
            if (childAt == null) {
                kotlin.jvm.internal.l.a();
            }
            childAt.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new e(), View.OnTouchListener.class, "com.byted.broadcast.lite"));
            View view = this.f5208c;
            if (view == null) {
                kotlin.jvm.internal.l.a();
            }
            this.d = view.getTop() + getPaddingTop();
        }
        if (this.i != -1.0f || getParent() == null) {
            return;
        }
        ViewParent parent = getParent();
        if (parent == null) {
            throw new u("null cannot be cast to non-null type android.view.View");
        }
        if (((View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite")).getHeight() > 0) {
            Resources resources = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(resources, "resources");
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            if (getParent() == null) {
                throw new u("null cannot be cast to non-null type android.view.View");
            }
            this.i = (int) Math.min(((View) ZeusTransformUtils.preCheckCast(r3, View.class, "com.byted.broadcast.lite")).getHeight() * J, K * displayMetrics.density);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements View.OnTouchListener {
        e() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return BaseRefreshLayout.this.v;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0 || getChildCount() == 1) {
            return;
        }
        View childAt = getChildAt(1);
        int paddingLeft = getPaddingLeft();
        int paddingTop = this.k + getPaddingTop();
        int paddingLeft2 = ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft;
        childAt.layout(paddingLeft, paddingTop, paddingLeft2, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        View view = this.s;
        if (view == null) {
            kotlin.jvm.internal.l.a();
        }
        view.layout(paddingLeft, paddingTop - this.t, paddingLeft2, paddingTop);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (!(getChildCount() > 1)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("SwipeRefreshLayout must have the headerview and contentview".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (!(getChildCount() <= 2 || isInEditMode())) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("SwipeRefreshLayout can only host two children".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (this.s == null) {
            View childAt = getChildAt(0);
            this.s = childAt;
            measureChild(childAt, widthMeasureSpec, heightMeasureSpec);
            View view = this.s;
            if (view == null) {
                kotlin.jvm.internal.l.a();
            }
            int measuredHeight = view.getMeasuredHeight();
            this.t = measuredHeight;
            this.i = measuredHeight;
        }
        getChildAt(1).measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
    }

    public final boolean b() {
        if (Build.VERSION.SDK_INT < 14) {
            if (ZeusTransformUtils.instanceOf(this.f5208c, AbsListView.class)) {
                AbsListView absListView = (AbsListView) ZeusTransformUtils.preCheckCast(this.f5208c, AbsListView.class, "com.byted.broadcast.lite");
                if (absListView == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (absListView.getChildCount() > 0) {
                    if (absListView.getFirstVisiblePosition() > 0) {
                        return true;
                    }
                    View childAt = absListView.getChildAt(0);
                    kotlin.jvm.internal.l.b(childAt, "absListView\n                        .getChildAt(0)");
                    if (childAt.getTop() < absListView.getPaddingTop()) {
                        return true;
                    }
                }
                return false;
            }
            View view = this.f5208c;
            if (view == null) {
                kotlin.jvm.internal.l.a();
            }
            return view.getScrollY() > 0;
        }
        View view2 = this.f5208c;
        if (view2 == null) {
            kotlin.jvm.internal.l.a();
        }
        return ViewCompat.canScrollVertically(view2, -1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        kotlin.jvm.internal.l.d(ev, "ev");
        if (this.w) {
            return false;
        }
        d();
        int actionMasked = MotionEventCompat.getActionMasked(ev);
        if (this.q && actionMasked == 0) {
            this.q = false;
        }
        if (!isEnabled() || this.q || b()) {
            return false;
        }
        if (actionMasked == 0) {
            float y = ev.getY();
            this.l = y;
            this.n = y;
            this.m = ev.getX();
            this.p = MotionEventCompat.getPointerId(ev, 0);
            this.o = false;
            this.x = ev.getX();
            this.y = ev.getY();
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i2 = this.p;
                    if (i2 == L) {
                        Log.e(G, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = MotionEventCompat.findPointerIndex(ev, i2);
                    if (findPointerIndex < 0) {
                        Log.e(G, "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    float y2 = MotionEventCompat.getY(ev, findPointerIndex);
                    MotionEventCompat.getX(ev, findPointerIndex);
                    if (y2 - this.l > this.h && a(ev)) {
                        this.n = y2;
                        this.o = true;
                    }
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        b(ev);
                    }
                }
            }
            this.o = false;
            this.p = L;
        }
        this.x = ev.getX();
        this.y = ev.getY();
        return this.o;
    }

    private final boolean a(MotionEvent motionEvent) {
        return Math.abs(motionEvent.getX() - this.x) < Math.abs(motionEvent.getY() - this.y);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        kotlin.jvm.internal.l.d(ev, "ev");
        if (this.w) {
            return true;
        }
        int actionMasked = MotionEventCompat.getActionMasked(ev);
        if (this.q && actionMasked == 0) {
            this.q = false;
        }
        if (!isEnabled() || this.q || b()) {
            return false;
        }
        if (actionMasked == 0) {
            float y = ev.getY();
            this.l = y;
            this.n = y;
            this.p = MotionEventCompat.getPointerId(ev, 0);
            this.o = false;
        } else {
            if (actionMasked == 1) {
                if (this.u == d.LOOSEN) {
                    e();
                } else {
                    f();
                }
                this.o = false;
                this.p = L;
                return false;
            }
            if (actionMasked == 2) {
                int findPointerIndex = MotionEventCompat.findPointerIndex(ev, this.p);
                if (findPointerIndex < 0) {
                    Log.e(G, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = MotionEventCompat.getY(ev, findPointerIndex);
                float f2 = y2 - this.l;
                if (!this.o && f2 > this.h) {
                    this.o = true;
                }
                if (this.o) {
                    c cVar = this.e;
                    if (cVar != null) {
                        if (cVar == null) {
                            kotlin.jvm.internal.l.a();
                        }
                        cVar.a();
                    }
                    if (f2 > this.i) {
                        if (this.u == d.NORMAL) {
                            this.u = d.LOOSEN;
                            c cVar2 = this.e;
                            if (cVar2 != null) {
                                if (cVar2 == null) {
                                    kotlin.jvm.internal.l.a();
                                }
                                cVar2.b();
                            }
                        }
                        a((int) f2);
                    } else {
                        if (this.u == d.LOOSEN) {
                            this.u = d.NORMAL;
                        }
                        a((int) f2);
                        if (this.n > y2) {
                            View view = this.f5208c;
                            if (view == null) {
                                kotlin.jvm.internal.l.a();
                            }
                            if (view.getTop() == getPaddingTop()) {
                                removeCallbacks(this.F);
                            }
                        }
                    }
                    this.n = y2;
                }
            } else {
                if (actionMasked == 3) {
                    f();
                    this.o = false;
                    this.p = L;
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = MotionEventCompat.getActionIndex(ev);
                    this.n = MotionEventCompat.getY(ev, actionIndex);
                    this.p = MotionEventCompat.getPointerId(ev, actionIndex);
                } else if (actionMasked == 6) {
                    b(ev);
                }
            }
        }
        return true;
    }

    private final void e() {
        removeCallbacks(this.F);
        this.E.run();
        setRefreshing(true);
        this.v = true;
        c cVar = this.e;
        if (cVar != null) {
            if (cVar == null) {
                kotlin.jvm.internal.l.a();
            }
            cVar.c();
        }
    }

    public final void c() {
        this.D.run();
    }

    private final void a(int i2) {
        View view = this.f5208c;
        if (view == null) {
            kotlin.jvm.internal.l.a();
        }
        int top = view.getTop();
        float f2 = i2;
        float f3 = this.i;
        if (f2 > f3) {
            i2 = ((int) f3) + (((int) (f2 - f3)) / 2);
        } else if (i2 < 0) {
            i2 = 0;
        }
        setTargetOffsetTopAndBottom(i2 - top);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTargetOffsetTopAndBottom(int offset) {
        View view = this.f5208c;
        if (view == null) {
            kotlin.jvm.internal.l.a();
        }
        view.offsetTopAndBottom(offset);
        View view2 = this.s;
        if (view2 == null) {
            kotlin.jvm.internal.l.a();
        }
        view2.offsetTopAndBottom(offset);
        View view3 = this.f5208c;
        if (view3 == null) {
            kotlin.jvm.internal.l.a();
        }
        this.k = view3.getTop();
        invalidate();
    }

    private final void f() {
        removeCallbacks(this.F);
        postDelayed(this.F, H);
    }

    private final void b(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.p) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.n = MotionEventCompat.getY(motionEvent, i2);
            this.p = MotionEventCompat.getPointerId(motionEvent, i2);
        }
    }

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0092\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$BaseAnimationListener;", "Landroid/view/animation/Animation$AnimationListener;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout;)V", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private class a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        public a() {
        }
    }

    /* compiled from: BaseRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/refreshlayout/BaseRefreshLayout$Companion;", "", "()V", "DECELERATE_INTERPOLATION_FACTOR", "", "INVALID_POINTER", "", "LAYOUT_ATTRS", "", "LOG_TAG", "", "kotlin.jvm.PlatformType", "MAX_SWIPE_DISTANCE_FACTOR", "REFRESH_TRIGGER_DISTANCE", "RETURN_TO_ORIGINAL_POSITION_TIMEOUT", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
