package com.bytedance.android.livesdk.floatview;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: DragRelativeLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0014J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0017J$\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/DragRelativeLayout;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dockMarginBottom", "", "dockMarginLeft", "dockMarginRight", "dockMarginTop", "dockMode", "dragView", "Landroid/view/View;", "enableDrag", "", "intercepted", "viewDragHelper", "Landroidx/customview/widget/ViewDragHelper;", "enable", "", "drag", "initDragHelper", "isInside", "event", "Landroid/view/MotionEvent;", "onFinishInflate", "onInterceptTouchEvent", "onTouchEvent", "smoothViewTo", "view", "x", "y", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DragRelativeLayout extends RelativeLayout {
    public static final a a = new a(null);
    private ViewDragHelper b;
    private View c;
    private boolean d;
    private boolean e;

    /* compiled from: DragRelativeLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/DragRelativeLayout$Companion;", "", "()V", "DOCK_MODE_ALL", "", "DOCK_MODE_LEFT_RIGHT", "DOCK_MODE_NONE", "DOCK_MODE_TOP_BOTTOM", "VALUE_250", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DragRelativeLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
            java.lang.String r0 = "attrs"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatview.DragRelativeLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void a(boolean z) {
        this.e = z;
    }

    /* compiled from: DragRelativeLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J0\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J \u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J0\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0003H\u0016¨\u0006\u001f"}, d2 = {"com/bytedance/android/livesdk/floatview/DragRelativeLayout$initDragHelper$1", "Landroidx/customview/widget/ViewDragHelper$Callback;", "clampViewPositionHorizontal", "", "child", "Landroid/view/View;", "left", "dx", "clampViewPositionVertical", "top", "dy", "getViewHorizontalDragRange", "getViewVerticalDragRange", "onViewPositionChanged", "", "changedView", "onViewReleased", "releasedChild", "xvel", "", "yvel", "setLayout", "l", "t", "r", "b", "dragView", "tryCaptureView", "", "view", "i", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends ViewDragHelper.Callback {
        b() {
        }

        public boolean tryCaptureView(View view, int i) {
            kotlin.jvm.internal.l.d(view, "view");
            return view == DragRelativeLayout.this.c;
        }

        public int clampViewPositionHorizontal(View child, int left, int dx) {
            kotlin.jvm.internal.l.d(child, "child");
            if (left > DragRelativeLayout.this.getWidth() - child.getWidth()) {
                return DragRelativeLayout.this.getWidth() - child.getWidth();
            }
            if (left < 0) {
                return 0;
            }
            return left;
        }

        public int clampViewPositionVertical(View child, int top, int dy) {
            kotlin.jvm.internal.l.d(child, "child");
            if (top > DragRelativeLayout.this.getHeight() - child.getHeight()) {
                return DragRelativeLayout.this.getHeight() - child.getHeight();
            }
            if (top < 0) {
                return 0;
            }
            return top;
        }

        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            kotlin.jvm.internal.l.d(releasedChild, "releasedChild");
            super.onViewReleased(releasedChild, xvel, yvel);
        }

        public int getViewHorizontalDragRange(View child) {
            kotlin.jvm.internal.l.d(child, "child");
            return DragRelativeLayout.this.getMeasuredWidth() - child.getMeasuredWidth();
        }

        public int getViewVerticalDragRange(View child) {
            kotlin.jvm.internal.l.d(child, "child");
            return DragRelativeLayout.this.getMeasuredHeight() - child.getMeasuredHeight();
        }

        public void onViewPositionChanged(View changedView, int left, int top, int dx, int dy) {
            kotlin.jvm.internal.l.d(changedView, "changedView");
            a(left, top, (DragRelativeLayout.this.getMeasuredWidth() - left) - changedView.getMeasuredWidth(), (DragRelativeLayout.this.getMeasuredHeight() - top) - changedView.getMeasuredHeight(), changedView);
            super.onViewPositionChanged(changedView, left, top, dx, dy);
        }

        private final void a(int i, int i2, int i3, int i4, View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            marginLayoutParams.setMargins(i, i2, i3, i4);
            view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a() {
        this.b = ViewDragHelper.create((ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), 1.0f, (ViewDragHelper.Callback) ZeusTransformUtils.preCheckCast(new b(), ViewDragHelper.Callback.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.l.d(event, "event");
        boolean z = a(event) && this.e;
        this.d = z;
        if (z) {
            ViewDragHelper viewDragHelper = this.b;
            if (viewDragHelper != null) {
                return viewDragHelper.shouldInterceptTouchEvent(event);
            }
            return false;
        }
        return super.onInterceptTouchEvent(event);
    }

    private final boolean a(MotionEvent motionEvent) {
        View view = this.c;
        int left = view != null ? view.getLeft() : 0;
        View view2 = this.c;
        int top = view2 != null ? view2.getTop() : 0;
        View view3 = this.c;
        int right = view3 != null ? view3.getRight() : 0;
        View view4 = this.c;
        return motionEvent.getX() >= ((float) left) && motionEvent.getX() <= ((float) right) && motionEvent.getY() >= ((float) top) && motionEvent.getY() <= ((float) (view4 != null ? view4.getBottom() : 0));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.l.d(event, "event");
        if (this.d) {
            try {
                ViewDragHelper viewDragHelper = this.b;
                if (viewDragHelper != null) {
                    viewDragHelper.processTouchEvent(event);
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
            return true;
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.c = getChildAt(0);
    }
}
