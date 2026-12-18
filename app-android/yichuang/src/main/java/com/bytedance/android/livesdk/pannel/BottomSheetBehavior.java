package com.bytedance.android.livesdk.pannel;

import android.os.Build;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewParentCompat;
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
import kotlin.u;

/* compiled from: BottomSheetBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0002\u008b\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010R\u001a\u00020SH\u0002J\b\u0010T\u001a\u00020\u0019H\u0002J\u0010\u0010U\u001a\u00020\u00192\u0006\u0010V\u001a\u00020WH\u0002J\b\u0010X\u001a\u00020\u0019H\u0002J\u000e\u0010Y\u001a\u00020S2\u0006\u0010Z\u001a\u00020\fJ\u0014\u0010[\u001a\u0004\u0018\u0001002\b\u0010\\u001a\u0004\u0018\u00010\u0002H\u0002J\u0006\u0010]\u001a\u00020\fJ\u0006\u0010^\u001a\u00020\fJ\u0006\u0010_\u001a\u00020\u0019J%\u0010`\u001a\u00020\u00192\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00028\u00002\u0006\u0010V\u001a\u00020WH\u0016¢\u0006\u0002\u0010dJ%\u0010e\u001a\u00020\u00192\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00028\u00002\u0006\u0010f\u001a\u00020\fH\u0016¢\u0006\u0002\u0010gJ5\u0010h\u001a\u00020\u00192\u0006\u0010i\u001a\u00020b2\u0006\u0010c\u001a\u00028\u00002\u0006\u0010j\u001a\u00020\u00022\u0006\u0010k\u001a\u00020'2\u0006\u0010l\u001a\u00020'H\u0016¢\u0006\u0002\u0010mJE\u0010n\u001a\u00020S2\u0006\u0010i\u001a\u00020b2\u0006\u0010c\u001a\u00028\u00002\u0006\u0010j\u001a\u00020\u00022\u0006\u0010o\u001a\u00020\f2\u0006\u0010p\u001a\u00020\f2\u0006\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020\fH\u0016¢\u0006\u0002\u0010tJ%\u0010u\u001a\u00020S2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00028\u00002\u0006\u0010;\u001a\u00020vH\u0016¢\u0006\u0002\u0010wJ\u001f\u0010x\u001a\u0004\u0018\u00010v2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010yJ=\u0010z\u001a\u00020\u00192\u0006\u0010i\u001a\u00020b2\u0006\u0010c\u001a\u00028\u00002\u0006\u0010{\u001a\u00020\u00022\u0006\u0010j\u001a\u00020\u00022\u0006\u0010|\u001a\u00020\f2\u0006\u0010s\u001a\u00020\fH\u0016¢\u0006\u0002\u0010}J-\u0010~\u001a\u00020S2\u0006\u0010i\u001a\u00020b2\u0006\u0010c\u001a\u00028\u00002\u0006\u0010j\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\u007fJ&\u0010\u0080\u0001\u001a\u00020\u00192\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00028\u00002\u0006\u0010V\u001a\u00020WH\u0016¢\u0006\u0002\u0010dJ\t\u0010\u0081\u0001\u001a\u00020SH\u0002J\u000f\u0010\u0082\u0001\u001a\u00020S2\u0006\u0010\u0018\u001a\u00020\u0019J\u0011\u0010\u0083\u0001\u001a\u00020S2\u0006\u00106\u001a\u00020\fH\u0016J\u0011\u0010\u0084\u0001\u001a\u00020S2\u0006\u0010;\u001a\u00020\fH\u0016J\u000f\u0010\u0085\u0001\u001a\u00020S2\u0006\u0010;\u001a\u00020\fJ\u0018\u0010\u0086\u0001\u001a\u00020\u00192\u0006\u0010c\u001a\u00020\u00022\u0007\u0010\u0087\u0001\u001a\u00020'J\u0017\u0010\u0088\u0001\u001a\u00020S2\u0006\u0010c\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\fJ\u0012\u0010\u0089\u0001\u001a\u00020S2\u0007\u0010\u008a\u0001\u001a\u00020\u0019H\u0002R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R\u000e\u0010 \u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u000100\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R\u001a\u00103\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u000e\"\u0004\b5\u0010\u0010R\u000e\u00106\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00108\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u000e\"\u0004\b:\u0010\u0010R\u000e\u0010;\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010>\"\u0004\bC\u0010@R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010F\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010L\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010,\"\u0004\bN\u0010.R\u0014\u0010O\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006\u008c\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/BottomSheetBehavior;", "V", "Landroid/view/View;", "Lcom/bytedance/android/livesdk/pannel/SheetBaseBehavior;", "view", "(Landroid/view/View;)V", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "activePointerId", "", "getActivePointerId", "()I", "setActivePointerId", "(I)V", "collapsedOffset", "getCollapsedOffset", "setCollapsedOffset", "dragCallback", "Landroidx/customview/widget/ViewDragHelper$Callback;", "expandedOffset", "getExpandedOffset", "fitToContents", "", "fitToContentsOffset", "getFitToContentsOffset", "setFitToContentsOffset", "halfExpandedOffset", "getHalfExpandedOffset", "setHalfExpandedOffset", "ignoreEvents", "importantForAccessibilityMap", "", "initialY", "lastNestedScrollDy", "lastPeekHeight", "maximumVelocity", "", "nestedScrolled", "nestedScrollingChildRef", "Ljava/lang/ref/WeakReference;", "getNestedScrollingChildRef", "()Ljava/lang/ref/WeakReference;", "setNestedScrollingChildRef", "(Ljava/lang/ref/WeakReference;)V", "nestedScrollingParentRef", "Landroid/view/ViewParent;", "getNestedScrollingParentRef", "setNestedScrollingParentRef", "parentHeight", "getParentHeight", "setParentHeight", "peekHeight", "peekHeightAuto", "peekHeightMin", "getPeekHeightMin", "setPeekHeightMin", "state", "touchingScrollingChild", "getTouchingScrollingChild", "()Z", "setTouchingScrollingChild", "(Z)V", "touchingScrollingParent", "getTouchingScrollingParent", "setTouchingScrollingParent", "velocityTracker", "Landroid/view/VelocityTracker;", "viewDragHelper", "Landroidx/customview/widget/ViewDragHelper;", "getViewDragHelper", "()Landroid/support/v4/widget/ViewDragHelper;", "setViewDragHelper", "(Landroid/support/v4/widget/ViewDragHelper;)V", "viewRef", "getViewRef", "setViewRef", "yVelocity", "getYVelocity", "()F", "calculateCollapsedOffset", "", "disableNestedChildScroll", "disablePullDown", Api.KEY_V1, "Landroid/view/MotionEvent;", "disablePullUp", "dispatchOnSlide", "top", "findNestedScrollParent", "thisView", "getPeekHeight", "getState", "isFitToContents", "onInterceptTouchEvent", "parent", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "child", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "onLayoutChild", "layoutDirection", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;I)Z", "onNestedPreFling", "coordinatorLayout", "target", "velocityX", "velocityY", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;FF)Z", "onNestedPreScroll", "dx", "dy", "consumed", "", "type", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;II[II)V", "onRestoreInstanceState", "Landroid/os/Parcelable;", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V", "onSaveInstanceState", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;", "onStartNestedScroll", "directTargetChild", "axes", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)Z", "onStopNestedScroll", "(Landroid/support/design/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;I)V", "onTouchEvent", "reset", "setFitToContents", "setPeekHeight", "setState", "setStateInternal", "shouldHide", "yvel", "startSettlingAnimation", "updateImportantForAccessibility", "expanded", "SettleRunnable", "panel_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BottomSheetBehavior<V extends View> extends SheetBaseBehavior<V> {
    private Map<View, Integer> A;
    private final ViewDragHelper.Callback B;
    private boolean d;
    private float e;
    private int f;
    private boolean g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private ViewDragHelper n;
    private boolean o;
    private int p;
    private boolean q;
    private int r;
    private WeakReference<V> s;
    private WeakReference<View> t;
    private WeakReference<ViewParent> u;
    private VelocityTracker v;
    private int w;
    private int x;
    private boolean y;
    private boolean z;

    /* renamed from: a, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    /* renamed from: b, reason: from getter */
    public final int getK() {
        return this.k;
    }

    /* renamed from: c, reason: from getter */
    public final int getL() {
        return this.l;
    }

    /* renamed from: d, reason: from getter */
    public final ViewDragHelper getN() {
        return this.n;
    }

    /* renamed from: e, reason: from getter */
    public final int getR() {
        return this.r;
    }

    public final WeakReference<V> f() {
        return this.s;
    }

    public final WeakReference<View> g() {
        return this.t;
    }

    public final WeakReference<ViewParent> h() {
        return this.u;
    }

    /* renamed from: i, reason: from getter */
    public final int getW() {
        return this.w;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getY() {
        return this.y;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getZ() {
        return this.z;
    }

    private final ViewParent b(View view) {
        ViewParent viewParent = (ViewParent) ZeusTransformUtils.preCheckCast((Object) null, ViewParent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View view2 = view;
        for (ViewParent parent = view != null ? view.getParent() : null; parent != null; parent = parent.getParent()) {
            if (ViewParentCompat.onStartNestedScroll(parent, view2, view, 2)) {
                return parent;
            }
            if (ZeusTransformUtils.instanceOf(parent, View.class)) {
                view2 = (View) ZeusTransformUtils.preCheckCast(parent, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        return viewParent;
    }

    /* compiled from: BottomSheetBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J0\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J \u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¨\u0006\u0019"}, d2 = {"com/bytedance/android/livesdk/pannel/BottomSheetBehavior$dragCallback$1", "Landroidx/customview/widget/ViewDragHelper$Callback;", "clampViewPositionHorizontal", "", "child", "Landroid/view/View;", "left", "dx", "clampViewPositionVertical", "top", "dy", "getViewVerticalDragRange", "onViewDragStateChanged", "", "state", "onViewPositionChanged", "changedView", "onViewReleased", "releasedChild", "xvel", "", "yvel", "tryCaptureView", "", "pointerId", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends ViewDragHelper.Callback {
        b() {
        }

        public boolean tryCaptureView(View child, int pointerId) {
            boolean z;
            l.d(child, "child");
            if (BottomSheetBehavior.this.m != 1 && ((!BottomSheetBehavior.this.getY() && !BottomSheetBehavior.this.getZ()) || BottomSheetBehavior.this.p())) {
                if (BottomSheetBehavior.this.m == 3 && BottomSheetBehavior.this.getW() == pointerId) {
                    WeakReference<View> g = BottomSheetBehavior.this.g();
                    if (g == null) {
                        l.a();
                    }
                    View view = (View) ZeusTransformUtils.preCheckCast(g.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (BottomSheetBehavior.this.p()) {
                        WeakReference<ViewParent> h = BottomSheetBehavior.this.h();
                        if (h == null) {
                            l.a();
                        }
                        ViewParent viewParent = (ViewParent) ZeusTransformUtils.preCheckCast(h.get(), ViewParent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (viewParent != null && ZeusTransformUtils.instanceOf(viewParent, ViewGroup.class)) {
                            z = ((ViewGroup) ZeusTransformUtils.preCheckCast(viewParent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).canScrollVertically(-1);
                            if (view != null && (view.canScrollVertically(-1) || z)) {
                                return false;
                            }
                        }
                    }
                    z = false;
                    if (view != null) {
                        return false;
                    }
                }
                if (BottomSheetBehavior.this.f() != null) {
                    WeakReference<V> f = BottomSheetBehavior.this.f();
                    if ((f != null ? (View) ZeusTransformUtils.preCheckCast(glide.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null) == child) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void onViewPositionChanged(View changedView, int left, int top, int dx, int dy) {
            l.d(changedView, "changedView");
            BottomSheetBehavior.this.d(top);
        }

        public void onViewDragStateChanged(int state) {
            if (state == 1) {
                BottomSheetBehavior.this.c(1);
            }
        }

        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            byte b;
            int l;
            byte b2;
            l.d(releasedChild, "releasedChild");
            if (!BottomSheetBehavior.this.getF()) {
                if (yvel < 0.0f) {
                    if (BottomSheetBehavior.this.d) {
                        l = BottomSheetBehavior.this.getJ();
                        b2 = (byte) 3;
                    } else {
                        if (releasedChild.getTop() > BottomSheetBehavior.this.getK()) {
                            r1 = BottomSheetBehavior.this.getK();
                            b = (byte) 6;
                        } else {
                            b = (byte) 3;
                        }
                        b2 = b;
                    }
                } else if (BottomSheetBehavior.this.getD() && BottomSheetBehavior.this.a(releasedChild, yvel) && (releasedChild.getTop() > BottomSheetBehavior.this.getL() || Math.abs(xvel) < Math.abs(yvel))) {
                    l = BottomSheetBehavior.this.getR();
                    b2 = (byte) 5;
                } else if (yvel != 0.0f && Math.abs(xvel) <= Math.abs(yvel)) {
                    l = BottomSheetBehavior.this.getL();
                    b2 = (byte) 4;
                } else {
                    int top = releasedChild.getTop();
                    if (BottomSheetBehavior.this.d) {
                        if (Math.abs(top - BottomSheetBehavior.this.getJ()) < Math.abs(top - BottomSheetBehavior.this.getL())) {
                            r1 = BottomSheetBehavior.this.getJ();
                            b = (byte) 3;
                        } else {
                            r1 = BottomSheetBehavior.this.getL();
                            b = (byte) 4;
                        }
                    } else {
                        if (top < BottomSheetBehavior.this.getK()) {
                            if (top >= Math.abs(top - BottomSheetBehavior.this.getL())) {
                                r1 = BottomSheetBehavior.this.getK();
                            }
                            b = (byte) 3;
                        } else if (Math.abs(top - BottomSheetBehavior.this.getK()) < Math.abs(top - BottomSheetBehavior.this.getL())) {
                            r1 = BottomSheetBehavior.this.getK();
                        } else {
                            r1 = BottomSheetBehavior.this.getL();
                            b = (byte) 4;
                        }
                        b = (byte) 6;
                    }
                    b2 = b;
                }
                l = r1;
            } else if (!BottomSheetBehavior.this.a(releasedChild, yvel)) {
                r1 = BottomSheetBehavior.this.d ? BottomSheetBehavior.this.getJ() : 0;
                b2 = (byte) 3;
                l = r1;
            } else {
                l = BottomSheetBehavior.this.getR();
                b2 = (byte) 5;
            }
            if (b2 == 5) {
                BottomSheetBehavior.this.c(b2);
                return;
            }
            ViewDragHelper n = BottomSheetBehavior.this.getN();
            if (n != null && n.settleCapturedViewAt(releasedChild.getLeft(), l)) {
                BottomSheetBehavior.this.c(2);
                ViewCompat.postOnAnimation(releasedChild, (Runnable) ZeusTransformUtils.preCheckCast(new a(BottomSheetBehavior.this, releasedChild, b2), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                BottomSheetBehavior.this.c(b2);
            }
        }

        public int clampViewPositionVertical(View child, int top, int dy) {
            l.d(child, "child");
            return MathUtils.clamp(top, BottomSheetBehavior.this.t(), BottomSheetBehavior.this.getD() ? BottomSheetBehavior.this.getR() : BottomSheetBehavior.this.getL());
        }

        public int clampViewPositionHorizontal(View child, int left, int dx) {
            l.d(child, "child");
            return child.getLeft();
        }

        public int getViewVerticalDragRange(View child) {
            l.d(child, "child");
            return BottomSheetBehavior.this.getD() ? BottomSheetBehavior.this.getR() : BottomSheetBehavior.this.getL();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BottomSheetBehavior(android.content.Context r7, android.util.AttributeSet r8) {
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
            r6.m = r2
            com.bytedance.android.livesdk.pannel.BottomSheetBehavior$b r2 = new com.bytedance.android.livesdk.pannel.BottomSheetBehavior$b
            r2.<init>()
            java.lang.Class<androidx.customview.widget.ViewDragHelper$Callback> r3 = androidx.customview.widget.ViewDragHelper.Callback.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            androidx.customview.widget.ViewDragHelper$Callback r1 = (androidx.customview.widget.ViewDragHelper.Callback) r1
            r6.B = r1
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.BottomSheetBehavior.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        l.d(coordinatorLayout, "parent");
        return (Parcelable) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.pannel.c(super.onSaveInstanceState(coordinatorLayout, v), this.m), Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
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
            this.m = cVar.a;
        } else {
            this.m = 4;
        }
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        String str;
        ViewGroup viewGroup;
        l.d(coordinatorLayout, "parent");
        if (ViewCompat.getFitsSystemWindows((View) ZeusTransformUtils.preCheckCast(coordinatorLayout, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            if (v == null) {
                l.a();
            }
            if (!ViewCompat.getFitsSystemWindows(v)) {
                v.setFitsSystemWindows(true);
            }
        }
        if (v == null) {
            l.a();
        }
        int top = v.getTop();
        try {
            coordinatorLayout.onLayoutChild(v, i);
            this.r = coordinatorLayout.getHeight();
            if (this.g) {
                if (this.h == 0) {
                    this.h = ZeusTransformUtils.getResources(coordinatorLayout, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.design_bottom_sheet_peek_height_min, "dimen", "design_bottom_sheet_peek_height_min"));
                }
                this.i = Math.max(this.h, this.r - ((coordinatorLayout.getWidth() * 9) / 16));
            } else {
                this.i = this.f;
            }
            this.j = Math.max(0, this.r - v.getHeight());
            this.k = this.r / 2;
            q();
            int i2 = this.m;
            if (i2 == 3) {
                ViewCompat.offsetTopAndBottom(v, t());
            } else if (i2 == 6) {
                ViewCompat.offsetTopAndBottom(v, this.k);
            } else if (getD() && this.m == 5) {
                ViewCompat.offsetTopAndBottom(v, this.r);
            } else {
                int i3 = this.m;
                if (i3 == 4) {
                    ViewCompat.offsetTopAndBottom(v, this.l);
                } else if (i3 == 1 || i3 == 2) {
                    ViewCompat.offsetTopAndBottom(v, top - v.getTop());
                }
            }
            if (this.n == null) {
                this.n = ViewDragHelper.create((ViewGroup) ZeusTransformUtils.preCheckCast(coordinatorLayout, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.B);
            }
            this.s = new WeakReference<>(v);
            this.t = new WeakReference<>(a(v));
            if (p()) {
                WeakReference<View> weakReference = this.t;
                if (weakReference == null) {
                    l.a();
                }
                this.u = new WeakReference<>(b((View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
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

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        if (r0 != 3) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r11, V r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.BottomSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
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
        if (this.m != 1 || actionMasked != 0) {
            ViewDragHelper viewDragHelper = this.n;
            if (viewDragHelper != null) {
                viewDragHelper.processTouchEvent(motionEvent);
            }
            if (actionMasked == 0) {
                r();
            }
            if (this.v == null) {
                this.v = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker = this.v;
            if (velocityTracker == null) {
                l.a();
            }
            velocityTracker.addMovement(motionEvent);
            ViewDragHelper viewDragHelper2 = this.n;
            if (viewDragHelper2 != null && actionMasked == 2 && !this.o && Math.abs(this.x - motionEvent.getY()) > viewDragHelper2.getTouchSlop()) {
                viewDragHelper2.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            if (this.o) {
                return false;
            }
        }
        return true;
    }

    private final boolean a(MotionEvent motionEvent) {
        return this.a.a() || !this.a.a((int) motionEvent.getY());
    }

    private final boolean o() {
        if (this.b.a() && this.b.d()) {
            return ((this.m == 4 && this.b.c()) || (this.m == 3 && this.b.b())) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p() {
        return this.b.a() && this.b.e();
    }

    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        l.d(coordinatorLayout, "coordinatorLayout");
        l.d(view, "directTargetChild");
        l.d(view2, "target");
        this.p = 0;
        this.q = false;
        return (i & 2) != 0;
    }

    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        l.d(coordinatorLayout, "coordinatorLayout");
        l.d(view, "target");
        l.d(iArr, "consumed");
        if (i3 != 1) {
            WeakReference<View> weakReference = this.t;
            if (weakReference == null) {
                l.a();
            }
            if (view == ((View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                if (v == null) {
                    l.a();
                }
                int top = v.getTop();
                int i4 = top - i2;
                if (i2 > 0) {
                    if (i4 < t()) {
                        iArr[1] = top - t();
                        ViewCompat.offsetTopAndBottom(v, -iArr[1]);
                        c(3);
                    } else {
                        iArr[1] = i2;
                        ViewCompat.offsetTopAndBottom(v, -i2);
                        c(1);
                    }
                } else if (i2 < 0 && !view.canScrollVertically(-1) && !this.a.a()) {
                    if (i4 > this.l && !getD()) {
                        iArr[1] = top - this.l;
                        ViewCompat.offsetTopAndBottom(v, -iArr[1]);
                        c(4);
                    } else {
                        iArr[1] = i2;
                        ViewCompat.offsetTopAndBottom(v, -i2);
                        c(1);
                    }
                }
                d(v.getTop());
                this.p = i2;
                this.q = true;
                if (p() && this.m == 3 && i2 < 0 && iArr[1] == 0) {
                    this.q = false;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r6, V r7, android.view.View r8, int r9) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.BottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        l.d(coordinatorLayout, "coordinatorLayout");
        l.d(view, "target");
        WeakReference<View> weakReference = this.t;
        if (weakReference == null) {
            l.a();
        }
        return view == ((View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && (this.m != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2));
    }

    public final void a(boolean z) {
        if (this.d != z) {
            this.d = z;
            if (this.s != null) {
                q();
            }
            c((this.d && this.m == 6) ? 3 : this.m);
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
                this.l = this.r - i;
            }
            z = false;
        }
        if (z && this.m == 4) {
            WeakReference<V> weakReference = this.s;
            View view = weakReference != null ? (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            if (view != null) {
                view.requestLayout();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseBehavior
    public void b(int i) {
        if (i != this.m) {
            WeakReference<V> weakReference = this.s;
            if (weakReference == null) {
                if (i == 4 || i == 3 || i == 6 || (getD() && i == 5)) {
                    this.m = i;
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

    /* compiled from: BottomSheetBehavior.kt */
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
            BottomSheetBehavior.this.a(this.b, this.c);
        }
    }

    public final void c(int i) {
        if (this.m != i) {
            this.m = i;
            if (i == 6 || i == 3) {
                d(true);
            } else if (i == 5 || i == 4) {
                d(false);
            }
            WeakReference<V> weakReference = this.s;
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

    private final void q() {
        if (this.d) {
            this.l = Math.max(this.r - this.i, this.j);
        } else {
            this.l = this.r - this.i;
        }
    }

    private final void r() {
        this.w = -1;
        VelocityTracker velocityTracker = this.v;
        if (velocityTracker != null) {
            if (velocityTracker == null) {
                l.a();
            }
            velocityTracker.recycle();
            this.v = (VelocityTracker) ZeusTransformUtils.preCheckCast((Object) null, VelocityTracker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public final boolean a(View view, float f) {
        l.d(view, "child");
        if (getF()) {
            float f2 = f * 0.1f;
            if (f2 > 500) {
                return true;
            }
            if (f2 >= -30 && (this.r - (view.getTop() + f2)) / view.getHeight() < 0.5f) {
                return true;
            }
        } else if (view.getTop() >= this.l && Math.abs((view.getTop() + (f * 0.1f)) - this.l) / this.f > 0.5f) {
            return true;
        }
        return false;
    }

    private final float s() {
        VelocityTracker velocityTracker = this.v;
        if (velocityTracker == null) {
            return 0.0f;
        }
        if (velocityTracker == null) {
            l.a();
        }
        velocityTracker.computeCurrentVelocity(1000, this.e);
        VelocityTracker velocityTracker2 = this.v;
        if (velocityTracker2 == null) {
            l.a();
        }
        return velocityTracker2.getYVelocity(this.w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int t() {
        if (this.d) {
            return this.j;
        }
        return 0;
    }

    public final void a(View view, int i) {
        int i2;
        int i3;
        l.d(view, "child");
        if (i == 4) {
            i2 = this.l;
        } else if (i == 6) {
            int i4 = this.k;
            if (!this.d || i4 > (i3 = this.j)) {
                i2 = i4;
            } else {
                i2 = i3;
                i = 3;
            }
        } else if (i == 3) {
            i2 = t();
        } else {
            if (!(getD() && i == 5)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(("Illegal state argument: " + i).toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            i2 = this.r;
        }
        ViewDragHelper viewDragHelper = this.n;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i2)) {
            c(2);
            ViewCompat.postOnAnimation(view, (Runnable) ZeusTransformUtils.preCheckCast(new a(this, view, i), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            c(i);
        }
    }

    public final void d(int i) {
        WeakReference<V> weakReference = this.s;
        if (weakReference == null) {
            l.a();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (view == null || getE() == null) {
            return;
        }
        if (i > this.l) {
            SheetBaseBehavior.b m = getE();
            if (m == null) {
                l.a();
            }
            int i2 = this.l;
            m.a(view, (i2 - i) / (this.r - i2));
            return;
        }
        SheetBaseBehavior.b m2 = getE();
        if (m2 == null) {
            l.a();
        }
        int i3 = this.l;
        m2.a(view, (i3 - i) / (i3 - t()));
    }

    private final void d(boolean z) {
        WeakReference<V> weakReference = this.s;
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
                    if (this.A != null) {
                        return;
                    } else {
                        this.A = (Map) ZeusTransformUtils.preCheckCast(new HashMap(childCount), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    l.b(childAt, "parent.getChildAt(i)");
                    WeakReference<V> weakReference2 = this.s;
                    if (childAt != (weakReference2 != null ? (View) ZeusTransformUtils.preCheckCast(weakReference2.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null)) {
                        if (!z) {
                            Map<View, Integer> map = this.A;
                            if (map != null) {
                                if (map == null) {
                                    l.a();
                                }
                                if (map.containsKey(childAt)) {
                                    Map<View, Integer> map2 = this.A;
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
                                Map<View, Integer> map3 = this.A;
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
                this.A = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BottomSheetBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/BottomSheetBehavior$SettleRunnable;", "Ljava/lang/Runnable;", "view", "Landroid/view/View;", "targetState", "", "(Lcom/bytedance/android/livesdk/pannel/BottomSheetBehavior;Landroid/view/View;I)V", "run", "", "panel_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class a implements Runnable {
        final /* synthetic */ BottomSheetBehavior a;
        private final View b;
        private final int c;

        public a(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
            l.d(view, "view");
            this.a = bottomSheetBehavior;
            this.b = view;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper n;
            if (this.a.getN() != null && (n = this.a.getN()) != null && n.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.b, (Runnable) ZeusTransformUtils.preCheckCast(this, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                this.a.c(this.c);
            }
        }
    }
}
