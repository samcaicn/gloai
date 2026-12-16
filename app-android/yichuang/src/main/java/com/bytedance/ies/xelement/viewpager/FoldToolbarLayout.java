package com.bytedance.ies.xelement.viewpager;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.viewpager.Pager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: FoldToolbarLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0010J\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0013J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\bH\u0016J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0006J\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0000¢\u0006\u0002\b\u001fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/ies/xelement/viewpager/FoldToolbarLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mCompatContainerPopup", "", "mInitScrollFlag", "", "mScrollEnable", "addFoldBodyView", "", "unFoldView", "Landroid/view/View;", "addFoldHeader", "needFoldView", "addFoldHeader$x_element_fold_view_newelement", "addFoldToolbar", "mView", "addFoldToolbar$x_element_fold_view_newelement", "addViewToAppBarLayout", "addViewToCollapsingToolbarLayout", "canScrollVertically", "direction", "setCompatContainerPopup", "compatContainerPopup", "setScrollEnable", "scrollEnable", "updateTabLayout", "newTabLayout", "Lcom/google/android/material/tabs/TabLayout;", "updateTabLayout$x_element_fold_view_newelement", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.viewpager.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class FoldToolbarLayout extends CoordinatorLayout {
    private boolean a;
    private int b;
    private boolean c;
    private HashMap d;

    /* JADX WARN: Multi-variable type inference failed */
    public View a(int i) {
        if (this.d == null) {
            this.d = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(i)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FoldToolbarLayout(android.content.Context r6) {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r6, r0)
            r5.<init>(r6)
            r0 = 1
            r5.a = r0
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            int r2 = com.byted.broadcast.lite.R.layout.x_foldtoolbar_layout
            java.lang.String r3 = "layout"
            java.lang.String r4 = "x_foldtoolbar_layout"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            java.lang.Class<android.view.ViewGroup> r3 = android.view.ViewGroup.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r3, r1)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            android.view.View r6 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r6, r2, r3, r0, r1)
            java.lang.String r0 = "inflate"
            kotlin.jvm.internal.l.b(r6, r0)
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r2 = -1
            r0.<init>(r2, r2)
            r6.setLayoutParams(r0)
            int r6 = com.byted.broadcast.lite.R.id.collapsing_toolbar_layout
            java.lang.String r0 = "id"
            java.lang.String r2 = "collapsing_toolbar_layout"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r2)
            android.view.View r6 = r5.a(r6)
            java.lang.Class<com.google.android.material.appbar.CollapsingToolbarLayout> r0 = com.google.android.material.appbar.CollapsingToolbarLayout.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            com.google.android.material.appbar.CollapsingToolbarLayout r6 = (com.google.android.material.appbar.CollapsingToolbarLayout) r6
            kotlin.jvm.internal.l.b(r6, r2)
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            java.lang.Class<com.google.android.material.appbar.AppBarLayout$LayoutParams> r0 = com.google.android.material.appbar.AppBarLayout.LayoutParams.class
            boolean r0 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r6, r0)
            if (r0 == 0) goto L70
            java.lang.Class<com.google.android.material.appbar.AppBarLayout$LayoutParams> r0 = com.google.android.material.appbar.AppBarLayout.LayoutParams.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            com.google.android.material.appbar.AppBarLayout$LayoutParams r6 = (com.google.android.material.appbar.AppBarLayout.LayoutParams) r6
            int r6 = r6.a()
            r5.b = r6
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.viewpager.FoldToolbarLayout.<init>(android.content.Context):void");
    }

    public final void setScrollEnable(boolean scrollEnable) {
        this.a = scrollEnable;
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.collapsing_toolbar_layout, "id", "collapsing_toolbar_layout")), CollapsingToolbarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(collapsingToolbarLayout, "collapsing_toolbar_layout");
        ViewGroup.LayoutParams layoutParams = collapsingToolbarLayout.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, AppBarLayout.LayoutParams.class)) {
            if (!scrollEnable) {
                ((AppBarLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, AppBarLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(0);
            } else {
                ((AppBarLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, AppBarLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.b);
            }
            CollapsingToolbarLayout collapsingToolbarLayout2 = (CollapsingToolbarLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.collapsing_toolbar_layout, "id", "collapsing_toolbar_layout")), CollapsingToolbarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(collapsingToolbarLayout2, "collapsing_toolbar_layout");
            collapsingToolbarLayout2.setLayoutParams(layoutParams);
        }
    }

    public final void setCompatContainerPopup(boolean compatContainerPopup) {
        this.c = compatContainerPopup;
    }

    /* compiled from: FoldToolbarLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/ies/xelement/viewpager/FoldToolbarLayout$addFoldBodyView$1", "Lcom/bytedance/ies/xelement/viewpager/Pager$IOnTabLayoutUpdateListener;", "onTabLayoutUpdate", "", "mTab", "Lcom/google/android/material/tabs/TabLayout;", "enableDrag", "", "x-element-fold-view_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.viewpager.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements Pager.e {
        final /* synthetic */ View b;

        a(View view) {
            this.b = view;
        }

        @Override // com.bytedance.ies.xelement.viewpager.Pager.e
        public void a(TabLayout tabLayout, boolean z) {
            l.d(tabLayout, "mTab");
            ((Pager) ZeusTransformUtils.preCheckCast(this.b, Pager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((View) ZeusTransformUtils.preCheckCast(tabLayout, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            FoldToolbarLayout.this.a(tabLayout);
            ((CustomAppBarLayout) ZeusTransformUtils.preCheckCast(FoldToolbarLayout.this.findViewById(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setIsEnableTabbarDrag(z);
        }
    }

    public final void a(View view) {
        l.d(view, "unFoldView");
        if (ZeusTransformUtils.instanceOf(view, Pager.class)) {
            ((Pager) ZeusTransformUtils.preCheckCast(view, Pager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTabLayoutUpdateListener$x_element_fold_view_newelement((Pager.e) ZeusTransformUtils.preCheckCast(new a(view), Pager.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (((Pager) ZeusTransformUtils.preCheckCast(view, Pager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getN() != null) {
                ((Pager) ZeusTransformUtils.preCheckCast(view, Pager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((View) ZeusTransformUtils.preCheckCast(((Pager) ZeusTransformUtils.preCheckCast(view, Pager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getN(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                TabLayout n = ((Pager) ZeusTransformUtils.preCheckCast(view, Pager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getN();
                if (n == null) {
                    throw new u("null cannot be cast to non-null type android.view.View");
                }
                d((View) ZeusTransformUtils.preCheckCast(n, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(new ViewGroup.LayoutParams(-1, -1));
            layoutParams.setBehavior((CoordinatorLayout.Behavior) ZeusTransformUtils.preCheckCast(new AppBarLayout.ScrollingViewBehavior(), CoordinatorLayout.Behavior.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            ((Pager) ZeusTransformUtils.preCheckCast(view, Pager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        addView(view);
    }

    public final void a(TabLayout tabLayout) {
        l.d(tabLayout, "newTabLayout");
        TabLayout tabLayout2 = (TabLayout) ZeusTransformUtils.preCheckCast((Object) null, TabLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(customAppBarLayout, "app_bar_layout");
        int childCount = customAppBarLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            View childAt = ((CustomAppBarLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildAt(i);
            if (ZeusTransformUtils.instanceOf(childAt, TabLayout.class)) {
                tabLayout2 = (TabLayout) ZeusTransformUtils.preCheckCast(childAt, TabLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                break;
            }
            i++;
        }
        if (tabLayout2 != null) {
            ((CustomAppBarLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView((View) ZeusTransformUtils.preCheckCast(tabLayout2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        d((View) ZeusTransformUtils.preCheckCast(tabLayout, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void b(View view) {
        l.d(view, "needFoldView");
        e(view);
    }

    public final void c(View view) {
        l.d(view, "mView");
        Toolbar toolbar = (Toolbar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.x_fold_toolbar, "id", "x_fold_toolbar")), Toolbar.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(toolbar, "x_fold_toolbar");
        toolbar.setVisibility(0);
        ((Toolbar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.x_fold_toolbar, "id", "x_fold_toolbar")), Toolbar.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(view);
    }

    private final void d(View view) {
        ((CustomAppBarLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(view);
    }

    private final void e(View view) {
        ((CollapsingToolbarLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.collapsing_toolbar_layout, "id", "collapsing_toolbar_layout")), CollapsingToolbarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(view, 0);
    }

    public boolean canScrollVertically(int direction) {
        CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(customAppBarLayout, "app_bar_layout");
        ViewGroup.LayoutParams layoutParams = customAppBarLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.support.design.widget.CoordinatorLayout.LayoutParams");
        }
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, CoordinatorLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBehavior();
        if (!this.c || !ZeusTransformUtils.instanceOf(behavior, AppBarLayout.Behavior.class)) {
            return super.canScrollVertically(direction);
        }
        if (((AppBarLayout.Behavior) ZeusTransformUtils.preCheckCast(behavior, AppBarLayout.Behavior.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTopAndBottomOffset() < 0 || (direction > 0 && ((AppBarLayout.Behavior) ZeusTransformUtils.preCheckCast(behavior, AppBarLayout.Behavior.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTopAndBottomOffset() == 0)) {
            return true;
        }
        if (direction >= 0 || ((AppBarLayout.Behavior) ZeusTransformUtils.preCheckCast(behavior, AppBarLayout.Behavior.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTopAndBottomOffset() != 0) {
            return super.canScrollVertically(direction);
        }
        return false;
    }
}
