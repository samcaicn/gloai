package com.bytedance.android.livesdk.drawer;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction;
import com.bytedance.android.livehostapi.business.depend.feed.ILiveDrawerLayoutInterceptor;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.c;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowHelper;
import com.bytedance.android.livesdk.floatview.VideoInnerFloatManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: LiveDrawerDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends com.bytedance.android.live.core.widget.a implements IVideoFloatManager.AutoFloatEnable {
    private View a;
    private LiveDrawerLayout b;
    private View f;
    private View g;
    private Fragment h;
    private Fragment i;
    private Fragment j;
    private View k;
    private TextView l;
    private View m;
    private DouyinLoadingLayout n;
    private List<DrawerLayout.DrawerListener> o;
    private Bundle p;
    private RelativeLayout q;
    private com.bytedance.ies.sdk.widgets.a r;
    private DrawerLayout.DrawerListener s = new DrawerLayout.DrawerListener() { // from class: com.bytedance.android.livesdk.drawer.a.4
        public void onDrawerSlide(View view, float f) {
        }

        public void onDrawerOpened(View view) {
            c.a().b();
        }

        public void onDrawerClosed(View view) {
            c.a().c();
            a.this.dismissAllowingStateLoss();
        }

        public void onDrawerStateChanged(int i) {
            if (i != 0 || a.this.b == null || a.this.b.isDrawerOpen(8388613)) {
                return;
            }
            a.this.b.closeDrawer(8388613);
            a.this.dismissAllowingStateLoss();
        }
    };

    public String getRequestPage() {
        return "toplive";
    }

    public boolean isAutoFloatEnable() {
        return true;
    }

    public static a a(List<DrawerLayout.DrawerListener> list, Bundle bundle, com.bytedance.ies.sdk.widgets.a aVar) {
        List<DrawerLayout.DrawerListener> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        a aVar2 = new a();
        aVar2.o = list2;
        aVar2.p = bundle;
        aVar2.r = aVar;
        return aVar2;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, ZeusTransformUtils.mapRes(R.style.live_drawer_feed_dialog, "style", "live_drawer_feed_dialog"));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_drawer_feed, "layout", "ttlive_dialog_drawer_feed"), viewGroup, false, "com.byted.broadcast.lite");
        this.a = inflate;
        return inflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.b = (LiveDrawerLayout) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.drawer_layout, "id", "drawer_layout")), LiveDrawerLayout.class, "com.byted.broadcast.lite");
        this.f = this.a.findViewById(ZeusTransformUtils.mapRes(R.id.feed_panel_indicator, "id", "feed_panel_indicator"));
        this.g = this.a.findViewById(ZeusTransformUtils.mapRes(R.id.feed_panel_bar, "id", "feed_panel_bar"));
        this.k = this.a.findViewById(ZeusTransformUtils.mapRes(R.id.panel_topbar, "id", "panel_topbar"));
        this.l = (TextView) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.panel_topbar_title, "id", "panel_topbar_title")), TextView.class, "com.byted.broadcast.lite");
        this.m = this.a.findViewById(ZeusTransformUtils.mapRes(R.id.drawer_back, "id", "drawer_back"));
        this.q = (RelativeLayout) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.panel_layout_top, "id", "panel_layout_top")), RelativeLayout.class, "com.byted.broadcast.lite");
        this.b.addDrawerListener(this.s);
        if (Lists.notEmpty(this.o)) {
            Iterator<DrawerLayout.DrawerListener> it = this.o.iterator();
            while (it.hasNext()) {
                this.b.addDrawerListener((DrawerLayout.DrawerListener) ZeusTransformUtils.preCheckCast(it.next(), DrawerLayout.DrawerListener.class, "com.byted.broadcast.lite"));
            }
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.panel_layout_container, "id", "panel_layout_container")), ViewGroup.class, "com.byted.broadcast.lite");
        final ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.panel_layout, "id", "panel_layout")), ViewGroup.class, "com.byted.broadcast.lite");
        this.f.setVisibility(8);
        this.g.setVisibility(0);
        final float f = 16.0f;
        viewGroup2.setPadding((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f), 0);
        viewGroup2.setBackgroundColor(Color.parseColor("#f3000000"));
        int screenWidth = (int) (UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) - UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f));
        if (screenWidth <= 0) {
            return;
        }
        LiveAccessibilityHelper.a(this.g, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_back, "string", "ttlive_label_back")));
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.drawer.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                a.this.b(false);
            }
        });
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        layoutParams.width = screenWidth;
        viewGroup.setLayoutParams(layoutParams);
        this.b.post(new Runnable() { // from class: com.bytedance.android.livesdk.drawer.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.isVisible()) {
                    if (a.this.b != null) {
                        a.this.b.openDrawer(8388613);
                    }
                    if (a.this.h == null) {
                        a aVar = a.this;
                        aVar.n = (DouyinLoadingLayout) ZeusTransformUtils.preCheckCast(aVar.a.findViewById(ZeusTransformUtils.mapRes(R.id.dmt_loading_layout, "id", "dmt_loading_layout")), DouyinLoadingLayout.class, "com.byted.broadcast.lite");
                        a.this.n.setVisibility(0);
                        IHostFeed iHostFeed = (IHostFeed) ZeusTransformUtils.preCheckCast(e.a(IHostFeed.class), IHostFeed.class, "com.byted.broadcast.lite");
                        if (iHostFeed == null) {
                            return;
                        }
                        a.this.h = iHostFeed.createDrawerFeedFragment(new IDrawerFeedAction() { // from class: com.bytedance.android.livesdk.drawer.a.2.1
                            @Override // com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction
                            public void disableDrawerSlide() {
                                a.this.a(true);
                            }

                            @Override // com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction
                            public void closeDrawerDialog() {
                                if (a.this.b != null && ViewCompat.isAttachedToWindow(a.this.b) && a.this.b.isDrawerOpen(8388613)) {
                                    a.this.b.closeDrawer(8388613);
                                } else {
                                    a.this.dismiss();
                                }
                            }

                            @Override // com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction
                            public void feedEnd() {
                                a.this.c();
                            }

                            @Override // com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction
                            public void setDrawerLockMode(int i) {
                                if (a.this.b != null) {
                                    if (i == 2) {
                                        if (a.this.b.getDrawerLockMode(8388611) == 0) {
                                            a.this.b.setDrawerLockMode(i);
                                            return;
                                        }
                                        return;
                                    }
                                    a.this.b.setDrawerLockMode(i);
                                }
                            }

                            @Override // com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction
                            public void setInterceptor(ILiveDrawerLayoutInterceptor iLiveDrawerLayoutInterceptor) {
                                ILiveDrawerLayoutInterceptor iLiveDrawerLayoutInterceptor2 = (ILiveDrawerLayoutInterceptor) ZeusTransformUtils.wrapperContextForParams(iLiveDrawerLayoutInterceptor, ILiveDrawerLayoutInterceptor.class, "com.byted.broadcast.lite");
                                if (a.this.b != null) {
                                    a.this.b.setDrawerLayoutInterceptor(iLiveDrawerLayoutInterceptor2);
                                }
                            }

                            @Override // com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction
                            public void enterSearch() {
                                if (ZeusTransformUtils.instanceOf(a.this.i, com.bytedance.android.live.j.a.a.class)) {
                                    ((com.bytedance.android.live.j.a.a) ZeusTransformUtils.preCheckCast(a.this.i, com.bytedance.android.live.j.a.a.class, "com.byted.broadcast.lite")).b(true);
                                }
                            }
                        }, a.this.e());
                        if (a.this.h != null) {
                            a.this.h.setArguments(a.this.p);
                        }
                    }
                    com.bytedance.android.live.j.a.b bVar = (com.bytedance.android.live.j.a.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.j.a.b.class), com.bytedance.android.live.j.a.b.class, "com.byted.broadcast.lite");
                    if (a.this.i != null || bVar == null || !bVar.a() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                        a.this.q.setVisibility(8);
                    } else {
                        if (!a.this.e()) {
                            a.this.q.setVisibility(0);
                        }
                        com.bytedance.android.livesdk.ao.b.cc.setValue(true);
                        a aVar2 = a.this;
                        aVar2.i = bVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a.this.e() ? null : a.this.q, a.this.p, new com.bytedance.android.live.j.a.c() { // from class: com.bytedance.android.livesdk.drawer.a.2.2
                        });
                    }
                    Room room = a.this.r != null ? (Room) ZeusTransformUtils.preCheckCast(a.this.r.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
                    if (room != null && ZeusTransformUtils.instanceOf(a.this.i, com.bytedance.android.live.j.a.a.class)) {
                        ((com.bytedance.android.live.j.a.a) ZeusTransformUtils.preCheckCast(a.this.i, com.bytedance.android.live.j.a.a.class, "com.byted.broadcast.lite")).a(room.getId());
                    }
                    if (room != null && bVar != null && bVar.a(room.getId(), (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"))) {
                        a.this.c();
                        if (ZeusTransformUtils.instanceOf(a.this.i, com.bytedance.android.live.j.a.a.class)) {
                            ((com.bytedance.android.live.j.a.a) ZeusTransformUtils.preCheckCast(a.this.i, com.bytedance.android.live.j.a.a.class, "com.byted.broadcast.lite")).b(false);
                            return;
                        }
                        return;
                    }
                    a aVar3 = a.this;
                    aVar3.a(aVar3.i, a.this.h);
                    if (ZeusTransformUtils.instanceOf(a.this.i, com.bytedance.android.live.j.a.a.class)) {
                        ((com.bytedance.android.live.j.a.a) ZeusTransformUtils.preCheckCast(a.this.i, com.bytedance.android.live.j.a.a.class, "com.byted.broadcast.lite")).a();
                    }
                }
            }
        });
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.bytedance.android.livesdk.drawer.a.3
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (4 == i && 1 == keyEvent.getAction()) {
                    return a.this.b();
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Fragment fragment, Fragment fragment2) {
        if (fragment2 == null) {
            return;
        }
        if (this.j != fragment2) {
            this.j = fragment2;
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            if (!fragment2.isAdded()) {
                if (fragment != null && fragment.isAdded()) {
                    beginTransaction.hide(fragment);
                }
                beginTransaction.add(ZeusTransformUtils.mapRes(R.id.panel_feed_container, "id", "panel_feed_container"), fragment2).commitAllowingStateLoss();
            } else {
                if (fragment != null && fragment.isAdded()) {
                    beginTransaction.hide(fragment);
                }
                beginTransaction.show(fragment2).commitAllowingStateLoss();
            }
        }
        if (ZeusTransformUtils.instanceOf(this.i, com.bytedance.android.live.j.a.a.class)) {
            ((com.bytedance.android.live.j.a.a) ZeusTransformUtils.preCheckCast(this.i, com.bytedance.android.live.j.a.a.class, "com.byted.broadcast.lite")).a(this.j == this.i);
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                window.addFlags(Integer.MIN_VALUE);
                window.setNavigationBarColor(-16777216);
                window.setLayout(-1, -1);
            }
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || !n.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"))) {
                return;
            }
            window.clearFlags(1024);
        }
    }

    public boolean b() {
        DrawerLayout drawerLayout = this.b;
        if (drawerLayout == null || !ViewCompat.isAttachedToWindow(drawerLayout) || !this.b.isDrawerOpen(8388613)) {
            return false;
        }
        this.b.closeDrawer(8388613);
        if (!d()) {
            return true;
        }
        VideoInnerFloatManager.a.a().e(this, (FrameLayout) ZeusTransformUtils.preCheckCast(this.a, FrameLayout.class, "com.byted.broadcast.lite"));
        return true;
    }

    public void c() {
        DouyinLoadingLayout douyinLoadingLayout = this.n;
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.setVisibility(8);
        }
    }

    public void a(boolean z) {
        DrawerLayout drawerLayout = this.b;
        if (drawerLayout == null || !ViewCompat.isAttachedToWindow(drawerLayout)) {
            return;
        }
        this.b.requestDisallowInterceptTouchEvent(z);
    }

    public void b(boolean z) {
        DrawerLayout drawerLayout = this.b;
        if (drawerLayout == null || !ViewCompat.isAttachedToWindow(drawerLayout)) {
            return;
        }
        if (z) {
            this.b.openDrawer(8388613);
        } else {
            this.b.closeDrawer(8388613);
        }
    }

    public void onStart() {
        super.onStart();
        if (d()) {
            VideoInnerFloatManager.a.a().a(this, (FrameLayout) ZeusTransformUtils.preCheckCast(this.a, FrameLayout.class, "com.byted.broadcast.lite"));
        }
    }

    public void onStop() {
        super.onStop();
        if (d()) {
            VideoInnerFloatManager.a.a().b(this, (FrameLayout) ZeusTransformUtils.preCheckCast(this.a, FrameLayout.class, "com.byted.broadcast.lite"));
        }
    }

    public void onPause() {
        super.onPause();
        if (d()) {
            VideoInnerFloatManager.a.a().c(this, (FrameLayout) ZeusTransformUtils.preCheckCast(this.a, FrameLayout.class, "com.byted.broadcast.lite"));
        }
    }

    public void onResume() {
        super.onResume();
        if (d()) {
            VideoInnerFloatManager.a.a().d(this, (FrameLayout) ZeusTransformUtils.preCheckCast(this.a, FrameLayout.class, "com.byted.broadcast.lite"));
        }
    }

    private boolean d() {
        return VideoFloatWindowHelper.a.a(getRequestPage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        return ((IHostFeed) ZeusTransformUtils.preCheckCast(e.a(IHostFeed.class), IHostFeed.class, "com.byted.broadcast.lite")).shouldDrawerMultiTab() && ((Boolean) ZeusTransformUtils.preCheckCast(DrawerSettingKeys.ENABLE_DRAWER_MULTI_TAB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.DRAWER_MULTI_TAB_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public void finish() {
        b();
    }
}
