package com.bytedance.android.livesdk.pannel;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.pannel.SheetBaseBehavior;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;
import kotlin.u;

/* compiled from: RightSheetBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001}B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010H\u001a\u00020IH\u0002J\u0010\u0010J\u001a\u00020\u00192\u0006\u0010K\u001a\u00020LH\u0002J\b\u0010M\u001a\u00020\u0019H\u0002J\u000e\u0010N\u001a\u00020I2\u0006\u0010O\u001a\u00020\fJ\u0006\u0010P\u001a\u00020\fJ\u0006\u0010Q\u001a\u00020\u0019J%\u0010R\u001a\u00020\u00192\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00028\u00002\u0006\u0010K\u001a\u00020LH\u0016¢\u0006\u0002\u0010VJ%\u0010W\u001a\u00020\u00192\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00028\u00002\u0006\u0010X\u001a\u00020\fH\u0017¢\u0006\u0002\u0010YJ5\u0010Z\u001a\u00020\u00192\u0006\u0010[\u001a\u00020T2\u0006\u0010U\u001a\u00028\u00002\u0006\u0010\\\u001a\u00020\u00022\u0006\u0010]\u001a\u00020'2\u0006\u0010^\u001a\u00020'H\u0016¢\u0006\u0002\u0010_JE\u0010`\u001a\u00020I2\u0006\u0010[\u001a\u00020T2\u0006\u0010U\u001a\u00028\u00002\u0006\u0010\\\u001a\u00020\u00022\u0006\u0010a\u001a\u00020\f2\u0006\u0010b\u001a\u00020\f2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020\fH\u0016¢\u0006\u0002\u0010fJ%\u0010g\u001a\u00020I2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00028\u00002\u0006\u00104\u001a\u00020hH\u0016¢\u0006\u0002\u0010iJ\u001f\u0010j\u001a\u0004\u0018\u00010h2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010kJ=\u0010l\u001a\u00020\u00192\u0006\u0010[\u001a\u00020T2\u0006\u0010U\u001a\u00028\u00002\u0006\u0010m\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020\u00022\u0006\u0010n\u001a\u00020\f2\u0006\u0010e\u001a\u00020\fH\u0016¢\u0006\u0002\u0010oJ-\u0010p\u001a\u00020I2\u0006\u0010[\u001a\u00020T2\u0006\u0010U\u001a\u00028\u00002\u0006\u0010\\\u001a\u00020\u00022\u0006\u0010e\u001a\u00020\fH\u0016¢\u0006\u0002\u0010qJ%\u0010r\u001a\u00020\u00192\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00028\u00002\u0006\u0010K\u001a\u00020LH\u0016¢\u0006\u0002\u0010VJ\b\u0010s\u001a\u00020IH\u0002J\u000e\u0010t\u001a\u00020I2\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010u\u001a\u00020I2\u0006\u00102\u001a\u00020\fH\u0016J\u0010\u0010v\u001a\u00020I2\u0006\u00104\u001a\u00020\fH\u0016J\u000e\u0010w\u001a\u00020I2\u0006\u00104\u001a\u00020\fJ\u0016\u0010x\u001a\u00020\u00192\u0006\u0010U\u001a\u00020\u00022\u0006\u0010y\u001a\u00020'J\u0016\u0010z\u001a\u00020I2\u0006\u0010U\u001a\u00020\u00022\u0006\u00104\u001a\u00020\fJ\u0010\u0010{\u001a\u00020I2\u0006\u0010|\u001a\u00020\u0019H\u0002R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R\u000e\u0010 \u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u000e\"\u0004\b1\u0010\u0010R\u000e\u00102\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010<\u001a\u0004\u0018\u00010=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010B\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010,\"\u0004\bD\u0010.R\u0014\u0010E\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006~"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/RightSheetBehavior;", "V", "Landroid/view/View;", "Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior;", "view", "(Landroid/view/View;)V", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "activePointerId", "", "getActivePointerId", "()I", "setActivePointerId", "(I)V", "collapsedOffset", "getCollapsedOffset", "setCollapsedOffset", "dragCallback", "Landroidx/customview/widget/ViewDragHelper$Callback;", "expandedOffset", "getExpandedOffset", "fitToContents", "", "fitToContentsOffset", "getFitToContentsOffset", "setFitToContentsOffset", "halfExpandedOffset", "getHalfExpandedOffset", "setHalfExpandedOffset", "ignoreEvents", "importantForAccessibilityMap", "", "initialX", "lastNestedScrollDy", "lastPeekWidth", "maximumVelocity", "", "nestedScrolled", "nestedScrollingChildRef", "Ljava/lang/ref/WeakReference;", "getNestedScrollingChildRef", "()Ljava/lang/ref/WeakReference;", "setNestedScrollingChildRef", "(Ljava/lang/ref/WeakReference;)V", "parentWidth", "getParentWidth", "setParentWidth", "peekHeight", "peekHeightAuto", "state", "touchingScrollingChild", "getTouchingScrollingChild", "()Z", "setTouchingScrollingChild", "(Z)V", "velocityTracker", "Landroid/view/VelocityTracker;", "viewDragHelper", "Landroidx/customview/widget/ViewDragHelper;", "getViewDragHelper", "()Landroid/support/v4/widget/ViewDragHelper;", "setViewDragHelper", "(Landroid/support/v4/widget/ViewDragHelper;)V", "viewRef", "getViewRef", "setViewRef", "yVelocity", "getYVelocity", "()F", "calculateCollapsedOffset", "", "disablePullDown", Api.KEY_V1, "Landroid/view/MotionEvent;", "disablePullUp", "dispatchOnSlide", "left", "getState", "isFitToContents", "onInterceptTouchEvent", "parent", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "child", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "onLayoutChild", "layoutDirection", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;I)Z", "onNestedPreFling", "coordinatorLayout", "target", "velocityX", "velocityY", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;FF)Z", "onNestedPreScroll", "dx", "dy1", "consumed", "", "type", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;II[II)V", "onRestoreInstanceState", "Landroid/os/Parcelable;", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V", "onSaveInstanceState", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;", "onStartNestedScroll", "directTargetChild", "axes", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)Z", "onStopNestedScroll", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;I)V", "onTouchEvent", "reset", "setFitToContents", "setPeekHeight", "setState", "setStateInternal", "shouldHide", "xvel", "startSettlingAnimation", "updateImportantForAccessibility", "expanded", "SettleRunnable", "panel_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RightSheetBehavior<V extends View> extends SheetBaseBehavior<V> {
    private boolean d;
    private float e;
    private int f;
    private boolean g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private ViewDragHelper m;
    private boolean n;
    private int o;
    private boolean p;
    private int q;
    private WeakReference<V> r;
    private WeakReference<View> s;
    private VelocityTracker t;
    private int u;
    private int v;
    private boolean w;
    private Map<View, Integer> x;
    private final ViewDragHelper.Callback y;

    /* renamed from: a, reason: from getter */
    public final int getI() {
        return this.i;
    }

    /* renamed from: b, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    /* renamed from: c, reason: from getter */
    public final int getK() {
        return this.k;
    }

    /* renamed from: d, reason: from getter */
    public final ViewDragHelper getM() {
        return this.m;
    }

    /* renamed from: e, reason: from getter */
    public final int getQ() {
        return this.q;
    }

    public final WeakReference<V> f() {
        return this.r;
    }

    public final WeakReference<View> g() {
        return this.s;
    }

    /* renamed from: h, reason: from getter */
    public final int getU() {
        return this.u;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getW() {
        return this.w;
    }

    /* compiled from: RightSheetBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J0\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J \u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¨\u0006\u0019"}, d2 = {"com/bytedance/android/livesdk/pannel/RightSheetBehavior$dragCallback$1", "Landroidx/customview/widget/ViewDragHelper$Callback;", "clampViewPositionHorizontal", "", "child", "Landroid/view/View;", "left", "dx", "clampViewPositionVertical", "top", "dy", "getViewHorizontalDragRange", "onViewDragStateChanged", "", "state", "onViewPositionChanged", "changedView", "onViewReleased", "releasedChild", "xvel", "", "yvel", "tryCaptureView", "", "pointerId", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends ViewDragHelper.Callback {
        b() {
        }

        public boolean tryCaptureView(View child, int pointerId) {
            l.d(child, "child");
            if (RightSheetBehavior.this.l != 1 && !RightSheetBehavior.this.getW()) {
                if (RightSheetBehavior.this.l == 3 && RightSheetBehavior.this.getU() == pointerId) {
                    WeakReference<View> g = RightSheetBehavior.this.g();
                    if (g == null) {
                        l.a();
                    }
                    View view = (View) ZeusTransformUtils.preCheckCast(g.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (view != null && view.canScrollHorizontally(-1)) {
                        return false;
                    }
                }
                if (RightSheetBehavior.this.f() != null) {
                    WeakReference<V> f = RightSheetBehavior.this.f();
                    if ((f != null ? (View) ZeusTransformUtils.preCheckCast(f.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null) == child) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void onViewPositionChanged(View changedView, int left, int top, int dx, int dy) {
            l.d(changedView, "changedView");
            RightSheetBehavior.this.d(left);
        }

        public void onViewDragStateChanged(int state) {
            if (state == 1) {
                RightSheetBehavior.this.c(1);
            }
        }

        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            byte b;
            int k;
            byte b2;
            l.d(releasedChild, "releasedChild");
            if (!RightSheetBehavior.this.getF()) {
                if (xvel < 0.0f) {
                    if (RightSheetBehavior.this.d) {
                        k = RightSheetBehavior.this.getI();
                        b2 = (byte) 3;
                    } else {
                        if (releasedChild.getTop() > RightSheetBehavior.this.getJ()) {
                            r1 = RightSheetBehavior.this.getJ();
                            b = (byte) 6;
                        } else {
                            b = (byte) 3;
                        }
                        b2 = b;
                    }
                } else if (RightSheetBehavior.this.getD() && RightSheetBehavior.this.a(releasedChild, yvel) && (releasedChild.getTop() > RightSheetBehavior.this.getK() || Math.abs(xvel) < Math.abs(yvel))) {
                    k = RightSheetBehavior.this.getQ();
                    b2 = (byte) 5;
                } else if (yvel != 0.0f && Math.abs(xvel) <= Math.abs(yvel)) {
                    k = RightSheetBehavior.this.getK();
                    b2 = (byte) 4;
                } else {
                    int top = releasedChild.getTop();
                    if (RightSheetBehavior.this.d) {
                        if (Math.abs(top - RightSheetBehavior.this.getI()) < Math.abs(top - RightSheetBehavior.this.getK())) {
                            r1 = RightSheetBehavior.this.getI();
                            b = (byte) 3;
                        } else {
                            r1 = RightSheetBehavior.this.getK();
                            b = (byte) 4;
                        }
                    } else {
                        if (top < RightSheetBehavior.this.getJ()) {
                            if (top >= Math.abs(top - RightSheetBehavior.this.getK())) {
                                r1 = RightSheetBehavior.this.getJ();
                            }
                            b = (byte) 3;
                        } else if (Math.abs(top - RightSheetBehavior.this.getJ()) < Math.abs(top - RightSheetBehavior.this.getK())) {
                            r1 = RightSheetBehavior.this.getJ();
                        } else {
                            r1 = RightSheetBehavior.this.getK();
                            b = (byte) 4;
                        }
                        b = (byte) 6;
                    }
                    b2 = b;
                }
                k = r1;
            } else if (!RightSheetBehavior.this.a(releasedChild, xvel)) {
                r1 = RightSheetBehavior.this.d ? RightSheetBehavior.this.getI() : 0;
                b2 = (byte) 3;
                k = r1;
            } else {
                k = RightSheetBehavior.this.getQ();
                b2 = (byte) 5;
            }
            if (b2 == 5) {
                RightSheetBehavior.this.c(b2);
                return;
            }
            ViewDragHelper m = RightSheetBehavior.this.getM();
            if (m != null && m.settleCapturedViewAt(k, releasedChild.getTop())) {
                RightSheetBehavior.this.c(2);
                ViewCompat.postOnAnimation(releasedChild, (Runnable) ZeusTransformUtils.preCheckCast(new a(RightSheetBehavior.this, releasedChild, b2), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                RightSheetBehavior.this.c(b2);
            }
        }

        public int clampViewPositionVertical(View child, int top, int dy) {
            l.d(child, "child");
            return child.getTop();
        }

        public int clampViewPositionHorizontal(View child, int left, int dx) {
            l.d(child, "child");
            return RangesKt.coerceAtLeast(RightSheetBehavior.this.getQ() - child.getWidth(), left);
        }

        public int getViewHorizontalDragRange(View child) {
            l.d(child, "child");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(child.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(context, "child.context");
            Resources resources = ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(resources, "child.context.resources");
            return resources.getDisplayMetrics().widthPixels;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RightSheetBehavior(android.content.Context r7, android.util.AttributeSet r8) {
        /*
            r6 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            android.content.Context r7 = (android.content.Context) r7
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            android.util.AttributeSet r8 = (android.util.AttributeSet) r8
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r7, r0)
            r6.<init>(r7, r8)
            r0 = 1
            r6.d = r0
            r2 = 4
            r6.l = r2
            com.bytedance.android.livesdk.pannel.RightSheetBehavior$b r2 = new com.bytedance.android.livesdk.pannel.RightSheetBehavior$b
            r2.<init>()
            java.lang.Class<androidx.customview.widget.ViewDragHelper$Callback> r3 = androidx.customview.widget.ViewDragHelper.Callback.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            androidx.customview.widget.ViewDragHelper$Callback r1 = (androidx.customview.widget.ViewDragHelper.Callback) r1
            r6.y = r1
            int[] r1 = com.byted.broadcast.lite.R.styleable.BottomSheetBehavior_Layout
            android.content.res.TypedArray r8 = r7.obtainStyledAttributes(r8, r1)
            int r1 = com.byted.broadcast.lite.R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight
            java.lang.String r2 = "styleable"
            java.lang.String r3 = "BottomSheetBehavior_Layout_behavior_peekHeight"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            android.util.TypedValue r1 = r8.peekValue(r1)
            r4 = -1
            if (r1 == 0) goto L50
            int r5 = r1.data
            if (r5 != r4) goto L50
            int r1 = r1.data
            r6.a(r1)
            goto L5d
        L50:
            int r1 = com.byted.broadcast.lite.R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            int r1 = r8.getDimensionPixelSize(r1, r4)
            r6.a(r1)
        L5d:
            int r1 = com.byted.broadcast.lite.R.styleable.BottomSheetBehavior_Layout_behavior_hideable
            java.lang.String r3 = "BottomSheetBehavior_Layout_behavior_hideable"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            r3 = 0
            boolean r1 = r8.getBoolean(r1, r3)
            r6.b(r1)
            r6.a(r0)
            int r0 = com.byted.broadcast.lite.R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed
            java.lang.String r1 = "BottomSheetBehavior_Layout_behavior_skipCollapsed"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r1)
            boolean r0 = r8.getBoolean(r0, r3)
            r6.c(r0)
            r8.recycle()
            android.view.ViewConfiguration r7 = android.view.ViewConfiguration.get(r7)
            java.lang.String r8 = "configuration"
            kotlin.jvm.internal.l.b(r7, r8)
            int r7 = r7.getScaledMaximumFlingVelocity()
            float r7 = (float) r7
            r6.e = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.RightSheetBehavior.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        l.d(coordinatorLayout, "parent");
        return (Parcelable) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.pannel.c(super.onSaveInstanceState(coordinatorLayout, v), this.l), Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        Parcelable parcelable2 = (Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(coordinatorLayout, "parent");
        l.d(parcelable2, "state");
        com.bytedance.android.livesdk.pannel.c cVar = (com.bytedance.android.livesdk.pannel.c) ZeusTransformUtils.preCheckCast(parcelable2, com.bytedance.android.livesdk.pannel.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar.getSuperState() != null) {
            Parcelable superState = cVar.getSuperState();
            if (superState == null) {
                l.a();
            }
            super.onRestoreInstanceState(coordinatorLayout, v, superState);
        }
        if (cVar.a != 1 && cVar.a != 2) {
            this.l = cVar.a;
        } else {
            this.l = 4;
        }
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        String str;
        ViewGroup viewGroup;
        l.d(coordinatorLayout, "parent");
        if (v == null) {
            return false;
        }
        if (ViewCompat.getFitsSystemWindows((View) ZeusTransformUtils.preCheckCast(coordinatorLayout, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        v.getLeft();
        try {
            coordinatorLayout.onLayoutChild(v, i);
            int width = coordinatorLayout.getWidth();
            this.q = width;
            if (this.g) {
                this.h = (width * 9) / 16;
            } else {
                this.h = this.f;
            }
            this.i = RangesKt.coerceAtLeast(0, width - v.getWidth());
            this.j = this.q / 2;
            k();
            if (this.m == null) {
                this.m = ViewDragHelper.create((ViewGroup) ZeusTransformUtils.preCheckCast(coordinatorLayout, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.y);
            }
            this.r = new WeakReference<>(v);
            this.s = new WeakReference<>(a(v));
            return true;
        } catch (Exception e) {
            try {
                View findViewById = coordinatorLayout.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_design_bottom_sheet, "id", "ttlive_design_bottom_sheet"));
                l.b(findViewById, "parent.findViewById(R.id…live_design_bottom_sheet)");
                viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception unused) {
            }
            if (viewGroup != null) {
                str = a(viewGroup);
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("invalid state in BottomSheetBehavior: " + str + " Real exception: " + e), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            str = "";
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("invalid state in BottomSheetBehavior: " + str + " Real exception: " + e), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r0 != 3) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r11, V r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.RightSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        l.d(coordinatorLayout, "parent");
        l.d(motionEvent, Api.KEY_V1);
        if (v == null) {
            l.a();
        }
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.l != 1 || actionMasked != 0) {
            ViewDragHelper viewDragHelper = this.m;
            if (viewDragHelper != null) {
                viewDragHelper.processTouchEvent(motionEvent);
            }
            if (actionMasked == 0) {
                o();
            }
            if (this.t == null) {
                this.t = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker = this.t;
            if (velocityTracker == null) {
                l.a();
            }
            velocityTracker.addMovement(motionEvent);
            ViewDragHelper viewDragHelper2 = this.m;
            if (viewDragHelper2 != null && actionMasked == 2 && !this.n && Math.abs(this.v - motionEvent.getX()) > viewDragHelper2.getTouchSlop()) {
                viewDragHelper2.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            if (this.n) {
                return false;
            }
        }
        return true;
    }

    private final boolean a(MotionEvent motionEvent) {
        return this.a.a() || !this.a.a((int) motionEvent.getY());
    }

    private final boolean j() {
        if (this.b.a() && this.b.d()) {
            return ((this.l == 4 && this.b.c()) || (this.l == 3 && this.b.b())) ? false : true;
        }
        return true;
    }

    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        l.d(coordinatorLayout, "coordinatorLayout");
        l.d(view, "directTargetChild");
        l.d(view2, "target");
        this.o = 0;
        this.p = false;
        return (i & 1) != 0;
    }

    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        l.d(coordinatorLayout, "coordinatorLayout");
        l.d(view, "target");
        l.d(iArr, "consumed");
        if (i3 != 1) {
            WeakReference<View> weakReference = this.s;
            if (weakReference == null) {
                l.a();
            }
            if (view == ((View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                if (v == null) {
                    l.a();
                }
                int left = v.getLeft();
                int i4 = left - i;
                if (i > 0) {
                    if (i4 < q()) {
                        iArr[0] = left - q();
                        ViewCompat.offsetLeftAndRight(v, -iArr[0]);
                        c(3);
                    } else {
                        iArr[0] = i;
                        ViewCompat.offsetLeftAndRight(v, -i);
                        c(1);
                    }
                } else if (i < 0 && !view.canScrollHorizontally(-1) && !this.a.a()) {
                    if (i4 > this.k && !getD()) {
                        iArr[0] = left - this.k;
                        ViewCompat.offsetLeftAndRight(v, -iArr[0]);
                        c(4);
                    } else {
                        iArr[0] = i;
                        ViewCompat.offsetLeftAndRight(v, -i);
                        c(1);
                    }
                }
                d(v.getLeft());
                this.o = i;
                this.p = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r6, V r7, android.view.View r8, int r9) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.RightSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        l.d(coordinatorLayout, "coordinatorLayout");
        l.d(view, "target");
        WeakReference<View> weakReference = this.s;
        if (weakReference == null) {
            l.a();
        }
        return view == ((View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && (this.l != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2));
    }

    public final void a(boolean z) {
        if (this.d != z) {
            this.d = z;
            if (this.r != null) {
                k();
            }
            c((this.d && this.l == 6) ? 3 : this.l);
        }
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseBehavior
    public void a(int i) {
        boolean z = true;
        if (i == -1) {
            if (!this.g) {
                this.g = true;
            }
            z = false;
        } else {
            if (this.g || this.f != i) {
                this.g = false;
                this.f = Math.max(0, i);
                this.k = this.q - i;
            }
            z = false;
        }
        if (z && this.l == 4) {
            WeakReference<V> weakReference = this.r;
            View view = weakReference != null ? (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            if (view != null) {
                view.requestLayout();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseBehavior
    public void b(int i) {
        if (i != this.l) {
            WeakReference<V> weakReference = this.r;
            if (weakReference == null) {
                if (i == 4 || i == 3 || i == 6 || (getD() && i == 5)) {
                    this.l = i;
                    return;
                }
                return;
            }
            View view = weakReference != null ? (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(view)) {
                    view.post((Runnable) ZeusTransformUtils.preCheckCast(new c(view, i), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else {
                    a(view, i);
                }
            }
        }
    }

    /* compiled from: RightSheetBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "V", "Landroid/view/View;", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c implements Runnable {
        final /* synthetic */ View b;
        final /* synthetic */ int c;

        c(View view, int i) {
            this.b = view;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RightSheetBehavior.this.a(this.b, this.c);
        }
    }

    public final void c(int i) {
        if (this.l != i) {
            this.l = i;
            if (i == 6 || i == 3) {
                d(true);
            } else if (i == 5 || i == 4) {
                d(false);
            }
            WeakReference<V> weakReference = this.r;
            if (weakReference == null) {
                l.a();
            }
            View view = (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (view == null || getE() == null) {
                return;
            }
            SheetBaseBehavior.b m = getE();
            if (m == null) {
                l.a();
            }
            m.a(view, i);
        }
    }

    private final void k() {
        if (this.d) {
            this.k = Math.max(this.q - this.h, this.i);
        } else {
            this.k = this.q - this.h;
        }
    }

    private final void o() {
        this.u = -1;
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null) {
            if (velocityTracker == null) {
                l.a();
            }
            velocityTracker.recycle();
            this.t = (VelocityTracker) ZeusTransformUtils.preCheckCast((Object) null, VelocityTracker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public final boolean a(View view, float f) {
        l.d(view, "child");
        if (getF()) {
            float f2 = f * 0.1f;
            if (f2 > 500) {
                return true;
            }
            if (f2 >= -30 && (this.q - (view.getLeft() + f2)) / view.getWidth() < 0.5f) {
                return true;
            }
        } else if (view.getLeft() >= this.k && Math.abs((view.getLeft() + (f * 0.1f)) - this.k) / this.f > 0.5f) {
            return true;
        }
        return false;
    }

    private final float p() {
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker == null) {
            return 0.0f;
        }
        if (velocityTracker == null) {
            l.a();
        }
        velocityTracker.computeCurrentVelocity(1000, this.e);
        VelocityTracker velocityTracker2 = this.t;
        if (velocityTracker2 == null) {
            l.a();
        }
        return velocityTracker2.getYVelocity(this.u);
    }

    private final int q() {
        if (this.d) {
            return this.i;
        }
        return 0;
    }

    public final void a(View view, int i) {
        int i2;
        int i3;
        l.d(view, "child");
        if (i == 4) {
            i2 = this.k;
        } else if (i == 6) {
            int i4 = this.j;
            if (!this.d || i4 > (i3 = this.i)) {
                i2 = i4;
            } else {
                i2 = i3;
                i = 3;
            }
        } else if (i == 3) {
            i2 = q();
        } else {
            if (!(getD() && i == 5)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(("Illegal state argument: " + i).toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            i2 = this.q;
        }
        ViewDragHelper viewDragHelper = this.m;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(view, i2, view.getTop())) {
            c(2);
            ViewCompat.postOnAnimation(view, (Runnable) ZeusTransformUtils.preCheckCast(new a(this, view, i), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            c(i);
        }
    }

    public final void d(int i) {
        WeakReference<V> weakReference = this.r;
        if (weakReference == null) {
            l.a();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (view == null || getE() == null) {
            return;
        }
        if (i > this.k) {
            SheetBaseBehavior.b m = getE();
            if (m == null) {
                l.a();
            }
            int i2 = this.k;
            m.a(view, (i2 - i) / (this.q - i2));
            return;
        }
        SheetBaseBehavior.b m2 = getE();
        if (m2 == null) {
            l.a();
        }
        int i3 = this.k;
        m2.a(view, (i3 - i) / (i3 - q()));
    }

    private final void d(boolean z) {
        WeakReference<V> weakReference = this.r;
        if (weakReference != null) {
            View view = weakReference != null ? (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            if (view == null) {
                throw new u("null cannot be cast to non-null type android.view.View");
            }
            ViewParent parent = view.getParent();
            if (ZeusTransformUtils.instanceOf(parent, CoordinatorLayout.class)) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ZeusTransformUtils.preCheckCast(parent, CoordinatorLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int childCount = coordinatorLayout.getChildCount();
                if (Build.VERSION.SDK_INT >= 16 && z) {
                    if (this.x != null) {
                        return;
                    } else {
                        this.x = (Map) ZeusTransformUtils.preCheckCast(new HashMap(childCount), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    l.b(childAt, "parent.getChildAt(i)");
                    WeakReference<V> weakReference2 = this.r;
                    if (childAt != (weakReference2 != null ? (View) ZeusTransformUtils.preCheckCast(weakReference2.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null)) {
                        if (!z) {
                            Map<View, Integer> map = this.x;
                            if (map != null) {
                                if (map == null) {
                                    l.a();
                                }
                                if (map.containsKey(childAt)) {
                                    Map<View, Integer> map2 = this.x;
                                    if (map2 == null) {
                                        l.a();
                                    }
                                    Integer num = map2.get(childAt);
                                    if (num == null) {
                                        l.a();
                                    }
                                    ViewCompat.setImportantForAccessibility(childAt, ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                                }
                            }
                        } else {
                            if (Build.VERSION.SDK_INT >= 16) {
                                Map<View, Integer> map3 = this.x;
                                if (map3 == null) {
                                    l.a();
                                }
                                map3.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            }
                            ViewCompat.setImportantForAccessibility(childAt, 4);
                        }
                    }
                }
                if (z) {
                    return;
                }
                this.x = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RightSheetBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/RightSheetBehavior$SettleRunnable;", "Ljava/lang/Runnable;", "view", "Landroid/view/View;", "targetState", "", "(Lcom/bytedance/android/livesdk/pannel/RightSheetBehavior;Landroid/view/View;I)V", "run", "", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class a implements Runnable {
        final /* synthetic */ RightSheetBehavior a;
        private final View b;
        private final int c;

        public a(RightSheetBehavior rightSheetBehavior, View view, int i) {
            l.d(view, "view");
            this.a = rightSheetBehavior;
            this.b = view;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper m;
            if (this.a.getM() != null && (m = this.a.getM()) != null && m.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.b, (Runnable) ZeusTransformUtils.preCheckCast(this, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                this.a.c(this.c);
            }
        }
    }
}
