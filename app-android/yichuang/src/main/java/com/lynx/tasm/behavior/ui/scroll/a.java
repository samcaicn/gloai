package com.lynx.tasm.behavior.ui.scroll;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.a_;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* compiled from: AndroidScrollView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends ScrollView implements NestedScrollingChild2, NestedScrollingParent2, a.InterfaceC0156a {
    boolean a;
    boolean b;
    private NestedScrollingParentHelper c;
    private NestedScrollingChildHelper d;
    private UIScrollView e;
    private LinearLayout f;
    private boolean g;
    private HorizontalScrollView h;
    private int i;
    private int j;
    private int k;
    private int l;
    private InterfaceC0159a m;
    private com.lynx.tasm.behavior.ui.a n;
    private Runnable o;
    private int p;
    private int q;
    private Rect r;
    private c s;
    private boolean t;
    private int u;
    private boolean v;
    private int w;

    /* compiled from: AndroidScrollView.java */
    /* renamed from: com.lynx.tasm.behavior.ui.scroll.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface InterfaceC0159a {
        void a();

        void a(int i);

        void a(int i, int i2, int i3, int i4);

        void b();

        void b(int i);
    }

    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    /* compiled from: AndroidScrollView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class b implements Runnable {
        private WeakReference<a> a;

        public b(a aVar) {
            this.a = new WeakReference<>(aVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.get() != null) {
                a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int scrollY = aVar.getScrollY();
                int scrollX = aVar.h.getScrollX();
                boolean z = (aVar.a && aVar.q - scrollX == 0) || (!aVar.a && aVar.p - scrollY == 0);
                if (aVar.b || !z) {
                    aVar.p = scrollY;
                    aVar.q = scrollX;
                    aVar.postDelayed(this, 100L);
                } else {
                    aVar.w = 0;
                    aVar.m.a();
                    aVar.e.c(true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        double d = readableMap2.getDouble("rate", 0.0d);
        if (readableMap2.getBoolean("start", true)) {
            if (d <= 0.0d || this.t) {
                return;
            }
            int max = (int) Math.max(h.a(d / 60.0d), 1.0d);
            this.t = true;
            this.u = max;
            c cVar = new c();
            this.s = cVar;
            post(cVar);
            return;
        }
        this.t = false;
        this.u = 0;
    }

    /* compiled from: AndroidScrollView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.t) {
                int realScrollX = a.this.getRealScrollX();
                int realScrollY = a.this.getRealScrollY();
                if (!a.this.a) {
                    a aVar = a.this;
                    aVar.a(realScrollX, aVar.u + realScrollY, false);
                    if (realScrollY + a.this.u + a.this.getMeasuredHeight() >= a.this.f.getMeasuredHeight()) {
                        a.this.t = false;
                        return;
                    } else {
                        a aVar2 = a.this;
                        aVar2.postDelayed(aVar2.s, 16L);
                        return;
                    }
                }
                a aVar3 = a.this;
                aVar3.a(aVar3.u + realScrollX, realScrollY, false);
                if (realScrollX + a.this.u + a.this.getMeasuredWidth() >= a.this.f.getMeasuredWidth()) {
                    a.this.t = false;
                } else {
                    a aVar4 = a.this;
                    aVar4.postDelayed(aVar4.s, 16L);
                }
            }
        }
    }

    public a(Context context, UIScrollView uIScrollView) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.g = false;
        this.a = false;
        this.b = false;
        this.k = 0;
        this.l = 0;
        this.p = 0;
        this.q = 0;
        this.s = null;
        this.t = false;
        this.u = 0;
        this.v = false;
        this.w = 0;
        this.e = uIScrollView;
        setVerticalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFadingEdgeLength(0);
        setScrollContainer(false);
        this.r = new Rect();
        this.c = new NestedScrollingParentHelper(this);
        this.d = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        if (this.f == null) {
            c();
            d();
            this.h.addView(this.f, new FrameLayout.LayoutParams(-1, -1));
            addView(this.h, new FrameLayout.LayoutParams(-2, -2));
        }
        this.o = new b(this);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            this.b = false;
            this.e.c(true);
        } else if (motionEvent.getAction() == 0) {
            this.b = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.w = 1;
        this.m.b();
        this.m.a(this.w);
        this.p = getScrollY();
        this.q = this.h.getScrollX();
        postDelayed(this.o, 100L);
    }

    @Override // com.lynx.tasm.behavior.ui.a_.InterfaceC0156a
    public void bindDrawChildHook(com.lynx.tasm.behavior.ui.a aVar) {
        this.n = (com.lynx.tasm.behavior.ui.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.tasm.behavior.ui.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public void addView(View view) {
        if (this.g) {
            this.f.addView(view);
        } else {
            super.addView(view);
            this.g = true;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        if (this.g) {
            this.f.addView(view, i);
        } else {
            super.addView(view, i);
            this.g = true;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.g) {
            this.f.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
            this.g = true;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.g) {
            this.f.addView(view, layoutParams);
        } else {
            super.addView(view, layoutParams);
            this.g = true;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        if (this.g) {
            this.f.addView(view, i, i2);
        } else {
            super.addView(view, i, i2);
            this.g = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.g) {
            this.f.removeView(view);
        } else {
            super.removeView(view);
            this.g = true;
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        if (this.g) {
            this.f.removeViewAt(i);
        } else {
            super.removeViewAt(i);
            this.g = true;
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        if (this.g) {
            this.f.removeAllViews();
        } else {
            super.removeAllViews();
            this.g = true;
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i2 == this.i) {
            return;
        }
        this.i = getScrollY();
        if (this.w == 0) {
            b();
        }
        this.m.a(i, i2, i3, i4);
        if (this.b || this.t) {
            return;
        }
        this.e.c(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Drawable background = getBackground();
        if (ZeusTransformUtils.instanceOf(background, BackgroundDrawable.class)) {
            BackgroundDrawable backgroundDrawable = (BackgroundDrawable) ZeusTransformUtils.preCheckCast(background, BackgroundDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            RectF c2 = backgroundDrawable.c();
            com.lynx.tasm.behavior.ui.utils.b a = backgroundDrawable.a();
            Rect bounds = background.getBounds();
            Path path = new Path();
            RectF rectF = new RectF(bounds.left + c2.left, bounds.top + c2.top + this.i, bounds.right - c2.right, (bounds.bottom - c2.bottom) + this.i);
            if (a == null) {
                path.addRect(rectF, Path.Direction.CW);
            } else {
                path.addRoundRect(rectF, BackgroundDrawable.a.a(a.c(), c2, 1.0f), Path.Direction.CW);
            }
            int save = canvas.save();
            canvas.clipPath(path);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(save);
            return;
        }
        if (ZeusTransformUtils.instanceOf(getParent(), ViewGroup.class)) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (Build.VERSION.SDK_INT >= 18) {
                if (!viewGroup.getClipChildren() && getClipBounds() == null) {
                    this.r.set(getScrollX(), getScrollY(), getScrollX() + getWidth(), getScrollY() + getHeight());
                    canvas.clipRect(this.r);
                }
            } else {
                this.r.set(getScrollX(), getScrollY(), getScrollX() + getWidth(), getScrollY() + getHeight());
                canvas.clipRect(this.r);
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getContentWidth() {
        return this.k;
    }

    public int getContentHeight() {
        return this.l;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.a) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.f.setPadding(i, i2, i3, i4);
    }

    public void setOnScrollListener(InterfaceC0159a interfaceC0159a) {
        this.m = (InterfaceC0159a) ZeusTransformUtils.wrapperContextForParams(interfaceC0159a, InterfaceC0159a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setScrollBarEnable(boolean z) {
        setVerticalScrollBarEnabled(z);
    }

    public void a(int i, int i2, boolean z) {
        if (this.j == i && this.i == i2) {
            return;
        }
        if (z) {
            if (this.a) {
                this.h.setSmoothScrollingEnabled(true);
                this.h.smoothScrollTo(i, i2);
                return;
            } else {
                setSmoothScrollingEnabled(true);
                smoothScrollTo(i, i2);
                return;
            }
        }
        if (this.a) {
            a(this.h);
            this.h.scrollTo(i, i2);
        } else {
            a((View) this);
            scrollTo(i, i2);
        }
    }

    public void a(View view) {
        Field field = null;
        try {
            if (ZeusTransformUtils.instanceOf(view, HorizontalScrollView.class)) {
                field = HorizontalScrollView.class.getDeclaredField("mScroller");
            } else if (ZeusTransformUtils.instanceOf(view, ScrollView.class)) {
                field = ScrollView.class.getDeclaredField("mScroller");
            }
            if (field == null) {
                LLog.d("AndroidScrollView", "did not find mScroller in " + view.getClass().getName());
                return;
            }
            field.setAccessible(true);
            OverScroller overScroller = (OverScroller) ZeusTransformUtils.preCheckCast(field.get(view), OverScroller.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (overScroller.isFinished()) {
                return;
            }
            overScroller.abortAnimation();
        } catch (Throwable th) {
            LLog.d("AndroidScrollView", th.getMessage());
        }
    }

    public int getRealScrollX() {
        if (this.a) {
            return this.h.getScrollX();
        }
        return getScrollX();
    }

    public int getRealScrollY() {
        if (this.a) {
            return this.h.getScrollY();
        }
        return getScrollY();
    }

    public void setEnableScroll(final boolean z) {
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.lynx.tasm.behavior.ui.scroll.a.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return !z;
            }
        };
        this.h.setOnTouchListener(onTouchListener);
        setOnTouchListener(onTouchListener);
    }

    public void setOrientation(int i) {
        if (i == 0) {
            this.f.setOrientation(0);
            this.a = true;
        } else if (i == 1) {
            this.f.setOrientation(1);
            this.a = false;
        }
    }

    public int getOrientation() {
        return this.f.getOrientation();
    }

    private void c() {
        LinearLayout linearLayout = new LinearLayout(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.lynx.tasm.behavior.ui.scroll.a.2
            final /* synthetic */ a a;

            @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
            public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    android.content.Context r4 = (android.content.Context) r4
                    r2.a = r3
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.scroll.a.AnonymousClass2.<init>(com.lynx.tasm.behavior.ui.scroll.a, android.content.Context):void");
            }

            @Override // android.widget.LinearLayout, android.view.View
            public void onMeasure(int i, int i2) {
                setMeasuredDimension(this.a.k, this.a.l);
            }

            @Override // android.view.ViewGroup, android.view.View
            public void dispatchDraw(Canvas canvas) {
                if (this.a.n != null) {
                    this.a.n.beforeDispatchDraw(canvas);
                }
                super.dispatchDraw(canvas);
                if (this.a.n != null) {
                    this.a.n.afterDispatchDraw(canvas);
                }
            }

            @Override // android.view.ViewGroup
            public boolean drawChild(Canvas canvas, View view, long j) {
                boolean drawChild;
                Rect beforeDrawChild = this.a.n != null ? this.a.n.beforeDrawChild(canvas, view, j) : null;
                if (beforeDrawChild != null) {
                    canvas.save();
                    canvas.clipRect(beforeDrawChild);
                    drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                } else {
                    drawChild = super.drawChild(canvas, view, j);
                }
                if (this.a.n != null) {
                    this.a.n.afterDrawChild(canvas, view, j);
                }
                return drawChild;
            }
        };
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        this.f.setWillNotDraw(true);
        this.f.setFocusableInTouchMode(true);
    }

    @Override // android.widget.ScrollView
    public void fling(int i) {
        super.fling(i);
        InterfaceC0159a interfaceC0159a = this.m;
        if (interfaceC0159a != null) {
            interfaceC0159a.b(i);
        }
    }

    private void d() {
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.lynx.tasm.behavior.ui.scroll.a.3
            final /* synthetic */ a a;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    android.content.Context r4 = (android.content.Context) r4
                    r2.a = r3
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.scroll.a.AnonymousClass3.<init>(com.lynx.tasm.behavior.ui.scroll.a, android.content.Context):void");
            }

            @Override // android.widget.HorizontalScrollView
            public void fling(int i) {
                if (this.a.m != null) {
                    this.a.m.b(i);
                }
                if (!this.a.v) {
                    super.fling(i);
                    return;
                }
                try {
                    Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
                    if (declaredField == null) {
                        throw new Exception("can not find mScroller field in HorizontalScrollView");
                    }
                    declaredField.setAccessible(true);
                    OverScroller overScroller = (OverScroller) ZeusTransformUtils.preCheckCast(declaredField.get(this), OverScroller.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (overScroller == null) {
                        throw new Exception("failed to get mScroller in HorizontalScrollView");
                    }
                    if (getChildCount() > 0) {
                        int width = (getWidth() - getPaddingRight()) - getPaddingLeft();
                        overScroller.fling(getScrollX(), getScrollY(), i, 0, 0, Math.max(0, getChildAt(0).getWidth() - width), 0, 0, width / 2, 0);
                        postInvalidateOnAnimation();
                    }
                } catch (Throwable th) {
                    LLog.d("AndroidScrollView", th.getMessage());
                    super.fling(i);
                }
            }

            @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
            public void onMeasure(int i, int i2) {
                super.onMeasure(i, i2);
            }

            @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
            public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                if (this.a.a) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return false;
            }

            @Override // android.widget.HorizontalScrollView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                if (!this.a.a) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    this.a.b = false;
                    this.a.e.c(true);
                } else if (motionEvent.getAction() == 0) {
                    this.a.b = true;
                }
                return super.onTouchEvent(motionEvent);
            }

            @Override // android.view.View
            public void onScrollChanged(int i, int i2, int i3, int i4) {
                super.onScrollChanged(i, i2, i3, i4);
                if (i == this.a.j) {
                    return;
                }
                this.a.j = getScrollX();
                if (this.a.w == 0) {
                    this.a.b();
                }
                this.a.m.a(i, i2, i3, i4);
                if (this.a.b || this.a.t) {
                    return;
                }
                this.a.e.c(true);
            }
        };
        this.h = horizontalScrollView;
        horizontalScrollView.setOverScrollMode(2);
        this.h.setFadingEdgeLength(0);
        this.h.setWillNotDraw(true);
    }

    public void a(int i, int i2) {
        this.l = i2;
        this.k = i;
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            linearLayout.requestLayout();
        }
    }

    public HorizontalScrollView getHScrollView() {
        return this.h;
    }

    public void a() {
        this.v = true;
    }

    public LinearLayout getLinearLayout() {
        return this.f;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.d.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.d.isNestedScrollingEnabled();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.d.startNestedScroll(i);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.d.stopNestedScroll();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.d.hasNestedScrollingParent();
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.d.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.d.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.d.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.d.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.d.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.d.dispatchNestedPreFling(f, f2);
    }

    public boolean startNestedScroll(int i, int i2) {
        return this.d.startNestedScroll(i, i2);
    }

    public void stopNestedScroll(int i) {
        this.d.stopNestedScroll(i);
    }

    public boolean hasNestedScrollingParent(int i) {
        return this.d.hasNestedScrollingParent();
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.c.onNestedScrollAccepted(view, view2, i);
        startNestedScroll(2);
    }

    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        onNestedScrollAccepted(view, view2, i);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    public void onStopNestedScroll(View view, int i) {
        this.c.onStopNestedScroll(view, i);
        stopNestedScroll(i);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        onNestedScroll(view, i, i2, i3, i4, 0);
    }

    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        int scrollY = getScrollY();
        scrollBy(0, i4);
        int scrollY2 = getScrollY() - scrollY;
        dispatchNestedScroll(0, scrollY2, 0, i4 - scrollY2, null, i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        dispatchNestedPreScroll(i, i2, iArr, (int[]) null, 0);
    }

    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        dispatchNestedPreScroll(i, i2, iArr, (int[]) null, i3);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.c.getNestedScrollAxes();
    }
}
