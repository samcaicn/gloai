package com.bytedance.android.livesdk.feed.f_;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.uikit.refresh.b;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback;
import com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback;
import com.bytedance.android.livesdk.feed.adapter.b;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.n;
import com.bytedance.android.livesdk.feed.q.c;
import com.bytedance.android.livesdk.feed.q.g;
import com.bytedance.android.livesdk.feed.q.h;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: BaseTabFeedFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b extends a {
    private com.bytedance.android.livesdk.feed.q.b a;
    private h b;
    private boolean c;
    private int d = -1;
    private long e = 0;
    protected BannerSwipeRefreshLayout m;
    protected g n;
    public com.bytedance.android.livesdk.feed.tab.d.a o;
    protected c p;
    protected View q;
    protected ImageView r;
    protected TextView s;
    protected ImageView t;

    @Override // com.bytedance.android.livesdk.feed.i
    public void a(FeedItem feedItem, long j) {
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("user_visible")) {
            return;
        }
        setUserVisibleHint(arguments.getBoolean("user_visible"));
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.q = onCreateView;
        a(onCreateView);
        return this.q;
    }

    public void a(View view) {
        this.m = (BannerSwipeRefreshLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.swipe_refresh, "id", "swipe_refresh")), BannerSwipeRefreshLayout.class, "com.byted.broadcast.lite");
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_feed_start_live, "id", "ttlive_feed_start_live")), ImageView.class, "com.byted.broadcast.lite");
        this.r = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.f_.-$$Lambda$b$53Z1C6_UC7PoODl8k6QR2WCANTs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b.this.d(view2);
            }
        });
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0 && TTLiveSDK.hostService().user().isLogin()) {
            TTLiveSDK.hostService().user().requestLivePermission(new ILivePermissionCallback() { // from class: com.bytedance.android.livesdk.feed.f_.b.1
                @Override // com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback
                public void onFailed(Throwable th) {
                    com.bytedance.android.livesdk.ao.b.fo.setValue(false);
                    com.bytedance.android.live.core.b_.a.e("BaseTabFeedFragment", th.toString());
                }

                @Override // com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback
                public void onSuccess(boolean z) {
                    com.bytedance.android.livesdk.ao.b.fo.setValue(Boolean.valueOf(z));
                    com.bytedance.android.live.core.b_.a.e("BaseTabFeedFragment", "Success");
                    b.this.i();
                    if (z) {
                        com.bytedance.android.livesdk.log.h.a().a(0);
                    }
                }
            });
        } else if (!TTLiveSDK.hostService().user().isLogin()) {
            com.bytedance.android.livesdk.ao.b.fo.setValue(true);
            com.bytedance.android.livesdk.log.h.a().a(0);
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bt_start_live, "id", "bt_start_live")), TextView.class, "com.byted.broadcast.lite");
        this.s = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.f_.-$$Lambda$b$6iAU_lTnqlDqvfD2kUVFik8NEdg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b.this.c(view2);
            }
        });
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bt_start_live2, "id", "bt_start_live2")), ImageView.class, "com.byted.broadcast.lite");
        this.t = imageView2;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.f_.-$$Lambda$b$AY59ptIKebHAWleLavgEYfpnOU4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b.this.b(view2);
            }
        });
        this.k.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.feed.f_.b.2
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i != 0) {
                    b.this.a.a(recyclerView);
                } else {
                    b.this.a.b(recyclerView);
                }
                com.bytedance.android.livesdk.feed.l_.a.a().a(i);
                com.bytedance.android.live.core.performance.b a = com.bytedance.android.live.core.performance.b.a();
                String name = c.a.c.name();
                b bVar = b.this;
                a.a(name, bVar, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(bVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i);
            }

            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (i2 > 20) {
                    b.this.a(0);
                } else if (i2 < -20) {
                    b.this.a(1);
                }
            }
        });
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        if (System.currentTimeMillis() - this.e <= 3000) {
            return;
        }
        this.e = System.currentTimeMillis();
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from", "live_tab");
        hashMap.put("is_login", LiveFeedContext.hostService().user().isLogin() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_tab_take_button_click", hashMap, new Object[0]);
        LiveFeedContext.hostService().hostApp().enterRecorderActivity((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        g();
    }

    private void g() {
        if (System.currentTimeMillis() - this.e <= 3000) {
            return;
        }
        com.bytedance.android.livesdk.log.h.a().a(1);
        this.e = System.currentTimeMillis();
        if (!TTLiveSDK.hostService().user().isLogin()) {
            TTLiveSDK.hostService().user().login((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), new ILoginCallback() { // from class: com.bytedance.android.livesdk.feed.f_.b.3
                @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
                public void onCancel(Throwable th) {
                }

                @Override // com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback
                public void onSuccess(com.bytedance.android.live.base.model.user.h hVar) {
                    TTLiveSDK.hostService().user().requestLivePermission(new ILivePermissionCallback() { // from class: com.bytedance.android.livesdk.feed.f_.b.3.1
                        @Override // com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback
                        public void onFailed(Throwable th) {
                            com.bytedance.android.live.core.b_.a.e("BaseTabFeedFragment", th.toString());
                            com.bytedance.android.livesdk.ao.b.fo.setValue(false);
                            b.this.i();
                        }

                        @Override // com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback
                        public void onSuccess(boolean z) {
                            com.bytedance.android.livesdk.ao.b.fo.setValue(Boolean.valueOf(z));
                            com.bytedance.android.live.core.b_.a.e("BaseTabFeedFragment", "Success");
                            b.this.i();
                        }
                    });
                }
            }, "", "", 0, "", "", "");
        } else {
            h();
        }
    }

    private void h() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", "more_anchor");
            String str = "sslocal://openRecord?enter_from=urge_update&tab=live&source_params=" + jSONObject.toString();
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                ((IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str, new Bundle());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(int i) {
        if (B()) {
            a(i, this.r);
            return;
        }
        if (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fo.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN_ANIMA.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            return;
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
            a(i, this.s);
        } else if (((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2) {
            a(i, this.t);
        }
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public b.a a(b.a aVar) {
        return aVar.a(new BannerSwipeRefreshLayout.a() { // from class: com.bytedance.android.livesdk.feed.f_.b.4
            @Override // com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout.a
            public void a(ViewPager viewPager, View view) {
                b.this.m.a(viewPager, view);
            }

            @Override // com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout.a
            public void a(RecyclerView recyclerView) {
                b.this.m.a(recyclerView);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            u();
        } else {
            t();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public void onStop() {
        super.onStop();
        u();
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public void onResume() {
        super.onResume();
        t();
        j();
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0 || !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fo.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.s.setVisibility(8);
            this.t.setVisibility(8);
        } else if (((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.LIVE_FEED_DOUYIN_START_LIVE_BTN.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
            this.s.setVisibility(0);
            this.t.setVisibility(8);
        } else {
            this.t.setVisibility(0);
            this.s.setVisibility(8);
        }
    }

    public void u() {
        this.e = 0L;
        com.bytedance.android.livesdk.feed.q.b bVar = this.a;
        if (bVar != null) {
            bVar.a();
        }
        h hVar = this.b;
        if (hVar != null) {
            hVar.b();
        }
    }

    public void t() {
        h hVar = this.b;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.a = (com.bytedance.android.livesdk.feed.q.b) ZeusTransformUtils.preCheckCast(ViewModelProviders.of(this, this.j.a(r())).get(com.bytedance.android.livesdk.feed.q.b.class), com.bytedance.android.livesdk.feed.q.b.class, "com.byted.broadcast.lite");
        this.o = C();
        this.p = (com.bytedance.android.livesdk.feed.q.c) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.o).get(com.bytedance.android.livesdk.feed.q.c.class), com.bytedance.android.livesdk.feed.q.c.class, "com.byted.broadcast.lite");
        h hVar = (h) ZeusTransformUtils.preCheckCast(ViewModelProviders.of(this, this.j).get(h.class), h.class, "com.byted.broadcast.lite");
        this.b = hVar;
        hVar.d().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.f_.-$$Lambda$b$P12_lr-B-3qm0-g9ihuHxmGi8nQ
            public final void accept(Object obj) {
                b.this.a(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.f_.-$$Lambda$b$Ihsz2pkRUIazBG8QUOR5BI8JaQE
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj) throws Exception {
        g gVar = this.n;
        if (gVar != null) {
            gVar.a("enter_auto");
        }
    }

    public long r() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getLong("id");
        }
        return -1L;
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    /* renamed from: a */
    public void b(FeedItem feedItem) {
        super.b(feedItem);
        h hVar = this.b;
        if (hVar != null) {
            hVar.a();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public com.bytedance.android.livesdk.feed.q.e m() {
        g gVar = (g) ZeusTransformUtils.preCheckCast(ViewModelProviders.of(this, this.j.a(r()).a(this)).get(A()), g.class, "com.byted.broadcast.lite");
        this.n = gVar;
        gVar.c().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.f_.-$$Lambda$b$O8_MdWFYh5fbW21WIFy9yjxQf08
            public final void onChanged(Object obj) {
                b.this.a((com.bytedance.android.live.core.d.b) obj);
            }
        });
        this.m.setOnRefreshListener(new b.InterfaceC0030b() { // from class: com.bytedance.android.livesdk.feed.f_.-$$Lambda$b$G5kJOf4BnFou4Uuxo68qZSoKJiE
            @Override // com.bytedance.android.live.uikit.refresh.b.InterfaceC0030b
            public final void onRefresh() {
                b.this.k();
            }
        });
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.core.d.b bVar) {
        this.m.setRefreshing(bVar != null && bVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        this.n.a("feed_refresh");
    }

    public Class<? extends g> A() {
        return g.class;
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public RecyclerView.ItemDecoration v() {
        this.k.setPadding(this.k.getPaddingLeft(), this.k.getPaddingTop(), this.k.getPaddingRight(), this.k.getPaddingBottom());
        return new com.bytedance.android.livesdk.feed.ui.a();
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a, com.bytedance.android.livesdk.feed.g
    public int K_() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.FEED_PRELOAD.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        return intValue <= 1 ? super.K_() : intValue;
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a, com.bytedance.android.livesdk.feed.g
    public final long c() {
        return r();
    }

    private void j() {
        if (this.d == ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.START_LIVE_ICON_POSITION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() && B()) {
            return;
        }
        this.d = ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.START_LIVE_ICON_POSITION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (B()) {
            this.r.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.r.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.START_LIVE_ICON_POSITION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (intValue == 1) {
                layoutParams.addRule(20, -1);
                layoutParams.addRule(9, -1);
                layoutParams.addRule(12, -1);
                return;
            } else if (intValue == 3) {
                layoutParams.addRule(21, -1);
                layoutParams.addRule(11, -1);
                layoutParams.addRule(12, -1);
                return;
            } else {
                layoutParams.addRule(12, -1);
                layoutParams.addRule(14, -1);
                return;
            }
        }
        this.r.setVisibility(8);
    }

    private void a(int i, final View view) {
        if (this.c) {
            return;
        }
        boolean z = view.getVisibility() == 0;
        float a = an.a(100.0f);
        if (i == 0) {
            if (z) {
                this.c = true;
                view.animate().setDuration(300L).translationY(a).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.feed.f_.b.5
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        view.setVisibility(8);
                        b.this.c = false;
                    }
                }).alpha(0.0f).start();
                return;
            }
            return;
        }
        if (i == 1 && !z) {
            this.c = true;
            view.setVisibility(0);
            view.setTranslationY(a);
            view.animate().setDuration(300L).translationY(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.feed.f_.b.6
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    b.this.c = false;
                }
            }).alpha(1.0f).start();
        }
    }

    public boolean B() {
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.START_LIVE_ICON_POSITION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0;
    }

    com.bytedance.android.livesdk.feed.tab.d.a C() {
        return new com.bytedance.android.livesdk.feed.tab.d.a(com.bytedance.android.livesdk.feed.tab.b.c.a(), new n(), com.bytedance.android.livesdk.feed.n.c.a().c());
    }
}
