package com.bytedance.android.livesdk.widget;

import android.content.res.Resources;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPagerUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    private int A;
    private Map<View, Integer> B;
    private final ViewDragHelper.Callback C;
    private SparseBooleanArray D;
    private int E;
    int a;
    int b;
    int c;
    boolean d;
    int e;
    ViewDragHelper f;
    int g;
    WeakReference<V> h;
    WeakReference<View> i;
    int j;
    boolean k;
    g.c l;
    g.b m;
    boolean n;
    private boolean o;
    private float p;
    private int q;
    private boolean r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;
    private int w;
    private boolean x;
    private a y;
    private VelocityTracker z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface State {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a {
        public abstract void a(View view, float f);

        public abstract void a(View view, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean f() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean g() {
        return false;
    }

    public LiveBottomSheetBehavior() {
        this.o = true;
        this.e = 4;
        this.l = $$Lambda$LiveBottomSheetBehavior$ML0pn6riXGn6in3lzbfhUxCRhFk.INSTANCE;
        this.m = $$Lambda$LiveBottomSheetBehavior$fgO2Xr6jTEOozvLQeKlWQlNSRc.INSTANCE;
        this.C = new ViewDragHelper.Callback() { // from class: com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior.1
            public boolean tryCaptureView(View view, int i) {
                View view2;
                if (LiveBottomSheetBehavior.this.e == 1 || LiveBottomSheetBehavior.this.k) {
                    return false;
                }
                return ((LiveBottomSheetBehavior.this.e == 3 && LiveBottomSheetBehavior.this.j == i && (view2 = (View) ZeusTransformUtils.preCheckCast(LiveBottomSheetBehavior.this.i.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && view2.canScrollVertically(-1)) || LiveBottomSheetBehavior.this.h == null || LiveBottomSheetBehavior.this.h.get() != view) ? false : true;
            }

            public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                LiveBottomSheetBehavior.this.d(i2);
            }

            public void onViewDragStateChanged(int i) {
                if (i == 1) {
                    LiveBottomSheetBehavior.this.c(1);
                }
            }

            public void onViewReleased(View view, float f, float f2) {
                int i = 4;
                int i2 = 0;
                if (LiveBottomSheetBehavior.this.u) {
                    if (!LiveBottomSheetBehavior.this.a(view, f2)) {
                        if (LiveBottomSheetBehavior.this.o) {
                            i2 = LiveBottomSheetBehavior.this.a;
                        }
                        i = 3;
                    } else {
                        i2 = LiveBottomSheetBehavior.this.g;
                        i = 5;
                    }
                } else if (f2 < 0.0f) {
                    if (LiveBottomSheetBehavior.this.o) {
                        i2 = LiveBottomSheetBehavior.this.a;
                    } else if (view.getTop() > LiveBottomSheetBehavior.this.b) {
                        i2 = LiveBottomSheetBehavior.this.b;
                        i = 6;
                    }
                    i = 3;
                } else if (LiveBottomSheetBehavior.this.d && LiveBottomSheetBehavior.this.a(view, f2) && (view.getTop() > LiveBottomSheetBehavior.this.c || Math.abs(f) < Math.abs(f2))) {
                    i2 = LiveBottomSheetBehavior.this.g;
                    i = 5;
                } else if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
                    i2 = LiveBottomSheetBehavior.this.c;
                } else {
                    int top = view.getTop();
                    if (LiveBottomSheetBehavior.this.o) {
                        if (Math.abs(top - LiveBottomSheetBehavior.this.a) < Math.abs(top - LiveBottomSheetBehavior.this.c)) {
                            i2 = LiveBottomSheetBehavior.this.a;
                            i = 3;
                        } else {
                            i2 = LiveBottomSheetBehavior.this.c;
                        }
                    } else {
                        if (top < LiveBottomSheetBehavior.this.b) {
                            if (top >= Math.abs(top - LiveBottomSheetBehavior.this.c)) {
                                i2 = LiveBottomSheetBehavior.this.b;
                            }
                            i = 3;
                        } else if (Math.abs(top - LiveBottomSheetBehavior.this.b) < Math.abs(top - LiveBottomSheetBehavior.this.c)) {
                            i2 = LiveBottomSheetBehavior.this.b;
                        } else {
                            i2 = LiveBottomSheetBehavior.this.c;
                        }
                        i = 6;
                    }
                }
                if (i == 5) {
                    LiveBottomSheetBehavior.this.c(i);
                } else if (LiveBottomSheetBehavior.this.f.settleCapturedViewAt(view.getLeft(), i2)) {
                    LiveBottomSheetBehavior.this.c(2);
                    ViewCompat.postOnAnimation(view, new c(view, i));
                } else {
                    LiveBottomSheetBehavior.this.c(i);
                }
            }

            public int clampViewPositionVertical(View view, int i, int i2) {
                return MathUtils.clamp(i, LiveBottomSheetBehavior.this.e(), LiveBottomSheetBehavior.this.d ? LiveBottomSheetBehavior.this.g : LiveBottomSheetBehavior.this.c);
            }

            public int clampViewPositionHorizontal(View view, int i, int i2) {
                return view.getLeft();
            }

            public int getViewVerticalDragRange(View view) {
                return LiveBottomSheetBehavior.this.d ? LiveBottomSheetBehavior.this.g : LiveBottomSheetBehavior.this.c;
            }
        };
        this.n = true;
        this.D = new SparseBooleanArray();
        this.E = 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveBottomSheetBehavior(android.content.Context r8, android.util.AttributeSet r9) {
        /*
            r7 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            android.content.Context r8 = (android.content.Context) r8
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            android.util.AttributeSet r9 = (android.util.AttributeSet) r9
            r7.<init>(r8, r9)
            r0 = 1
            r7.o = r0
            r1 = 4
            r7.e = r1
            com.bytedance.android.livesdk.widget.-$$Lambda$LiveBottomSheetBehavior$ML0pn6riXGn6in3lzbfhUxCRhFk r1 = com.bytedance.android.livesdk.widget.$$Lambda$LiveBottomSheetBehavior$ML0pn6riXGn6in3lzbfhUxCRhFk.INSTANCE
            r7.l = r1
            com.bytedance.android.livesdk.widget.-$$Lambda$LiveBottomSheetBehavior$fgO2Xr6jTE-OozvLQeKlWQlNSRc r1 = com.bytedance.android.livesdk.widget.$$Lambda$LiveBottomSheetBehavior$fgO2Xr6jTEOozvLQeKlWQlNSRc.INSTANCE
            r7.m = r1
            com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior$1 r1 = new com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior$1
            r1.<init>()
            r7.C = r1
            r7.n = r0
            android.util.SparseBooleanArray r1 = new android.util.SparseBooleanArray
            r1.<init>()
            r7.D = r1
            r1 = 0
            r7.E = r1
            int[] r2 = com.byted.broadcast.lite.R.styleable.BottomSheetBehavior_Layout
            android.content.res.TypedArray r9 = r8.obtainStyledAttributes(r9, r2)
            int r2 = com.byted.broadcast.lite.R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight
            java.lang.String r3 = "styleable"
            java.lang.String r4 = "BottomSheetBehavior_Layout_behavior_peekHeight"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            android.util.TypedValue r2 = r9.peekValue(r2)
            r5 = -1
            if (r2 == 0) goto L57
            int r6 = r2.data
            if (r6 != r5) goto L57
            int r2 = r2.data
            r7.a(r2)
            goto L64
        L57:
            int r2 = com.byted.broadcast.lite.R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            int r2 = r9.getDimensionPixelSize(r2, r5)
            r7.a(r2)
        L64:
            int r2 = com.byted.broadcast.lite.R.styleable.BottomSheetBehavior_Layout_behavior_hideable
            java.lang.String r4 = "BottomSheetBehavior_Layout_behavior_hideable"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            boolean r2 = r9.getBoolean(r2, r1)
            r7.b(r2)
            r7.a(r0)
            int r0 = com.byted.broadcast.lite.R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed
            java.lang.String r2 = "BottomSheetBehavior_Layout_behavior_skipCollapsed"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r3, r2)
            boolean r0 = r9.getBoolean(r0, r1)
            r7.c(r0)
            r9.recycle()
            android.view.ViewConfiguration r8 = android.view.ViewConfiguration.get(r8)
            int r8 = r8.getScaledMaximumFlingVelocity()
            float r8 = (float) r8
            r7.p = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new b(super.onSaveInstanceState(coordinatorLayout, v), this.e);
    }

    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        b bVar = (b) ZeusTransformUtils.preCheckCast((Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onRestoreInstanceState(coordinatorLayout, v, bVar.getSuperState());
        if (bVar.a != 1 && bVar.a != 2) {
            this.e = bVar.a;
        } else {
            this.e = 4;
        }
    }

    private String a(ViewGroup viewGroup) {
        Resources resources = ZeusTransformUtils.getResources(viewGroup, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (viewGroup.getId() != -1 && resources != null) {
            String resourceEntryName = resources.getResourceEntryName(viewGroup.getId());
            if (!"ttlive_design_bottom_sheet".equals(resourceEntryName)) {
                return resourceEntryName;
            }
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (ZeusTransformUtils.instanceOf(childAt, ViewGroup.class)) {
                return a((ViewGroup) ZeusTransformUtils.preCheckCast(childAt, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (childAt.getId() != -1) {
                return resources.getResourceEntryName(childAt.getId());
            }
        }
        return "";
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        int top = v.getTop();
        try {
            coordinatorLayout.onLayoutChild(v, i);
            this.g = coordinatorLayout.getHeight();
            if (this.r) {
                if (this.s == 0) {
                    this.s = ZeusTransformUtils.getResources(coordinatorLayout, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.design_bottom_sheet_peek_height_min, "dimen", "design_bottom_sheet_peek_height_min"));
                }
                this.t = Math.max(this.s, this.g - ((coordinatorLayout.getWidth() * 9) / 16));
            } else {
                this.t = this.q;
            }
            this.a = Math.max(0, this.g - v.getHeight());
            this.b = this.g / 2;
            b();
            int i2 = this.e;
            if (i2 == 3) {
                ViewCompat.offsetTopAndBottom(v, e());
            } else if (i2 == 6) {
                ViewCompat.offsetTopAndBottom(v, this.b);
            } else if (this.d && i2 == 5) {
                ViewCompat.offsetTopAndBottom(v, this.g);
            } else if (i2 == 4) {
                ViewCompat.offsetTopAndBottom(v, this.c);
            } else if (i2 == 1 || i2 == 2) {
                ViewCompat.offsetTopAndBottom(v, top - v.getTop());
            }
            if (this.f == null) {
                this.f = ViewDragHelper.create(coordinatorLayout, this.C);
            }
            this.h = new WeakReference<>(v);
            this.i = new WeakReference<>(a(v));
            return true;
        } catch (Exception e) {
            String str = "";
            try {
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(coordinatorLayout.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_design_bottom_sheet, "id", "ttlive_design_bottom_sheet")), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (viewGroup != null) {
                    str = a(viewGroup);
                }
            } catch (Exception unused) {
            }
            throw new i("invalid state in BottomSheetBehavior: " + str + "\n Real exception: " + e.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if (r0 != 3) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r11, V r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    private boolean a(MotionEvent motionEvent) {
        return this.l.disableDragDown() || !this.l.a((int) motionEvent.getY());
    }

    private boolean a() {
        if (this.m.enablePullUp() && this.m.c()) {
            if (this.e == 4 && this.m.b()) {
                return false;
            }
            if (this.e == 3 && this.m.a()) {
                return false;
            }
        }
        return true;
    }

    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.e == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.f;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            c();
        }
        if (this.z == null) {
            this.z = VelocityTracker.obtain();
        }
        this.z.addMovement(motionEvent);
        if (actionMasked == 2 && !this.v && Math.abs(this.A - motionEvent.getY()) > this.f.getTouchSlop()) {
            this.f.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.v;
    }

    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.w = 0;
        this.x = false;
        return (i & 2) != 0;
    }

    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1 || view != ((View) ZeusTransformUtils.preCheckCast(this.i.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return;
        }
        int top = v.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < e()) {
                iArr[1] = top - e();
                ViewCompat.offsetTopAndBottom(v, -iArr[1]);
                c(3);
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                c(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1) && !this.l.disableDragDown()) {
            int i5 = this.c;
            if (i4 > i5 && !this.d) {
                iArr[1] = top - i5;
                ViewCompat.offsetTopAndBottom(v, -iArr[1]);
                c(4);
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                c(1);
            }
        }
        d(v.getTop());
        this.w = i2;
        this.x = true;
    }

    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int i2;
        int i3 = 3;
        if (v.getTop() == e()) {
            c(3);
            return;
        }
        if (view == this.i.get() && this.x) {
            if (this.w > 30) {
                i2 = e();
            } else if (this.d && a(v, d())) {
                i2 = this.g;
                i3 = 5;
            } else if (this.u) {
                i2 = e();
            } else {
                if (this.w == 0) {
                    int top = v.getTop();
                    if (this.o) {
                        if (Math.abs(top - this.a) < Math.abs(top - this.c)) {
                            i2 = this.a;
                        } else {
                            i2 = this.c;
                        }
                    } else {
                        int i4 = this.b;
                        if (top < i4) {
                            if (top < Math.abs(top - this.c)) {
                                i2 = 0;
                            } else {
                                i2 = this.b;
                            }
                        } else if (Math.abs(top - i4) < Math.abs(top - this.c)) {
                            i2 = this.b;
                        } else {
                            i2 = this.c;
                        }
                        i3 = 6;
                    }
                } else {
                    i2 = this.c;
                }
                i3 = 4;
            }
            if (i3 == 5) {
                c(i3);
                return;
            }
            if (this.f.smoothSlideViewTo(v, v.getLeft(), i2)) {
                c(2);
                ViewCompat.postOnAnimation(v, new c(v, i3));
            } else {
                c(i3);
            }
            this.x = false;
        }
    }

    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        return view == this.i.get() && (this.e != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2));
    }

    public void a(boolean z) {
        if (this.o != z) {
            this.o = z;
            if (this.h != null) {
                b();
            }
            c((this.o && this.e == 6) ? 3 : this.e);
        }
    }

    public final void a(int i) {
        WeakReference<V> weakReference;
        View view;
        boolean z = true;
        if (i == -1) {
            if (!this.r) {
                this.r = true;
            }
            z = false;
        } else {
            if (this.r || this.q != i) {
                this.r = false;
                this.q = Math.max(0, i);
                this.c = this.g - i;
            }
            z = false;
        }
        if (!z || this.e != 4 || (weakReference = this.h) == null || (view = (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        view.requestLayout();
    }

    public void b(boolean z) {
        this.d = z;
    }

    public void c(boolean z) {
        this.u = z;
    }

    public void a(a aVar) {
        this.y = aVar;
    }

    public final void b(final int i) {
        if (i != this.e) {
            WeakReference<V> weakReference = this.h;
            if (weakReference == null) {
                if (i == 4 || i == 3 || i == 6 || (this.d && i == 5)) {
                    this.e = i;
                    return;
                }
                return;
            }
            final View view = (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(view)) {
                    view.post(new Runnable() { // from class: com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior.2
                        @Override // java.lang.Runnable
                        public void run() {
                            LiveBottomSheetBehavior.this.a(view, i);
                        }
                    });
                } else {
                    a(view, i);
                }
            }
        }
    }

    void c(int i) {
        a aVar;
        if (this.e != i) {
            this.e = i;
            if (i == 6 || i == 3) {
                d(true);
            } else if (i == 5 || i == 4) {
                d(false);
            }
            View view = (View) ZeusTransformUtils.preCheckCast(this.h.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (view == null || (aVar = this.y) == null) {
                return;
            }
            aVar.a(view, i);
        }
    }

    private void b() {
        if (this.o) {
            this.c = Math.max(this.g - this.t, this.a);
        } else {
            this.c = this.g - this.t;
        }
    }

    private void c() {
        this.j = -1;
        VelocityTracker velocityTracker = this.z;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.z = null;
        }
    }

    boolean a(View view, float f) {
        if (!this.u) {
            return view.getTop() >= this.c && Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.c)) / ((float) this.q) > 0.5f;
        }
        float f2 = f * 0.1f;
        if (f2 > 500.0f) {
            return true;
        }
        return f2 >= -30.0f && (((float) this.g) - (((float) view.getTop()) + f2)) / ((float) view.getHeight()) < 0.5f;
    }

    View a(View view) {
        View a2;
        if (view == null) {
            return null;
        }
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (ZeusTransformUtils.instanceOf(view, ViewPager.class)) {
            View currentView = ViewPagerUtils.getCurrentView((ViewPager) ZeusTransformUtils.preCheckCast(view, ViewPager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (currentView == null || (a2 = a(currentView)) == null || a2.getVisibility() != 0) {
                return null;
            }
            return a2;
        }
        if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View a3 = a(viewGroup.getChildAt(i));
                if (a3 != null) {
                    return a3;
                }
            }
        }
        return null;
    }

    private float d() {
        VelocityTracker velocityTracker = this.z;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.p);
        return this.z.getYVelocity(this.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int e() {
        if (this.o) {
            return this.a;
        }
        return 0;
    }

    void a(View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.c;
        } else if (i == 6) {
            int i4 = this.b;
            if (!this.o || i4 > (i3 = this.a)) {
                i2 = i4;
            } else {
                i2 = i3;
                i = 3;
            }
        } else if (i == 3) {
            i2 = e();
        } else {
            if (!this.d || i != 5) {
                throw new IllegalArgumentException("Illegal state argument: " + i);
            }
            i2 = this.g;
        }
        if (this.f.smoothSlideViewTo(view, view.getLeft(), i2)) {
            c(2);
            ViewCompat.postOnAnimation(view, new c(view, i));
        } else {
            c(i);
        }
    }

    void d(int i) {
        a aVar;
        View view = (View) ZeusTransformUtils.preCheckCast(this.h.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (view == null || (aVar = this.y) == null) {
            return;
        }
        if (i > this.c) {
            aVar.a(view, (r2 - i) / (this.g - r2));
        } else {
            aVar.a(view, (r2 - i) / (r2 - e()));
        }
    }

    public static <V extends View> LiveBottomSheetBehavior<V> b(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (!ZeusTransformUtils.instanceOf(layoutParams, CoordinatorLayout.LayoutParams.class)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, CoordinatorLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBehavior();
        if (!ZeusTransformUtils.instanceOf(behavior, LiveBottomSheetBehavior.class)) {
            throw new IllegalArgumentException("The view is not associated with LiveBottomSheetBehavior");
        }
        return (LiveBottomSheetBehavior) ZeusTransformUtils.preCheckCast(behavior, LiveBottomSheetBehavior.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private void d(boolean z) {
        WeakReference<V> weakReference = this.h;
        if (weakReference != null) {
            ViewParent parent = ((View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getParent();
            if (ZeusTransformUtils.instanceOf(parent, CoordinatorLayout.class)) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ZeusTransformUtils.preCheckCast(parent, CoordinatorLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int childCount = coordinatorLayout.getChildCount();
                if (Build.VERSION.SDK_INT >= 16 && z) {
                    if (this.B != null) {
                        return;
                    } else {
                        this.B = new HashMap(childCount);
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    if (childAt != this.h.get()) {
                        if (!z) {
                            Map<View, Integer> map = this.B;
                            if (map != null && map.containsKey(childAt)) {
                                ViewCompat.setImportantForAccessibility(childAt, ((Integer) ZeusTransformUtils.preCheckCast(this.B.get(childAt), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                            }
                        } else {
                            if (Build.VERSION.SDK_INT >= 16) {
                                this.B.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            }
                            ViewCompat.setImportantForAccessibility(childAt, 4);
                        }
                    }
                }
                if (z) {
                    return;
                }
                this.B = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends AbsSavedState {
        public static final Parcelable.Creator<b> CREATOR = new Parcelable.ClassLoaderCreator<b>() { // from class: com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior.b.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, (ClassLoader) ZeusTransformUtils.preCheckCast((Object) null, ClassLoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i) {
                return new b[i];
            }
        };
        final int a;

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
        }

        public b(Parcelable parcelable, int i) {
            super((Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a = i;
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class c implements Runnable {
        private final View b;
        private final int c;

        c(View view, int i) {
            this.b = view;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LiveBottomSheetBehavior.this.f != null && LiveBottomSheetBehavior.this.f.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.b, this);
            } else {
                LiveBottomSheetBehavior.this.c(this.c);
            }
        }
    }
}
