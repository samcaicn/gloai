package com.bytedance.android.livesdk.widget.viewpager2.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.recyclerview.o;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveOuterViewPager2 extends ViewGroup {
    static boolean a = true;
    int b;
    boolean c;
    LiveOuterRecyclerView d;
    com.bytedance.android.livesdk.widget.viewpager2.widget.e e;
    a f;
    private final Rect g;
    private final Rect h;
    private com.bytedance.android.livesdk.widget.viewpager2.widget.b i;
    private LiveOuterRecyclerView.c j;
    private com.bytedance.android.livesdk.widget.recyclerview.j k;
    private int l;
    private Parcelable m;
    private o n;
    private com.bytedance.android.livesdk.widget.viewpager2.widget.b o;
    private com.bytedance.android.livesdk.widget.viewpager2.widget.c p;
    private com.bytedance.android.livesdk.widget.viewpager2.widget.d q;
    private LiveOuterRecyclerView.ItemAnimator r;
    private boolean s;
    private boolean t;
    private int u;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface OffscreenPageLimit {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface Orientation {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface ScrollState {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class e {
        public void a(int i) {
        }

        public void a(int i, float f, int i2) {
        }

        public void b(int i) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface g {
        void a(View view, float f);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveOuterViewPager2(android.content.Context r4, android.util.AttributeSet r5) {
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
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.g = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.h = r0
            com.bytedance.android.livesdk.widget.viewpager2.widget.b r0 = new com.bytedance.android.livesdk.widget.viewpager2.widget.b
            r1 = 3
            r0.<init>(r1)
            r3.i = r0
            r0 = 0
            r3.c = r0
            com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2$1 r1 = new com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2$1
            r1.<init>()
            r3.j = r1
            r1 = -1
            r3.l = r1
            r2 = 0
            r3.r = r2
            r3.s = r0
            r0 = 1
            r3.t = r0
            r3.u = r1
            r3.a(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void a(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = a ? new f() : new b();
        i iVar = new i(this, context2);
        this.d = iVar;
        iVar.setId(ViewCompat.generateViewId());
        this.d.setDescendantFocusability(131072);
        d dVar = new d(this, context2);
        this.k = dVar;
        this.d.setLayoutManager(dVar);
        this.d.setScrollingTouchSlop(1);
        b(context2, attributeSet2);
        this.d.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.d.a(f());
        com.bytedance.android.livesdk.widget.viewpager2.widget.e eVar = new com.bytedance.android.livesdk.widget.viewpager2.widget.e(this);
        this.e = eVar;
        this.p = new com.bytedance.android.livesdk.widget.viewpager2.widget.c(this, eVar, this.d);
        h hVar = new h();
        this.n = hVar;
        hVar.a(this.d);
        this.d.a(this.e);
        com.bytedance.android.livesdk.widget.viewpager2.widget.b bVar = new com.bytedance.android.livesdk.widget.viewpager2.widget.b(3);
        this.o = bVar;
        this.e.a(bVar);
        e eVar2 = new e() { // from class: com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.2
            @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.e
            public void a(int i2) {
                if (LiveOuterViewPager2.this.b != i2) {
                    LiveOuterViewPager2.this.b = i2;
                    LiveOuterViewPager2.this.f.e();
                }
            }

            @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.e
            public void b(int i2) {
                if (i2 == 0) {
                    LiveOuterViewPager2.this.a();
                }
            }
        };
        e eVar3 = new e() { // from class: com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.3
            @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.e
            public void a(int i2) {
                LiveOuterViewPager2.this.clearFocus();
                if (LiveOuterViewPager2.this.hasFocus()) {
                    LiveOuterViewPager2.this.d.requestFocus(2);
                }
            }
        };
        this.o.a(eVar2);
        this.o.a(eVar3);
        this.f.a(this.o, this.d);
        this.o.a(this.i);
        com.bytedance.android.livesdk.widget.viewpager2.widget.d dVar2 = new com.bytedance.android.livesdk.widget.viewpager2.widget.d(this.k);
        this.q = dVar2;
        this.o.a(dVar2);
        LiveOuterRecyclerView liveOuterRecyclerView = this.d;
        attachViewToParent(liveOuterRecyclerView, 0, liveOuterRecyclerView.getLayoutParams());
    }

    private LiveOuterRecyclerView.i f() {
        return new LiveOuterRecyclerView.i() { // from class: com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.4
            @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.i
            public void b(View view) {
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.i
            public void a(View view) {
                LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (hVar.width != -1 || hVar.height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (this.f.a()) {
            return this.f.b();
        }
        return super.getAccessibilityClassName();
    }

    private void b(Context context, AttributeSet attributeSet) {
        setOrientation(0);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        j jVar = new j(super.onSaveInstanceState());
        jVar.a = this.d.getId();
        int i2 = this.l;
        if (i2 == -1) {
            i2 = this.b;
        }
        jVar.b = i2;
        Parcelable parcelable = this.m;
        if (parcelable != null) {
            jVar.c = parcelable;
        } else {
            LiveOuterRecyclerView.a adapter = this.d.getAdapter();
            if (ZeusTransformUtils.instanceOf(adapter, com.bytedance.android.livesdk.widget.viewpager2.a.a.class)) {
                jVar.c = ((com.bytedance.android.livesdk.widget.viewpager2.a.a) ZeusTransformUtils.preCheckCast(adapter, com.bytedance.android.livesdk.widget.viewpager2.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            }
        }
        return jVar;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2 = (Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(parcelable2, j.class)) {
            super.onRestoreInstanceState(parcelable2);
            return;
        }
        j jVar = (j) ZeusTransformUtils.preCheckCast(parcelable2, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onRestoreInstanceState(jVar.getSuperState());
        this.l = jVar.b;
        this.m = jVar.c;
    }

    private void g() {
        LiveOuterRecyclerView.a adapter;
        if (this.l == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.m != null) {
            if (ZeusTransformUtils.instanceOf(adapter, com.bytedance.android.livesdk.widget.viewpager2.a.a.class)) {
                ((com.bytedance.android.livesdk.widget.viewpager2.a.a) ZeusTransformUtils.preCheckCast(adapter, com.bytedance.android.livesdk.widget.viewpager2.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.m);
            }
            this.m = null;
        }
        int max = Math.max(0, Math.min(this.l, adapter.b() - 1));
        this.b = max;
        this.l = -1;
        this.d.a(max);
        this.f.c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = (Parcelable) ZeusTransformUtils.preCheckCast(sparseArray.get(getId()), Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(parcelable, j.class)) {
            int i2 = ((j) ZeusTransformUtils.preCheckCast(parcelable, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
            sparseArray.put(this.d.getId(), sparseArray.get(i2));
            sparseArray.remove(i2);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class j extends View.BaseSavedState {
        public static final Parcelable.Creator<j> CREATOR = new Parcelable.ClassLoaderCreator<j>() { // from class: com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.j.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public j createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new j(parcel, classLoader) : new j(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public j createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public j[] newArray(int i) {
                return new j[i];
            }
        };
        int a;
        int b;
        Parcelable c;

        j(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel, classLoader);
        }

        j(Parcel parcel) {
            super(parcel);
            a(parcel, null);
        }

        j(Parcelable parcelable) {
            super((Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        private void a(Parcel parcel, ClassLoader classLoader) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeParcelable(this.c, i);
        }
    }

    public void setAdapter(LiveOuterRecyclerView.a aVar) {
        LiveOuterRecyclerView.a adapter = this.d.getAdapter();
        this.f.b((LiveOuterRecyclerView.a<?>) adapter);
        b((LiveOuterRecyclerView.a<?>) adapter);
        this.d.setAdapter(aVar);
        this.b = 0;
        g();
        this.f.a((LiveOuterRecyclerView.a<?>) aVar);
        a((LiveOuterRecyclerView.a<?>) aVar);
    }

    private void a(LiveOuterRecyclerView.a<?> aVar) {
        if (aVar != null) {
            aVar.a(this.j);
        }
    }

    private void b(LiveOuterRecyclerView.a<?> aVar) {
        if (aVar != null) {
            aVar.b(this.j);
        }
    }

    public LiveOuterRecyclerView.a getAdapter() {
        return this.d.getAdapter();
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(getClass().getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        measureChild(this.d, i2, i3);
        int measuredWidth = this.d.getMeasuredWidth();
        int measuredHeight = this.d.getMeasuredHeight();
        int measuredState = this.d.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i2, measuredState), resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i3, measuredState << 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = this.d.getMeasuredWidth();
        int measuredHeight = this.d.getMeasuredHeight();
        this.g.left = getPaddingLeft();
        this.g.right = (i4 - i2) - getPaddingRight();
        this.g.top = getPaddingTop();
        this.g.bottom = (i5 - i3) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.g, this.h);
        this.d.layout(this.h.left, this.h.top, this.h.right, this.h.bottom);
        if (this.c) {
            a();
        }
    }

    void a() {
        o oVar = this.n;
        if (oVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View a2 = oVar.a(this.k);
        if (a2 == null) {
            return;
        }
        int d2 = this.k.d(a2);
        if (d2 != this.b && getScrollState() == 0) {
            this.o.a(d2);
        }
        this.c = false;
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        LiveOuterRecyclerView liveOuterRecyclerView = this.d;
        if (getOrientation() == 0) {
            height = liveOuterRecyclerView.getWidth() - liveOuterRecyclerView.getPaddingLeft();
            paddingBottom = liveOuterRecyclerView.getPaddingRight();
        } else {
            height = liveOuterRecyclerView.getHeight() - liveOuterRecyclerView.getPaddingTop();
            paddingBottom = liveOuterRecyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public void setOrientation(int i2) {
        this.k.b(i2);
        this.f.d();
    }

    public int getOrientation() {
        return this.k.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return this.k.t() == 1;
    }

    public void setCurrentItem(int i2) {
        a(i2, true);
    }

    public void a(int i2, boolean z) {
        if (c()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        b(i2, z);
    }

    void b(int i2, boolean z) {
        LiveOuterRecyclerView.a adapter = getAdapter();
        if (adapter == null) {
            if (this.l != -1) {
                this.l = Math.max(i2, 0);
                return;
            }
            return;
        }
        if (adapter.b() <= 0) {
            return;
        }
        int min = Math.min(Math.max(i2, 0), adapter.b() - 1);
        if (min == this.b && this.e.c()) {
            return;
        }
        int i3 = this.b;
        if (min == i3 && z) {
            return;
        }
        double d2 = i3;
        this.b = min;
        this.f.e();
        if (!this.e.c()) {
            d2 = this.e.e();
        }
        this.e.a(min, z);
        if (!z) {
            this.d.a(min);
            return;
        }
        double d3 = min;
        if (Math.abs(d3 - d2) > 3.0d) {
            this.d.a(d3 > d2 ? min - 3 : min + 3);
            LiveOuterRecyclerView liveOuterRecyclerView = this.d;
            liveOuterRecyclerView.post(new k(min, liveOuterRecyclerView));
            return;
        }
        this.d.c(min);
    }

    public int getCurrentItem() {
        return this.b;
    }

    public int getScrollState() {
        return this.e.b();
    }

    public boolean c() {
        return this.p.a();
    }

    public void setUserInputEnabled(boolean z) {
        this.t = z;
        this.f.f();
    }

    public boolean d() {
        return this.t;
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1 && i2 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.u = i2;
        this.d.requestLayout();
    }

    public int getOffscreenPageLimit() {
        return this.u;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        return this.d.canScrollHorizontally(i2);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i2) {
        return this.d.canScrollVertically(i2);
    }

    public void a(e eVar) {
        this.i.a(eVar);
    }

    public void b(e eVar) {
        this.i.b(eVar);
    }

    public void setPageTransformer(g gVar) {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (gVar2 != null) {
            if (!this.s) {
                this.r = this.d.getItemAnimator();
                this.s = true;
            }
            this.d.setItemAnimator(null);
        } else if (this.s) {
            this.d.setItemAnimator(this.r);
            this.r = null;
            this.s = false;
        }
        if (gVar2 == this.q.a()) {
            return;
        }
        this.q.a(gVar2);
        e();
    }

    public void e() {
        if (this.q.a() == null) {
            return;
        }
        double e2 = this.e.e();
        int i2 = (int) e2;
        float f2 = (float) (e2 - i2);
        this.q.a(i2, f2, Math.round(getPageSize() * f2));
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
        super.setLayoutDirection(i2);
        this.f.g();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f.a(accessibilityNodeInfo);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i2, Bundle bundle) {
        if (this.f.a(i2, bundle)) {
            return this.f.b(i2, bundle);
        }
        return super.performAccessibilityAction(i2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class i extends LiveOuterRecyclerView {
        final /* synthetic */ LiveOuterViewPager2 a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        i(com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2 r3, android.content.Context r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.i.<init>(com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2, android.content.Context):void");
        }

        @Override // android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            if (this.a.f.h()) {
                return this.a.f.i();
            }
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(this.a.b);
            accessibilityEvent.setToIndex(this.a.b);
            this.a.f.a(accessibilityEvent);
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return this.a.d() && super.onTouchEvent(motionEvent);
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return this.a.d() && super.onInterceptTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class d extends com.bytedance.android.livesdk.widget.recyclerview.j {
        final /* synthetic */ LiveOuterViewPager2 a;

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
        public boolean a(LiveOuterRecyclerView liveOuterRecyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        d(com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2 r3, android.content.Context r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.d.<init>(com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2, android.content.Context):void");
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
        public boolean a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, int i, Bundle bundle) {
            if (this.a.f.a(i)) {
                return this.a.f.b(i);
            }
            return super.a(nVar, sVar, i, bundle);
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g
        public void a(LiveOuterRecyclerView.n nVar, LiveOuterRecyclerView.s sVar, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.a(nVar, sVar, accessibilityNodeInfoCompat);
            this.a.f.a(accessibilityNodeInfoCompat);
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.j
        public void a(LiveOuterRecyclerView.s sVar, int[] iArr) {
            int offscreenPageLimit = this.a.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.a(sVar, iArr);
                return;
            }
            int pageSize = this.a.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class h extends o {
        h() {
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.o, com.bytedance.android.livesdk.widget.recyclerview.t
        public View a(LiveOuterRecyclerView.g gVar) {
            if (LiveOuterViewPager2.this.c()) {
                return null;
            }
            return super.a(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class k implements Runnable {
        private final int a;
        private final LiveOuterRecyclerView b;

        k(int i, LiveOuterRecyclerView liveOuterRecyclerView) {
            this.a = i;
            this.b = liveOuterRecyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.c(this.a);
        }
    }

    public int getItemDecorationCount() {
        return this.d.getItemDecorationCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public abstract class a {
        void a(AccessibilityEvent accessibilityEvent) {
        }

        void a(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        void a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        }

        void a(LiveOuterRecyclerView.a<?> aVar) {
        }

        void a(com.bytedance.android.livesdk.widget.viewpager2.widget.b bVar, LiveOuterRecyclerView liveOuterRecyclerView) {
        }

        boolean a() {
            return false;
        }

        boolean a(int i) {
            return false;
        }

        boolean a(int i, Bundle bundle) {
            return false;
        }

        void b(LiveOuterRecyclerView.a<?> aVar) {
        }

        void c() {
        }

        void d() {
        }

        void e() {
        }

        void f() {
        }

        void g() {
        }

        boolean h() {
            return false;
        }

        private a() {
        }

        String b() {
            throw new IllegalStateException("Not implemented.");
        }

        boolean b(int i, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean b(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        CharSequence i() {
            throw new IllegalStateException("Not implemented.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b extends a {
        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public boolean h() {
            return true;
        }

        b() {
            super();
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public boolean a(int i) {
            return (i == 8192 || i == 4096) && !LiveOuterViewPager2.this.d();
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public boolean b(int i) {
            if (a(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public void a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (LiveOuterViewPager2.this.d()) {
                return;
            }
            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfoCompat.setScrollable(false);
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public CharSequence i() {
            if (h()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class f extends a {
        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public boolean a() {
            return true;
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public boolean a(int i, Bundle bundle) {
            return i == 8192 || i == 4096;
        }

        f() {
            super();
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public void a(com.bytedance.android.livesdk.widget.viewpager2.widget.b bVar, LiveOuterRecyclerView liveOuterRecyclerView) {
            ViewCompat.setImportantForAccessibility(liveOuterRecyclerView, 2);
            if (ViewCompat.getImportantForAccessibility(LiveOuterViewPager2.this) == 0) {
                ViewCompat.setImportantForAccessibility(LiveOuterViewPager2.this, 1);
            }
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public String b() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public void f() {
            if (Build.VERSION.SDK_INT < 21) {
                LiveOuterViewPager2.this.sendAccessibilityEvent(Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O);
            }
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public void a(AccessibilityNodeInfo accessibilityNodeInfo) {
            b(accessibilityNodeInfo);
            if (Build.VERSION.SDK_INT >= 16) {
                c(accessibilityNodeInfo);
            }
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public boolean b(int i, Bundle bundle) {
            int currentItem;
            if (!a(i, bundle)) {
                throw new IllegalStateException();
            }
            if (i == 8192) {
                currentItem = LiveOuterViewPager2.this.getCurrentItem() - 1;
            } else {
                currentItem = LiveOuterViewPager2.this.getCurrentItem() + 1;
            }
            c(currentItem);
            return true;
        }

        @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.a
        public void a(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(LiveOuterViewPager2.this);
            accessibilityEvent.setClassName(b());
        }

        void c(int i) {
            if (LiveOuterViewPager2.this.d()) {
                LiveOuterViewPager2.this.b(i, true);
            }
        }

        private void b(AccessibilityNodeInfo accessibilityNodeInfo) {
            int i;
            int i2;
            if (LiveOuterViewPager2.this.getAdapter() == null) {
                i = 0;
            } else if (LiveOuterViewPager2.this.getOrientation() == 1) {
                i = LiveOuterViewPager2.this.getAdapter().b();
            } else {
                i2 = LiveOuterViewPager2.this.getAdapter().b();
                i = 0;
                AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(i, i2, false, 0));
            }
            i2 = 0;
            AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(i, i2, false, 0));
        }

        private void c(AccessibilityNodeInfo accessibilityNodeInfo) {
            int b;
            LiveOuterRecyclerView.a adapter = LiveOuterViewPager2.this.getAdapter();
            if (adapter == null || (b = adapter.b()) == 0 || !LiveOuterViewPager2.this.d()) {
                return;
            }
            if (LiveOuterViewPager2.this.b > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (LiveOuterViewPager2.this.b < b - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static abstract class c extends LiveOuterRecyclerView.c {
        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public abstract void a();

        private c() {
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public final void a(int i, int i2) {
            a();
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public final void a(int i, int i2, Object obj) {
            a();
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public final void b(int i, int i2) {
            a();
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public final void c(int i, int i2) {
            a();
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.c
        public final void a(int i, int i2, int i3) {
            a();
        }
    }
}
