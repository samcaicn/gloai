package com.bytedance.ies.xelement;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import com.bytedance.android.livesdk.log.filter.l;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: BounceLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b+\u0018\u0000 e2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003efgB\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u000bH\u0016J\u0010\u0010/\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u000bH\u0016J\b\u00100\u001a\u00020\u000bH\u0014J\b\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u00020\u000bH\u0014J \u00104\u001a\u00020\u00182\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u0018H\u0016J\u0018\u00109\u001a\u00020\u00182\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000206H\u0016J4\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010?\u001a\u00020\u000bH\u0016J:\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010?\u001a\u00020\u000bH\u0016J\b\u0010E\u001a\u00020\u000bH\u0016J\u0010\u0010F\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\u000bH\u0016J\b\u0010G\u001a\u00020\u0018H\u0016J \u0010H\u001a\u0002022\u0006\u0010I\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u000bH\u0002J0\u0010L\u001a\u0002022\u0006\u0010M\u001a\u00020\u00182\u0006\u0010N\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020\u000bH\u0014J\u0018\u0010R\u001a\u0002022\u0006\u0010J\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u000bH\u0014J(\u0010S\u001a\u00020\u00182\u0006\u0010T\u001a\u00020\u000e2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u0018H\u0016J \u0010U\u001a\u00020\u00182\u0006\u0010T\u001a\u00020\u000e2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000206H\u0016J0\u0010V\u001a\u0002022\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\u0006\u00108\u001a\u00020=2\u0006\u0010?\u001a\u00020\u000bH\u0016J8\u0010W\u001a\u0002022\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u000bH\u0016J(\u0010X\u001a\u0002022\u0006\u0010Y\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u000bH\u0016J(\u0010[\u001a\u00020\u00182\u0006\u0010Y\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u000bH\u0016J\u0018\u0010\\\u001a\u0002022\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u000bH\u0016J\u0010\u0010]\u001a\u0002022\u0006\u0010^\u001a\u00020\u0018H\u0016J\u0010\u0010_\u001a\u0002022\b\u0010`\u001a\u0004\u0018\u00010\"J\"\u0010a\u001a\u0002022\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\b\b\u0002\u0010b\u001a\u00020\u000bH\u0002J\u0018\u0010c\u001a\u00020\u00182\u0006\u0010Z\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u000bH\u0016J\u0010\u0010d\u001a\u0002022\u0006\u0010?\u001a\u00020\u000bH\u0016R(\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/bytedance/ies/xelement/BounceLayout;", "Landroid/widget/FrameLayout;", "Landroidx/core/view/NestedScrollingParent2;", "Landroidx/core/view/NestedScrollingChild2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "Landroid/view/View;", "mBounceView", "getMBounceView", "()Landroid/view/View;", "setMBounceView", "(Landroid/view/View;)V", "mContentView", "getMContentView", "setMContentView", "mEnableBounce", "", "getMEnableBounce", "()Z", "setMEnableBounce", "(Z)V", "mNestedScrollingChildHelper", "Landroidx/core/view/NestedScrollingChildHelper;", "mNestedScrollingParentHelper", "Landroidx/core/view/NestedScrollingParentHelper;", "mOnScrollToEndListener", "Lcom/bytedance/ies/xelement/BounceLayout$OnScrollToEndListener;", "mScrollDirection", "Lcom/bytedance/ies/xelement/BounceLayout$ScrollDirection;", "getMScrollDirection", "()Lcom/bytedance/ies/xelement/BounceLayout$ScrollDirection;", "setMScrollDirection", "(Lcom/bytedance/ies/xelement/BounceLayout$ScrollDirection;)V", "mScrollRange", "mScroller", "Landroid/widget/OverScroller;", "scrollToEnd", "canScrollHorizontally", "direction", "canScrollVertically", "computeHorizontalScrollRange", "computeScroll", "", "computeVerticalScrollRange", "dispatchNestedFling", "velocityX", "", "velocityY", "consumed", "dispatchNestedPreFling", "dispatchNestedPreScroll", "dx", "dy", "", "offsetInWindow", "type", "dispatchNestedScroll", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "getNestedScrollAxes", "hasNestedScrollingParent", "isNestedScrollingEnabled", "measureBounceView", "view", "widthMeasureSpec", "heightMeasureSpec", "onLayout", "changed", l.a, "t", "r", "b", "onMeasure", "onNestedFling", "target", "onNestedPreFling", "onNestedPreScroll", "onNestedScroll", "onNestedScrollAccepted", "child", "axes", "onStartNestedScroll", "onStopNestedScroll", "setNestedScrollingEnabled", "enabled", "setOnScrollToEndListener", "listener", "smoothScrollBy", Api.KEY_DURATION, "startNestedScroll", "stopNestedScroll", "Companion", "OnScrollToEndListener", "ScrollDirection", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BounceLayout extends FrameLayout implements NestedScrollingChild2, NestedScrollingParent2 {
    public static final a a = new a(null);
    private c b;
    private boolean c;
    private final NestedScrollingParentHelper d;
    private final NestedScrollingChildHelper e;
    private int f;
    private boolean g;
    private OverScroller h;
    private View i;
    private View j;
    private b k;

    /* compiled from: BounceLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/ies/xelement/BounceLayout$OnScrollToEndListener;", "", "onScrollToEnd", "", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a();
    }

    /* compiled from: BounceLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ies/xelement/BounceLayout$ScrollDirection;", "", "(Ljava/lang/String;I)V", "VERTICAL_TOP", "VERTICAL_BOTTOM", "HORIZONTAL_LEFT", "HORIZONTAL_RIGHT", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum c {
        VERTICAL_TOP,
        VERTICAL_BOTTOM,
        HORIZONTAL_LEFT,
        HORIZONTAL_RIGHT;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float velocityX, float velocityY, boolean consumed) {
        kotlin.jvm.internal.l.d(target, "target");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float velocityX, float velocityY) {
        kotlin.jvm.internal.l.d(target, "target");
        return false;
    }

    /* compiled from: BounceLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ies/xelement/BounceLayout$Companion;", "", "()V", "SCROLL_TO_END_THRESHOLD_VALUE", "", "TAG", "", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* renamed from: getMScrollDirection, reason: from getter */
    public final c getB() {
        return this.b;
    }

    public final void setMScrollDirection(c cVar) {
        kotlin.jvm.internal.l.d(cVar, "<set-?>");
        this.b = cVar;
    }

    /* renamed from: getMEnableBounce, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    public final void setMEnableBounce(boolean z) {
        this.c = z;
    }

    /* renamed from: getMContentView, reason: from getter */
    public final View getI() {
        return this.i;
    }

    public final void setMContentView(View view) {
        View view2 = this.i;
        if (view2 != null) {
            removeView(view2);
        }
        if (view != null) {
            addView(view, -1, -1);
        }
        this.i = view;
    }

    /* renamed from: getMBounceView, reason: from getter */
    public final View getJ() {
        return this.j;
    }

    public final void setMBounceView(View view) {
        View view2 = this.j;
        if (view2 != null) {
            removeView(view2);
        }
        if (view != null) {
            addView(view);
        }
        this.j = view;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BounceLayout(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r0 = 0
            r2.<init>(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.BounceLayout.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BounceLayout(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r0 = 0
            r2.<init>(r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.BounceLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BounceLayout(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            com.bytedance.ies.xelement.a$c r4 = com.bytedance.ies.xelement.BounceLayout.c.HORIZONTAL_RIGHT
            r2.b = r4
            androidx.core.view.NestedScrollingParentHelper r4 = new androidx.core.view.NestedScrollingParentHelper
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r4.<init>(r5)
            r2.d = r4
            androidx.core.view.NestedScrollingChildHelper r4 = new androidx.core.view.NestedScrollingChildHelper
            java.lang.Class<android.view.View> r5 = android.view.View.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.View r5 = (android.view.View) r5
            r4.<init>(r5)
            r2.e = r4
            android.widget.OverScroller r4 = new android.widget.OverScroller
            r4.<init>(r3)
            r2.h = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.BounceLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        View view = this.j;
        if (view != null) {
            a(view, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private final void a(View view, int i, int i2) {
        int measuredHeight;
        int i3;
        measureChildWithMargins(view, i, 0, i2, 0);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i4 = com.bytedance.ies.xelement.b.a[this.b.ordinal()];
        if (i4 == 1 || i4 == 2) {
            measuredHeight = view.getMeasuredHeight() + marginLayoutParams.topMargin;
            i3 = marginLayoutParams.bottomMargin;
        } else {
            if (i4 != 3 && i4 != 4) {
                throw new kotlin.l();
            }
            measuredHeight = view.getMeasuredWidth() + marginLayoutParams.rightMargin;
            i3 = marginLayoutParams.leftMargin;
        }
        this.f = measuredHeight + i3;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b2) {
        int measuredHeight;
        super.onLayout(changed, getLeft(), getTop(), getRight(), getBottom());
        View view = this.j;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int i = com.bytedance.ies.xelement.b.b[this.b.ordinal()];
            int i2 = 0;
            if (i == 1) {
                i2 = marginLayoutParams.leftMargin;
                measuredHeight = marginLayoutParams.topMargin + getMeasuredHeight();
            } else if (i == 2) {
                i2 = marginLayoutParams.leftMargin;
                measuredHeight = -(view.getMeasuredHeight() + marginLayoutParams.bottomMargin);
            } else if (i == 3) {
                i2 = getMeasuredWidth() + marginLayoutParams.leftMargin;
                measuredHeight = marginLayoutParams.topMargin;
            } else if (i != 4) {
                measuredHeight = 0;
            } else {
                i2 = -(view.getMeasuredWidth() + marginLayoutParams.rightMargin);
                measuredHeight = marginLayoutParams.topMargin;
            }
            view.layout(i2, measuredHeight, view.getMeasuredWidth() + i2, view.getMeasuredHeight() + measuredHeight);
        }
    }

    public boolean onStartNestedScroll(View child, View target, int axes, int type) {
        kotlin.jvm.internal.l.d(child, "child");
        kotlin.jvm.internal.l.d(target, "target");
        if (!this.c) {
            return false;
        }
        int i = com.bytedance.ies.xelement.b.c[this.b.ordinal()];
        if (i == 1 || i == 2) {
            if (axes != 1) {
                return false;
            }
        } else {
            if (i != 3 && i != 4) {
                throw new kotlin.l();
            }
            if (axes != 2) {
                return false;
            }
        }
        return true;
    }

    public void onNestedScrollAccepted(View child, View target, int axes, int type) {
        kotlin.jvm.internal.l.d(child, "child");
        kotlin.jvm.internal.l.d(target, "target");
        this.d.onNestedScrollAccepted(child, target, axes, type);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.d.getNestedScrollAxes();
    }

    public void onNestedPreScroll(View target, int dx, int dy, int[] consumed, int type) {
        kotlin.jvm.internal.l.d(target, "target");
        kotlin.jvm.internal.l.d(consumed, "consumed");
        if (type != 0) {
            return;
        }
        int i = com.bytedance.ies.xelement.b.d[this.b.ordinal()];
        if (i == 1) {
            if (!target.canScrollHorizontally(1) && dx > 0) {
                int scrollX = getScrollX() + dx;
                int i2 = this.f;
                if (scrollX > i2) {
                    scrollTo(i2, getScrollY());
                } else {
                    requestDisallowInterceptTouchEvent(true);
                    scrollBy(dx, 0);
                }
                consumed[0] = dx;
                return;
            }
            if (dx >= 0 || getScrollX() <= 0) {
                return;
            }
            if (Math.abs(dx) > getScrollX()) {
                scrollBy(-getScrollX(), 0);
            } else {
                scrollBy(dx, 0);
            }
            consumed[0] = dx;
            return;
        }
        if (i == 2) {
            if (!target.canScrollHorizontally(-1) && dx < 0) {
                int abs = Math.abs(dx) + Math.abs(getScrollX());
                int i3 = this.f;
                if (abs > i3) {
                    scrollTo(-i3, getScrollY());
                } else {
                    requestDisallowInterceptTouchEvent(true);
                    scrollBy(dx, 0);
                }
                consumed[0] = dx;
                return;
            }
            if (dx <= 0 || getScrollX() >= 0) {
                return;
            }
            if (dx > Math.abs(getScrollX())) {
                scrollBy(-getScrollX(), 0);
            } else {
                scrollBy(dx, 0);
            }
            consumed[0] = dx;
            return;
        }
        if (i == 3) {
            if (!target.canScrollVertically(1) && dy > 0) {
                if (getScrollY() + dy > this.f) {
                    scrollTo(getScrollX(), this.f);
                } else {
                    requestDisallowInterceptTouchEvent(true);
                    scrollBy(0, dy);
                }
                consumed[1] = dy;
                return;
            }
            if (dy >= 0 || getScrollY() <= 0) {
                return;
            }
            if (Math.abs(dy) > getScrollY()) {
                scrollBy(0, -getScrollY());
            } else {
                scrollBy(0, dy);
            }
            consumed[1] = dy;
            return;
        }
        if (i != 4) {
            return;
        }
        if (!target.canScrollVertically(-1) && dy < 0) {
            if (Math.abs(dy) + Math.abs(getScrollY()) > this.f) {
                scrollTo(getScrollX(), -this.f);
            } else {
                requestDisallowInterceptTouchEvent(true);
                scrollBy(0, dy);
            }
            consumed[1] = dy;
            return;
        }
        if (dy <= 0 || getScrollY() >= 0) {
            return;
        }
        if (dy > Math.abs(getScrollY())) {
            scrollBy(0, -getScrollY());
        } else {
            scrollBy(0, dy);
        }
        consumed[1] = dy;
    }

    public void onNestedScroll(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        kotlin.jvm.internal.l.d(target, "target");
        if (type != 1) {
            return;
        }
        int i = com.bytedance.ies.xelement.b.e[this.b.ordinal()];
        if (i == 1) {
            if (this.g && Math.abs(getScrollX()) == this.f) {
                a(this, -getScrollX(), 0, 0, 4, null);
                this.g = false;
                return;
            } else {
                if (dxConsumed <= 0 || dxUnconsumed <= 0) {
                    return;
                }
                a(this, this.f, 0, 0, 4, null);
                this.g = true;
                return;
            }
        }
        if (i == 2) {
            if (this.g && Math.abs(getScrollX()) == this.f) {
                a(this, -getScrollX(), 0, 0, 4, null);
                this.g = false;
                return;
            } else {
                if (dxConsumed >= 0 || dxUnconsumed >= 0) {
                    return;
                }
                a(this, -this.f, 0, 0, 4, null);
                this.g = true;
                return;
            }
        }
        if (i == 3) {
            if (this.g && getScrollY() == this.f) {
                a(this, 0, -getScrollY(), 0, 4, null);
                this.g = false;
                return;
            } else {
                if (dyConsumed <= 0 || dyUnconsumed <= 0) {
                    return;
                }
                a(this, 0, this.f, 0, 4, null);
                this.g = true;
                return;
            }
        }
        if (i != 4) {
            return;
        }
        if (this.g && getScrollY() == this.f) {
            a(this, 0, -getScrollY(), 0, 4, null);
            this.g = false;
        } else {
            if (dyConsumed <= 0 || dyUnconsumed <= 0) {
                return;
            }
            a(this, 0, -this.f, 0, 4, null);
            this.g = true;
        }
    }

    public void onStopNestedScroll(View target, int type) {
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        kotlin.jvm.internal.l.d(target, "target");
        this.d.onStopNestedScroll(target, type);
        if (type == 1) {
            return;
        }
        int i = com.bytedance.ies.xelement.b.f[this.b.ordinal()];
        if (i == 1) {
            if (getScrollX() <= 0) {
                return;
            }
            if (getScrollX() > this.f * 0.88d && (bVar = this.k) != null) {
                bVar.a();
            }
            a(this, -getScrollX(), 0, 0, 4, null);
            return;
        }
        if (i == 2) {
            if (getScrollX() >= 0) {
                return;
            }
            if (Math.abs(getScrollX()) > this.f * 0.88d && (bVar2 = this.k) != null) {
                bVar2.a();
            }
            a(this, -getScrollX(), 0, 0, 4, null);
            return;
        }
        if (i == 3) {
            if (getScrollY() <= 0) {
                return;
            }
            if (getScrollY() > this.f * 0.88d && (bVar3 = this.k) != null) {
                bVar3.a();
            }
            a(this, 0, -getScrollY(), 0, 4, null);
            return;
        }
        if (i == 4 && getScrollY() < 0) {
            if (Math.abs(getScrollY()) > this.f * 0.88d && (bVar4 = this.k) != null) {
                bVar4.a();
            }
            a(this, 0, -getScrollY(), 0, 4, null);
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean enabled) {
        Log.d("BounceLayout", "setNestedScrollingEnabled");
        this.e.setNestedScrollingEnabled(enabled);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        Log.d("BounceLayout", "isNestedScrollingEnabled");
        return this.e.isNestedScrollingEnabled();
    }

    public boolean dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int[] offsetInWindow, int type) {
        Log.d("BounceLayout", "dispatchNestedScroll");
        return this.e.dispatchNestedScroll(dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, offsetInWindow, type);
    }

    public boolean startNestedScroll(int axes, int type) {
        Log.d("BounceLayout", "startNestedScroll");
        return this.e.startNestedScroll(axes, type);
    }

    public boolean dispatchNestedPreScroll(int dx, int dy, int[] consumed, int[] offsetInWindow, int type) {
        Log.d("BounceLayout", "dispatchNestedPreScroll");
        return this.e.dispatchNestedPreScroll(dx, dy, consumed, offsetInWindow, type);
    }

    public void stopNestedScroll(int type) {
        Log.d("BounceLayout", "stopNestedScroll");
        this.e.stopNestedScroll(type);
    }

    public boolean hasNestedScrollingParent(int type) {
        Log.d("BounceLayout", "hasNestedScrollingParent");
        return this.e.hasNestedScrollingParent(type);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float velocityX, float velocityY) {
        Log.d("BounceLayout", "dispatchNestedPreFling");
        return this.e.dispatchNestedPreFling(velocityX, velocityY);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float velocityX, float velocityY, boolean consumed) {
        Log.d("BounceLayout", "dispatchNestedFling");
        return this.e.dispatchNestedFling(velocityX, velocityY, consumed);
    }

    public final void setOnScrollToEndListener(b bVar) {
        this.k = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    static /* synthetic */ void a(BounceLayout bounceLayout, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        bounceLayout.a(i, i2, i3);
    }

    private final void a(int i, int i2, int i3) {
        if (i3 <= 0) {
            this.h.startScroll(getScrollX(), getScrollY(), i, i2);
        } else {
            this.h.startScroll(getScrollX(), getScrollY(), i, i2, i3);
        }
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.h.computeScrollOffset()) {
            scrollTo(this.h.getCurrX(), this.h.getCurrY());
            postInvalidate();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        if (this.b != c.HORIZONTAL_RIGHT || this.b != c.HORIZONTAL_LEFT) {
            return super.computeHorizontalScrollRange();
        }
        int childCount = getChildCount();
        int i = 0;
        if (childCount >= 0) {
            int i2 = 0;
            while (true) {
                View childAt = getChildAt(i2);
                kotlin.jvm.internal.l.b(childAt, "getChildAt(i)");
                i += childAt.getWidth();
                if (i2 == childCount) {
                    break;
                }
                i2++;
            }
        }
        Log.d("BounceLayout", "computeHorizontalScrollRange: " + i);
        return i;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        if (this.b != c.VERTICAL_BOTTOM || this.b != c.VERTICAL_TOP) {
            return super.computeVerticalScrollRange();
        }
        int childCount = getChildCount();
        int i = 0;
        if (childCount >= 0) {
            int i2 = 0;
            while (true) {
                View childAt = getChildAt(i2);
                kotlin.jvm.internal.l.b(childAt, "getChildAt(i)");
                i += childAt.getHeight();
                if (i2 == childCount) {
                    break;
                }
                i2++;
            }
        }
        Log.d("BounceLayout", "computeVerticalScrollRange: " + i);
        return i;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        return this.b == c.HORIZONTAL_RIGHT || this.b == c.HORIZONTAL_LEFT;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int direction) {
        return this.b == c.VERTICAL_TOP || this.b == c.VERTICAL_BOTTOM;
    }
}
