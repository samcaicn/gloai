package com.lynx.tasm.behavior.ui.list;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.list.ListLayoutManager;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UIList extends AbsLynxList<RecyclerView> {
    public static boolean f = false;
    int a;
    int b;
    e c;
    boolean d;
    boolean e;
    private i g;
    private int h;
    private String i;
    private boolean j;
    private f k;
    private boolean l;
    private boolean m;
    private SnapHelper n;
    private ViewGroup o;
    private g p;
    private com.lynx.tasm.behavior.ui.list.a q;
    private int r;
    private int s;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollContainer() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setCacheQueueRatio(com.lynx.react.bridge.a aVar) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setScrollStateChangeEventThrottle(String str) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setScrollX(com.lynx.react.bridge.a aVar) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setScrollY(com.lynx.react.bridge.a aVar) {
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public UIList(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = 1;
        this.b = 0;
        this.h = 0;
        this.i = "single";
        this.j = true;
        this.l = false;
        this.m = false;
        this.d = true;
        this.e = false;
        this.r = -1;
        this.s = 0;
        if (f) {
            LLog.c("UIList", "UIList init");
        }
    }

    public RecyclerView a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        RecyclerView b = b(context2);
        b.setClipToPadding(false);
        this.c = new e(((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j(), b, this);
        this.q = new com.lynx.tasm.behavior.ui.list.a(((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j(), b);
        b.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.g = new i(this, this.q);
        this.k = new f(context2, b);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends RecyclerView {
        private WeakReference<j> a;
        private WeakReference<LynxBaseUI> b;
        private boolean c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(android.content.Context r4, com.lynx.tasm.behavior.ui.LynxBaseUI r5) {
            /*
                r3 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                r3.<init>(r4)
                r0 = 0
                r3.a = r0
                r3.b = r0
                r0 = 1
                r3.c = r0
                if (r4 == 0) goto L35
                java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
                boolean r0 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r0)
                if (r0 == 0) goto L35
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                java.lang.Class<com.lynx.tasm.behavior.j> r2 = com.lynx.tasm.behavior.j.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r1)
                com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4
                r0.<init>(r4)
                r3.a = r0
                java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference
                r4.<init>(r5)
                r3.b = r4
            L35:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.list.UIList.a.<init>(android.content.Context, com.lynx.tasm.behavior.ui.LynxBaseUI):void");
        }

        private void b(boolean z) {
            WeakReference<j> weakReference = this.a;
            if (weakReference == null || this.b == null) {
                return;
            }
            j jVar = (j) ZeusTransformUtils.preCheckCast(weakReference.get(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.b.get(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!z || jVar == null || lynxBaseUI == null) {
                return;
            }
            jVar.a(lynxBaseUI);
        }

        public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
            boolean dispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
            b(dispatchNestedPreScroll);
            return dispatchNestedPreScroll;
        }

        public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
            boolean dispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2);
            b(dispatchNestedPreScroll);
            return dispatchNestedPreScroll;
        }

        public void a(boolean z) {
            this.c = z;
        }

        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (this.c) {
                return super.onTouchEvent(motionEvent);
            }
            return true;
        }
    }

    public RecyclerView b(Context context) {
        return new a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this);
    }

    public RecyclerView b() {
        return (RecyclerView) ZeusTransformUtils.preCheckCast(getView(), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i c() {
        return this.g;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.e) {
            this.e = false;
            return;
        }
        if (((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAdapter() == null) {
            ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setAdapter(this.g);
        }
        this.g.a();
        f();
        int size = this.g.c != null ? this.g.c.size() : 0;
        int i = this.r;
        if (size > i && i > -1) {
            this.k.a(i);
            this.r = -1;
        }
        LLog.c("UIList", "onPropsUpdated viewNames " + size);
        if (this.c.a()) {
            this.m = true;
        }
        g gVar = this.p;
        if (gVar != null) {
            gVar.c();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutFinish(long j) {
        this.g.a(j);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingTop + this.mBorderTopWidth;
        int i2 = this.mPaddingBottom + this.mBorderBottomWidth;
        ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setPadding(this.mPaddingLeft + this.mBorderLeftWidth, i, this.mPaddingRight + this.mBorderRightWidth, i2);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList, com.lynx.tasm.behavior.ui.UIGroup
    public void onInsertChild(LynxBaseUI lynxBaseUI, int i) {
        if (f) {
            LLog.c("UIList", "insertChild index: " + i + " child: " + lynxBaseUI);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        int makeMeasureSpec;
        TraceEvent.a("UIList.measure");
        ViewGroup viewGroup = this.o;
        if (!(viewGroup != null ? viewGroup.isLayoutRequested() : ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isLayoutRequested())) {
            TraceEvent.b("UIList.measure");
            return;
        }
        measureChildren();
        setLayoutParamsInternal();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824);
        if (this.l) {
            if (f) {
                LLog.c("UIList", "UIList autoMeasure maxHeight " + this.mMaxHeight);
            }
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) this.mMaxHeight, Integer.MIN_VALUE);
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824);
        }
        ViewGroup viewGroup2 = this.o;
        if (viewGroup2 != null) {
            viewGroup2.measure(makeMeasureSpec2, makeMeasureSpec);
        } else {
            ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).measure(makeMeasureSpec2, makeMeasureSpec);
        }
        this.g.b = true;
        TraceEvent.b("UIList.measure");
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        TraceEvent.a("UIList.layout");
        ViewGroup viewGroup = this.o;
        if (!(viewGroup != null ? viewGroup.isLayoutRequested() : ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isLayoutRequested())) {
            TraceEvent.b("UIList.layout");
            return;
        }
        layoutChildren();
        ViewGroup viewGroup2 = this.o;
        if (viewGroup2 != null) {
            viewGroup2.layout(getLeft(), getTop(), getLeft() + getWidth(), getTop() + getHeight());
        } else {
            ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layout(getLeft(), getTop(), getLeft() + getWidth(), getTop() + getHeight());
        }
        ViewCompat.setClipBounds(this.mView, getBoundRectForOverflow());
        this.q.a();
        TraceEvent.b("UIList.layout");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.g
    public void requestLayout() {
        ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).requestLayout();
        if (((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isLayoutRequested()) {
            return;
        }
        final T t = this.mView;
        ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).post(new Runnable() { // from class: com.lynx.tasm.behavior.ui.list.UIList.1
            @Override // java.lang.Runnable
            public void run() {
                t.requestLayout();
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float[] scrollBy(float f2, float f3) {
        float[] fArr = new float[4];
        ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).scrollBy((int) f2, (int) f3);
        if (ZeusTransformUtils.instanceOf(((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLayoutManager(), ListLayoutManager.a.class)) {
            fArr[0] = 0.0f;
            fArr[1] = ((ListLayoutManager.a) ZeusTransformUtils.preCheckCast(((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLayoutManager(), ListLayoutManager.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            fArr[2] = f2;
            fArr[3] = f3 - fArr[1];
        } else {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = f2;
            fArr[3] = f3;
        }
        return fArr;
    }

    @LynxProp(defaultBoolean = false, name = "enable-new-exposure-strategy")
    public void setNewAppear(boolean z) {
        this.q.a(z);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setUpperThreshold(com.lynx.react.bridge.a aVar) {
        this.c.a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setLowerThreshold(com.lynx.react.bridge.a aVar) {
        this.c.b((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setUpperThresholdItemCount(com.lynx.react.bridge.a aVar) {
        this.c.c((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setLowerThresholdItemCount(com.lynx.react.bridge.a aVar) {
        this.c.d((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setScrollEventThrottle(com.lynx.react.bridge.a aVar) {
        this.c.e((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setColumnCount(int i) {
        if (this.a == i) {
            return;
        }
        this.a = i;
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLayoutManager();
        if (ZeusTransformUtils.instanceOf(layoutManager, GridLayoutManager.class)) {
            ((GridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, GridLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setSpanCount(this.a);
        } else if (ZeusTransformUtils.instanceOf(layoutManager, StaggeredGridLayoutManager.class)) {
            ((StaggeredGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, StaggeredGridLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setSpanCount(this.a);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setMainAxisGap(float f2) {
        this.b = Math.round(f2);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setCrossAxisGap(float f2) {
        int round = Math.round(f2);
        if (round == this.h) {
            return;
        }
        this.h = round;
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLayoutManager();
        if (ZeusTransformUtils.instanceOf(layoutManager, ListLayoutManager.ListGridLayoutManager.class)) {
            ((ListLayoutManager.ListGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, ListLayoutManager.ListGridLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.h);
        } else if (ZeusTransformUtils.instanceOf(layoutManager, ListLayoutManager.b.class)) {
            ((ListLayoutManager.b) ZeusTransformUtils.preCheckCast(layoutManager, ListLayoutManager.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.h);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setListType(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "single";
        }
        if (TextUtils.equals(str, this.i)) {
            return;
        }
        this.j = true;
        this.i = str;
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setUpdateAnimation(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "none")) {
            ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setItemAnimator((RecyclerView.ItemAnimator) null);
        }
        if (TextUtils.equals(str, Constants.DEFAULT_GROUP)) {
            ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setItemAnimator(new DefaultItemAnimator());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setEnablePagerSnap(com.lynx.react.bridge.a aVar) {
        if (e.a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false)) {
            if (this.n == null) {
                this.n = new PagerSnapHelper();
            }
            this.n.attachToRecyclerView((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            SnapHelper snapHelper = this.n;
            if (snapHelper != null) {
                snapHelper.attachToRecyclerView((RecyclerView) null);
                this.n = null;
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setEnableSticky(com.lynx.react.bridge.a aVar) {
        if (e.a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false) && this.o == null) {
            g gVar = new g(this);
            this.p = gVar;
            this.o = gVar.b();
            this.p.a(this.s);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setStickyOffset(com.lynx.react.bridge.a aVar) {
        int a2 = (int) com.lynx.tasm.utils.h.a(e.a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0));
        g gVar = this.p;
        if (gVar == null) {
            this.s = a2;
        } else {
            gVar.a(a2);
        }
    }

    public View d() {
        return this.o;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public com.lynx.tasm.behavior.a_.a hitTest(float f2, float f3) {
        h hVar;
        if (this.g == null) {
            return this;
        }
        g gVar = this.p;
        com.lynx.tasm.behavior.a_.a a2 = gVar != null ? gVar.a((int) f2, (int) f3) : null;
        if (a2 != null) {
            return a2;
        }
        for (int childCount = ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildCount() - 1; childCount >= 0; childCount--) {
            RecyclerView.ViewHolder childViewHolder = ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildViewHolder(((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildAt(childCount));
            if (ZeusTransformUtils.instanceOf(childViewHolder, h.class) && (hVar = (h) ZeusTransformUtils.preCheckCast(childViewHolder, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && hVar.b() != null) {
                UIComponent b = hVar.b();
                if (b.containsPoint(f2 - r1.getLeft(), f3 - r1.getTop())) {
                    return b.hitTest(f2 - r1.getLeft(), f3 - r1.getTop());
                }
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        LLog.c("UIList", "onLayoutCompleted " + this.g.c.size());
        if (!this.m || ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildCount() <= 0) {
            return;
        }
        this.c.a(this.g.c);
        this.m = false;
    }

    private void f() {
        if (this.j) {
            RecyclerView.LayoutManager layoutManager = null;
            new WeakReference(this);
            if (TextUtils.equals(this.i, "single")) {
                layoutManager = new ListLayoutManager.ListLinearLayoutManager(this.mContext, this);
            } else if (TextUtils.equals(this.i, "flow")) {
                layoutManager = new ListLayoutManager.ListGridLayoutManager(this.mContext, this.a, this.h, this);
            } else if (TextUtils.equals(this.i, "waterfall")) {
                layoutManager = new ListLayoutManager.b(this.a, this.h, 1, this);
            }
            g gVar = this.p;
            if (gVar != null) {
                gVar.a();
            }
            ((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayoutManager(layoutManager);
        }
        this.j = false;
        if (ZeusTransformUtils.instanceOf(((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLayoutManager(), GridLayoutManager.class)) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) ZeusTransformUtils.preCheckCast(((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLayoutManager(), GridLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.lynx.tasm.behavior.ui.list.UIList.2
                public int getSpanSize(int i) {
                    if (!UIList.this.g.a(i) || UIList.this.a <= 1) {
                        return 1;
                    }
                    return gridLayoutManager.getSpanCount();
                }
            });
        }
    }

    @LynxUIMethod
    public void scrollToPosition(ReadableMap readableMap, Callback callback) {
        int height;
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.g == null) {
            callback2.invoke(1, "scrollToPosition before init");
            return;
        }
        int i = readableMap2.getInt("position", 0);
        int a2 = (int) com.lynx.tasm.utils.h.a(readableMap2.getDouble("offset", 0.0d));
        boolean z = readableMap2.getBoolean("smooth", false);
        int a3 = (int) com.lynx.tasm.utils.h.a(readableMap2.getDouble("itemHeight", 0.0d));
        String string = readableMap2.getString("alignTo", "none");
        if (i < 0 || i > this.g.getItemCount()) {
            callback2.invoke(4, "position < 0 or position >= data count");
            return;
        }
        if (z) {
            this.k.a(i, string, a2, callback2);
            return;
        }
        if (TextUtils.equals(string, "middle")) {
            height = (((RecyclerView) ZeusTransformUtils.preCheckCast(getView(), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHeight() - a3) / 2;
        } else {
            if (TextUtils.equals(string, "bottom")) {
                height = ((RecyclerView) ZeusTransformUtils.preCheckCast(getView(), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHeight() - a3;
            }
            this.k.a(i, a2, callback2);
        }
        a2 += height;
        this.k.a(i, a2, callback2);
    }

    @LynxUIMethod
    public void getVisibleCells(Callback callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (callback2 == null) {
            LLog.c("UIList", "getVisibleCells with null callback");
        } else {
            callback2.invoke(0, this.c.b());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, com.lynx.tasm.b_.a> map) {
        this.c.a((Map<String, com.lynx.tasm.b_.a>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @LynxProp(customType = "false", name = "auto-measure")
    public void setAutoMeasure(com.lynx.react.bridge.a aVar) {
        this.l = e.a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
    }

    @LynxProp(customType = "true", name = "android-diffable")
    public void setDiffable(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (((RecyclerView) ZeusTransformUtils.preCheckCast(this.mView, RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAdapter() == null) {
            this.g.setHasStableIds(!e.a(aVar2, true));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setNeedVisibleCells(boolean z) {
        this.c.a = z;
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setScrollEnable(com.lynx.react.bridge.a aVar) {
        this.d = e.a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setTouchScroll(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(this.mView, a.class)) {
            ((a) ZeusTransformUtils.preCheckCast(this.mView, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(e.a(aVar2, true));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setNoInvalidate(boolean z) {
        this.e = z;
    }

    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList
    public void setInitialScrollIndex(com.lynx.react.bridge.a aVar) {
        this.r = e.a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), -1);
    }
}
