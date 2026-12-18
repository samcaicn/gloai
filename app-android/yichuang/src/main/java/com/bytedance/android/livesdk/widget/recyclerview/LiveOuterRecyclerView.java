package com.bytedance.android.livesdk.widget.recyclerview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.os.TraceCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck;
import com.bytedance.android.livesdk.widget.recyclerview.a;
import com.bytedance.android.livesdk.widget.recyclerview.d;
import com.bytedance.android.livesdk.widget.recyclerview.h;
import com.bytedance.android.livesdk.widget.recyclerview.u;
import com.bytedance.android.livesdkapi.degrade.IDegradeManager;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveOuterRecyclerView extends ViewGroup {
    static final Interpolator N;
    private static final boolean O;
    private static final boolean P;
    private static final Class<?>[] Q;
    private static final int[] a = {R.attr.nestedScrollingEnabled};
    private static final int[] b = {R.attr.clipToPadding};
    static final boolean c;
    static final boolean d;
    static final boolean e;
    static final boolean f;
    boolean A;
    ItemAnimator B;
    final u C;
    com.bytedance.android.livesdk.widget.recyclerview.h D;
    h.a E;
    final s F;
    boolean G;
    boolean H;
    boolean I;
    com.bytedance.android.livesdk.widget.recyclerview.p J;
    final int[] K;
    final int[] L;
    final List<v> M;
    private final p R;
    private q S;
    private final Rect T;
    private final ArrayList<k> U;
    private k V;
    private int W;
    private List<l> aA;
    private ItemAnimator.b aB;
    private d aC;
    private final int[] aD;
    private NestedScrollingChildHelper aE;
    private final int[] aF;
    private final int[] aG;
    private Runnable aH;
    private final u.b aI;
    private boolean aa;
    private int ab;
    private final AccessibilityManager ac;
    private List<i> ad;
    private int ae;
    private int af;
    private EdgeEffectFactory ag;
    private EdgeEffect ah;
    private EdgeEffect ai;
    private EdgeEffect aj;
    private EdgeEffect ak;
    private int al;
    private int am;
    private VelocityTracker an;
    private int ao;
    private int ap;
    private int aq;
    private int ar;
    private int as;
    private j at;
    private final int au;
    private final int av;
    private float aw;
    private float ax;
    private boolean ay;
    private l az;
    final n g;
    com.bytedance.android.livesdk.widget.recyclerview.a h;
    com.bytedance.android.livesdk.widget.recyclerview.d i;
    final com.bytedance.android.livesdk.widget.recyclerview.u j;
    boolean k;
    final Runnable l;
    final Rect m;
    final RectF n;
    a o;
    g p;
    o q;
    final ArrayList<f> r;
    boolean s;
    boolean t;
    boolean u;
    boolean v;
    boolean w;
    boolean x;
    boolean y;
    boolean z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface Orientation {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface d {
        int a(int i, int i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface i {
        void a(View view);

        void b(View view);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class j {
        public abstract boolean a(int i, int i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface k {
        void a(boolean z);

        boolean a(LiveOuterRecyclerView liveOuterRecyclerView, MotionEvent motionEvent);

        void b(LiveOuterRecyclerView liveOuterRecyclerView, MotionEvent motionEvent);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class l {
        public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i) {
        }

        public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface o {
        void a(v vVar);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class t {
        public abstract View a(n nVar, int i, int i2);
    }

    public void g(int i2) {
    }

    public void h(int i2, int i3) {
    }

    public void h(View view) {
    }

    public void i(View view) {
    }

    static {
        c = Build.VERSION.SDK_INT == 18 || Build.VERSION.SDK_INT == 19 || Build.VERSION.SDK_INT == 20;
        d = Build.VERSION.SDK_INT >= 23;
        e = Build.VERSION.SDK_INT >= 16;
        f = Build.VERSION.SDK_INT >= 21;
        O = Build.VERSION.SDK_INT <= 15;
        P = Build.VERSION.SDK_INT <= 15;
        Q = new Class[]{Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
        N = new Interpolator() { // from class: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.3
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f2) {
                float f3 = f2 - 1.0f;
                return (f3 * f3 * f3 * f3 * f3) + 1.0f;
            }
        };
    }

    public LiveOuterRecyclerView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public LiveOuterRecyclerView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveOuterRecyclerView(android.content.Context r11, android.util.AttributeSet r12, int r13) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    String a() {
        return " " + super.toString() + ", adapter:" + this.o + ", layout:" + this.p + ", context:" + ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private void y() {
        if (ViewCompat.getImportantForAutofill(this) == 0) {
            ViewCompat.setImportantForAutofill(this, 8);
        }
    }

    public com.bytedance.android.livesdk.widget.recyclerview.p getCompatAccessibilityDelegate() {
        return this.J;
    }

    public void setAccessibilityDelegateCompat(com.bytedance.android.livesdk.widget.recyclerview.p pVar) {
        this.J = pVar;
        ViewCompat.setAccessibilityDelegate(this, pVar);
    }

    private void a(Context context, String str, AttributeSet attributeSet, int i2, int i3) {
        ClassLoader classLoader;
        Constructor constructor;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str != null) {
            String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            String a2 = a(context2, trim);
            try {
                if (isInEditMode()) {
                    classLoader = getClass().getClassLoader();
                } else {
                    classLoader = context2.getClassLoader();
                }
                Class<? extends U> asSubclass = classLoader.loadClass(a2).asSubclass(g.class);
                Object[] objArr = null;
                try {
                    constructor = asSubclass.getConstructor(Q);
                    objArr = new Object[]{context2, attributeSet2, Integer.valueOf(i2), Integer.valueOf(i3)};
                } catch (NoSuchMethodException e2) {
                    try {
                        constructor = asSubclass.getConstructor(new Class[0]);
                    } catch (NoSuchMethodException e3) {
                        e3.initCause(e2);
                        throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Error creating LayoutManager " + a2, e3);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((g) ZeusTransformUtils.preCheckCast(constructor.newInstance(objArr), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (ClassCastException e4) {
                throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Class is not a LayoutManager " + a2, e4);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Unable to find LayoutManager " + a2, e5);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Cannot access non-public constructor " + a2, e6);
            } catch (InstantiationException e7) {
                throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Could not instantiate the LayoutManager: " + a2, e7);
            } catch (InvocationTargetException e8) {
                throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Could not instantiate the LayoutManager: " + a2, e8);
            }
        }
    }

    private String a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str.charAt(0) == '.') {
            return context2.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return LiveOuterRecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void z() {
        this.i = new com.bytedance.android.livesdk.widget.recyclerview.d(new d.b() { // from class: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.5
            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public int a() {
                return LiveOuterRecyclerView.this.getChildCount();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public void a(View view, int i2) {
                LiveOuterRecyclerView.this.addView(view, i2);
                LiveOuterRecyclerView.this.m(view);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public int a(View view) {
                return LiveOuterRecyclerView.this.indexOfChild(view);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public void a(int i2) {
                View childAt = LiveOuterRecyclerView.this.getChildAt(i2);
                if (childAt != null) {
                    LiveOuterRecyclerView.this.l(childAt);
                    childAt.clearAnimation();
                }
                LiveOuterRecyclerView.this.removeViewAt(i2);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public View b(int i2) {
                return LiveOuterRecyclerView.this.getChildAt(i2);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public void b() {
                int a2 = a();
                for (int i2 = 0; i2 < a2; i2++) {
                    View b2 = b(i2);
                    LiveOuterRecyclerView.this.l(b2);
                    b2.clearAnimation();
                }
                LiveOuterRecyclerView.this.removeAllViews();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public v b(View view) {
                return LiveOuterRecyclerView.e(view);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public void a(View view, int i2, ViewGroup.LayoutParams layoutParams) {
                v e2 = LiveOuterRecyclerView.e(view);
                if (e2 != null) {
                    if (!e2.r() && !e2.c()) {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + e2 + LiveOuterRecyclerView.this.a());
                    }
                    e2.m();
                }
                LiveOuterRecyclerView.this.attachViewToParent(view, i2, layoutParams);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public void c(int i2) {
                v e2;
                View b2 = b(i2);
                if (b2 != null && (e2 = LiveOuterRecyclerView.e(b2)) != null) {
                    if (e2.r() && !e2.c()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + e2 + LiveOuterRecyclerView.this.a());
                    }
                    e2.b(256);
                }
                LiveOuterRecyclerView.this.detachViewFromParent(i2);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public void c(View view) {
                v e2 = LiveOuterRecyclerView.e(view);
                if (e2 != null) {
                    e2.a(LiveOuterRecyclerView.this);
                }
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.d.b
            public void d(View view) {
                v e2 = LiveOuterRecyclerView.e(view);
                if (e2 != null) {
                    e2.b(LiveOuterRecyclerView.this);
                }
            }
        });
    }

    void b() {
        this.h = new com.bytedance.android.livesdk.widget.recyclerview.a(new a.InterfaceC0021a() { // from class: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.6
            @Override // com.bytedance.android.livesdk.widget.recyclerview.a.InterfaceC0021a
            public v a(int i2) {
                v a2 = LiveOuterRecyclerView.this.a(i2, true);
                if (a2 == null || LiveOuterRecyclerView.this.i.c(a2.a)) {
                    return null;
                }
                return a2;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.a.InterfaceC0021a
            public void a(int i2, int i3) {
                LiveOuterRecyclerView.this.a(i2, i3, true);
                LiveOuterRecyclerView.this.G = true;
                LiveOuterRecyclerView.this.F.c += i3;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.a.InterfaceC0021a
            public void b(int i2, int i3) {
                LiveOuterRecyclerView.this.a(i2, i3, false);
                LiveOuterRecyclerView.this.G = true;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.a.InterfaceC0021a
            public void a(int i2, int i3, Object obj) {
                LiveOuterRecyclerView.this.a(i2, i3, obj);
                LiveOuterRecyclerView.this.H = true;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.a.InterfaceC0021a
            public void a(a.b bVar) {
                c(bVar);
            }

            void c(a.b bVar) {
                int i2 = bVar.a;
                if (i2 == 1) {
                    LiveOuterRecyclerView.this.p.a(LiveOuterRecyclerView.this, bVar.b, bVar.d);
                    return;
                }
                if (i2 == 2) {
                    LiveOuterRecyclerView.this.p.b(LiveOuterRecyclerView.this, bVar.b, bVar.d);
                } else if (i2 == 4) {
                    LiveOuterRecyclerView.this.p.a(LiveOuterRecyclerView.this, bVar.b, bVar.d, bVar.c);
                } else {
                    if (i2 != 8) {
                        return;
                    }
                    LiveOuterRecyclerView.this.p.a(LiveOuterRecyclerView.this, bVar.b, bVar.d, 1);
                }
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.a.InterfaceC0021a
            public void b(a.b bVar) {
                c(bVar);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.a.InterfaceC0021a
            public void c(int i2, int i3) {
                LiveOuterRecyclerView.this.g(i2, i3);
                LiveOuterRecyclerView.this.G = true;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.a.InterfaceC0021a
            public void d(int i2, int i3) {
                LiveOuterRecyclerView.this.f(i2, i3);
                LiveOuterRecyclerView.this.G = true;
            }
        });
    }

    public void setHasFixedSize(boolean z) {
        this.t = z;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.k) {
            k();
        }
        this.k = z;
        super.setClipToPadding(z);
        if (this.v) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.k;
    }

    public void setScrollingTouchSlop(int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (i2 != 0) {
            if (i2 != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
            } else {
                this.as = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.as = viewConfiguration.getScaledTouchSlop();
    }

    public void setAdapter(a aVar) {
        setLayoutFrozen(false);
        a(aVar, false, true);
        c(false);
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        ItemAnimator itemAnimator = this.B;
        if (itemAnimator != null) {
            itemAnimator.d();
        }
        g gVar = this.p;
        if (gVar != null) {
            gVar.c(this.g);
            this.p.b(this.g);
        }
        this.g.a();
    }

    private void a(a aVar, boolean z, boolean z2) {
        a aVar2 = this.o;
        if (aVar2 != null) {
            aVar2.b(this.R);
            this.o.b(this);
        }
        if (!z || z2) {
            c();
        }
        this.h.a();
        a aVar3 = this.o;
        this.o = aVar;
        if (aVar != null) {
            aVar.a(this.R);
            aVar.a(this);
        }
        g gVar = this.p;
        if (gVar != null) {
            gVar.a(aVar3, this.o);
        }
        this.g.a(aVar3, this.o, z);
        this.F.f = true;
    }

    public a getAdapter() {
        return this.o;
    }

    public void setRecyclerListener(o oVar) {
        this.q = (o) ZeusTransformUtils.wrapperContextForParams(oVar, o.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // android.view.View
    public int getBaseline() {
        g gVar = this.p;
        if (gVar != null) {
            return gVar.u();
        }
        return super.getBaseline();
    }

    public void a(i iVar) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.ad == null) {
            this.ad = new ArrayList();
        }
        this.ad.add(iVar2);
    }

    public void setLayoutManager(g gVar) {
        if (gVar == this.p) {
            return;
        }
        f();
        if (this.p != null) {
            ItemAnimator itemAnimator = this.B;
            if (itemAnimator != null) {
                itemAnimator.d();
            }
            this.p.c(this.g);
            this.p.b(this.g);
            this.g.a();
            if (this.s) {
                this.p.b(this, this.g);
            }
            this.p.b((LiveOuterRecyclerView) null);
            this.p = null;
        } else {
            this.g.a();
        }
        this.i.a();
        this.p = gVar;
        if (gVar != null) {
            if (gVar.q != null) {
                throw new IllegalArgumentException("LayoutManager " + gVar + " is already attached to a RecyclerView:" + gVar.q.a());
            }
            this.p.b(this);
            if (this.s) {
                this.p.c(this);
            }
        }
        this.g.b();
        requestLayout();
    }

    public void setOnFlingListener(j jVar) {
        this.at = jVar;
    }

    public j getOnFlingListener() {
        return this.at;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        q qVar = new q(super.onSaveInstanceState());
        q qVar2 = this.S;
        if (qVar2 != null) {
            qVar.a(qVar2);
        } else {
            g gVar = this.p;
            if (gVar != null) {
                qVar.b = gVar.f();
            } else {
                qVar.b = null;
            }
        }
        return qVar;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2 = (Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(parcelable2, q.class)) {
            super.onRestoreInstanceState(parcelable2);
            return;
        }
        q qVar = (q) ZeusTransformUtils.preCheckCast(parcelable2, q.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.S = qVar;
        super.onRestoreInstanceState(qVar.a());
        if (this.p == null || this.S.b == null) {
            return;
        }
        this.p.a(this.S.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    private void e(v vVar) {
        View view = vVar.a;
        boolean z = view.getParent() == this;
        this.g.c(b(view));
        if (vVar.r()) {
            this.i.a(view, -1, view.getLayoutParams(), true);
        } else if (!z) {
            this.i.a(view, true);
        } else {
            this.i.d(view);
        }
    }

    boolean a(View view) {
        e();
        boolean f2 = this.i.f(view);
        if (f2) {
            v e2 = e(view);
            this.g.c(e2);
            this.g.b(e2);
        }
        a(!f2);
        return f2;
    }

    public g getLayoutManager() {
        return this.p;
    }

    public m getRecycledViewPool() {
        return this.g.g();
    }

    public void setRecycledViewPool(m mVar) {
        this.g.a(mVar);
    }

    public void setViewCacheExtension(t tVar) {
        this.g.a(tVar);
    }

    public void setItemViewCacheSize(int i2) {
        this.g.a(i2);
    }

    public int getScrollState() {
        return this.al;
    }

    void setScrollState(int i2) {
        if (i2 == this.al) {
            return;
        }
        this.al = i2;
        if (i2 != 2) {
            B();
        }
        h(i2);
    }

    public void a(f fVar, int i2) {
        g gVar = this.p;
        if (gVar != null) {
            gVar.a("Cannot add item decoration during a scroll  or layout");
        }
        if (this.r.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i2 < 0) {
            this.r.add(fVar);
        } else {
            this.r.add(i2, fVar);
        }
        r();
        requestLayout();
    }

    public void a(f fVar) {
        a(fVar, -1);
    }

    public int getItemDecorationCount() {
        return this.r.size();
    }

    public void b(f fVar) {
        g gVar = this.p;
        if (gVar != null) {
            gVar.a("Cannot remove item decoration during a scroll  or layout");
        }
        this.r.remove(fVar);
        if (this.r.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        r();
        requestLayout();
    }

    public void setChildDrawingOrderCallback(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar2 == this.aC) {
            return;
        }
        this.aC = dVar2;
        setChildrenDrawingOrderEnabled(dVar2 != null);
    }

    @Deprecated
    public void setOnScrollListener(l lVar) {
        this.az = lVar;
    }

    public void a(l lVar) {
        if (this.aA == null) {
            this.aA = new ArrayList();
        }
        this.aA.add(lVar);
    }

    public void b(l lVar) {
        List<l> list = this.aA;
        if (list != null) {
            list.remove(lVar);
        }
    }

    public void a(int i2) {
        if (this.x) {
            return;
        }
        f();
        g gVar = this.p;
        if (gVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            gVar.e(i2);
            awakenScrollBars();
        }
    }

    void b(int i2) {
        g gVar = this.p;
        if (gVar == null) {
            return;
        }
        gVar.e(i2);
        awakenScrollBars();
    }

    public void c(int i2) {
        if (this.x) {
            return;
        }
        g gVar = this.p;
        if (gVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            gVar.a(this, this.F, i2);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        g gVar = this.p;
        if (gVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.x) {
            return;
        }
        boolean a2 = gVar.a();
        boolean g2 = this.p.g();
        if (a2 || g2) {
            if (!a2) {
                i2 = 0;
            }
            if (!g2) {
                i3 = 0;
            }
            a(i2, i3, (MotionEvent) null);
        }
    }

    void a(int i2, int i3, int[] iArr) {
        e();
        l();
        TraceCompat.beginSection("RV Scroll");
        a(this.F);
        int a2 = i2 != 0 ? this.p.a(i2, this.g, this.F) : 0;
        int b2 = i3 != 0 ? this.p.b(i3, this.g, this.F) : 0;
        TraceCompat.endSection();
        w();
        m();
        a(false);
        if (iArr != null) {
            iArr[0] = a2;
            iArr[1] = b2;
        }
    }

    void d() {
        if (!this.v || this.z) {
            TraceCompat.beginSection("RV FullInvalidate");
            q();
            TraceCompat.endSection();
            return;
        }
        if (this.h.d()) {
            if (this.h.a(4) && !this.h.a(11)) {
                TraceCompat.beginSection("RV PartialInvalidate");
                e();
                l();
                this.h.b();
                if (!this.w) {
                    if (A()) {
                        q();
                    } else {
                        this.h.c();
                    }
                }
                a(true);
                m();
                TraceCompat.endSection();
                return;
            }
            if (this.h.d()) {
                TraceCompat.beginSection("RV FullInvalidate");
                q();
                TraceCompat.endSection();
            }
        }
    }

    private boolean A() {
        int b2 = this.i.b();
        for (int i2 = 0; i2 < b2; i2++) {
            v e2 = e(this.i.b(i2));
            if (e2 != null && !e2.c() && e2.z()) {
                return true;
            }
        }
        return false;
    }

    boolean a(int i2, int i3, MotionEvent motionEvent) {
        int i4;
        int i5;
        int i6;
        int i7;
        d();
        if (this.o != null) {
            a(i2, i3, this.L);
            int[] iArr = this.L;
            int i8 = iArr[0];
            int i9 = iArr[1];
            i5 = i9;
            i6 = i8;
            i7 = i2 - i8;
            i4 = i3 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.r.isEmpty()) {
            invalidate();
        }
        int i10 = i4;
        if (a(i6, i5, i7, i4, this.aF, 0)) {
            int i11 = this.aq;
            int[] iArr2 = this.aF;
            this.aq = i11 - iArr2[0];
            this.ar -= iArr2[1];
            if (motionEvent != null) {
                motionEvent.offsetLocation(iArr2[0], iArr2[1]);
            }
            int[] iArr3 = this.aG;
            int i12 = iArr3[0];
            int[] iArr4 = this.aF;
            iArr3[0] = i12 + iArr4[0];
            iArr3[1] = iArr3[1] + iArr4[1];
        } else if (getOverScrollMode() != 2) {
            if (motionEvent != null && !MotionEventCompat.isFromSource(motionEvent, 8194)) {
                a(motionEvent.getX(), i7, motionEvent.getY(), i10);
            }
            c(i2, i3);
        }
        if (i6 != 0 || i5 != 0) {
            i(i6, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i6 == 0 && i5 == 0) ? false : true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        g gVar = this.p;
        if (gVar != null && gVar.a()) {
            return this.p.c(this.F);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        g gVar = this.p;
        if (gVar != null && gVar.a()) {
            return this.p.e(this.F);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        g gVar = this.p;
        if (gVar != null && gVar.a()) {
            return this.p.g(this.F);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        g gVar = this.p;
        if (gVar != null && gVar.g()) {
            return this.p.d(this.F);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        g gVar = this.p;
        if (gVar != null && gVar.g()) {
            return this.p.f(this.F);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        g gVar = this.p;
        if (gVar != null && gVar.g()) {
            return this.p.h(this.F);
        }
        return 0;
    }

    void e() {
        int i2 = this.W + 1;
        this.W = i2;
        if (i2 != 1 || this.x) {
            return;
        }
        this.w = false;
    }

    void a(boolean z) {
        if (this.W < 1) {
            this.W = 1;
        }
        if (!z && !this.x) {
            this.w = false;
        }
        if (this.W == 1) {
            if (z && this.w && !this.x && this.p != null && this.o != null) {
                q();
            }
            if (!this.x) {
                this.w = false;
            }
        }
        this.W--;
    }

    public void setLayoutFrozen(boolean z) {
        if (z != this.x) {
            a("Do not setLayoutFrozen in layout or scroll");
            if (!z) {
                this.x = false;
                if (this.w && this.p != null && this.o != null) {
                    requestLayout();
                }
                this.w = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.x = true;
            this.aa = true;
            f();
        }
    }

    public void a(int i2, int i3) {
        a(i2, i3, (Interpolator) null);
    }

    public void a(int i2, int i3, Interpolator interpolator) {
        Interpolator interpolator2 = (Interpolator) ZeusTransformUtils.wrapperContextForParams(interpolator, Interpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g gVar = this.p;
        if (gVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.x) {
            return;
        }
        if (!gVar.a()) {
            i2 = 0;
        }
        if (!this.p.g()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        this.C.a(i2, i3, interpolator2);
    }

    public boolean b(int i2, int i3) {
        g gVar = this.p;
        if (gVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.x) {
            return false;
        }
        boolean a2 = gVar.a();
        boolean g2 = this.p.g();
        if (!a2 || Math.abs(i2) < this.au) {
            i2 = 0;
        }
        if (!g2 || Math.abs(i3) < this.au) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        float f2 = i2;
        float f3 = i3;
        if (!dispatchNestedPreFling(f2, f3)) {
            boolean z = a2 || g2;
            dispatchNestedFling(f2, f3, z);
            j jVar = this.at;
            if (jVar != null && jVar.a(i2, i3)) {
                return true;
            }
            if (z) {
                int i4 = a2 ? 1 : 0;
                if (g2) {
                    i4 |= 2;
                }
                j(i4, 1);
                int i5 = this.av;
                int max = Math.max(-i5, Math.min(i2, i5));
                int i6 = this.av;
                this.C.a(max, Math.max(-i6, Math.min(i3, i6)));
                return true;
            }
        }
        return false;
    }

    public void f() {
        setScrollState(0);
        B();
    }

    private void B() {
        this.C.b();
        g gVar = this.p;
        if (gVar != null) {
            gVar.I();
        }
    }

    public int getMinFlingVelocity() {
        return this.au;
    }

    public int getMaxFlingVelocity() {
        return this.av;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L21
            r6.g()
            android.widget.EdgeEffect r3 = r6.ah
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
            androidx.core.widget.EdgeEffectCompat.onPull(r3, r4, r9)
        L1f:
            r9 = 1
            goto L3c
        L21:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L3b
            r6.h()
            android.widget.EdgeEffect r3 = r6.aj
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            androidx.core.widget.EdgeEffectCompat.onPull(r3, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L56
            r6.i()
            android.widget.EdgeEffect r9 = r6.ai
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            androidx.core.widget.EdgeEffectCompat.onPull(r9, r0, r7)
            goto L72
        L56:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L71
            r6.j()
            android.widget.EdgeEffect r9 = r6.ak
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            androidx.core.widget.EdgeEffectCompat.onPull(r9, r3, r0)
            goto L72
        L71:
            r1 = r9
        L72:
            if (r1 != 0) goto L7c
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L7c
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L7f
        L7c:
            androidx.core.view.ViewCompat.postInvalidateOnAnimation(r6)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.a(float, float, float, float):void");
    }

    private void C() {
        boolean z;
        EdgeEffect edgeEffect = this.ah;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.ah.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.ai;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.ai.isFinished();
        }
        EdgeEffect edgeEffect3 = this.aj;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.aj.isFinished();
        }
        EdgeEffect edgeEffect4 = this.ak;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.ak.isFinished();
        }
        if (z) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    void c(int i2, int i3) {
        boolean z;
        EdgeEffect edgeEffect = this.ah;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            z = false;
        } else {
            this.ah.onRelease();
            z = this.ah.isFinished();
        }
        EdgeEffect edgeEffect2 = this.aj;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.aj.onRelease();
            z |= this.aj.isFinished();
        }
        EdgeEffect edgeEffect3 = this.ai;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.ai.onRelease();
            z |= this.ai.isFinished();
        }
        EdgeEffect edgeEffect4 = this.ak;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.ak.onRelease();
            z |= this.ak.isFinished();
        }
        if (z) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    void d(int i2, int i3) {
        if (i2 < 0) {
            g();
            this.ah.onAbsorb(-i2);
        } else if (i2 > 0) {
            h();
            this.aj.onAbsorb(i2);
        }
        if (i3 < 0) {
            i();
            this.ai.onAbsorb(-i3);
        } else if (i3 > 0) {
            j();
            this.ak.onAbsorb(i3);
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    void g() {
        if (this.ah != null) {
            return;
        }
        EdgeEffect a2 = this.ag.a(this, 0);
        this.ah = a2;
        if (this.k) {
            a2.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a2.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void h() {
        if (this.aj != null) {
            return;
        }
        EdgeEffect a2 = this.ag.a(this, 2);
        this.aj = a2;
        if (this.k) {
            a2.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a2.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void i() {
        if (this.ai != null) {
            return;
        }
        EdgeEffect a2 = this.ag.a(this, 1);
        this.ai = a2;
        if (this.k) {
            a2.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a2.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void j() {
        if (this.ak != null) {
            return;
        }
        EdgeEffect a2 = this.ag.a(this, 3);
        this.ak = a2;
        if (this.k) {
            a2.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a2.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void k() {
        this.ak = null;
        this.ai = null;
        this.aj = null;
        this.ah = null;
    }

    public void setEdgeEffectFactory(EdgeEffectFactory edgeEffectFactory) {
        Preconditions.checkNotNull(edgeEffectFactory);
        this.ag = edgeEffectFactory;
        k();
    }

    public EdgeEffectFactory getEdgeEffectFactory() {
        return this.ag;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i2) {
        View view2;
        boolean z;
        View d2 = this.p.d(view, i2);
        if (d2 != null) {
            return d2;
        }
        boolean z2 = (this.o == null || this.p == null || o() || this.x) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i2 == 2 || i2 == 1)) {
            if (this.p.g()) {
                int i3 = i2 == 2 ? IDegradeManager.BUSINESS_BASIC_RTC : 33;
                z = focusFinder.findNextFocus(this, view, i3) == null;
                if (O) {
                    i2 = i3;
                }
            } else {
                z = false;
            }
            if (!z && this.p.a()) {
                int i4 = (this.p.t() == 1) ^ (i2 == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i4) == null;
                if (O) {
                    i2 = i4;
                }
                z = z3;
            }
            if (z) {
                d();
                if (c(view) == null) {
                    return null;
                }
                e();
                this.p.a(view, i2, this.g, this.F);
                a(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i2);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i2);
            if (findNextFocus == null && z2) {
                d();
                if (c(view) == null) {
                    return null;
                }
                e();
                view2 = this.p.a(view, i2, this.g, this.F);
                a(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 == null || view2.hasFocusable()) {
            return a(view, view2, i2) ? view2 : super.focusSearch(view, i2);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i2);
        }
        a(view2, (View) null);
        return view;
    }

    private boolean a(View view, View view2, int i2) {
        int i3;
        if (view2 == null || view2 == this || c(view2) == null) {
            return false;
        }
        if (view == null || c(view) == null) {
            return true;
        }
        this.m.set(0, 0, view.getWidth(), view.getHeight());
        this.T.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.m);
        offsetDescendantRectToMyCoords(view2, this.T);
        char c2 = 65535;
        int i4 = this.p.t() == 1 ? -1 : 1;
        if ((this.m.left < this.T.left || this.m.right <= this.T.left) && this.m.right < this.T.right) {
            i3 = 1;
        } else {
            i3 = ((this.m.right > this.T.right || this.m.left >= this.T.right) && this.m.left > this.T.left) ? -1 : 0;
        }
        if ((this.m.top < this.T.top || this.m.bottom <= this.T.top) && this.m.bottom < this.T.bottom) {
            c2 = 1;
        } else if ((this.m.bottom <= this.T.bottom && this.m.top < this.T.bottom) || this.m.top <= this.T.top) {
            c2 = 0;
        }
        if (i2 == 1) {
            return c2 < 0 || (c2 == 0 && i3 * i4 <= 0);
        }
        if (i2 == 2) {
            return c2 > 0 || (c2 == 0 && i3 * i4 >= 0);
        }
        if (i2 == 17) {
            return i3 < 0;
        }
        if (i2 == 33) {
            return c2 < 0;
        }
        if (i2 == 66) {
            return i3 > 0;
        }
        if (i2 == 130) {
            return c2 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i2 + a());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.p.a(this, this.F, view, view2) && view2 != null) {
            a(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    private void a(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.m.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, h.class)) {
            h hVar = (h) ZeusTransformUtils.preCheckCast(layoutParams, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!hVar.e) {
                Rect rect = hVar.d;
                this.m.left -= rect.left;
                this.m.right += rect.right;
                this.m.top -= rect.top;
                this.m.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.m);
            offsetRectIntoDescendantCoords(view, this.m);
        }
        this.p.a(this, view, this.m, !this.v, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.p.a(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        g gVar = this.p;
        if (gVar == null || !gVar.a(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (o()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ae = 0;
        this.s = true;
        this.v = this.v && !isLayoutRequested();
        g gVar = this.p;
        if (gVar != null) {
            gVar.c(this);
        }
        this.I = false;
        if (f) {
            com.bytedance.android.livesdk.widget.recyclerview.h hVar = (com.bytedance.android.livesdk.widget.recyclerview.h) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.widget.recyclerview.h.a.get(), com.bytedance.android.livesdk.widget.recyclerview.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.D = hVar;
            if (hVar == null) {
                this.D = new com.bytedance.android.livesdk.widget.recyclerview.h();
                Display display = ViewCompat.getDisplay(this);
                float f2 = 60.0f;
                if (!isInEditMode() && display != null) {
                    float refreshRate = display.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f2 = refreshRate;
                    }
                }
                this.D.d = 1.0E9f / f2;
                com.bytedance.android.livesdk.widget.recyclerview.h.a.set(this.D);
            }
            this.D.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.bytedance.android.livesdk.widget.recyclerview.h hVar;
        super.onDetachedFromWindow();
        ItemAnimator itemAnimator = this.B;
        if (itemAnimator != null) {
            itemAnimator.d();
        }
        f();
        this.s = false;
        g gVar = this.p;
        if (gVar != null) {
            gVar.b(this, this.g);
        }
        this.M.clear();
        removeCallbacks(this.aH);
        this.j.b();
        if (!f || (hVar = this.D) == null) {
            return;
        }
        hVar.b(this);
        this.D = null;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.s;
    }

    void a(String str) {
        if (o()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + a());
            }
            throw new IllegalStateException(str);
        }
        if (this.af > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + a()));
        }
    }

    public void a(k kVar) {
        this.U.add((k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void b(k kVar) {
        k kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.U.remove(kVar2);
        if (this.V == kVar2) {
            this.V = null;
        }
    }

    private boolean a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.V = null;
        }
        int size = this.U.size();
        for (int i2 = 0; i2 < size; i2++) {
            k kVar = (k) ZeusTransformUtils.preCheckCast(this.U.get(i2), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (kVar.a(this, motionEvent) && action != 3) {
                this.V = kVar;
                return true;
            }
        }
        return false;
    }

    private boolean b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        k kVar = this.V;
        if (kVar != null) {
            if (action == 0) {
                this.V = null;
            } else {
                kVar.b(this, motionEvent);
                if (action == 3 || action == 1) {
                    this.V = null;
                }
                return true;
            }
        }
        if (action != 0) {
            int size = this.U.size();
            for (int i2 = 0; i2 < size; i2++) {
                k kVar2 = (k) ZeusTransformUtils.preCheckCast(this.U.get(i2), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (kVar2.a(this, motionEvent)) {
                    this.V = kVar2;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.x) {
            return false;
        }
        if (a(motionEvent)) {
            E();
            return true;
        }
        g gVar = this.p;
        if (gVar == null) {
            return false;
        }
        boolean a2 = gVar.a();
        boolean g2 = this.p.g();
        if (this.an == null) {
            this.an = VelocityTracker.obtain();
        }
        this.an.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.aa) {
                this.aa = false;
            }
            this.am = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.aq = x;
            this.ao = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.ar = y;
            this.ap = y;
            if (this.al == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
            int[] iArr = this.aG;
            iArr[1] = 0;
            iArr[0] = 0;
            int i2 = a2;
            if (g2) {
                i2 = (a2 ? 1 : 0) | 2;
            }
            j(i2, 0);
        } else if (actionMasked == 1) {
            this.an.clear();
            i(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.am);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.am + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.al != 1) {
                int i3 = x2 - this.ao;
                int i4 = y2 - this.ap;
                if (a2 == 0 || Math.abs(i3) <= this.as) {
                    z = false;
                } else {
                    this.aq = x2;
                    z = true;
                }
                if (g2 && Math.abs(i4) > this.as) {
                    this.ar = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            E();
        } else if (actionMasked == 5) {
            this.am = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.aq = x3;
            this.ao = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.ar = y3;
            this.ap = y3;
        } else if (actionMasked == 6) {
            c(motionEvent);
        }
        return this.al == 1;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.U.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((k) ZeusTransformUtils.preCheckCast(this.U.get(i2), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void D() {
        VelocityTracker velocityTracker = this.an;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        i(0);
        C();
    }

    private void E() {
        D();
        setScrollState(0);
    }

    private void c(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.am) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.am = motionEvent.getPointerId(i2);
            int x = (int) (motionEvent.getX(i2) + 0.5f);
            this.aq = x;
            this.ao = x;
            int y = (int) (motionEvent.getY(i2) + 0.5f);
            this.ar = y;
            this.ap = y;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$g r0 = r5.p
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.x
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L77
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3c
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$g r0 = r5.p
            boolean r0 = r0.g()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$g r3 = r5.p
            boolean r3 = r3.a()
            if (r3 == 0) goto L61
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L62
        L3c:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L60
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$g r3 = r5.p
            boolean r3 = r3.g()
            if (r3 == 0) goto L55
            float r0 = -r0
            goto L61
        L55:
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$g r3 = r5.p
            boolean r3 = r3.a()
            if (r3 == 0) goto L60
            r3 = r0
            r0 = 0
            goto L62
        L60:
            r0 = 0
        L61:
            r3 = 0
        L62:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6a
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L77
        L6a:
            float r2 = r5.aw
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.ax
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.a(r2, r0, r6)
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        g gVar = this.p;
        if (gVar == null) {
            e(i2, i3);
            return;
        }
        boolean z = false;
        if (gVar.e()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.p.a(this.g, this.F, i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            if (z || this.o == null) {
                return;
            }
            if (this.F.d == 1) {
                M();
            }
            this.p.c(i2, i3);
            this.F.i = true;
            N();
            this.p.d(i2, i3);
            if (this.p.m()) {
                this.p.c(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.F.i = true;
                N();
                this.p.d(i2, i3);
                return;
            }
            return;
        }
        if (this.t) {
            this.p.a(this.g, this.F, i2, i3);
            return;
        }
        if (this.y) {
            e();
            l();
            H();
            m();
            if (this.F.k) {
                this.F.g = true;
            } else {
                this.h.e();
                this.F.g = false;
            }
            this.y = false;
            a(false);
        } else if (this.F.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        a aVar = this.o;
        if (aVar != null) {
            this.F.e = aVar.b();
        } else {
            this.F.e = 0;
        }
        e();
        this.p.a(this.g, this.F, i2, i3);
        a(false);
        this.F.g = false;
    }

    void e(int i2, int i3) {
        setMeasuredDimension(g.a(i2, getPaddingLeft() + getPaddingRight(), ViewCompat.getMinimumWidth(this)), g.a(i3, getPaddingTop() + getPaddingBottom(), ViewCompat.getMinimumHeight(this)));
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        k();
    }

    public void setItemAnimator(ItemAnimator itemAnimator) {
        ItemAnimator itemAnimator2 = this.B;
        if (itemAnimator2 != null) {
            itemAnimator2.d();
            this.B.a(null);
        }
        this.B = itemAnimator;
        if (itemAnimator != null) {
            itemAnimator.a(this.aB);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        this.ae++;
    }

    void m() {
        b(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        int i2 = this.ae - 1;
        this.ae = i2;
        if (i2 < 1) {
            this.ae = 0;
            if (z) {
                F();
                x();
            }
        }
    }

    boolean n() {
        AccessibilityManager accessibilityManager = this.ac;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    private void F() {
        int i2 = this.ab;
        this.ab = 0;
        if (i2 == 0 || !n()) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain();
        obtain.setEventType(Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O);
        AccessibilityEventCompat.setContentChangeTypes(obtain, i2);
        sendAccessibilityEventUnchecked(obtain);
    }

    public boolean o() {
        return this.ae > 0;
    }

    boolean a(AccessibilityEvent accessibilityEvent) {
        if (!o()) {
            return false;
        }
        int contentChangeTypes = accessibilityEvent != null ? AccessibilityEventCompat.getContentChangeTypes(accessibilityEvent) : 0;
        this.ab |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        return true;
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (a(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public ItemAnimator getItemAnimator() {
        return this.B;
    }

    void p() {
        if (this.I || !this.s) {
            return;
        }
        ViewCompat.postOnAnimation(this, this.aH);
        this.I = true;
    }

    private boolean G() {
        return this.B != null && this.p.d();
    }

    private void H() {
        if (this.z) {
            this.h.a();
            if (this.A) {
                this.p.a(this);
            }
        }
        if (G()) {
            this.h.b();
        } else {
            this.h.e();
        }
        boolean z = false;
        boolean z2 = this.G || this.H;
        this.F.j = this.v && this.B != null && (this.z || z2 || this.p.u) && (!this.z || this.o.c());
        s sVar = this.F;
        if (sVar.j && z2 && !this.z && G()) {
            z = true;
        }
        sVar.k = z;
    }

    void q() {
        if (this.o == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.p == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.F.i = false;
        if (this.F.d == 1) {
            M();
            this.p.f(this);
            N();
        } else if (this.h.f() || this.p.y() != getWidth() || this.p.z() != getHeight()) {
            this.p.f(this);
            N();
        } else {
            this.p.f(this);
        }
        O();
    }

    private void I() {
        int e2;
        View focusedChild = (this.ay && hasFocus() && this.o != null) ? getFocusedChild() : null;
        v d2 = focusedChild != null ? d(focusedChild) : null;
        if (d2 == null) {
            J();
            return;
        }
        this.F.m = this.o.c() ? d2.g() : -1L;
        s sVar = this.F;
        if (this.z) {
            e2 = -1;
        } else {
            e2 = d2.q() ? d2.d : d2.e();
        }
        sVar.l = e2;
        this.F.n = n(d2.a);
    }

    private void J() {
        this.F.m = -1L;
        this.F.l = -1;
        this.F.n = -1;
    }

    private View K() {
        v d2;
        int i2 = this.F.l != -1 ? this.F.l : 0;
        int d3 = this.F.d();
        for (int i3 = i2; i3 < d3; i3++) {
            v d4 = d(i3);
            if (d4 == null) {
                break;
            }
            if (d4.a.hasFocusable()) {
                return d4.a;
            }
        }
        int min = Math.min(d3, i2);
        do {
            min--;
            if (min < 0 || (d2 = d(min)) == null) {
                return null;
            }
        } while (!d2.a.hasFocusable());
        return d2.a;
    }

    private void L() {
        View findViewById;
        if (!this.ay || this.o == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (P && (focusedChild.getParent() == null || !focusedChild.hasFocus())) {
                if (this.i.b() == 0) {
                    requestFocus();
                    return;
                }
            } else if (!this.i.c(focusedChild)) {
                return;
            }
        }
        View view = null;
        v a2 = (this.F.m == -1 || !this.o.c()) ? null : a(this.F.m);
        if (a2 == null || this.i.c(a2.a) || !a2.a.hasFocusable()) {
            if (this.i.b() > 0) {
                view = K();
            }
        } else {
            view = a2.a;
        }
        if (view != null) {
            if (this.F.n != -1 && (findViewById = view.findViewById(this.F.n)) != null && findViewById.isFocusable()) {
                view = findViewById;
            }
            view.requestFocus();
        }
    }

    private int n(View view) {
        int id = view.getId();
        while (!view.isFocused() && ZeusTransformUtils.instanceOf(view, ViewGroup.class) && view.hasFocus()) {
            view = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    final void a(s sVar) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.C.a;
            sVar.o = overScroller.getFinalX() - overScroller.getCurrX();
            sVar.p = overScroller.getFinalY() - overScroller.getCurrY();
        } else {
            sVar.o = 0;
            sVar.p = 0;
        }
    }

    private void M() {
        this.F.a(1);
        a(this.F);
        this.F.i = false;
        e();
        this.j.a();
        l();
        H();
        I();
        s sVar = this.F;
        sVar.h = sVar.j && this.H;
        this.H = false;
        this.G = false;
        s sVar2 = this.F;
        sVar2.g = sVar2.k;
        this.F.e = this.o.b();
        a(this.aD);
        if (this.F.j) {
            int b2 = this.i.b();
            for (int i2 = 0; i2 < b2; i2++) {
                v e2 = e(this.i.b(i2));
                if (!e2.c() && (!e2.n() || this.o.c())) {
                    this.j.a(e2, this.B.a(this.F, e2, ItemAnimator.e(e2), e2.u()));
                    if (this.F.h && e2.z() && !e2.q() && !e2.c() && !e2.n()) {
                        this.j.a(a(e2), e2);
                    }
                }
            }
        }
        if (this.F.k) {
            s();
            boolean z = this.F.f;
            this.F.f = false;
            this.p.a(this.g, this.F);
            this.F.f = z;
            for (int i3 = 0; i3 < this.i.b(); i3++) {
                v e3 = e(this.i.b(i3));
                if (!e3.c() && !this.j.d(e3)) {
                    int e4 = ItemAnimator.e(e3);
                    boolean a2 = e3.a(8192);
                    if (!a2) {
                        e4 |= 4096;
                    }
                    ItemAnimator.c a3 = this.B.a(this.F, e3, e4, e3.u());
                    if (a2) {
                        a(e3, a3);
                    } else {
                        this.j.b(e3, a3);
                    }
                }
            }
            t();
        } else {
            t();
        }
        m();
        a(false);
        this.F.d = 2;
    }

    private void N() {
        e();
        l();
        this.F.a(6);
        this.h.e();
        this.F.e = this.o.b();
        this.F.c = 0;
        this.F.g = false;
        this.p.a(this.g, this.F);
        this.F.f = false;
        this.S = null;
        s sVar = this.F;
        sVar.j = sVar.j && this.B != null;
        this.F.d = 4;
        m();
        a(false);
    }

    private void O() {
        this.F.a(4);
        e();
        l();
        this.F.d = 1;
        if (this.F.j) {
            for (int b2 = this.i.b() - 1; b2 >= 0; b2--) {
                v e2 = e(this.i.b(b2));
                if (!e2.c()) {
                    long a2 = a(e2);
                    ItemAnimator.c a3 = this.B.a(this.F, e2);
                    v a4 = this.j.a(a2);
                    if (a4 != null && !a4.c()) {
                        boolean a5 = this.j.a(a4);
                        boolean a6 = this.j.a(e2);
                        if (a5 && a4 == e2) {
                            this.j.c(e2, a3);
                        } else {
                            ItemAnimator.c b3 = this.j.b(a4);
                            this.j.c(e2, a3);
                            ItemAnimator.c c2 = this.j.c(e2);
                            if (b3 == null) {
                                a(a2, e2, a4);
                            } else {
                                a(a4, e2, b3, c2, a5, a6);
                            }
                        }
                    } else {
                        this.j.c(e2, a3);
                    }
                }
            }
            this.j.a(this.aI);
        }
        this.p.b(this.g);
        s sVar = this.F;
        sVar.b = sVar.e;
        this.z = false;
        this.A = false;
        this.F.j = false;
        this.F.k = false;
        this.p.u = false;
        if (this.g.b != null) {
            this.g.b.clear();
        }
        if (this.p.y) {
            this.p.x = 0;
            this.p.y = false;
            this.g.b();
        }
        this.p.a(this.F);
        m();
        a(false);
        this.j.a();
        int[] iArr = this.aD;
        if (k(iArr[0], iArr[1])) {
            i(0, 0);
        }
        L();
        J();
    }

    private void a(long j2, v vVar, v vVar2) {
        int b2 = this.i.b();
        for (int i2 = 0; i2 < b2; i2++) {
            v e2 = e(this.i.b(i2));
            if (e2 != vVar && a(e2) == j2) {
                a aVar = this.o;
                if (aVar != null && aVar.c()) {
                    throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + e2 + " \n View Holder 2:" + vVar + a());
                }
                throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + e2 + " \n View Holder 2:" + vVar + a());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + vVar2 + " cannot be found but it is necessary for " + vVar + a());
    }

    void a(v vVar, ItemAnimator.c cVar) {
        vVar.a(0, 8192);
        if (this.F.h && vVar.z() && !vVar.q() && !vVar.c()) {
            this.j.a(a(vVar), vVar);
        }
        this.j.a(vVar, cVar);
    }

    private void a(int[] iArr) {
        int b2 = this.i.b();
        if (b2 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < b2; i4++) {
            v e2 = e(this.i.b(i4));
            if (!e2.c()) {
                int d2 = e2.d();
                if (d2 < i2) {
                    i2 = d2;
                }
                if (d2 > i3) {
                    i3 = d2;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    private boolean k(int i2, int i3) {
        a(this.aD);
        int[] iArr = this.aD;
        return (iArr[0] == i2 && iArr[1] == i3) ? false : true;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        v e2 = e(view);
        if (e2 != null) {
            if (e2.r()) {
                e2.m();
            } else if (!e2.c()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + e2 + a());
            }
        }
        view.clearAnimation();
        l(view);
        super.removeDetachedView(view, z);
    }

    long a(v vVar) {
        return this.o.c() ? vVar.g() : vVar.c;
    }

    void a(v vVar, ItemAnimator.c cVar, ItemAnimator.c cVar2) {
        vVar.a(false);
        if (this.B.b(vVar, cVar, cVar2)) {
            p();
        }
    }

    void b(v vVar, ItemAnimator.c cVar, ItemAnimator.c cVar2) {
        e(vVar);
        vVar.a(false);
        if (this.B.a(vVar, cVar, cVar2)) {
            p();
        }
    }

    private void a(v vVar, v vVar2, ItemAnimator.c cVar, ItemAnimator.c cVar2, boolean z, boolean z2) {
        vVar.a(false);
        if (z) {
            e(vVar);
        }
        if (vVar != vVar2) {
            if (z2) {
                e(vVar2);
            }
            vVar.h = vVar2;
            e(vVar);
            this.g.c(vVar);
            vVar2.a(false);
            vVar2.i = vVar;
        }
        if (this.B.a(vVar, vVar2, cVar, cVar2)) {
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        TraceCompat.beginSection("RV OnLayout");
        q();
        TraceCompat.endSection();
        this.v = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.W == 0 && !this.x) {
            super.requestLayout();
        } else {
            this.w = true;
        }
    }

    void r() {
        int c2 = this.i.c();
        for (int i2 = 0; i2 < c2; i2++) {
            ((h) ZeusTransformUtils.preCheckCast(this.i.d(i2).getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e = true;
        }
        this.g.j();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        int size = this.r.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ((f) ZeusTransformUtils.preCheckCast(this.r.get(i2), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(canvas, this, this.F);
        }
        EdgeEffect edgeEffect = this.ah;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.k ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.ah;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.ai;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.k) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.ai;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.aj;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.k ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.aj;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.ak;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.k) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.ak;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(save4);
        }
        if ((z || this.B == null || this.r.size() <= 0 || !this.B.b()) ? z : true) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.r.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((f) ZeusTransformUtils.preCheckCast(this.r.get(i2), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(canvas, this, this.F);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return ZeusTransformUtils.instanceOf(layoutParams, h.class) && this.p.a((h) ZeusTransformUtils.preCheckCast(layoutParams, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        g gVar = this.p;
        if (gVar == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + a());
        }
        return gVar.b();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g gVar = this.p;
        if (gVar == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + a());
        }
        return gVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), attributeSet2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        g gVar = this.p;
        if (gVar == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + a());
        }
        return gVar.a(layoutParams);
    }

    void s() {
        int c2 = this.i.c();
        for (int i2 = 0; i2 < c2; i2++) {
            v e2 = e(this.i.d(i2));
            if (!e2.c()) {
                e2.b();
            }
        }
    }

    void t() {
        int c2 = this.i.c();
        for (int i2 = 0; i2 < c2; i2++) {
            v e2 = e(this.i.d(i2));
            if (!e2.c()) {
                e2.a();
            }
        }
        this.g.i();
    }

    void f(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int c2 = this.i.c();
        if (i2 < i3) {
            i6 = -1;
            i5 = i2;
            i4 = i3;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i7 = 0; i7 < c2; i7++) {
            v e2 = e(this.i.d(i7));
            if (e2 != null && e2.c >= i5 && e2.c <= i4) {
                if (e2.c == i2) {
                    e2.a(i3 - i2, false);
                } else {
                    e2.a(i6, false);
                }
                this.F.f = true;
            }
        }
        this.g.a(i2, i3);
        requestLayout();
    }

    void g(int i2, int i3) {
        int c2 = this.i.c();
        for (int i4 = 0; i4 < c2; i4++) {
            v e2 = e(this.i.d(i4));
            if (e2 != null && !e2.c() && e2.c >= i2) {
                e2.a(i3, false);
                this.F.f = true;
            }
        }
        this.g.b(i2, i3);
        requestLayout();
    }

    void a(int i2, int i3, boolean z) {
        int i4 = i2 + i3;
        int c2 = this.i.c();
        for (int i5 = 0; i5 < c2; i5++) {
            v e2 = e(this.i.d(i5));
            if (e2 != null && !e2.c()) {
                if (e2.c >= i4) {
                    e2.a(-i3, z);
                    this.F.f = true;
                } else if (e2.c >= i2) {
                    e2.a(i2 - 1, -i3, z);
                    this.F.f = true;
                }
            }
        }
        this.g.a(i2, i3, z);
        requestLayout();
    }

    void a(int i2, int i3, Object obj) {
        int c2 = this.i.c();
        int i4 = i2 + i3;
        for (int i5 = 0; i5 < c2; i5++) {
            View d2 = this.i.d(i5);
            v e2 = e(d2);
            if (e2 != null && !e2.c() && e2.c >= i2 && e2.c < i4) {
                e2.b(2);
                e2.a(obj);
                ((h) ZeusTransformUtils.preCheckCast(d2.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e = true;
            }
        }
        this.g.c(i2, i3);
    }

    boolean b(v vVar) {
        ItemAnimator itemAnimator = this.B;
        return itemAnimator == null || itemAnimator.a(vVar, vVar.u());
    }

    void c(boolean z) {
        this.A = z | this.A;
        this.z = true;
        u();
    }

    void u() {
        int c2 = this.i.c();
        for (int i2 = 0; i2 < c2; i2++) {
            v e2 = e(this.i.d(i2));
            if (e2 != null && !e2.c()) {
                e2.b(6);
            }
        }
        r();
        this.g.h();
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.ay;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.ay = z;
    }

    public v b(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return e(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View c(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L4:
            if (r0 == 0) goto L1f
            if (r0 == r2) goto L1f
            java.lang.Class<android.view.View> r1 = android.view.View.class
            boolean r1 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r1)
            if (r1 == 0) goto L1f
            java.lang.Class<android.view.View> r3 = android.view.View.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L4
        L1f:
            if (r0 != r2) goto L22
            goto L23
        L22:
            r3 = 0
        L23:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c(android.view.View):android.view.View");
    }

    public v d(View view) {
        View c2 = c(view);
        if (c2 == null) {
            return null;
        }
        return b(c2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static v e(View view) {
        if (view == null) {
            return null;
        }
        return ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c;
    }

    public int f(View view) {
        v e2 = e(view);
        if (e2 != null) {
            return e2.e();
        }
        return -1;
    }

    public int g(View view) {
        v e2 = e(view);
        if (e2 != null) {
            return e2.d();
        }
        return -1;
    }

    public v d(int i2) {
        v vVar = null;
        if (this.z) {
            return null;
        }
        int c2 = this.i.c();
        for (int i3 = 0; i3 < c2; i3++) {
            v e2 = e(this.i.d(i3));
            if (e2 != null && !e2.q() && d(e2) == i2) {
                if (!this.i.c(e2.a)) {
                    return e2;
                }
                vVar = e2;
            }
        }
        return vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.v a(int r6, boolean r7) {
        /*
            r5 = this;
            com.bytedance.android.livesdk.widget.recyclerview.d r0 = r5.i
            int r0 = r0.c()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            com.bytedance.android.livesdk.widget.recyclerview.d r3 = r5.i
            android.view.View r3 = r3.d(r2)
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$v r3 = e(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.q()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.c
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.d()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            com.bytedance.android.livesdk.widget.recyclerview.d r1 = r5.i
            android.view.View r4 = r3.a
            boolean r1 = r1.c(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.a(int, boolean):com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$v");
    }

    public v a(long j2) {
        a aVar = this.o;
        v vVar = null;
        if (aVar != null && aVar.c()) {
            int c2 = this.i.c();
            for (int i2 = 0; i2 < c2; i2++) {
                v e2 = e(this.i.d(i2));
                if (e2 != null && !e2.q() && e2.g() == j2) {
                    if (!this.i.c(e2.a)) {
                        return e2;
                    }
                    vVar = e2;
                }
            }
        }
        return vVar;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public void e(int i2) {
        int b2 = this.i.b();
        for (int i3 = 0; i3 < b2; i3++) {
            this.i.b(i3).offsetTopAndBottom(i2);
        }
    }

    public void f(int i2) {
        int b2 = this.i.b();
        for (int i3 = 0; i3 < b2; i3++) {
            this.i.b(i3).offsetLeftAndRight(i2);
        }
    }

    static void a(View view, Rect rect) {
        h hVar = (h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Rect rect2 = hVar.d;
        rect.set((view.getLeft() - rect2.left) - hVar.leftMargin, (view.getTop() - rect2.top) - hVar.topMargin, view.getRight() + rect2.right + hVar.rightMargin, view.getBottom() + rect2.bottom + hVar.bottomMargin);
    }

    Rect j(View view) {
        h hVar = (h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!hVar.e) {
            return hVar.d;
        }
        if (this.F.a() && (hVar.e() || hVar.c())) {
            return hVar.d;
        }
        Rect rect = hVar.d;
        rect.set(0, 0, 0, 0);
        int size = this.r.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.m.set(0, 0, 0, 0);
            ((f) ZeusTransformUtils.preCheckCast(this.r.get(i2), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.m, view, this, this.F);
            rect.left += this.m.left;
            rect.top += this.m.top;
            rect.right += this.m.right;
            rect.bottom += this.m.bottom;
        }
        hVar.e = false;
        return rect;
    }

    void i(int i2, int i3) {
        this.af++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX, scrollY);
        h(i2, i3);
        l lVar = this.az;
        if (lVar != null) {
            lVar.a(this, i2, i3);
        }
        List<l> list = this.aA;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((l) ZeusTransformUtils.preCheckCast(this.aA.get(size), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this, i2, i3);
            }
        }
        this.af--;
    }

    void h(int i2) {
        g gVar = this.p;
        if (gVar != null) {
            gVar.l(i2);
        }
        g(i2);
        l lVar = this.az;
        if (lVar != null) {
            lVar.a(this, i2);
        }
        List<l> list = this.aA;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((l) ZeusTransformUtils.preCheckCast(this.aA.get(size), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this, i2);
            }
        }
    }

    public boolean v() {
        return !this.v || this.z || this.h.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class u implements Runnable {
        OverScroller a;
        private int d;
        private int e;
        Interpolator b = LiveOuterRecyclerView.N;
        private boolean f = false;
        private boolean g = false;

        u() {
            this.a = new OverScroller((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveOuterRecyclerView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LiveOuterRecyclerView.N);
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x00f1, code lost:
        
            if (r8 > 0) goto L50;
         */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00fd  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0104 A[ADDED_TO_REGION] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 430
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.u.run():void");
        }

        private void c() {
            this.g = false;
            this.f = true;
        }

        private void d() {
            this.f = false;
            if (this.g) {
                a();
            }
        }

        void a() {
            if (this.f) {
                this.g = true;
            } else {
                LiveOuterRecyclerView.this.removeCallbacks(this);
                ViewCompat.postOnAnimation(LiveOuterRecyclerView.this, this);
            }
        }

        public void a(int i, int i2) {
            LiveOuterRecyclerView.this.setScrollState(2);
            this.e = 0;
            this.d = 0;
            this.a.fling(0, 0, i, i2, Integer.MIN_VALUE, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, Integer.MIN_VALUE, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
            a();
        }

        public void b(int i, int i2) {
            a(i, i2, 0, 0);
        }

        public void a(int i, int i2, int i3, int i4) {
            a(i, i2, b(i, i2, i3, i4));
        }

        private float a(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        private int b(int i, int i2, int i3, int i4) {
            int i5;
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            int sqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int sqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            LiveOuterRecyclerView liveOuterRecyclerView = LiveOuterRecyclerView.this;
            int width = z ? liveOuterRecyclerView.getWidth() : liveOuterRecyclerView.getHeight();
            int i6 = width / 2;
            float f = width;
            float f2 = i6;
            float a = f2 + (a(Math.min(1.0f, (sqrt2 * 1.0f) / f)) * f2);
            if (sqrt > 0) {
                i5 = Math.round(Math.abs(a / sqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    abs = abs2;
                }
                i5 = (int) (((abs / f) + 1.0f) * 300.0f);
            }
            return Math.min(i5, 2000);
        }

        public void a(int i, int i2, int i3) {
            a(i, i2, i3, LiveOuterRecyclerView.N);
        }

        public void a(int i, int i2, Interpolator interpolator) {
            Interpolator interpolator2 = (Interpolator) ZeusTransformUtils.wrapperContextForParams(interpolator, Interpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int b = b(i, i2, 0, 0);
            if (interpolator2 == null) {
                interpolator2 = LiveOuterRecyclerView.N;
            }
            a(i, i2, b, interpolator2);
        }

        public void a(int i, int i2, int i3, Interpolator interpolator) {
            Interpolator interpolator2 = (Interpolator) ZeusTransformUtils.wrapperContextForParams(interpolator, Interpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (this.b != interpolator2) {
                this.b = interpolator2;
                this.a = new OverScroller((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveOuterRecyclerView.this.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), interpolator2);
            }
            LiveOuterRecyclerView.this.setScrollState(2);
            this.e = 0;
            this.d = 0;
            this.a.startScroll(0, 0, i, i2, i3);
            if (Build.VERSION.SDK_INT < 23) {
                this.a.computeScrollOffset();
            }
            a();
        }

        public void b() {
            LiveOuterRecyclerView.this.removeCallbacks(this);
            this.a.abortAnimation();
        }
    }

    void w() {
        int b2 = this.i.b();
        for (int i2 = 0; i2 < b2; i2++) {
            View b3 = this.i.b(i2);
            v b4 = b(b3);
            if (b4 != null && b4.i != null) {
                View view = b4.i.a;
                int left = b3.getLeft();
                int top = b3.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class p extends c {
        p() {
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public void a() {
            LiveOuterRecyclerView.this.a((String) null);
            LiveOuterRecyclerView.this.F.f = true;
            LiveOuterRecyclerView.this.c(true);
            if (LiveOuterRecyclerView.this.h.d()) {
                return;
            }
            LiveOuterRecyclerView.this.requestLayout();
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public void a(int i, int i2, Object obj) {
            LiveOuterRecyclerView.this.a((String) null);
            if (LiveOuterRecyclerView.this.h.a(i, i2, obj)) {
                b();
            }
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public void b(int i, int i2) {
            LiveOuterRecyclerView.this.a((String) null);
            if (LiveOuterRecyclerView.this.h.b(i, i2)) {
                b();
            }
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public void c(int i, int i2) {
            LiveOuterRecyclerView.this.a((String) null);
            if (LiveOuterRecyclerView.this.h.c(i, i2)) {
                b();
            }
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public void a(int i, int i2, int i3) {
            LiveOuterRecyclerView.this.a((String) null);
            if (LiveOuterRecyclerView.this.h.a(i, i2, i3)) {
                b();
            }
        }

        void b() {
            if (LiveOuterRecyclerView.e && LiveOuterRecyclerView.this.t && LiveOuterRecyclerView.this.s) {
                LiveOuterRecyclerView liveOuterRecyclerView = LiveOuterRecyclerView.this;
                ViewCompat.postOnAnimation(liveOuterRecyclerView, liveOuterRecyclerView.l);
            } else {
                LiveOuterRecyclerView.this.y = true;
                LiveOuterRecyclerView.this.requestLayout();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class EdgeEffectFactory {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public @interface EdgeDirection {
        }

        public EdgeEffect a(LiveOuterRecyclerView liveOuterRecyclerView, int i) {
            return new EdgeEffect((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveOuterRecyclerView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class m {
        SparseArray<a> a = new SparseArray<>();
        private int b = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static class a {
            final ArrayList<v> a = new ArrayList<>();
            int b = 5;
            long c = 0;
            long d = 0;

            a() {
            }
        }

        public void a() {
            for (int i = 0; i < this.a.size(); i++) {
                ((a) ZeusTransformUtils.preCheckCast(this.a.valueAt(i), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a.clear();
            }
        }

        public v a(int i) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(i), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar == null || aVar.a.isEmpty()) {
                return null;
            }
            return (v) ZeusTransformUtils.preCheckCast(aVar.a.remove(r3.size() - 1), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public void a(v vVar) {
            int h = vVar.h();
            ArrayList<v> arrayList = b(h).a;
            if (((a) ZeusTransformUtils.preCheckCast(this.a.get(h), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b <= arrayList.size()) {
                return;
            }
            vVar.v();
            arrayList.add(vVar);
        }

        long a(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        void a(int i, long j) {
            a b = b(i);
            b.c = a(b.c, j);
        }

        void b(int i, long j) {
            a b = b(i);
            b.d = a(b.d, j);
        }

        boolean a(int i, long j, long j2) {
            long j3 = b(i).c;
            return j3 == 0 || j + j3 < j2;
        }

        boolean b(int i, long j, long j2) {
            long j3 = b(i).d;
            return j3 == 0 || j + j3 < j2;
        }

        void b() {
            this.b++;
        }

        void c() {
            this.b--;
        }

        void a(a aVar, a aVar2, boolean z) {
            if (aVar != null) {
                c();
            }
            if (!z && this.b == 0) {
                a();
            }
            if (aVar2 != null) {
                b();
            }
        }

        private a b(int i) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(i), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.a.put(i, aVar2);
            return aVar2;
        }
    }

    static LiveOuterRecyclerView k(View view) {
        if (!ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(view, LiveOuterRecyclerView.class)) {
            return (LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(view, LiveOuterRecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            LiveOuterRecyclerView k2 = k(viewGroup.getChildAt(i2));
            if (k2 != null) {
                return k2;
            }
        }
        return null;
    }

    static void c(v vVar) {
        if (vVar.b != null) {
            View view = (View) ZeusTransformUtils.preCheckCast(vVar.b.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            while (view != null) {
                if (view == vVar.a) {
                    return;
                }
                ViewParent parent = view.getParent();
                view = ZeusTransformUtils.instanceOf(parent, View.class) ? (View) ZeusTransformUtils.preCheckCast(parent, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            }
            vVar.b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getNanoTime() {
        if (f) {
            return System.nanoTime();
        }
        return 0L;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class n {
        final ArrayList<v> a;
        ArrayList<v> b;
        final ArrayList<v> c;
        int d;
        m e;
        private final List<v> g;
        private int h;
        private t i;

        public n() {
            ArrayList<v> arrayList = new ArrayList<>();
            this.a = arrayList;
            this.b = null;
            this.c = new ArrayList<>();
            this.g = Collections.unmodifiableList(arrayList);
            this.h = 2;
            this.d = 2;
        }

        public void a() {
            this.a.clear();
            d();
        }

        public void a(int i) {
            this.h = i;
            b();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            this.d = this.h + (LiveOuterRecyclerView.this.p != null ? LiveOuterRecyclerView.this.p.x : 0);
            for (int size = this.c.size() - 1; size >= 0 && this.c.size() > this.d; size--) {
                d(size);
            }
        }

        public List<v> c() {
            return this.g;
        }

        boolean a(v vVar) {
            if (vVar.q()) {
                return LiveOuterRecyclerView.this.F.a();
            }
            if (vVar.c < 0 || vVar.c >= LiveOuterRecyclerView.this.o.b()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + vVar + LiveOuterRecyclerView.this.a());
            }
            if (LiveOuterRecyclerView.this.F.a() || LiveOuterRecyclerView.this.o.a(vVar.c) == vVar.h()) {
                return !LiveOuterRecyclerView.this.o.c() || vVar.g() == LiveOuterRecyclerView.this.o.b(vVar.c);
            }
            return false;
        }

        private boolean a(v vVar, int i, int i2, long j) {
            vVar.p = LiveOuterRecyclerView.this;
            int h = vVar.h();
            long nanoTime = LiveOuterRecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.e.b(h, nanoTime, j)) {
                return false;
            }
            LiveOuterRecyclerView.this.o.b((a) vVar, i);
            this.e.b(vVar.h(), LiveOuterRecyclerView.this.getNanoTime() - nanoTime);
            e(vVar);
            if (!LiveOuterRecyclerView.this.F.a()) {
                return true;
            }
            vVar.g = i2;
            return true;
        }

        public int b(int i) {
            if (i >= 0 && i < LiveOuterRecyclerView.this.F.d()) {
                return !LiveOuterRecyclerView.this.F.a() ? i : LiveOuterRecyclerView.this.h.b(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + LiveOuterRecyclerView.this.F.d() + LiveOuterRecyclerView.this.a());
        }

        public View c(int i) {
            return a(i, false);
        }

        View a(int i, boolean z) {
            return a(i, z, Long.MAX_VALUE).a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0187  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x01a4  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01c9  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0204  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0240 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0218  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x01d8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.v a(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 639
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.n.a(int, boolean, long):com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$v");
        }

        private void e(v vVar) {
            if (LiveOuterRecyclerView.this.n()) {
                View view = vVar.a;
                if (ViewCompat.getImportantForAccessibility(view) == 0) {
                    ViewCompat.setImportantForAccessibility(view, 1);
                }
                if (ViewCompat.hasAccessibilityDelegate(view)) {
                    return;
                }
                vVar.b(16384);
                ViewCompat.setAccessibilityDelegate(view, LiveOuterRecyclerView.this.J.b());
            }
        }

        private void f(v vVar) {
            if (ZeusTransformUtils.instanceOf(vVar.a, ViewGroup.class)) {
                a((ViewGroup) ZeusTransformUtils.preCheckCast(vVar.a, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
            }
        }

        private void a(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (ZeusTransformUtils.instanceOf(childAt, ViewGroup.class)) {
                    a((ViewGroup) ZeusTransformUtils.preCheckCast(childAt, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        public void a(View view) {
            v e = LiveOuterRecyclerView.e(view);
            if (e.r()) {
                LiveOuterRecyclerView.this.removeDetachedView(view, false);
            }
            if (e.i()) {
                e.j();
            } else if (e.k()) {
                e.l();
            }
            b(e);
        }

        void d() {
            for (int size = this.c.size() - 1; size >= 0; size--) {
                d(size);
            }
            this.c.clear();
            if (LiveOuterRecyclerView.f) {
                LiveOuterRecyclerView.this.E.a();
            }
        }

        void d(int i) {
            a((v) ZeusTransformUtils.preCheckCast(this.c.get(i), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
            this.c.remove(i);
        }

        void b(v vVar) {
            boolean z;
            boolean z2 = true;
            if (vVar.i() || vVar.a.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(vVar.i());
                sb.append(" isAttached:");
                sb.append(vVar.a.getParent() != null);
                sb.append(LiveOuterRecyclerView.this.a());
                throw new IllegalArgumentException(sb.toString());
            }
            if (vVar.r()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + vVar + LiveOuterRecyclerView.this.a());
            }
            if (vVar.c()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + LiveOuterRecyclerView.this.a());
            }
            boolean y = vVar.y();
            if ((LiveOuterRecyclerView.this.o != null && y && LiveOuterRecyclerView.this.o.b((a) vVar)) || vVar.w()) {
                if (this.d <= 0 || vVar.a(526)) {
                    z = false;
                } else {
                    int size = this.c.size();
                    if (size >= this.d && size > 0) {
                        d(0);
                        size--;
                    }
                    if (LiveOuterRecyclerView.f && size > 0 && !LiveOuterRecyclerView.this.E.a(vVar.c)) {
                        int i = size - 1;
                        while (i >= 0) {
                            if (!LiveOuterRecyclerView.this.E.a(((v) ZeusTransformUtils.preCheckCast(this.c.get(i), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c)) {
                                break;
                            } else {
                                i--;
                            }
                        }
                        size = i + 1;
                    }
                    this.c.add(size, vVar);
                    z = true;
                }
                if (!z) {
                    a(vVar, true);
                    r1 = z;
                    LiveOuterRecyclerView.this.j.g(vVar);
                    if (r1 && !z2 && y) {
                        vVar.p = null;
                        return;
                    }
                    return;
                }
                r1 = z;
            }
            z2 = false;
            LiveOuterRecyclerView.this.j.g(vVar);
            if (r1) {
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(v vVar, boolean z) {
            LiveOuterRecyclerView.c(vVar);
            if (vVar.a(16384)) {
                vVar.a(0, 16384);
                ViewCompat.setAccessibilityDelegate(vVar.a, (AccessibilityDelegateCompat) null);
            }
            if (z) {
                d(vVar);
            }
            vVar.p = null;
            g().a(vVar);
        }

        void b(View view) {
            v e = LiveOuterRecyclerView.e(view);
            e.m = null;
            e.n = false;
            e.l();
            b(e);
        }

        void c(View view) {
            v e = LiveOuterRecyclerView.e(view);
            if (e.a(12) || !e.z() || LiveOuterRecyclerView.this.b(e)) {
                if (e.n() && !e.q() && !LiveOuterRecyclerView.this.o.c()) {
                    throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + LiveOuterRecyclerView.this.a());
                }
                e.a(this, false);
                this.a.add(e);
                return;
            }
            if (this.b == null) {
                this.b = new ArrayList<>();
            }
            e.a(this, true);
            this.b.add(e);
        }

        void c(v vVar) {
            if (vVar.n) {
                this.b.remove(vVar);
            } else {
                this.a.remove(vVar);
            }
            vVar.m = null;
            vVar.n = false;
            vVar.l();
        }

        int e() {
            return this.a.size();
        }

        View e(int i) {
            return ((v) ZeusTransformUtils.preCheckCast(this.a.get(i), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
        }

        void f() {
            this.a.clear();
            ArrayList<v> arrayList = this.b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        v f(int i) {
            int size;
            int b;
            ArrayList<v> arrayList = this.b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    v vVar = (v) ZeusTransformUtils.preCheckCast(this.b.get(i2), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!vVar.k() && vVar.d() == i) {
                        vVar.b(32);
                        return vVar;
                    }
                }
                if (LiveOuterRecyclerView.this.o.c() && (b = LiveOuterRecyclerView.this.h.b(i)) > 0 && b < LiveOuterRecyclerView.this.o.b()) {
                    long b2 = LiveOuterRecyclerView.this.o.b(b);
                    for (int i3 = 0; i3 < size; i3++) {
                        v vVar2 = (v) ZeusTransformUtils.preCheckCast(this.b.get(i3), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (!vVar2.k() && vVar2.g() == b2) {
                            vVar2.b(32);
                            return vVar2;
                        }
                    }
                }
            }
            return null;
        }

        v b(int i, boolean z) {
            View c;
            int size = this.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                v vVar = (v) ZeusTransformUtils.preCheckCast(this.a.get(i2), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!vVar.k() && vVar.d() == i && !vVar.n() && (LiveOuterRecyclerView.this.F.g || !vVar.q())) {
                    vVar.b(32);
                    return vVar;
                }
            }
            if (!z && (c = LiveOuterRecyclerView.this.i.c(i)) != null) {
                v e = LiveOuterRecyclerView.e(c);
                LiveOuterRecyclerView.this.i.e(c);
                int b = LiveOuterRecyclerView.this.i.b(c);
                if (b == -1) {
                    throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + e + LiveOuterRecyclerView.this.a());
                }
                LiveOuterRecyclerView.this.i.e(b);
                c(c);
                e.b(8224);
                return e;
            }
            int size2 = this.c.size();
            for (int i3 = 0; i3 < size2; i3++) {
                v vVar2 = (v) ZeusTransformUtils.preCheckCast(this.c.get(i3), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!vVar2.n() && vVar2.d() == i) {
                    if (!z) {
                        this.c.remove(i3);
                    }
                    return vVar2;
                }
            }
            return null;
        }

        v a(long j, int i, boolean z) {
            int size = this.a.size();
            while (true) {
                size--;
                if (size >= 0) {
                    v vVar = (v) ZeusTransformUtils.preCheckCast(this.a.get(size), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (vVar.g() == j && !vVar.k()) {
                        if (i == vVar.h()) {
                            vVar.b(32);
                            if (vVar.q() && !LiveOuterRecyclerView.this.F.a()) {
                                vVar.a(2, 14);
                            }
                            return vVar;
                        }
                        if (!z) {
                            this.a.remove(size);
                            LiveOuterRecyclerView.this.removeDetachedView(vVar.a, false);
                            b(vVar.a);
                        }
                    }
                } else {
                    int size2 = this.c.size();
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            return null;
                        }
                        v vVar2 = (v) ZeusTransformUtils.preCheckCast(this.c.get(size2), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (vVar2.g() == j) {
                            if (i == vVar2.h()) {
                                if (!z) {
                                    this.c.remove(size2);
                                }
                                return vVar2;
                            }
                            if (!z) {
                                d(size2);
                                return null;
                            }
                        }
                    }
                }
            }
        }

        void d(v vVar) {
            if (LiveOuterRecyclerView.this.q != null) {
                LiveOuterRecyclerView.this.q.a(vVar);
            }
            if (LiveOuterRecyclerView.this.o != null) {
                LiveOuterRecyclerView.this.o.a((a) vVar);
            }
            if (LiveOuterRecyclerView.this.F != null) {
                LiveOuterRecyclerView.this.j.g(vVar);
            }
        }

        void a(a aVar, a aVar2, boolean z) {
            a();
            g().a(aVar, aVar2, z);
        }

        void a(int i, int i2) {
            int i3;
            int i4;
            int i5;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.c.size();
            for (int i6 = 0; i6 < size; i6++) {
                v vVar = (v) ZeusTransformUtils.preCheckCast(this.c.get(i6), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (vVar != null && vVar.c >= i5 && vVar.c <= i4) {
                    if (vVar.c == i) {
                        vVar.a(i2 - i, false);
                    } else {
                        vVar.a(i3, false);
                    }
                }
            }
        }

        void b(int i, int i2) {
            int size = this.c.size();
            for (int i3 = 0; i3 < size; i3++) {
                v vVar = (v) ZeusTransformUtils.preCheckCast(this.c.get(i3), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (vVar != null && vVar.c >= i) {
                    vVar.a(i2, true);
                }
            }
        }

        void a(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                v vVar = (v) ZeusTransformUtils.preCheckCast(this.c.get(size), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (vVar != null) {
                    if (vVar.c >= i3) {
                        vVar.a(-i2, z);
                    } else if (vVar.c >= i) {
                        vVar.b(8);
                        d(size);
                    }
                }
            }
        }

        void a(t tVar) {
            this.i = tVar;
        }

        void a(m mVar) {
            m mVar2 = this.e;
            if (mVar2 != null) {
                mVar2.c();
            }
            this.e = mVar;
            if (mVar == null || LiveOuterRecyclerView.this.getAdapter() == null) {
                return;
            }
            this.e.b();
        }

        m g() {
            if (this.e == null) {
                this.e = new m();
            }
            return this.e;
        }

        void c(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                v vVar = (v) ZeusTransformUtils.preCheckCast(this.c.get(size), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (vVar != null && (i3 = vVar.c) >= i && i3 < i4) {
                    vVar.b(2);
                    d(size);
                }
            }
        }

        void h() {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                v vVar = (v) ZeusTransformUtils.preCheckCast(this.c.get(i), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (vVar != null) {
                    vVar.b(6);
                    vVar.a((Object) null);
                }
            }
            if (LiveOuterRecyclerView.this.o == null || !LiveOuterRecyclerView.this.o.c()) {
                d();
            }
        }

        void i() {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                ((v) ZeusTransformUtils.preCheckCast(this.c.get(i), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
            int size2 = this.a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((v) ZeusTransformUtils.preCheckCast(this.a.get(i2), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
            ArrayList<v> arrayList = this.b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((v) ZeusTransformUtils.preCheckCast(this.b.get(i3), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
                }
            }
        }

        void j() {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                h hVar = (h) ZeusTransformUtils.preCheckCast(((v) ZeusTransformUtils.preCheckCast(this.c.get(i), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (hVar != null) {
                    hVar.e = true;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a<VH extends v> {
        private final b a = new b();
        private boolean b = false;

        public int a(int i) {
            return 0;
        }

        public void a(VH vh) {
        }

        public abstract void a(VH vh, int i);

        public void a(LiveOuterRecyclerView liveOuterRecyclerView) {
        }

        public abstract int b();

        public long b(int i) {
            return -1L;
        }

        public abstract VH b(ViewGroup viewGroup, int i);

        public void b(LiveOuterRecyclerView liveOuterRecyclerView) {
        }

        public boolean b(VH vh) {
            return false;
        }

        public void c(VH vh) {
        }

        public void d(VH vh) {
        }

        public void a(VH vh, int i, List<Object> list) {
            a((a<VH>) vh, i);
        }

        public final VH c(ViewGroup viewGroup, int i) {
            try {
                TraceCompat.beginSection("RV CreateView");
                VH b = b(viewGroup, i);
                if (b.a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                b.f = i;
                return b;
            } finally {
                TraceCompat.endSection();
            }
        }

        public final void b(VH vh, int i) {
            vh.c = i;
            if (c()) {
                vh.e = b(i);
            }
            vh.a(1, 519);
            TraceCompat.beginSection("RV OnBindView");
            a((a<VH>) vh, i, vh.u());
            vh.t();
            ViewGroup.LayoutParams layoutParams = vh.a.getLayoutParams();
            if (ZeusTransformUtils.instanceOf(layoutParams, h.class)) {
                ((h) ZeusTransformUtils.preCheckCast(layoutParams, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e = true;
            }
            TraceCompat.endSection();
        }

        public final boolean c() {
            return this.b;
        }

        public void a(c cVar) {
            this.a.registerObserver(cVar);
        }

        public void b(c cVar) {
            this.a.unregisterObserver(cVar);
        }

        public final void d() {
            this.a.a();
        }

        public final void c(int i) {
            this.a.a(i, 1);
        }

        public final void a(int i, int i2, Object obj) {
            this.a.a(i, i2, obj);
        }

        public final void a(int i, int i2) {
            this.a.d(i, i2);
        }

        public final void b(int i, int i2) {
            this.a.b(i, i2);
        }

        public final void d(int i) {
            this.a.c(i, 1);
        }

        public final void c(int i, int i2) {
            this.a.c(i, i2);
        }
    }

    void l(View view) {
        v e2 = e(view);
        i(view);
        a aVar = this.o;
        if (aVar != null && e2 != null) {
            aVar.d((a) e2);
        }
        List<i> list = this.ad;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((i) ZeusTransformUtils.preCheckCast(this.ad.get(size), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(view);
            }
        }
    }

    void m(View view) {
        v e2 = e(view);
        h(view);
        a aVar = this.o;
        if (aVar != null && e2 != null) {
            aVar.c((a) e2);
        }
        List<i> list = this.ad;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((i) ZeusTransformUtils.preCheckCast(this.ad.get(size), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(view);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class g {
        private final ViewBoundsCheck.b a;
        private final ViewBoundsCheck.b b;
        private boolean c;
        private boolean d;
        private int e;
        private int f;
        private int g;
        private int h;
        com.bytedance.android.livesdk.widget.recyclerview.d p;
        LiveOuterRecyclerView q;
        ViewBoundsCheck r;
        ViewBoundsCheck s;
        r t;
        boolean u;
        boolean v;
        boolean w;
        int x;
        boolean y;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface a {
            void b(int i, int i2);
        }

        public int a(int i, n nVar, s sVar) {
            return 0;
        }

        public View a(View view, int i, n nVar, s sVar) {
            return null;
        }

        public void a(int i, int i2, s sVar, a aVar) {
        }

        public void a(int i, a aVar) {
        }

        public void a(Parcelable parcelable) {
        }

        public void a(a aVar, a aVar2) {
        }

        public void a(s sVar) {
        }

        public void a(LiveOuterRecyclerView liveOuterRecyclerView) {
        }

        public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2) {
        }

        public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2, int i3) {
        }

        public boolean a() {
            return false;
        }

        public boolean a(h hVar) {
            return hVar != null;
        }

        public boolean a(n nVar, s sVar, View view, int i, Bundle bundle) {
            return false;
        }

        public boolean a(LiveOuterRecyclerView liveOuterRecyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        public int b(int i, n nVar, s sVar) {
            return 0;
        }

        public abstract h b();

        public void b(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2) {
        }

        public int c(s sVar) {
            return 0;
        }

        public void c(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2) {
        }

        public int d(n nVar, s sVar) {
            return 0;
        }

        public int d(s sVar) {
            return 0;
        }

        public View d(View view, int i) {
            return null;
        }

        public void d(LiveOuterRecyclerView liveOuterRecyclerView) {
        }

        public boolean d() {
            return false;
        }

        public int e(s sVar) {
            return 0;
        }

        public void e(int i) {
        }

        @Deprecated
        public void e(LiveOuterRecyclerView liveOuterRecyclerView) {
        }

        public boolean e(n nVar, s sVar) {
            return false;
        }

        public int f(s sVar) {
            return 0;
        }

        public Parcelable f() {
            return null;
        }

        public int g(s sVar) {
            return 0;
        }

        public boolean g() {
            return false;
        }

        public int h(s sVar) {
            return 0;
        }

        public void l(int i) {
        }

        boolean m() {
            return false;
        }

        public int u() {
            return -1;
        }

        public g() {
            ViewBoundsCheck.b bVar = new ViewBoundsCheck.b() { // from class: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g.1
                @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck.b
                public View a(int i) {
                    return g.this.i(i);
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck.b
                public int a() {
                    return g.this.A();
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck.b
                public int b() {
                    return g.this.y() - g.this.C();
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck.b
                public int a(View view) {
                    return g.this.h(view) - ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).leftMargin;
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck.b
                public int b(View view) {
                    return g.this.j(view) + ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).rightMargin;
                }
            };
            this.a = bVar;
            ViewBoundsCheck.b bVar2 = new ViewBoundsCheck.b() { // from class: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g.2
                @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck.b
                public View a(int i) {
                    return g.this.i(i);
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck.b
                public int a() {
                    return g.this.B();
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck.b
                public int b() {
                    return g.this.z() - g.this.D();
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck.b
                public int a(View view) {
                    return g.this.i(view) - ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).topMargin;
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewBoundsCheck.b
                public int b(View view) {
                    return g.this.k(view) + ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).bottomMargin;
                }
            };
            this.b = bVar2;
            this.r = new ViewBoundsCheck(bVar);
            this.s = new ViewBoundsCheck(bVar2);
            this.u = false;
            this.v = false;
            this.w = false;
            this.c = true;
            this.d = true;
        }

        void b(LiveOuterRecyclerView liveOuterRecyclerView) {
            if (liveOuterRecyclerView == null) {
                this.q = null;
                this.p = null;
                this.g = 0;
                this.h = 0;
            } else {
                this.q = liveOuterRecyclerView;
                this.p = liveOuterRecyclerView.i;
                this.g = liveOuterRecyclerView.getWidth();
                this.h = liveOuterRecyclerView.getHeight();
            }
            this.e = 1073741824;
            this.f = 1073741824;
        }

        void c(int i, int i2) {
            this.g = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.e = mode;
            if (mode == 0 && !LiveOuterRecyclerView.d) {
                this.g = 0;
            }
            this.h = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f = mode2;
            if (mode2 != 0 || LiveOuterRecyclerView.d) {
                return;
            }
            this.h = 0;
        }

        void d(int i, int i2) {
            int v = v();
            if (v == 0) {
                this.q.e(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            int i6 = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            for (int i7 = 0; i7 < v; i7++) {
                View i8 = i(i7);
                Rect rect = this.q.m;
                a(i8, rect);
                if (rect.left < i5) {
                    i5 = rect.left;
                }
                if (rect.right > i3) {
                    i3 = rect.right;
                }
                if (rect.top < i6) {
                    i6 = rect.top;
                }
                if (rect.bottom > i4) {
                    i4 = rect.bottom;
                }
            }
            this.q.m.set(i5, i6, i3, i4);
            a(this.q.m, i, i2);
        }

        public void a(Rect rect, int i, int i2) {
            f(a(i, rect.width() + A() + C(), G()), a(i2, rect.height() + B() + D(), H()));
        }

        public void p() {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView != null) {
                liveOuterRecyclerView.requestLayout();
            }
        }

        public static int a(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        public void a(String str) {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView != null) {
                liveOuterRecyclerView.a(str);
            }
        }

        public boolean e() {
            return this.w;
        }

        public final boolean q() {
            return this.d;
        }

        void c(LiveOuterRecyclerView liveOuterRecyclerView) {
            this.v = true;
            d(liveOuterRecyclerView);
        }

        void b(LiveOuterRecyclerView liveOuterRecyclerView, n nVar) {
            this.v = false;
            a(liveOuterRecyclerView, nVar);
        }

        public void a(LiveOuterRecyclerView liveOuterRecyclerView, n nVar) {
            e(liveOuterRecyclerView);
        }

        public boolean r() {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            return liveOuterRecyclerView != null && liveOuterRecyclerView.k;
        }

        public void a(n nVar, s sVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public h a(ViewGroup.LayoutParams layoutParams) {
            if (ZeusTransformUtils.instanceOf(layoutParams, h.class)) {
                return new h((h) ZeusTransformUtils.preCheckCast(layoutParams, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
                return new h((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return new h(layoutParams);
        }

        public h a(Context context, AttributeSet attributeSet) {
            return new h((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(LiveOuterRecyclerView liveOuterRecyclerView, s sVar, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void a(r rVar) {
            r rVar2 = this.t;
            if (rVar2 != null && rVar != rVar2 && rVar2.h()) {
                this.t.f();
            }
            this.t = rVar;
            rVar.a(this.q, this);
        }

        public boolean s() {
            r rVar = this.t;
            return rVar != null && rVar.h();
        }

        public int t() {
            return ViewCompat.getLayoutDirection(this.q);
        }

        public void a(View view) {
            a(view, -1);
        }

        public void a(View view, int i) {
            a(view, i, true);
        }

        public void b(View view) {
            b(view, -1);
        }

        public void b(View view, int i) {
            a(view, i, false);
        }

        private void a(View view, int i, boolean z) {
            v e = LiveOuterRecyclerView.e(view);
            if (z || e.q()) {
                this.q.j.e(e);
            } else {
                this.q.j.f(e);
            }
            h hVar = (h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (e.k() || e.i()) {
                if (e.i()) {
                    e.j();
                } else {
                    e.l();
                }
                this.p.a(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.q) {
                int b = this.p.b(view);
                if (i == -1) {
                    i = this.p.b();
                }
                if (b == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.q.indexOfChild(view) + this.q.a());
                }
                if (b != i) {
                    this.q.p.e(b, i);
                }
            } else {
                this.p.a(view, i, false);
                hVar.e = true;
                r rVar = this.t;
                if (rVar != null && rVar.h()) {
                    this.t.b(view);
                }
            }
            if (hVar.f) {
                e.a.invalidate();
                hVar.f = false;
            }
        }

        public void c(View view) {
            this.p.a(view);
        }

        public void g(int i) {
            if (i(i) != null) {
                this.p.a(i);
            }
        }

        public int d(View view) {
            return ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f();
        }

        public View e(View view) {
            View c;
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView == null || (c = liveOuterRecyclerView.c(view)) == null || this.p.c(c)) {
                return null;
            }
            return c;
        }

        public View c(int i) {
            int v = v();
            for (int i2 = 0; i2 < v; i2++) {
                View i3 = i(i2);
                v e = LiveOuterRecyclerView.e(i3);
                if (e != null && e.d() == i && !e.c() && (this.q.F.a() || !e.q())) {
                    return i3;
                }
            }
            return null;
        }

        public void h(int i) {
            a(i, i(i));
        }

        private void a(int i, View view) {
            this.p.e(i);
        }

        public void a(View view, int i, h hVar) {
            v e = LiveOuterRecyclerView.e(view);
            if (e.q()) {
                this.q.j.e(e);
            } else {
                this.q.j.f(e);
            }
            this.p.a(view, i, hVar, e.q());
        }

        public void c(View view, int i) {
            a(view, i, (h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void e(int i, int i2) {
            View i3 = i(i);
            if (i3 == null) {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.q.toString());
            }
            h(i);
            c(i3, i2);
        }

        public void a(View view, n nVar) {
            c(view);
            nVar.a(view);
        }

        public void a(int i, n nVar) {
            View i2 = i(i);
            g(i);
            nVar.a(i2);
        }

        public int v() {
            com.bytedance.android.livesdk.widget.recyclerview.d dVar = this.p;
            if (dVar != null) {
                return dVar.b();
            }
            return 0;
        }

        public View i(int i) {
            com.bytedance.android.livesdk.widget.recyclerview.d dVar = this.p;
            if (dVar != null) {
                return dVar.b(i);
            }
            return null;
        }

        public int w() {
            return this.e;
        }

        public int x() {
            return this.f;
        }

        public int y() {
            return this.g;
        }

        public int z() {
            return this.h;
        }

        public int A() {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView != null) {
                return liveOuterRecyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int B() {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView != null) {
                return liveOuterRecyclerView.getPaddingTop();
            }
            return 0;
        }

        public int C() {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView != null) {
                return liveOuterRecyclerView.getPaddingRight();
            }
            return 0;
        }

        public int D() {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView != null) {
                return liveOuterRecyclerView.getPaddingBottom();
            }
            return 0;
        }

        public View E() {
            View focusedChild;
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView == null || (focusedChild = liveOuterRecyclerView.getFocusedChild()) == null || this.p.c(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int F() {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            a adapter = liveOuterRecyclerView != null ? liveOuterRecyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.b();
            }
            return 0;
        }

        public void j(int i) {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView != null) {
                liveOuterRecyclerView.f(i);
            }
        }

        public void k(int i) {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView != null) {
                liveOuterRecyclerView.e(i);
            }
        }

        public void a(n nVar) {
            for (int v = v() - 1; v >= 0; v--) {
                a(nVar, v, i(v));
            }
        }

        private void a(n nVar, int i, View view) {
            v e = LiveOuterRecyclerView.e(view);
            if (e.c()) {
                return;
            }
            if (e.n() && !e.q() && !this.q.o.c()) {
                g(i);
                nVar.b(e);
            } else {
                h(i);
                nVar.c(view);
                this.q.j.h(e);
            }
        }

        void b(n nVar) {
            int e = nVar.e();
            for (int i = e - 1; i >= 0; i--) {
                View e2 = nVar.e(i);
                v e3 = LiveOuterRecyclerView.e(e2);
                if (!e3.c()) {
                    e3.a(false);
                    if (e3.r()) {
                        this.q.removeDetachedView(e2, false);
                    }
                    if (this.q.B != null) {
                        this.q.B.d(e3);
                    }
                    e3.a(true);
                    nVar.b(e2);
                }
            }
            nVar.f();
            if (e > 0) {
                this.q.invalidate();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a(View view, int i, int i2, h hVar) {
            return (this.c && b(view.getMeasuredWidth(), i, hVar.width) && b(view.getMeasuredHeight(), i2, hVar.height)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b(View view, int i, int i2, h hVar) {
            return (!view.isLayoutRequested() && this.c && b(view.getWidth(), i, hVar.width) && b(view.getHeight(), i2, hVar.height)) ? false : true;
        }

        private static boolean b(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public void a(View view, int i, int i2) {
            h hVar = (h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Rect j = this.q.j(view);
            int i3 = i + j.left + j.right;
            int i4 = i2 + j.top + j.bottom;
            int a2 = a(y(), w(), A() + C() + hVar.leftMargin + hVar.rightMargin + i3, hVar.width, a());
            int a3 = a(z(), x(), B() + D() + hVar.topMargin + hVar.bottomMargin + i4, hVar.height, g());
            if (b(view, a2, a3, hVar)) {
                view.measure(a2, a3);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
        
            if (r5 == 1073741824) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int a(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L1a
                if (r7 < 0) goto L11
                goto L1c
            L11:
                if (r7 != r1) goto L2f
                if (r5 == r2) goto L21
                if (r5 == 0) goto L2f
                if (r5 == r3) goto L21
                goto L2f
            L1a:
                if (r7 < 0) goto L1f
            L1c:
                r5 = 1073741824(0x40000000, float:2.0)
                goto L31
            L1f:
                if (r7 != r1) goto L23
            L21:
                r7 = r4
                goto L31
            L23:
                if (r7 != r0) goto L2f
                if (r5 == r2) goto L2c
                if (r5 != r3) goto L2a
                goto L2c
            L2a:
                r5 = 0
                goto L21
            L2c:
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                goto L21
            L2f:
                r5 = 0
                r7 = 0
            L31:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g.a(int, int, int, int, boolean):int");
        }

        public int f(View view) {
            Rect rect = ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int g(View view) {
            Rect rect = ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void a(View view, int i, int i2, int i3, int i4) {
            h hVar = (h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Rect rect = hVar.d;
            view.layout(i + rect.left + hVar.leftMargin, i2 + rect.top + hVar.topMargin, (i3 - rect.right) - hVar.rightMargin, (i4 - rect.bottom) - hVar.bottomMargin);
        }

        public void a(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.q != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.q.n;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void a(View view, Rect rect) {
            LiveOuterRecyclerView.a(view, rect);
        }

        public int h(View view) {
            return view.getLeft() - n(view);
        }

        public int i(View view) {
            return view.getTop() - l(view);
        }

        public int j(View view) {
            return view.getRight() + o(view);
        }

        public int k(View view) {
            return view.getBottom() + m(view);
        }

        public void b(View view, Rect rect) {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(liveOuterRecyclerView.j(view));
            }
        }

        public int l(View view) {
            return ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d.top;
        }

        public int m(View view) {
            return ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d.bottom;
        }

        public int n(View view) {
            return ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d.left;
        }

        public int o(View view) {
            return ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d.right;
        }

        private int[] b(LiveOuterRecyclerView liveOuterRecyclerView, View view, Rect rect, boolean z) {
            int[] iArr = new int[2];
            int A = A();
            int B = B();
            int y = y() - C();
            int z2 = z() - D();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i = left - A;
            int min = Math.min(0, i);
            int i2 = top - B;
            int min2 = Math.min(0, i2);
            int i3 = width - y;
            int max = Math.max(0, i3);
            int max2 = Math.max(0, height - z2);
            if (t() != 1) {
                if (min == 0) {
                    min = Math.min(i, max);
                }
                max = min;
            } else if (max == 0) {
                max = Math.max(min, i3);
            }
            if (min2 == 0) {
                min2 = Math.min(i2, max2);
            }
            iArr[0] = max;
            iArr[1] = min2;
            return iArr;
        }

        public boolean a(LiveOuterRecyclerView liveOuterRecyclerView, View view, Rect rect, boolean z) {
            return a(liveOuterRecyclerView, view, rect, z, false);
        }

        public boolean a(LiveOuterRecyclerView liveOuterRecyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] b = b(liveOuterRecyclerView, view, rect, z);
            int i = b[0];
            int i2 = b[1];
            if ((z2 && !d(liveOuterRecyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                liveOuterRecyclerView.scrollBy(i, i2);
            } else {
                liveOuterRecyclerView.a(i, i2);
            }
            return true;
        }

        public boolean a(View view, boolean z, boolean z2) {
            boolean z3 = this.r.a(view, 24579) && this.s.a(view, 24579);
            return z ? z3 : !z3;
        }

        private boolean d(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2) {
            View focusedChild = liveOuterRecyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int A = A();
            int B = B();
            int y = y() - C();
            int z = z() - D();
            Rect rect = this.q.m;
            a(focusedChild, rect);
            return rect.left - i < y && rect.right - i > A && rect.top - i2 < z && rect.bottom - i2 > B;
        }

        @Deprecated
        public boolean a(LiveOuterRecyclerView liveOuterRecyclerView, View view, View view2) {
            return s() || liveOuterRecyclerView.o();
        }

        public boolean a(LiveOuterRecyclerView liveOuterRecyclerView, s sVar, View view, View view2) {
            return a(liveOuterRecyclerView, view, view2);
        }

        public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2, Object obj) {
            c(liveOuterRecyclerView, i, i2);
        }

        public void a(n nVar, s sVar, int i, int i2) {
            this.q.e(i, i2);
        }

        public void f(int i, int i2) {
            this.q.setMeasuredDimension(i, i2);
        }

        public int G() {
            return ViewCompat.getMinimumWidth(this.q);
        }

        public int H() {
            return ViewCompat.getMinimumHeight(this.q);
        }

        void I() {
            r rVar = this.t;
            if (rVar != null) {
                rVar.f();
            }
        }

        void b(r rVar) {
            if (this.t == rVar) {
                this.t = null;
            }
        }

        public void c(n nVar) {
            for (int v = v() - 1; v >= 0; v--) {
                if (!LiveOuterRecyclerView.e(i(v)).c()) {
                    a(v, nVar);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            a(this.q.g, this.q.F, accessibilityNodeInfoCompat);
        }

        public void a(n nVar, s sVar, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (this.q.canScrollVertically(-1) || this.q.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.addAction(8192);
                accessibilityNodeInfoCompat.setScrollable(true);
            }
            if (this.q.canScrollVertically(1) || this.q.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.addAction(4096);
                accessibilityNodeInfoCompat.setScrollable(true);
            }
            accessibilityNodeInfoCompat.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(b(nVar, sVar), c(nVar, sVar), e(nVar, sVar), d(nVar, sVar)));
        }

        public void a(AccessibilityEvent accessibilityEvent) {
            a(this.q.g, this.q.F, accessibilityEvent);
        }

        public void a(n nVar, s sVar, AccessibilityEvent accessibilityEvent) {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!liveOuterRecyclerView.canScrollVertically(1) && !this.q.canScrollVertically(-1) && !this.q.canScrollHorizontally(-1) && !this.q.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            if (this.q.o != null) {
                accessibilityEvent.setItemCount(this.q.o.b());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            v e = LiveOuterRecyclerView.e(view);
            if (e == null || e.q() || this.p.c(e.a)) {
                return;
            }
            a(this.q.g, this.q.F, view, accessibilityNodeInfoCompat);
        }

        public void a(n nVar, s sVar, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(g() ? d(view) : 0, 1, a() ? d(view) : 0, 1, false, false));
        }

        public int b(n nVar, s sVar) {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView == null || liveOuterRecyclerView.o == null || !g()) {
                return 1;
            }
            return this.q.o.b();
        }

        public int c(n nVar, s sVar) {
            LiveOuterRecyclerView liveOuterRecyclerView = this.q;
            if (liveOuterRecyclerView == null || liveOuterRecyclerView.o == null || !a()) {
                return 1;
            }
            return this.q.o.b();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a(int i, Bundle bundle) {
            return a(this.q.g, this.q.F, i, bundle);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0070 A[ADDED_TO_REGION] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean a(com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.n r2, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.s r3, int r4, android.os.Bundle r5) {
            /*
                r1 = this;
                com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView r2 = r1.q
                r3 = 0
                if (r2 != 0) goto L6
                return r3
            L6:
                r5 = 4096(0x1000, float:5.74E-42)
                r0 = 1
                if (r4 == r5) goto L42
                r5 = 8192(0x2000, float:1.14794E-41)
                if (r4 == r5) goto L12
                r2 = 0
            L10:
                r4 = 0
                goto L6e
            L12:
                r4 = -1
                boolean r2 = r2.canScrollVertically(r4)
                if (r2 == 0) goto L29
                int r2 = r1.z()
                int r5 = r1.B()
                int r2 = r2 - r5
                int r5 = r1.D()
                int r2 = r2 - r5
                int r2 = -r2
                goto L2a
            L29:
                r2 = 0
            L2a:
                com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView r5 = r1.q
                boolean r4 = r5.canScrollHorizontally(r4)
                if (r4 == 0) goto L10
                int r4 = r1.y()
                int r5 = r1.A()
                int r4 = r4 - r5
                int r5 = r1.C()
                int r4 = r4 - r5
                int r4 = -r4
                goto L6e
            L42:
                boolean r2 = r2.canScrollVertically(r0)
                if (r2 == 0) goto L57
                int r2 = r1.z()
                int r4 = r1.B()
                int r2 = r2 - r4
                int r4 = r1.D()
                int r2 = r2 - r4
                goto L58
            L57:
                r2 = 0
            L58:
                com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView r4 = r1.q
                boolean r4 = r4.canScrollHorizontally(r0)
                if (r4 == 0) goto L10
                int r4 = r1.y()
                int r5 = r1.A()
                int r4 = r4 - r5
                int r5 = r1.C()
                int r4 = r4 - r5
            L6e:
                if (r2 != 0) goto L73
                if (r4 != 0) goto L73
                return r3
            L73:
                com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView r3 = r1.q
                r3.a(r4, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g.a(com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$n, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$s, int, android.os.Bundle):boolean");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a(View view, int i, Bundle bundle) {
            return a(this.q.g, this.q.F, view, i, bundle);
        }

        void f(LiveOuterRecyclerView liveOuterRecyclerView) {
            c(View.MeasureSpec.makeMeasureSpec(liveOuterRecyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(liveOuterRecyclerView.getHeight(), 1073741824));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean J() {
            int v = v();
            for (int i = 0; i < v; i++) {
                ViewGroup.LayoutParams layoutParams = i(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class f {
        @Deprecated
        public void a(Canvas canvas, LiveOuterRecyclerView liveOuterRecyclerView) {
        }

        @Deprecated
        public void b(Canvas canvas, LiveOuterRecyclerView liveOuterRecyclerView) {
        }

        public void a(Canvas canvas, LiveOuterRecyclerView liveOuterRecyclerView, s sVar) {
            a(canvas, liveOuterRecyclerView);
        }

        public void b(Canvas canvas, LiveOuterRecyclerView liveOuterRecyclerView, s sVar) {
            b(canvas, liveOuterRecyclerView);
        }

        @Deprecated
        public void a(Rect rect, int i, LiveOuterRecyclerView liveOuterRecyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void a(Rect rect, View view, LiveOuterRecyclerView liveOuterRecyclerView, s sVar) {
            a(rect, ((h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f(), liveOuterRecyclerView);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class v {
        private static final List<Object> q = Collections.emptyList();
        public final View a;
        WeakReference<LiveOuterRecyclerView> b;
        int j;
        LiveOuterRecyclerView p;
        int c = -1;
        int d = -1;
        long e = -1;
        int f = -1;
        int g = -1;
        v h = null;
        v i = null;
        List<Object> k = null;
        List<Object> l = null;
        private int r = 0;
        n m = null;
        boolean n = false;
        private int s = 0;
        int o = -1;

        public v(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.a = view;
        }

        void a(int i, int i2, boolean z) {
            b(8);
            a(i2, z);
            this.c = i;
        }

        void a(int i, boolean z) {
            if (this.d == -1) {
                this.d = this.c;
            }
            if (this.g == -1) {
                this.g = this.c;
            }
            if (z) {
                this.g += i;
            }
            this.c += i;
            if (this.a.getLayoutParams() != null) {
                ((h) ZeusTransformUtils.preCheckCast(this.a.getLayoutParams(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e = true;
            }
        }

        void a() {
            this.d = -1;
            this.g = -1;
        }

        void b() {
            if (this.d == -1) {
                this.d = this.c;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean c() {
            return (this.j & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0;
        }

        public final int d() {
            int i = this.g;
            return i == -1 ? this.c : i;
        }

        public final int e() {
            LiveOuterRecyclerView liveOuterRecyclerView = this.p;
            if (liveOuterRecyclerView == null) {
                return -1;
            }
            return liveOuterRecyclerView.d(this);
        }

        public final int f() {
            return this.d;
        }

        public final long g() {
            return this.e;
        }

        public final int h() {
            return this.f;
        }

        boolean i() {
            return this.m != null;
        }

        void j() {
            this.m.c(this);
        }

        boolean k() {
            return (this.j & 32) != 0;
        }

        void l() {
            this.j &= -33;
        }

        void m() {
            this.j &= -257;
        }

        void a(n nVar, boolean z) {
            this.m = nVar;
            this.n = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean n() {
            return (this.j & 4) != 0;
        }

        boolean o() {
            return (this.j & 2) != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean p() {
            return (this.j & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean q() {
            return (this.j & 8) != 0;
        }

        boolean a(int i) {
            return (i & this.j) != 0;
        }

        boolean r() {
            return (this.j & 256) != 0;
        }

        boolean s() {
            return (this.j & Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O) != 0 || n();
        }

        void a(int i, int i2) {
            this.j = (i & i2) | (this.j & (~i2));
        }

        void b(int i) {
            this.j = i | this.j;
        }

        void a(Object obj) {
            if (obj == null) {
                b(BytePatchException.ErrorCode.modifySameFile);
            } else if ((1024 & this.j) == 0) {
                A();
                this.k.add(obj);
            }
        }

        private void A() {
            if (this.k == null) {
                ArrayList arrayList = new ArrayList();
                this.k = arrayList;
                this.l = Collections.unmodifiableList(arrayList);
            }
        }

        void t() {
            List<Object> list = this.k;
            if (list != null) {
                list.clear();
            }
            this.j &= -1025;
        }

        List<Object> u() {
            if ((this.j & BytePatchException.ErrorCode.modifySameFile) == 0) {
                List<Object> list = this.k;
                if (list == null || list.size() == 0) {
                    return q;
                }
                return this.l;
            }
            return q;
        }

        void v() {
            this.j = 0;
            this.c = -1;
            this.d = -1;
            this.e = -1L;
            this.g = -1;
            this.r = 0;
            this.h = null;
            this.i = null;
            t();
            this.s = 0;
            this.o = -1;
            LiveOuterRecyclerView.c(this);
        }

        void a(LiveOuterRecyclerView liveOuterRecyclerView) {
            int i = this.o;
            if (i != -1) {
                this.s = i;
            } else {
                this.s = ViewCompat.getImportantForAccessibility(this.a);
            }
            liveOuterRecyclerView.a(this, 4);
        }

        void b(LiveOuterRecyclerView liveOuterRecyclerView) {
            liveOuterRecyclerView.a(this, this.s);
            this.s = 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ViewHolder{" + Integer.toHexString(hashCode()) + " position=" + this.c + " id=" + this.e + ", oldPos=" + this.d + ", pLpos:" + this.g);
            if (i()) {
                sb.append(" scrap ");
                sb.append(this.n ? "[changeScrap]" : "[attachedScrap]");
            }
            if (n()) {
                sb.append(" invalid");
            }
            if (!p()) {
                sb.append(" unbound");
            }
            if (o()) {
                sb.append(" update");
            }
            if (q()) {
                sb.append(" removed");
            }
            if (c()) {
                sb.append(" ignored");
            }
            if (r()) {
                sb.append(" tmpDetached");
            }
            if (!w()) {
                sb.append(" not recyclable(" + this.r + ")");
            }
            if (s()) {
                sb.append(" undefined adapter position");
            }
            if (this.a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public final void a(boolean z) {
            int i = this.r;
            int i2 = z ? i - 1 : i + 1;
            this.r = i2;
            if (i2 < 0) {
                this.r = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.j |= 16;
            } else if (z && i2 == 0) {
                this.j &= -17;
            }
        }

        public final boolean w() {
            return (this.j & 16) == 0 && !ViewCompat.hasTransientState(this.a);
        }

        boolean x() {
            return (this.j & 16) != 0;
        }

        boolean y() {
            return (this.j & 16) == 0 && ViewCompat.hasTransientState(this.a);
        }

        boolean z() {
            return (this.j & 2) != 0;
        }
    }

    boolean a(v vVar, int i2) {
        if (o()) {
            vVar.o = i2;
            this.M.add(vVar);
            return false;
        }
        ViewCompat.setImportantForAccessibility(vVar.a, i2);
        return true;
    }

    void x() {
        int i2;
        for (int size = this.M.size() - 1; size >= 0; size--) {
            v vVar = (v) ZeusTransformUtils.preCheckCast(this.M.get(size), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (vVar.a.getParent() == this && !vVar.c() && (i2 = vVar.o) != -1) {
                ViewCompat.setImportantForAccessibility(vVar.a, i2);
                vVar.o = -1;
            }
        }
        this.M.clear();
    }

    int d(v vVar) {
        if (vVar.a(524) || !vVar.p()) {
            return -1;
        }
        return this.h.c(vVar.c);
    }

    void a(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + a());
        }
        Resources resources = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        new com.bytedance.android.livesdk.widget.recyclerview.g(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.dimen.fastscroll_default_thickness, "dimen", "fastscroll_default_thickness")), resources.getDimensionPixelSize(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.dimen.fastscroll_minimum_range, "dimen", "fastscroll_minimum_range")), resources.getDimensionPixelOffset(ZeusTransformUtils.mapRes(com.byted.broadcast.lite.R.dimen.fastscroll_margin, "dimen", "fastscroll_margin")));
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().setNestedScrollingEnabled(z);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().isNestedScrollingEnabled();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().startNestedScroll(i2);
    }

    public boolean j(int i2, int i3) {
        return getScrollingChildHelper().startNestedScroll(i2, i3);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().stopNestedScroll();
    }

    public void i(int i2) {
        getScrollingChildHelper().stopNestedScroll(i2);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().hasNestedScrollingParent();
    }

    public boolean j(int i2) {
        return getScrollingChildHelper().hasNestedScrollingParent(i2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().dispatchNestedScroll(i2, i3, i4, i5, iArr);
    }

    public boolean a(int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        return getScrollingChildHelper().dispatchNestedScroll(i2, i3, i4, i5, iArr, i6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().dispatchNestedPreScroll(i2, i3, iArr, iArr2);
    }

    public boolean a(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().dispatchNestedPreScroll(i2, i3, iArr, iArr2, i4);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return getScrollingChildHelper().dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().dispatchNestedPreFling(f2, f3);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class h extends ViewGroup.MarginLayoutParams {
        v c;
        final Rect d;
        boolean e;
        boolean f;

        public h(Context context, AttributeSet attributeSet) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.d = new Rect();
            this.e = true;
            this.f = false;
        }

        public h(int i, int i2) {
            super(i, i2);
            this.d = new Rect();
            this.e = true;
            this.f = false;
        }

        public h(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.d = new Rect();
            this.e = true;
            this.f = false;
        }

        public h(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.d = new Rect();
            this.e = true;
            this.f = false;
        }

        public h(h hVar) {
            super((ViewGroup.LayoutParams) hVar);
            this.d = new Rect();
            this.e = true;
            this.f = false;
        }

        public boolean c() {
            return this.c.n();
        }

        public boolean d() {
            return this.c.q();
        }

        public boolean e() {
            return this.c.z();
        }

        public int f() {
            return this.c.d();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class c {
        public void a() {
        }

        public void a(int i, int i2) {
        }

        public void a(int i, int i2, int i3) {
        }

        public void b(int i, int i2) {
        }

        public void c(int i, int i2) {
        }

        public void a(int i, int i2, Object obj) {
            a(i, i2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class r {
        private LiveOuterRecyclerView b;
        private g c;
        private boolean d;
        private boolean e;
        private View f;
        private boolean h;
        private int a = -1;
        private final a g = new a(0, 0);

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface b {
            PointF d(int i);
        }

        public abstract void a();

        public abstract void a(int i, int i2, s sVar, a aVar);

        public abstract void a(View view, s sVar, a aVar);

        public abstract void b();

        void a(LiveOuterRecyclerView liveOuterRecyclerView, g gVar) {
            if (this.h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.b = liveOuterRecyclerView;
            this.c = gVar;
            if (this.a == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            liveOuterRecyclerView.F.a = this.a;
            this.e = true;
            this.d = true;
            this.f = e(i());
            a();
            this.b.C.a();
            this.h = true;
        }

        public void d(int i) {
            this.a = i;
        }

        public PointF a(int i) {
            g e = e();
            if (ZeusTransformUtils.instanceOf(e, b.class)) {
                return ((b) ZeusTransformUtils.preCheckCast(e, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public g e() {
            return this.c;
        }

        public final void f() {
            if (this.e) {
                this.e = false;
                b();
                this.b.F.a = -1;
                this.f = null;
                this.a = -1;
                this.d = false;
                this.c.b(this);
                this.c = null;
                this.b = null;
            }
        }

        public boolean g() {
            return this.d;
        }

        public boolean h() {
            return this.e;
        }

        public int i() {
            return this.a;
        }

        void a(int i, int i2) {
            PointF a2;
            LiveOuterRecyclerView liveOuterRecyclerView = this.b;
            if (!this.e || this.a == -1 || liveOuterRecyclerView == null) {
                f();
            }
            if (this.d && this.f == null && this.c != null && (a2 = a(this.a)) != null && (a2.x != 0.0f || a2.y != 0.0f)) {
                liveOuterRecyclerView.a((int) Math.signum(a2.x), (int) Math.signum(a2.y), (int[]) null);
            }
            this.d = false;
            View view = this.f;
            if (view != null) {
                if (a(view) == this.a) {
                    a(this.f, liveOuterRecyclerView.F, this.g);
                    this.g.a(liveOuterRecyclerView);
                    f();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f = null;
                }
            }
            if (this.e) {
                a(i, i2, liveOuterRecyclerView.F, this.g);
                boolean a3 = this.g.a();
                this.g.a(liveOuterRecyclerView);
                if (a3) {
                    if (this.e) {
                        this.d = true;
                        liveOuterRecyclerView.C.a();
                    } else {
                        f();
                    }
                }
            }
        }

        public int a(View view) {
            return this.b.g(view);
        }

        public int j() {
            return this.b.p.v();
        }

        public View e(int i) {
            return this.b.p.c(i);
        }

        public void b(View view) {
            if (a(view) == i()) {
                this.f = view;
            }
        }

        public void a(PointF pointF) {
            float sqrt = (float) Math.sqrt((pointF.x * pointF.x) + (pointF.y * pointF.y));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static class a {
            private int a;
            private int b;
            private int c;
            private int d;
            private Interpolator e;
            private boolean f;
            private int g;

            public a(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            public a(int i, int i2, int i3, Interpolator interpolator) {
                Interpolator interpolator2 = (Interpolator) ZeusTransformUtils.wrapperContextForParams(interpolator, Interpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.d = -1;
                this.f = false;
                this.g = 0;
                this.a = i;
                this.b = i2;
                this.c = i3;
                this.e = interpolator2;
            }

            public void a(int i) {
                this.d = i;
            }

            boolean a() {
                return this.d >= 0;
            }

            void a(LiveOuterRecyclerView liveOuterRecyclerView) {
                int i = this.d;
                if (i >= 0) {
                    this.d = -1;
                    liveOuterRecyclerView.b(i);
                    this.f = false;
                } else {
                    if (this.f) {
                        b();
                        if (this.e == null) {
                            if (this.c == Integer.MIN_VALUE) {
                                liveOuterRecyclerView.C.b(this.a, this.b);
                            } else {
                                liveOuterRecyclerView.C.a(this.a, this.b, this.c);
                            }
                        } else {
                            liveOuterRecyclerView.C.a(this.a, this.b, this.c, this.e);
                        }
                        int i2 = this.g + 1;
                        this.g = i2;
                        if (i2 > 10) {
                            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                        }
                        this.f = false;
                        return;
                    }
                    this.g = 0;
                }
            }

            private void b() {
                if (this.e != null && this.c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public void update(int i, int i2, int i3, Interpolator interpolator) {
                Interpolator interpolator2 = (Interpolator) ZeusTransformUtils.wrapperContextForParams(interpolator, Interpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.a = i;
                this.b = i2;
                this.c = i3;
                this.e = interpolator2;
                this.f = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends Observable<c> {
        b() {
        }

        public void a() {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) ZeusTransformUtils.preCheckCast(this.mObservers.get(size), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
        }

        public void a(int i, int i2) {
            a(i, i2, null);
        }

        public void a(int i, int i2, Object obj) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) ZeusTransformUtils.preCheckCast(this.mObservers.get(size), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, i2, obj);
            }
        }

        public void b(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) ZeusTransformUtils.preCheckCast(this.mObservers.get(size), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(i, i2);
            }
        }

        public void c(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) ZeusTransformUtils.preCheckCast(this.mObservers.get(size), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(i, i2);
            }
        }

        public void d(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) ZeusTransformUtils.preCheckCast(this.mObservers.get(size), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, i2, 1);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class q extends com.bytedance.android.livesdk.widget.b_.a {
        public static final Parcelable.Creator<q> CREATOR = new Parcelable.ClassLoaderCreator<q>() { // from class: com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.q.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public q createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new q(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public q createFromParcel(Parcel parcel) {
                return new q(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public q[] newArray(int i) {
                return new q[i];
            }
        };
        Parcelable b;

        q(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.b = parcel.readParcelable(classLoader == null ? g.class.getClassLoader() : classLoader);
        }

        q(Parcelable parcelable) {
            super((Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // com.bytedance.android.livesdk.widget.b_.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.b, 0);
        }

        void a(q qVar) {
            this.b = qVar.b;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class s {
        int a = -1;
        int b = 0;
        int c = 0;
        int d = 1;
        int e = 0;
        boolean f = false;
        boolean g = false;
        boolean h = false;
        boolean i = false;
        boolean j = false;
        boolean k = false;
        int l;
        long m;
        int n;
        int o;
        int p;
        private SparseArray<Object> q;

        void a(int i) {
            if ((this.d & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.d));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(a aVar) {
            this.d = 1;
            this.e = aVar.b();
            this.g = false;
            this.h = false;
            this.i = false;
        }

        public boolean a() {
            return this.g;
        }

        public boolean b() {
            return this.k;
        }

        public boolean c() {
            return this.a != -1;
        }

        public int d() {
            return this.g ? this.b - this.c : this.e;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.a + ", mData=" + this.q + ", mItemCount=" + this.e + ", mIsMeasuring=" + this.i + ", mPreviousLayoutItemCount=" + this.b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.c + ", mStructureChanged=" + this.f + ", mInPreLayout=" + this.g + ", mRunSimpleAnimations=" + this.j + ", mRunPredictiveAnimations=" + this.k + '}';
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class e implements ItemAnimator.b {
        e() {
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator.b
        public void a(v vVar) {
            vVar.a(true);
            if (vVar.h != null && vVar.i == null) {
                vVar.h = null;
            }
            vVar.i = null;
            if (vVar.x() || LiveOuterRecyclerView.this.a(vVar.a) || !vVar.r()) {
                return;
            }
            LiveOuterRecyclerView.this.removeDetachedView(vVar.a, false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class ItemAnimator {
        private b a = null;
        private ArrayList<a> b = new ArrayList<>();
        private long c = 120;
        private long d = 120;
        private long e = 250;
        private long f = 250;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public @interface AdapterChanges {
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface a {
            void a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface b {
            void a(v vVar);
        }

        public abstract void a();

        public abstract boolean a(v vVar, c cVar, c cVar2);

        public abstract boolean a(v vVar, v vVar2, c cVar, c cVar2);

        public abstract boolean b();

        public abstract boolean b(v vVar, c cVar, c cVar2);

        public abstract boolean c(v vVar, c cVar, c cVar2);

        public abstract void d();

        public abstract void d(v vVar);

        public void g(v vVar) {
        }

        public boolean h(v vVar) {
            return true;
        }

        public long e() {
            return this.e;
        }

        public long f() {
            return this.c;
        }

        public long g() {
            return this.d;
        }

        public long h() {
            return this.f;
        }

        void a(b bVar) {
            this.a = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public c a(s sVar, v vVar, int i, List<Object> list) {
            return j().a(vVar);
        }

        public c a(s sVar, v vVar) {
            return j().a(vVar);
        }

        static int e(v vVar) {
            int i = vVar.j & 14;
            if (vVar.n()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int f = vVar.f();
            int e = vVar.e();
            return (f == -1 || e == -1 || f == e) ? i : i | Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O;
        }

        public final void f(v vVar) {
            g(vVar);
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(vVar);
            }
        }

        public boolean a(v vVar, List<Object> list) {
            return h(vVar);
        }

        public final void i() {
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                ((a) ZeusTransformUtils.preCheckCast(this.b.get(i), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
            this.b.clear();
        }

        public c j() {
            return new c();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static class c {
            public int a;
            public int b;
            public int c;
            public int d;

            public c a(v vVar) {
                return a(vVar, 0);
            }

            public c a(v vVar, int i) {
                View view = vVar.a;
                this.a = view.getLeft();
                this.b = view.getTop();
                this.c = view.getRight();
                this.d = view.getBottom();
                return this;
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        d dVar = this.aC;
        if (dVar == null) {
            return super.getChildDrawingOrder(i2, i3);
        }
        return dVar.a(i2, i3);
    }

    private NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.aE == null) {
            this.aE = new NestedScrollingChildHelper(this);
        }
        return this.aE;
    }
}
