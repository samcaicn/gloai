package com.bytedance.android.livesdk.feed.squarefeed;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.d.b;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.utils.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.fresco.ImageTypeRecorder;
import com.bytedance.android.live.core.utils.FeedUrl;
import com.bytedance.android.live.uikit.refresh.b;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.drawerfeed.event.DrawerItemLongPressEvent;
import com.bytedance.android.livesdk.feed.openui.LiveCoverConfigExtend;
import com.bytedance.android.livesdk.feed.openui.view.HorizontalLiveListView;
import com.bytedance.android.livesdk.feed.preview.IPreviewComponent;
import com.bytedance.android.livesdk.feed.preview.PreviewComponentProvider;
import com.bytedance.android.livesdk.feed.repository.IFeedRepository;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.feed.squarefeed.ui.InterceptTouchLayout;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.ui.FeedTitleBar;
import com.bytedance.android.livesdk.feed.ui.LiveFeedFloatTabView;
import com.bytedance.android.livesdk.feed.ui.LiveTabIndicator;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.feed.IFeedActivity;
import com.bytedance.android.livesdkapi.feed.constant.FeedChannel;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.model.HorFollowListParams;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import com.bytedance.android.livesdkapi.feed.model.OpenFeedParams;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FeedLiveFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends com.bytedance.android.livesdk.feed.f_.b implements com.bytedance.android.livesdk.feed.api.a, IFeedLiveParams {
    private static final String h = "com.bytedance.android.livesdk.feed.squarefeed.d";
    private OpenFeedParams E;
    private FeedTitleBar F;
    private GridLayoutManager G;
    private com.bytedance.android.livesdk.feed.q.f K;
    private IPreviewComponent P;
    private long R;
    private boolean S;
    private RecyclerView.OnScrollListener T;
    protected View a;
    protected IRenderView b;
    LiveFeedFloatTabView c;
    protected com.bytedance.android.livesdk.feed.ui.d d;
    b e;
    com.bytedance.android.live.core.a_.b<com.bytedance.android.livesdk.feed.k_.c, FeedItem> g;
    private HorizontalLiveListView u;
    private FrameLayout w;
    private TextView x;
    private InterceptTouchLayout y;
    private boolean v = false;
    private int z = 0;
    private ValueAnimator A = null;
    com.bytedance.android.livesdk.feed.c_.b f = com.bytedance.android.livesdk.feed.n.c.a().b();
    private PublishSubject<JSONObject> D = PublishSubject.create();
    private Integer H = null;
    private final RecyclerView.OnScrollListener I = new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.d.1
        private boolean b = false;

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (d.this.U) {
                com.bytedance.android.livesdk.ak.a.a().a(new DrawerItemLongPressEvent(0L));
                d.this.U = false;
            }
            if (this.b && d.this.H != null) {
                if (i2 >= 0 || d.this.H.intValue() < 0) {
                    if (i2 <= 5 || d.this.H.intValue() < 0) {
                        return;
                    }
                    d.this.c.b();
                    return;
                }
                int findFirstVisibleItemPosition = d.this.G.findFirstVisibleItemPosition();
                if (findFirstVisibleItemPosition > d.this.H.intValue()) {
                    if (i2 < -5) {
                        d.this.c.a();
                    }
                } else if (findFirstVisibleItemPosition < d.this.H.intValue()) {
                    d.this.c.c();
                }
            }
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (d.this.H != null && i == 0) {
                if (d.this.G.findFirstVisibleItemPosition() <= d.this.H.intValue() && d.this.c.d()) {
                    d.this.c.c();
                    this.b = false;
                } else {
                    this.b = true;
                }
            }
        }
    };
    private final Map<Long, com.bytedance.android.livesdk.feed.k_.c> J = new HashMap();
    private String L = "";
    private String M = "";
    private boolean N = true;
    private com.bytedance.android.livesdk.feed.k_.f O = null;
    private boolean Q = false;
    private boolean U = false;
    private int V = an.a(97.0f);
    private com.bytedance.android.livesdk.feed.repository.a B = com.bytedance.android.livesdk.feed.tab.b.c.a();
    private String C = "live_merge";

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String j() {
        return "live_double_window";
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public boolean z() {
        return false;
    }

    public static d a(OpenFeedParams openFeedParams) {
        String str;
        d dVar = new d();
        if (openFeedParams.getFeedType() != FeedType.COMMON_FEED) {
            str = "homepage_follow";
        } else if (TextUtils.isEmpty(openFeedParams.getChannelName()) || FeedChannel.DEFAULT.getChannelName().equals(openFeedParams.getChannelName())) {
            str = "live_channel";
        } else {
            str = "live_channel_" + openFeedParams.getChannelName();
        }
        dVar.C = str;
        dVar.E = openFeedParams;
        return dVar;
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b, com.bytedance.android.livesdk.feed.f_.a
    public void onCreate(Bundle bundle) {
        com.bytedance.android.live.core.performance.c.a(c.a.a);
        com.bytedance.android.live.core.performance.b.a().b(c.a.a.name(), this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.performance.b.a().a(c.a.a.name(), this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        super.onCreate(bundle);
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_FEED_URL_USE_NEW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (this.E != null) {
                this.L = com.bytedance.android.live.core.feed.LiveFeedOutFlowHelper.a(i(), j(), this.E.getFeedType());
            } else {
                this.L = com.bytedance.android.live.core.feed.LiveFeedOutFlowHelper.a(i(), j(), FeedType.COMMON_FEED);
            }
        } else {
            OpenFeedParams openFeedParams = this.E;
            if (openFeedParams != null && openFeedParams.getFeedType() == FeedType.FOLLOW_FEED) {
                this.L = p.a(1001);
            } else {
                this.L = p.a(1000);
            }
        }
        com.bytedance.android.livesdk.feed.q.f fVar = (com.bytedance.android.livesdk.feed.q.f) ZeusTransformUtils.preCheckCast(ViewModelProviders.of(this, this.j.a(r())).get(com.bytedance.android.livesdk.feed.q.f.class), com.bytedance.android.livesdk.feed.q.f.class, "com.byted.broadcast.lite");
        this.K = fVar;
        fVar.a();
        OpenFeedParams openFeedParams2 = this.E;
        this.e = new c(this, openFeedParams2 != null ? openFeedParams2.getFeedStyle() : FeedStyle.SINGLE_LIST_H, this).a();
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "click");
        hashMap.put("event_belong", "tab_click");
        hashMap.put("enter_from_merge", this.C);
        com.bytedance.android.livesdk.feed.log.b.a().a("live_enter", hashMap);
        a("onCreate()");
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(DrawerItemLongPressEvent.class).compose(com.bytedance.android.live.core.rxutils.j.a(this)).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$-Ei5Bnh4kWr2uERW4T4Kd4x39FU
            public final void accept(Object obj) {
                d.this.a((DrawerItemLongPressEvent) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DrawerItemLongPressEvent drawerItemLongPressEvent) throws Exception {
        if (drawerItemLongPressEvent.getA() != 0) {
            this.U = true;
        }
    }

    private void a(String str) {
        if (getUserVisibleHint()) {
            HashMap hashMap = new HashMap();
            hashMap.put("page_name", d.class.getName());
            com.bytedance.android.livesdk.feed.log.a.b().b("ttlive_page", hashMap);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        com.bytedance.android.livesdk.feed.i_.i.a = -1;
        com.bytedance.android.livesdk.feed.squarefeed.viewholder.c.a = -1;
        this.e.notifyDataSetChanged();
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b, com.bytedance.android.livesdk.feed.f_.a
    public void onViewCreated(View view, Bundle bundle) {
        String b;
        super.onViewCreated(view, bundle);
        this.l.a().s().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$lvM-kduxNbVzAF9l6xVxFg9SB44
            public final void onChanged(Object obj) {
                d.this.c((Integer) obj);
            }
        });
        HorizontalLiveListView horizontalLiveListView = this.u;
        if (horizontalLiveListView != null) {
            horizontalLiveListView.refresh();
        }
        this.G = (GridLayoutManager) ZeusTransformUtils.preCheckCast(this.k.getLayoutManager(), GridLayoutManager.class, "com.byted.broadcast.lite");
        if (this.p.a() != null && !Lists.isEmpty(this.p.a())) {
            this.k.addOnScrollListener(this.I);
            this.c.setTabList(this.p.a());
            this.c.setOnTabClickListener(new LiveTabIndicator.a() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$ojYglqQkjLYO0xH76OfkH7qH7AQ
                @Override // com.bytedance.android.livesdk.feed.ui.LiveTabIndicator.a
                public final void onTabClick(com.bytedance.android.livesdk.feed.k_.f fVar) {
                    d.this.b(fVar);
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
        com.bytedance.android.livesdk.feed.q.f fVar = this.K;
        if (fVar != null) {
            fVar.b().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$rIC56VvT1tuYuQs5YWzBQf2FQNI
                public final void onChanged(Object obj) {
                    d.this.b((Integer) obj);
                }
            });
        }
        OpenFeedParams openFeedParams = this.E;
        if (openFeedParams != null && openFeedParams.getEnableFeedTitle()) {
            this.F.setVisibility(0);
            this.F.a(this.E.getFeedTitle(), this.E.getFeedBackIcon(), this.E.getEnableFeedBackIcon().booleanValue());
            this.F.setBackOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$F2mmhsn-TdSS8K4xN_9DXuUS60k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    d.this.c(view2);
                }
            });
        } else {
            this.F.setVisibility(8);
            this.q.findViewById(ZeusTransformUtils.mapRes(R.id.feed_divider, "id", "feed_divider")).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Integer num) {
        if (num == null) {
            return;
        }
        final RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.k.findViewHolderForAdapterPosition(num.intValue());
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, com.bytedance.android.livesdk.feed.i_.a.class)) {
            this.k.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$jKOaihUaZaLyZ83G47cRZMbrVPM
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.a(findViewHolderForAdapterPosition);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(RecyclerView.ViewHolder viewHolder) {
        if (getUserVisibleHint() && isResumed()) {
            ((com.bytedance.android.livesdk.feed.i_.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.livesdk.feed.i_.a.class, "com.byted.broadcast.lite")).n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.android.livesdk.feed.k_.f fVar) {
        if (this.H != null) {
            this.n.e().a(this.H.intValue());
            a(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Integer num) {
        this.H = num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).finish();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.k.removeOnScrollListener(this.I);
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b, com.bytedance.android.livesdk.feed.f_.a
    public com.bytedance.android.livesdk.feed.q.e m() {
        this.n = (com.bytedance.android.livesdk.feed.q.g) ZeusTransformUtils.preCheckCast(ViewModelProviders.of(this, this.j.a(r()).a(this)).get(com.bytedance.android.livesdk.feed.q.g.class), com.bytedance.android.livesdk.feed.q.g.class, "com.byted.broadcast.lite");
        w();
        this.n.c().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$HPTy3qFOCm4oRE0YulzjjtvxsN8
            public final void onChanged(Object obj) {
                d.this.b((com.bytedance.android.live.core.d.b) obj);
            }
        });
        this.n.d().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$IYE589ht_mh0BZJ2uvfMbF6YPK8
            public final void onChanged(Object obj) {
                d.this.a((com.bytedance.android.live.core.d.b) obj);
            }
        });
        this.m.setOnRefreshListener(new b.InterfaceC0030b() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$QF9Q5iWqv37JAQtf3CQeVcGdx88
            @Override // com.bytedance.android.live.uikit.refresh.b.InterfaceC0030b
            public final void onRefresh() {
                d.this.K();
            }
        });
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.android.live.core.d.b bVar) {
        IPreviewComponent iPreviewComponent;
        this.m.setRefreshing(bVar != null && F() && bVar.a() && this.Q);
        this.Q = true;
        if (bVar.a.equals(b.a.b) && (iPreviewComponent = this.P) != null) {
            iPreviewComponent.d();
        }
        LiveFeedFloatTabView liveFeedFloatTabView = this.c;
        if (liveFeedFloatTabView != null && liveFeedFloatTabView.d()) {
            this.c.b();
        }
        if (bVar.a != b.a.a) {
            E();
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || !ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), IFeedActivity.class)) {
                return;
            }
            ((IFeedActivity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), IFeedActivity.class, "com.byted.broadcast.lite")).feedEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.core.d.b bVar) {
        this.m.setRefreshing(bVar != null && F() && bVar.a() && this.Q);
        this.Q = true;
        LiveFeedFloatTabView liveFeedFloatTabView = this.c;
        if (liveFeedFloatTabView != null && liveFeedFloatTabView.d()) {
            this.c.b();
        }
        if (bVar.a == b.a.a || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || !ZeusTransformUtils.instanceOf((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), IFeedActivity.class)) {
            return;
        }
        ((IFeedActivity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), IFeedActivity.class, "com.byted.broadcast.lite")).feedEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        this.n.a("feed_refresh");
        HorizontalLiveListView horizontalLiveListView = this.u;
        if (horizontalLiveListView != null) {
            this.v = true;
            horizontalLiveListView.refresh();
        }
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_feed_live_no_network, "string", "ttlive_feed_live_no_network"));
        }
        if (com.bytedance.android.livesdk.feed.b.a) {
            ImageTypeRecorder.a().b();
        }
    }

    public void onActivityCreated(Bundle bundle) {
        OpenFeedParams openFeedParams;
        super.onActivityCreated(bundle);
        if (TTLiveService.getLiveService() == null || (openFeedParams = this.E) == null || openFeedParams.getFeedStyle() != FeedStyle.SINGLE_LIST_H) {
            return;
        }
        PreviewComponentProvider previewComponentProvider = PreviewComponentProvider.a;
        RecyclerView recyclerView = this.k;
        com.bytedance.android.livesdk.feed.adapter.a p = p();
        BannerSwipeRefreshLayout bannerSwipeRefreshLayout = this.m;
        View view = this.a;
        IRenderView iRenderView = this.b;
        Lifecycle lifecycle = getLifecycle();
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.k_.f fVar = this.O;
        IPreviewComponent a = previewComponentProvider.a(recyclerView, p, bannerSwipeRefreshLayout, view, iRenderView, lifecycle, fragmentActivity, fVar != null ? fVar.f() : "", this.d, this);
        this.P = a;
        if (a != null) {
            a.d(o());
            this.P.a(getUserVisibleHint());
        }
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b, com.bytedance.android.livesdk.feed.f_.a
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        IPreviewComponent iPreviewComponent = this.P;
        if (iPreviewComponent != null) {
            iPreviewComponent.a(z);
        }
    }

    private void w() {
        this.R = System.currentTimeMillis();
    }

    private long D() {
        return System.currentTimeMillis() - this.R;
    }

    private void E() {
        if (this.S) {
            return;
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("enter_from_merge", "live_live");
        hashMap.put("enter_method", "live_cover");
        hashMap.put("duration", String.valueOf(D()));
        com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_live_feed_first_refresh_duration", hashMap);
        this.S = true;
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b, com.bytedance.android.livesdk.feed.f_.a
    public RecyclerView.ItemDecoration v() {
        int a;
        int i;
        int a2 = an.a(3.0f);
        int a3 = an.a(3.0f);
        OpenFeedParams openFeedParams = this.E;
        if (openFeedParams != null && openFeedParams.getFeedStyle() == FeedStyle.DOUBLE_LIST_D) {
            if (this.E.getFeedItemDecorationHorizontal() == 0 && this.E.getFeedItemDecorationVertical() == 0) {
                i = a3;
            } else {
                a2 = this.E.getFeedItemDecorationHorizontal() > 0 ? this.E.getFeedItemDecorationHorizontal() : this.E.getFeedItemDecorationVertical();
                i = a2;
            }
            int i2 = a2 / 2;
            return new com.bytedance.android.livesdk.feed.ui.e(i2, i, i2, 0, an.a(12.0f));
        }
        OpenFeedParams openFeedParams2 = this.E;
        if (openFeedParams2 != null && openFeedParams2.getFeedStyle() == FeedStyle.DOUBLE_LIST_X) {
            if (this.E.getFeedItemDecorationVertical() != 0) {
                a2 = this.E.getFeedItemDecorationVertical();
            }
            if (this.E.getFeedItemDecorationHorizontal() != 0) {
                a = this.E.getFeedItemDecorationHorizontal();
            } else {
                a = an.a(10.0f);
            }
            int i3 = a2 / 2;
            return new com.bytedance.android.livesdk.feed.ui.e(i3, a, i3, 0, an.a(10.0f));
        }
        com.bytedance.android.livesdk.feed.ui.a aVar = new com.bytedance.android.livesdk.feed.ui.a();
        OpenFeedParams openFeedParams3 = this.E;
        aVar.a((openFeedParams3 == null || openFeedParams3.getFeedItemDecorationHorizontal() <= 0) ? an.a(3.0f) : this.E.getFeedItemDecorationHorizontal());
        return aVar;
    }

    private boolean F() {
        return this.N;
    }

    public void a(boolean z) {
        this.N = z;
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public int n() {
        return o() ? 2 : 1;
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b, com.bytedance.android.livesdk.feed.f_.a, com.bytedance.android.livesdk.feed.g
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
        HashMap hashMap = new HashMap();
        OpenFeedParams openFeedParams = this.E;
        if (openFeedParams != null && openFeedParams.getFeedType() == FeedType.FOLLOW_FEED) {
            hashMap.put("content_type", 3);
        } else {
            hashMap.put("content_type", 0);
        }
        OpenFeedParams openFeedParams2 = this.E;
        if (openFeedParams2 != null && (openFeedParams2.getFeedStyle() == FeedStyle.DOUBLE_LIST_D || this.E.getFeedStyle() == FeedStyle.DOUBLE_LIST_X)) {
            hashMap.put("style", Integer.valueOf(FeedApi.a.b.a()));
        } else {
            hashMap.put("style", Integer.valueOf(FeedApi.a.a.a()));
        }
        OpenFeedParams openFeedParams3 = this.E;
        if (openFeedParams3 != null && !TextUtils.isEmpty(openFeedParams3.getChannelName())) {
            hashMap.put("channel_name", this.E.getChannelName());
        }
        return hashMap;
    }

    public boolean o() {
        com.bytedance.android.livesdk.feed.k_.f fVar = this.O;
        if (fVar != null) {
            return fVar.d() == 2 || this.O.d() == 3;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a, com.bytedance.android.livesdk.feed.g
    /* renamed from: a */
    public String getJ() {
        if (!StringUtils.isEmpty(this.L)) {
            return this.L;
        }
        return super.getJ();
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a, com.bytedance.android.livesdk.feed.g
    public String b() {
        if (!StringUtils.isEmpty(this.M)) {
            return this.M;
        }
        return super.b();
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public com.bytedance.android.livesdk.feed.adapter.a p() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public int q() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_live_fragment, "layout", "ttlive_feed_live_fragment");
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b
    public void a(View view) {
        super.a(view);
        this.a = view.findViewById(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container"));
        this.b = (IRenderView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.surface, "id", "surface")), IRenderView.class, "com.byted.broadcast.lite");
        this.c = (LiveFeedFloatTabView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.float_tab_view, "id", "float_tab_view")), LiveFeedFloatTabView.class, "com.byted.broadcast.lite");
        this.d = (com.bytedance.android.livesdk.feed.ui.d) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.cover_view, "id", "cover_view")), com.bytedance.android.livesdk.feed.ui.d.class, "com.byted.broadcast.lite");
        if (this.k != null && this.T != null) {
            this.k.addOnScrollListener(this.T);
        }
        this.F = (FeedTitleBar) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.feed_title_bar, "id", "feed_title_bar")), FeedTitleBar.class, "com.byted.broadcast.lite");
        OpenFeedParams openFeedParams = this.E;
        if (openFeedParams != null && (openFeedParams.getFeedStyle() == FeedStyle.DOUBLE_LIST_D || this.E.getFeedStyle() == FeedStyle.DOUBLE_LIST_X)) {
            this.k.setBackgroundColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white")));
            int dimensionPixelOffset = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.dimen.ttlive_feed_drawer_out_feed_padding, "dimen", "ttlive_feed_drawer_out_feed_padding"));
            if (this.E.getFeedStyle() == FeedStyle.DOUBLE_LIST_X) {
                dimensionPixelOffset = an.a(10.0f);
            }
            this.k.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        }
        G();
    }

    private void G() {
        this.w = (FrameLayout) ZeusTransformUtils.preCheckCast(this.q.findViewById(ZeusTransformUtils.mapRes(R.id.follow_view_container, "id", "follow_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.q.findViewById(ZeusTransformUtils.mapRes(R.id.tv_follow_user_count, "id", "tv_follow_user_count")), TextView.class, "com.byted.broadcast.lite");
        this.x = textView;
        textView.setVisibility(8);
        this.y = (InterceptTouchLayout) ZeusTransformUtils.preCheckCast(this.q.findViewById(ZeusTransformUtils.mapRes(R.id.interceptor_layout, "id", "interceptor_layout")), InterceptTouchLayout.class, "com.byted.broadcast.lite");
        this.m.a(this.k);
        OpenFeedParams openFeedParams = this.E;
        if (openFeedParams != null && openFeedParams.getSupportFollowListInFeed().booleanValue()) {
            this.u = new HorizontalLiveListView(new HorFollowListParams.Builder(i()).backgroundColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_feed_bg, "color", "ttlive_feed_bg"))).build(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), null, 0);
            this.w.setVisibility(0);
            this.w.removeAllViews();
            this.w.addView(this.u);
            this.u.isEmpty().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$MrLTcIJuaEOi96sMmU7QwmVDCtA
                public final void onChanged(Object obj) {
                    d.this.b((Boolean) obj);
                }
            });
            this.u.isError().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$1vy-NuetqT0Cpugd53zAQ3RRB7s
                public final void onChanged(Object obj) {
                    d.this.a((Boolean) obj);
                }
            });
            this.u.a().observe(this, new Observer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$qFgEE3k5WuXHBDzIuhYaavkKh2o
                public final void onChanged(Object obj) {
                    d.this.a((Integer) obj);
                }
            });
            this.y.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.d.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (d.this.w.getVisibility() != 0) {
                        return false;
                    }
                    if (motionEvent.getAction() == 1) {
                        d.this.J();
                    }
                    return true;
                }
            });
            if (this.w.getVisibility() == 0) {
                this.y.setInterceptTouchEvent(true);
            }
            this.x.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$gxbQX6TR5A1Hm7q5GAolhgTtMXc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.this.b(view);
                }
            });
            return;
        }
        this.w.setVisibility(8);
        this.y.setInterceptTouchEvent(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Boolean bool) {
        if (this.v && !bool.booleanValue()) {
            this.v = false;
            this.x.setVisibility(8);
        }
        if (bool.booleanValue()) {
            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.y.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = 0;
        } else {
            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.y.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = this.V;
        }
        b(!bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) {
        if (bool.booleanValue()) {
            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.y.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = 0;
            b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) {
        this.x.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_room_count, "string", "ttlive_feed_room_count"), new Object[]{num.toString()}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        this.y.setInterceptTouchEvent(z);
    }

    private void H() {
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.A.removeAllUpdateListeners();
            this.A.cancel();
            this.A = null;
        }
    }

    private void I() {
        if (!isViewValid() || this.z == 0) {
            return;
        }
        H();
        ValueAnimator duration = ValueAnimator.ofInt(0, this.V).setDuration(300L);
        this.A = duration;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$lcIH4UM79jNjdeogq9BjuDNn6Uw
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                d.this.b(valueAnimator);
            }
        });
        this.A.start();
        this.x.animate().alpha(0.0f).scaleY(0.01f).scaleX(0.01f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.feed.squarefeed.d.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                d.this.x.setVisibility(8);
                d.this.b(true);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ValueAnimator valueAnimator) {
        ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.y.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.y.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (isViewValid()) {
            if (this.z == 0) {
                this.z = this.w.getMeasuredHeight();
            }
            H();
            ValueAnimator duration = ValueAnimator.ofInt(this.z, 0).setDuration(300L);
            this.A = duration;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$a5YnVRopUgAmjSYLHX3qej5WXJs
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    d.this.a(valueAnimator);
                }
            });
            this.A.start();
            this.x.setVisibility(0);
            this.x.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.feed.squarefeed.d.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    d.this.y.setInterceptTouchEvent(false);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.y.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.y.requestLayout();
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b
    public long r() {
        com.bytedance.android.livesdk.feed.k_.f fVar = this.O;
        if (fVar != null) {
            return fVar.h();
        }
        return 1L;
    }

    public void a(com.bytedance.android.livesdk.feed.k_.f fVar) {
        this.O = fVar;
        this.L = fVar.b();
        if (TextUtils.isEmpty(fVar.f())) {
            fVar.d("live_merge_null");
        }
        this.M = fVar.f();
        com.bytedance.android.livesdk.feed.q.g gVar = (com.bytedance.android.livesdk.feed.q.g) ZeusTransformUtils.preCheckCast(this.l.a(), com.bytedance.android.livesdk.feed.q.g.class, "com.byted.broadcast.lite");
        if (!this.J.containsKey(Long.valueOf(fVar.h()))) {
            if (this.J.isEmpty()) {
                this.J.put(Long.valueOf(r()), gVar.q());
            }
            this.J.put(Long.valueOf(fVar.h()), com.bytedance.android.livesdk.feed.k_.c.a(fVar.f(), fVar.b(), r()));
        }
        IFeedRepository iFeedRepository = (IFeedRepository) ZeusTransformUtils.preCheckCast(this.f.a(gVar.q()), IFeedRepository.class, "com.byted.broadcast.lite");
        gVar.a(false);
        gVar.a((com.bytedance.android.livesdk.feed.k_.c) ZeusTransformUtils.preCheckCast(this.J.get(Long.valueOf(fVar.h())), com.bytedance.android.livesdk.feed.k_.c.class, "com.byted.broadcast.lite"));
        this.f.a((com.bytedance.android.livesdk.feed.k_.c) ZeusTransformUtils.preCheckCast(this.J.get(Long.valueOf(fVar.h())), com.bytedance.android.livesdk.feed.k_.c.class, "com.byted.broadcast.lite"), iFeedRepository);
        gVar.a(fVar.b(), fVar.f());
        gVar.c(this.L);
        gVar.l();
        gVar.update();
        ((y) ZeusTransformUtils.preCheckCast(((IFeedRepository) ZeusTransformUtils.preCheckCast(this.f.a(gVar.q()), IFeedRepository.class, "com.byted.broadcast.lite")).a().observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$s3aubSeI2S75QYoW1cREh4EMSVU
            public final void accept(Object obj) {
                d.this.a(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.-$$Lambda$d$JTVja1IQJqHiw2-zTb9IktCofto
            public final void accept(Object obj) {
                d.a((Throwable) obj);
            }
        });
        IPreviewComponent iPreviewComponent = this.P;
        if (iPreviewComponent != null) {
            iPreviewComponent.d(o());
        }
        this.c.a(fVar);
        HashMap hashMap = new HashMap();
        hashMap.put("action_type", "click");
        hashMap.put("enter_from_merge", fVar.f());
        com.bytedance.android.livesdk.feed.log.b.a().a("livesdk_enter_subtab", hashMap);
        if (this.D == null || ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.LIVE_FEED_SHOW_NEARBY_GSP_DIALOG.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 1) {
            return;
        }
        try {
            this.D.onNext(new JSONObject(ac.a(fVar)));
        } catch (JSONException e) {
            com.bytedance.android.live.core.b_.a.b("ttlivefeed", e);
        }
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

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public RecyclerView.LayoutManager s() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.bytedance.android.livesdk.feed.squarefeed.d.5
            public int getSpanSize(int i) {
                int itemViewType = d.this.e.getItemViewType(i);
                return (itemViewType == ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small_douyin, "layout", "ttlive_item_feed_live_small_douyin") || itemViewType == ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small_xg, "layout", "ttlive_item_feed_live_small_xg")) ? 1 : 2;
            }
        });
        return gridLayoutManager;
    }

    public void onDestroy() {
        super.onDestroy();
        Iterator<com.bytedance.android.livesdk.feed.k_.c> it = this.J.values().iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.feed.k_.c cVar = (com.bytedance.android.livesdk.feed.k_.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.feed.k_.c.class, "com.byted.broadcast.lite");
            IFeedRepository iFeedRepository = (IFeedRepository) ZeusTransformUtils.preCheckCast(this.f.a(cVar), IFeedRepository.class, "com.byted.broadcast.lite");
            if (iFeedRepository != null) {
                this.f.b(cVar, iFeedRepository);
            }
            com.bytedance.android.live.core.a_.b<com.bytedance.android.livesdk.feed.k_.c, FeedItem> bVar = this.g;
            if (bVar != null) {
                bVar.c(cVar);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b
    public void t() {
        super.t();
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b, com.bytedance.android.livesdk.feed.f_.a
    public void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.android.livesdk.feed.f_.a
    public void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b
    public void u() {
        super.u();
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    /* renamed from: d */
    public com.bytedance.android.livesdk.feed.k_.f getQ() {
        return this.O;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public FeedType g() {
        OpenFeedParams openFeedParams = this.E;
        return openFeedParams != null ? openFeedParams.getFeedType() : FeedType.COMMON_FEED;
    }

    @Override // com.bytedance.android.livesdk.feed.f_.b
    public boolean B() {
        return super.B();
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String i() {
        return this.C;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public LiveCoverConfig h() {
        OpenFeedParams openFeedParams = this.E;
        if (openFeedParams != null) {
            return new LiveCoverConfigExtend(openFeedParams.getEnableOperationLabel(), this.E.getEnableContentLabel(), this.E.getEnableCategoryLabel(), Integer.valueOf(this.E.getFeedCardCornerRadius()), this.E.getEnableCoverAvatar(), false, !this.E.getEnableFeedTitle());
        }
        return new LiveCoverConfig(true, true, true);
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String k() {
        return this.E.getDrawerPage();
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
    public String l() {
        return getJ();
    }
}
