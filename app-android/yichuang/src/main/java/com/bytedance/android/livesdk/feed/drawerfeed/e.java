package com.bytedance.android.livesdk.feed.drawerfeed;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.d.b;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.fresco.ImageTypeRecorder;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.uikit.refresh.b;
import com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.adapter.b;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.drawerfeed.event.DrawerItemLongPressEvent;
import com.bytedance.android.livesdk.feed.i.i;
import com.bytedance.android.livesdk.feed.openui.LiveCoverConfigExtend;
import com.bytedance.android.livesdk.feed.preview.IPreviewComponent;
import com.bytedance.android.livesdk.feed.preview.PreviewComponentProvider;
import com.bytedance.android.livesdk.feed.q.f;
import com.bytedance.android.livesdk.feed.q.g;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.feed.repository.FeedRepository;
import com.bytedance.android.livesdk.feed.repository.IFeedRepository;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.ui.LiveFeedFloatTabView;
import com.bytedance.android.livesdk.feed.ui.LiveTabIndicator;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.feed.IFeedActivity;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: DrawerFeedLiveFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends com.bytedance.android.livesdk.feed.f.b implements IFeedLiveParams {
    private static final String u = "com.bytedance.android.livesdk.feed.drawerfeed.e";
    private f C;
    private IPreviewComponent H;
    private RecyclerView.OnScrollListener J;
    protected View a;
    protected IRenderView b;
    LiveFeedFloatTabView c;
    protected com.bytedance.android.livesdk.feed.ui.d d;
    c e;
    ILivePlayerClient g;
    com.bytedance.android.live.core.a.b<com.bytedance.android.livesdk.feed.k.c, FeedItem> h;
    private Map<String, String> v;
    private GridLayoutManager w;
    private IDrawerFeedAction x;
    com.bytedance.android.livesdk.feed.c.b f = com.bytedance.android.livesdk.feed.n.c.a().b();
    private Integer y = null;
    private boolean z = false;
    private final RecyclerView.OnScrollListener A = new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.e.1
        private boolean b = false;

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (e.this.z) {
                com.bytedance.android.livesdk.ak.a.a().a(new DrawerItemLongPressEvent(0L));
                e.this.z = false;
            }
            if (this.b && e.this.y != null) {
                if (i2 >= 0 || e.this.y.intValue() < 0) {
                    if (i2 <= 5 || e.this.y.intValue() < 0) {
                        return;
                    }
                    e.this.c.b();
                    return;
                }
                int findFirstVisibleItemPosition = e.this.w.findFirstVisibleItemPosition();
                if (findFirstVisibleItemPosition > e.this.y.intValue()) {
                    if (i2 < -5) {
                        e.this.c.a();
                    }
                } else if (findFirstVisibleItemPosition < e.this.y.intValue()) {
                    e.this.c.c();
                }
            }
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (e.this.y != null && i == 0) {
                if (e.this.w.findFirstVisibleItemPosition() <= e.this.y.intValue() && e.this.c.d()) {
                    e.this.c.c();
                    this.b = false;
                } else {
                    this.b = true;
                }
            }
        }
    };
    private final Map<Long, com.bytedance.android.livesdk.feed.k.c> B = new HashMap();
    private String D = "";
    private String E = "";
    private boolean F = true;
    private com.bytedance.android.livesdk.feed.k.f G = null;
    private boolean I = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List a(com.bytedance.android.livesdk.feed.k.c cVar, List list) throws Exception {
        return (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String i() {
        return "homepage_hot";
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String j() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String k() {
        return "";
    }

    public static com.bytedance.android.livesdk.feed.f.b a(IDrawerFeedAction iDrawerFeedAction) {
        IDrawerFeedAction iDrawerFeedAction2 = (IDrawerFeedAction) ZeusTransformUtils.wrapperContextForParams(iDrawerFeedAction, IDrawerFeedAction.class, "com.byted.broadcast.lite");
        e eVar = new e();
        eVar.x = iDrawerFeedAction2;
        return eVar;
    }

    @Override // com.bytedance.android.livesdk.feed.f.b, com.bytedance.android.livesdk.feed.f.a
    public void onCreate(Bundle bundle) {
        String str;
        IEnterConfigManager.a a2;
        com.bytedance.android.live.core.performance.c.a(c.a.a);
        com.bytedance.android.live.core.performance.b.a().b(c.a.a.name(), this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.performance.b.a().a(c.a.a.name(), this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        String drawerUrl = com.bytedance.android.live.m.e.a(m.class) != null ? ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getDrawerUrl() : null;
        if (!TextUtils.isEmpty(drawerUrl)) {
            this.D = drawerUrl;
        } else {
            List<com.bytedance.android.livesdk.feed.k.f> d = com.bytedance.android.livesdk.feed.tab.b.c.a().d();
            if (d != null && d.size() > 0) {
                com.bytedance.android.livesdk.feed.k.f fVar = (com.bytedance.android.livesdk.feed.k.f) ZeusTransformUtils.preCheckCast(d.get(0), com.bytedance.android.livesdk.feed.k.f.class, "com.byted.broadcast.lite");
                this.G = fVar;
                this.D = fVar.b();
            }
        }
        super.onCreate(bundle);
        if (((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager() == null || (a2 = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a()) == null || !a2.getC()) {
            str = "live_merge";
        } else {
            this.D = DrawerChannelIdUtils.a(this.D);
            str = "live_merge_task";
        }
        this.D = com.bytedance.android.live.core.feed.b.a(str);
        a(getArguments());
        f fVar2 = (f) ZeusTransformUtils.preCheckCast(ViewModelProviders.of(this, this.j.a(r())).get(f.class), f.class, "com.byted.broadcast.lite");
        this.C = fVar2;
        fVar2.a();
        this.C.a(this.D);
        this.C.a(true);
        this.e = new d(this).a();
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click");
        hashMap.put("event_belong", "tab_click");
        hashMap.put("enter_from_merge", "live_merge");
        com.bytedance.android.livesdk.feed.log.b.a().a("live_enter", hashMap);
        a("onCreate()");
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.feed.drawer.b.class).compose(j.a(this)).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$uGZGOzrxtnhifq9KRFDFCntqDoQ
            public final void accept(Object obj) {
                e.this.a((com.bytedance.android.livesdk.feed.drawer.b) obj);
            }
        });
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(DrawerItemLongPressEvent.class).compose(j.a(this)).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$0bQZj0v1smxA8pGHwqC-ZelNJEk
            public final void accept(Object obj) {
                e.this.a((DrawerItemLongPressEvent) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.livesdk.feed.drawer.b bVar) throws Exception {
        IDrawerFeedAction iDrawerFeedAction;
        int a2 = bVar.a();
        if (a2 != 0) {
            if (a2 == 1 && (iDrawerFeedAction = this.x) != null) {
                iDrawerFeedAction.disableDrawerSlide();
                return;
            }
            return;
        }
        IDrawerFeedAction iDrawerFeedAction2 = this.x;
        if (iDrawerFeedAction2 != null) {
            iDrawerFeedAction2.closeDrawerDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DrawerItemLongPressEvent drawerItemLongPressEvent) throws Exception {
        if (drawerItemLongPressEvent.getA() != 0) {
            this.z = true;
        }
    }

    private void a(String str) {
        if (getUserVisibleHint()) {
            HashMap hashMap = new HashMap();
            hashMap.put("page_name", e.class.getName());
            com.bytedance.android.livesdk.feed.log.a.b().b("ttlive_page", hashMap);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i.a = -1;
        com.bytedance.android.livesdk.feed.squarefeed.viewholder.c.a = -1;
        this.e.notifyDataSetChanged();
    }

    @Override // com.bytedance.android.livesdk.feed.f.b, com.bytedance.android.livesdk.feed.f.a
    public b.a a(b.a aVar) {
        return new b.a().a((LifecycleOwner) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).a(this.i).a(this.k).a(new b.InterfaceC0096b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$UHnAG07mqOZ5wA-8Gad_F8eCB-A
            @Override // com.bytedance.android.livesdk.feed.adapter.b.InterfaceC0096b
            public final void onEnterDetail(FeedItem feedItem) {
                e.this.b(feedItem);
            }
        }).a(p()).a(s()).a(v()).a(y()).a(n()).a(this).a(new BannerSwipeRefreshLayout.a() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.e.2
            @Override // com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout.a
            public void a(ViewPager viewPager, View view) {
                e.this.m.a(viewPager, view);
            }

            @Override // com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout.a
            public void a(RecyclerView recyclerView) {
                e.this.m.a(recyclerView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(FeedItem feedItem) {
        b(feedItem);
    }

    @Override // com.bytedance.android.livesdk.feed.f.b, com.bytedance.android.livesdk.feed.f.a
    public void onViewCreated(View view, Bundle bundle) {
        String b;
        super.onViewCreated(view, bundle);
        this.l.a().s().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$scAkbXCeVVPOKQPf9Jm4P0hGcts
            public final void onChanged(Object obj) {
                e.this.b((Integer) obj);
            }
        });
        this.w = (GridLayoutManager) ZeusTransformUtils.preCheckCast(this.k.getLayoutManager(), GridLayoutManager.class, "com.byted.broadcast.lite");
        if (this.p.a() != null && !Lists.isEmpty(this.p.a())) {
            this.k.addOnScrollListener(this.A);
            this.c.setTabList(this.p.a());
            this.c.setOnTabClickListener(new LiveTabIndicator.a() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$xXZhowM0xqPnBZRor2p6roSzciA
                @Override // com.bytedance.android.livesdk.feed.ui.LiveTabIndicator.a
                public final void onTabClick(com.bytedance.android.livesdk.feed.k.f fVar) {
                    e.this.b(fVar);
                }
            });
        }
        f fVar = this.C;
        if (fVar != null) {
            fVar.b().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$7ZWJoif_DJ4rAyb_YTz74WJezco
                public final void onChanged(Object obj) {
                    e.this.a((Integer) obj);
                }
            });
        }
        String string = getString(ZeusTransformUtils.mapRes(R.string.ttlive_feed_live, "string", "ttlive_feed_live"));
        if (this.p != null && (b = this.p.b()) != null) {
            string = b;
        }
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null && ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), IFeedActivity.class)) {
            ((IFeedActivity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), IFeedActivity.class, "com.byted.broadcast.lite")).setTile(string);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "tab_click");
        com.bytedance.android.livesdk.feed.log.b.a().a("live_enter", hashMap);
        this.i.x().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$v1jFHCZ-lz6kLeUIibP2AR7V5LI
            public final void onChanged(Object obj) {
                e.this.a((BaseFeedRepository.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Integer num) {
        if (num == null) {
            return;
        }
        final RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.k.findViewHolderForAdapterPosition(num.intValue());
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, com.bytedance.android.livesdk.feed.i.a.class)) {
            this.k.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$3XDNibD4c4LZmcMAWTltDZ3xJJI
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.a(findViewHolderForAdapterPosition);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(RecyclerView.ViewHolder viewHolder) {
        if (getUserVisibleHint() && isResumed()) {
            ((com.bytedance.android.livesdk.feed.i.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.livesdk.feed.i.a.class, "com.byted.broadcast.lite")).n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.android.livesdk.feed.k.f fVar) {
        if (this.y != null) {
            this.n.e().a(this.y.intValue());
            a(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) {
        this.y = num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BaseFeedRepository.a aVar) {
        if (aVar == BaseFeedRepository.a.SUCCESS) {
            if (this.n != null && this.n.y() > 0 && this.e.getItemCount() > this.n.y()) {
                this.w.scrollToPositionWithOffset(this.n.y(), this.n.z());
            }
            this.n.c(0);
            this.n.b(0);
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.k.removeOnScrollListener(this.A);
    }

    @Override // com.bytedance.android.livesdk.feed.f.b, com.bytedance.android.livesdk.feed.f.a
    public com.bytedance.android.livesdk.feed.q.e m() {
        this.n = (g) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.j.a(r()).a(this)).get(g.class), g.class, "com.byted.broadcast.lite");
        String o = this.n.o();
        this.n.c(this.D);
        if (!TextUtils.equals(o, this.n.o())) {
            this.n.a(false);
            this.n.c(0);
            this.n.b(0);
            this.n.A();
        }
        this.n.c().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$l8v4nauSicLjaBT11f9JnwrEKmI
            public final void onChanged(Object obj) {
                e.this.a((com.bytedance.android.live.core.d.b) obj);
            }
        });
        final String str = "";
        String reqFrom = com.bytedance.android.live.m.e.a(m.class) != null ? ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getReqFrom() : "";
        if (!TextUtils.isEmpty(reqFrom)) {
            str = reqFrom + "_";
        }
        this.m.setOnRefreshListener(new b.InterfaceC0030b() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$VLWRrKXbP14tgIfu9L5NS3B06tg
            @Override // com.bytedance.android.live.uikit.refresh.b.InterfaceC0030b
            public final void onRefresh() {
                e.this.b(str);
            }
        });
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.core.d.b bVar) {
        IDrawerFeedAction iDrawerFeedAction;
        IPreviewComponent iPreviewComponent;
        this.m.setRefreshing(bVar != null && D() && bVar.a() && this.I);
        this.I = true;
        if (bVar.a.equals(b.a.b) && (iPreviewComponent = this.H) != null) {
            iPreviewComponent.d();
        }
        LiveFeedFloatTabView liveFeedFloatTabView = this.c;
        if (liveFeedFloatTabView != null && liveFeedFloatTabView.d()) {
            this.c.b();
        }
        if (bVar.a == b.a.a || (iDrawerFeedAction = this.x) == null) {
            return;
        }
        iDrawerFeedAction.feedEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        this.n.a(str + "feed_refresh");
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_live_no_network, "string", "ttlive_feed_live_no_network"));
        }
        if (com.bytedance.android.livesdk.feed.b.a) {
            ImageTypeRecorder.a().b();
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (TTLiveService.getLiveService() != null) {
            this.g = LivePlayer.playerService().createClient(new LivePlayerConfig(LivePlayerScene.INSTANCE.getPREVIEW()));
            PreviewComponentProvider previewComponentProvider = PreviewComponentProvider.a;
            RecyclerView recyclerView = this.k;
            com.bytedance.android.livesdk.feed.adapter.a p = p();
            BannerSwipeRefreshLayout bannerSwipeRefreshLayout = this.m;
            View view = this.a;
            IRenderView iRenderView = this.b;
            Lifecycle lifecycle = getLifecycle();
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.k.f fVar = this.G;
            IPreviewComponent a2 = previewComponentProvider.a(recyclerView, p, bannerSwipeRefreshLayout, view, iRenderView, lifecycle, fragmentActivity, fVar != null ? fVar.f() : "", this.d, this);
            this.H = a2;
            if (a2 != null) {
                a2.d(o());
                this.H.a(getUserVisibleHint());
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.f.b, com.bytedance.android.livesdk.feed.f.a
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        IPreviewComponent iPreviewComponent = this.H;
        if (iPreviewComponent != null) {
            iPreviewComponent.a(z);
        }
    }

    private boolean D() {
        return this.F;
    }

    public void a(boolean z) {
        this.F = z;
    }

    @Override // com.bytedance.android.livesdk.feed.f.a
    public int n() {
        return o() ? 2 : 1;
    }

    @Override // com.bytedance.android.livesdk.feed.f.b, com.bytedance.android.livesdk.feed.f.a, com.bytedance.android.livesdk.feed.g
    public int K_() {
        int i;
        com.bytedance.android.live.base.model.feed.b bVar = (com.bytedance.android.live.base.model.feed.b) ZeusTransformUtils.preCheckCast(CoreSettingKeys.LIVE_FEED_PRELOAD.getValue(), com.bytedance.android.live.base.model.feed.b.class, "com.byted.broadcast.lite");
        if (bVar == null) {
            i = 0;
        } else if (o()) {
            i = bVar.b();
        } else {
            i = bVar.a();
        }
        return i <= 1 ? super.K_() : i;
    }

    @Override // com.bytedance.android.livesdk.feed.g
    public Map<String, Object> f() {
        return new HashMap();
    }

    public boolean o() {
        com.bytedance.android.livesdk.feed.k.f fVar = this.G;
        return fVar == null || fVar.d() == 2 || this.G.d() == 3;
    }

    @Override // com.bytedance.android.livesdk.feed.f.a, com.bytedance.android.livesdk.feed.g
    /* renamed from: a */
    public String getJ() {
        if (!StringUtils.isEmpty(this.D)) {
            return this.D;
        }
        return super.getJ();
    }

    @Override // com.bytedance.android.livesdk.feed.f.a, com.bytedance.android.livesdk.feed.g
    public String b() {
        if (!StringUtils.isEmpty(this.E)) {
            return this.E;
        }
        return super.b();
    }

    @Override // com.bytedance.android.livesdk.feed.f.a
    public com.bytedance.android.livesdk.feed.adapter.a p() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.feed.f.a
    public int q() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_live_fragment, "layout", "ttlive_feed_drawer_live_fragment");
    }

    @Override // com.bytedance.android.livesdk.feed.f.b
    public void a(View view) {
        super.a(view);
        this.a = view.findViewById(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container"));
        if (Build.VERSION.SDK_INT >= 21) {
            this.a.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_feed_live_small_bg_radius2, "drawable", "ttlive_feed_live_small_bg_radius2"));
        }
        this.b = (IRenderView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.surface, "id", "surface")), IRenderView.class, "com.byted.broadcast.lite");
        this.c = (LiveFeedFloatTabView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.float_tab_view, "id", "float_tab_view")), LiveFeedFloatTabView.class, "com.byted.broadcast.lite");
        this.d = (com.bytedance.android.livesdk.feed.ui.d) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.cover_view, "id", "cover_view")), com.bytedance.android.livesdk.feed.ui.d.class, "com.byted.broadcast.lite");
        if (this.k != null && this.J != null) {
            this.k.addOnScrollListener(this.J);
        }
        if (this.k != null) {
            this.k.setBackgroundColor(Color.parseColor("#f3000000"));
        }
    }

    @Override // com.bytedance.android.livesdk.feed.f.b
    public long r() {
        com.bytedance.android.livesdk.feed.k.f fVar = this.G;
        if (fVar != null) {
            return fVar.h();
        }
        return 1L;
    }

    public void a(com.bytedance.android.livesdk.feed.k.f fVar) {
        this.G = fVar;
        this.D = fVar.b();
        this.E = fVar.f();
        g gVar = (g) ZeusTransformUtils.preCheckCast(this.l.a(), g.class, "com.byted.broadcast.lite");
        if (!this.B.containsKey(Long.valueOf(fVar.h()))) {
            if (this.B.isEmpty()) {
                this.B.put(Long.valueOf(r()), gVar.q());
            }
            this.B.put(Long.valueOf(fVar.h()), com.bytedance.android.livesdk.feed.k.c.a(fVar.f(), fVar.b(), r()));
        }
        IFeedRepository iFeedRepository = (IFeedRepository) ZeusTransformUtils.preCheckCast(this.f.a(gVar.q()), IFeedRepository.class, "com.byted.broadcast.lite");
        gVar.a(false);
        gVar.a((com.bytedance.android.livesdk.feed.k.c) ZeusTransformUtils.preCheckCast(this.B.get(Long.valueOf(fVar.h())), com.bytedance.android.livesdk.feed.k.c.class, "com.byted.broadcast.lite"));
        this.f.a((com.bytedance.android.livesdk.feed.k.c) ZeusTransformUtils.preCheckCast(this.B.get(Long.valueOf(fVar.h())), com.bytedance.android.livesdk.feed.k.c.class, "com.byted.broadcast.lite"), iFeedRepository);
        gVar.a(fVar.b(), fVar.f());
        gVar.c(this.D);
        gVar.l();
        gVar.update();
        register(((IFeedRepository) ZeusTransformUtils.preCheckCast(this.f.a(gVar.q()), IFeedRepository.class, "com.byted.broadcast.lite")).a().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$AIIJJjNsMkV34ufN1--9n9ZOeZg
            public final void accept(Object obj) {
                e.this.a(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$Fo1nWs0X5K80r77db7Q8Md2d5dw
            public final void accept(Object obj) {
                e.a((Throwable) obj);
            }
        }));
        IPreviewComponent iPreviewComponent = this.H;
        if (iPreviewComponent != null) {
            iPreviewComponent.d(o());
        }
        this.c.a(fVar);
        HashMap hashMap = new HashMap();
        hashMap.put("action_type", "click");
        hashMap.put("enter_from_merge", "live_merge_" + fVar.f());
        com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_enter_subtab", hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj) throws Exception {
        a(true);
        this.c.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        Logger.e(th.toString());
    }

    @Override // com.bytedance.android.livesdk.feed.f.a
    public RecyclerView.LayoutManager s() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.e.3
            public int getSpanSize(int i) {
                return e.this.e.getItemViewType(i) == ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_drawer_feed_live_small, "layout", "ttlive_feed_item_drawer_feed_live_small") ? 1 : 2;
            }
        });
        return gridLayoutManager;
    }

    public void onDestroy() {
        super.onDestroy();
        Iterator<com.bytedance.android.livesdk.feed.k.c> it = this.B.values().iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.feed.k.c cVar = (com.bytedance.android.livesdk.feed.k.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.feed.k.c.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.a.b<com.bytedance.android.livesdk.feed.k.c, FeedItem> bVar = this.h;
            if (bVar != null) {
                bVar.c(cVar);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.f.b
    public void t() {
        super.t();
    }

    @Override // com.bytedance.android.livesdk.feed.f.b, com.bytedance.android.livesdk.feed.f.a
    public void onResume() {
        super.onResume();
        UIUtils.setViewVisibility(this.r, 8);
    }

    @Override // com.bytedance.android.livesdk.feed.f.a
    public void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.android.livesdk.feed.f.b
    public void u() {
        super.u();
        if (this.w == null || this.n == null) {
            return;
        }
        this.n.b(this.w.findFirstCompletelyVisibleItemPosition());
        View findViewByPosition = this.w.findViewByPosition(this.n.y());
        if (findViewByPosition != null) {
            this.n.c(findViewByPosition.getTop());
        }
    }

    @Override // com.bytedance.android.livesdk.feed.f.b, com.bytedance.android.livesdk.feed.f.a
    public RecyclerView.ItemDecoration v() {
        com.bytedance.android.livesdk.feed.ui.a aVar = new com.bytedance.android.livesdk.feed.ui.a();
        aVar.a(an.a(3.0f));
        return aVar;
    }

    private void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.v = new HashMap();
        String string = bundle.getString("pull_type");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.v.put("pull_type", string);
    }

    public Map<String, String> w() {
        return this.v;
    }

    @Override // com.bytedance.android.livesdk.feed.f.a
    public com.bytedance.android.livesdk.feed.q.d x() {
        IFeedRepository iFeedRepository;
        com.bytedance.android.livesdk.feed.k.f fVar = this.G;
        if (fVar == null || TextUtils.isEmpty(fVar.f())) {
            iFeedRepository = null;
        } else {
            iFeedRepository = (IFeedRepository) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.feed.n.c.a().b().a(com.bytedance.android.livesdk.feed.k.c.a(this.G.f(), this.G.b(), this.G.h())), IFeedRepository.class, "com.byted.broadcast.lite");
        }
        if (iFeedRepository == null) {
            iFeedRepository = new FeedRepository(com.bytedance.android.livesdk.feed.n.c.a().b(), (FeedApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(FeedApi.class), FeedApi.class, "com.byted.broadcast.lite"), new com.bytedance.android.live.core.a.e(), new com.bytedance.android.live.core.a.f(new Function() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$gxqNWbAcdeNmgxswSMEfSC1iudU
                public final Object apply(Object obj) {
                    return Integer.valueOf(((com.bytedance.android.livesdk.feed.k.c) obj).hashCode());
                }
            }, new com.bytedance.android.livesdk.feed.p.a(), new BiFunction() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.-$$Lambda$e$BO1EZssqPB-SD0bwDSlHw9ep4YI
                public final Object apply(Object obj, Object obj2) {
                    List a2;
                    a2 = e.a((com.bytedance.android.livesdk.feed.k.c) obj, (List) obj2);
                    return a2;
                }
            }), new com.bytedance.android.live.core.a.e(), com.bytedance.android.livesdk.feed.n.c.a().c(), null, new com.bytedance.android.livesdk.feed.d(com.bytedance.android.livesdk.feed.tab.b.c.a()));
        }
        return new com.bytedance.android.livesdk.feed.q.d(iFeedRepository, com.bytedance.android.livesdk.feed.tab.b.c.a(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveFeedContext.appContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), new a(), new com.bytedance.android.livesdk.feed.o.a());
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    /* renamed from: d */
    public com.bytedance.android.livesdk.feed.k.f getQ() {
        return this.G;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public FeedType g() {
        return FeedType.COMMON_FEED;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public LiveCoverConfig h() {
        return new LiveCoverConfigExtend(true, true, true, 0, true, false, false);
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String l() {
        return getJ();
    }

    /* compiled from: DrawerFeedLiveFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class a implements com.bytedance.android.livesdk.feed.m {
        @Override // com.bytedance.android.livesdk.feed.m
        public boolean a(com.bytedance.android.livesdk.feed.k.c cVar) {
            return false;
        }

        private a() {
        }
    }
}
