package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.l;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkRandomView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkTopTipView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.h;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.FixedForAppBarLayoutManager;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.PkInviteListMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKActivityBarViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKExpandCollapseViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKListFilterLoadViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKListUserViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKNoMutualFollowedViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKTitleViewBinder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.PKActivityBarViewHolder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.PKTitleViewHolder;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d;
import com.bytedance.android.livesdk.chatroom.g_.a_.n;
import com.bytedance.android.livesdk.chatroom.g_.a_.u;
import com.bytedance.android.livesdk.chatroom.g_.a_.w;
import com.bytedance.android.livesdk.chatroom.g_.a_.z;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.model.LiveAudioPkConfig;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
import com.google.android.material.appbar.AppBarLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import me.a.a.e;

/* compiled from: InteractPKUserListFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class i extends h.c implements View.OnClickListener, Observer<d>, PkRandomView.b, h.a, b.a, d.b, PKTitleViewHolder.b, AppBarLayout.b {
    private TextView A;
    private TextView B;
    private Room E;
    private PKActivityBarViewHolder F;
    private PkTopTipView I;
    private boolean R;
    private boolean S;
    private long U;
    private FrameLayout Y;

    /* renamed from: a, reason: collision with root package name */
    private RecyclerView f4942a;
    private TextView ad;

    /* renamed from: b, reason: collision with root package name */
    private e f4943b;

    /* renamed from: c, reason: collision with root package name */
    private a f4944c;
    private PkInviteUserListRefreshLayout d;
    private View e;
    private Boolean f;
    private View g;
    private View h;
    private int i;
    private boolean j;
    private w k;
    private PkInviteListMonitor l;
    private PkRandomView m;
    private View n;
    private View o;
    private TextView p;
    private ImageView q;
    private TextView r;
    private View s;
    private HSImageView t;
    private View u;
    private TextView v;
    private AppBarLayout w;
    private View x;
    private TextView y;
    private TextView z;
    private Handler C = new Handler();
    private boolean D = true;
    private boolean G = false;
    private int H = 0;
    private String J = null;
    private boolean K = ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eP.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    private boolean L = true;
    private int M = 0;
    private boolean N = false;
    private int O = 0;
    private boolean P = false;
    private int Q = 0;
    private int T = -1;
    private boolean V = true;
    private boolean W = true;
    private boolean X = true;
    private List<Object> Z = new LinkedList();
    private List<Object> aa = new LinkedList();
    private List<Object> ab = new LinkedList();
    private List<Object> ac = new LinkedList();

    private boolean a(int i, int i2) {
        return false;
    }

    private boolean b(int i, int i2) {
        return false;
    }

    private boolean c(int i, int i2) {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getLeftButtonView() {
        return null;
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public static boolean b() {
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_PANEL_RECOMMEND_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1 || ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_PANEL_RECOMMEND_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2 || ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_PANEL_RECOMMEND_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 3;
    }

    public static boolean c() {
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_PANEL_RECOMMEND_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1 || ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_PANEL_RECOMMEND_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 3;
    }

    public static boolean d() {
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_PANEL_RECOMMEND_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1;
    }

    public static i a(m.b bVar, a aVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        i iVar = new i();
        iVar.setPresenter(new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.i(iVar));
        iVar.mDialog = bVar2;
        iVar.f4944c = aVar;
        iVar.E = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        iVar.l = new PkInviteListMonitor();
        return iVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mDataHolder.az = "normal";
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_user_list, "layout", "ttlive_fragment_interact_user_list"), viewGroup, false, "com.byted.broadcast.lite");
        this.h = inflate;
        this.f4942a = (RecyclerView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.recycler_view, "id", "recycler_view")), RecyclerView.class, "com.byted.broadcast.lite");
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = (PkInviteUserListRefreshLayout) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.pk_userlist_swipe_refresh_layout, "id", "pk_userlist_swipe_refresh_layout")), PkInviteUserListRefreshLayout.class, "com.byted.broadcast.lite");
        this.d = pkInviteUserListRefreshLayout;
        pkInviteUserListRefreshLayout.setRecyclerView(this.f4942a);
        this.e = this.h.findViewById(ZeusTransformUtils.mapRes(R.id.pk_userlist_refresh_progress_double_ball, "id", "pk_userlist_refresh_progress_double_ball"));
        this.g = this.h.findViewById(ZeusTransformUtils.mapRes(R.id.preload_progress_icon_double_ball, "id", "preload_progress_icon_double_ball"));
        this.e.setVisibility(0);
        this.g.setVisibility(0);
        this.n = this.h.findViewById(ZeusTransformUtils.mapRes(R.id.tv_empty, "id", "tv_empty"));
        this.m = (PkRandomView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.pk_random, "id", "pk_random")), PkRandomView.class, "com.byted.broadcast.lite");
        this.ad = (TextView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.pk_rule_text, "id", "pk_rule_text")), TextView.class, "com.byted.broadcast.lite");
        this.m.setMinimumHeight(an.a(64.0f));
        this.Y = (FrameLayout) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.pk_panel_banner, "id", "pk_panel_banner")), FrameLayout.class, "com.byted.broadcast.lite");
        this.m.setListener(this);
        this.m.setVisibility(8);
        this.ad.setOnClickListener(this);
        this.f = true;
        this.d.setOnRefreshListener(new PkInviteUserListRefreshLayout.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.i.1
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.b
            public void b() {
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.b
            public void a() {
                if (i.this.f.booleanValue()) {
                    i.this.e.setVisibility(0);
                    i.this.f = false;
                }
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.b
            public void c() {
                i.this.l.a();
                ((h.b) ZeusTransformUtils.preCheckCast(i.this.mPresenter, h.b.class, "com.byted.broadcast.lite")).a(2, true, false, i.this.O);
                i.this.P = true;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.b
            public void d() {
                i.this.f = true;
                i.this.T = -1;
                i.this.a(false);
                i.this.b(false);
            }
        });
        this.f4942a.setLayoutManager(new FixedForAppBarLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
        e eVar = new e();
        this.f4943b = eVar;
        eVar.a(z.class, new PKActivityBarViewBinder());
        this.f4943b.a(PKTitleViewBinder.a.class, new PKTitleViewBinder(this));
        this.f4943b.a(PKNoMutualFollowedViewBinder.a.class, new PKNoMutualFollowedViewBinder());
        this.f4943b.a(PKListUserViewBinder.a.class, new PKListUserViewBinder(this.l, this, this.f4944c));
        this.f4943b.a(PKExpandCollapseViewBinder.a.class, new PKExpandCollapseViewBinder(this));
        this.f4943b.a(PKListFilterLoadViewBinder.a.class, new PKListFilterLoadViewBinder());
        this.d.setmIsDisable(false);
        this.f4942a.setAdapter(this.f4943b);
        if (d()) {
            this.f4942a.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.i.2
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
                    super.onDraw(canvas, recyclerView, state);
                    if (i.this.a(((FixedForAppBarLayoutManager) ZeusTransformUtils.preCheckCast(recyclerView.getLayoutManager(), FixedForAppBarLayoutManager.class, "com.byted.broadcast.lite")).findFirstVisibleItemPosition())) {
                        i.this.x.setVisibility(0);
                        if (i.this.N) {
                            i.this.A.setVisibility(0);
                            return;
                        } else {
                            i.this.A.setVisibility(8);
                            return;
                        }
                    }
                    i.this.x.setVisibility(8);
                }
            });
        }
        this.o = this.h.findViewById(ZeusTransformUtils.mapRes(R.id.search, "id", "search"));
        this.p = (TextView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.tv_search, "id", "tv_search")), TextView.class, "com.byted.broadcast.lite");
        this.q = (ImageView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.iv_search, "id", "iv_search")), ImageView.class, "com.byted.broadcast.lite");
        this.r = (TextView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pk_feedback, "id", "tv_pk_feedback")), TextView.class, "com.byted.broadcast.lite");
        this.u = this.h.findViewById(ZeusTransformUtils.mapRes(R.id.ll_history_record, "id", "ll_history_record"));
        this.v = (TextView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.tv_history_record, "id", "tv_history_record")), TextView.class, "com.byted.broadcast.lite");
        AppBarLayout appBarLayout = (AppBarLayout) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.app_bar_layout, "id", "app_bar_layout")), AppBarLayout.class, "com.byted.broadcast.lite");
        this.w = appBarLayout;
        appBarLayout.a(this);
        this.x = this.h.findViewById(ZeusTransformUtils.mapRes(R.id.cl_recommend_filter_title, "id", "cl_recommend_filter_title"));
        this.y = (TextView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.tv_recommend_filter_title, "id", "tv_recommend_filter_title")), TextView.class, "com.byted.broadcast.lite");
        this.z = (TextView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.tv_recommend_filter_default, "id", "tv_recommend_filter_default")), TextView.class, "com.byted.broadcast.lite");
        this.A = (TextView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.tv_recommend_filter_nearby, "id", "tv_recommend_filter_nearby")), TextView.class, "com.byted.broadcast.lite");
        this.B = (TextView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.tv_recommend_filter_acceptable, "id", "tv_recommend_filter_acceptable")), TextView.class, "com.byted.broadcast.lite");
        this.z.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.B.setOnClickListener(this);
        this.I = (PkTopTipView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.top_tip_view, "id", "top_tip_view")), PkTopTipView.class, "com.byted.broadcast.lite");
        this.o.setVisibility(8);
        this.r.setVisibility(8);
        this.u.setVisibility(8);
        this.I = (PkTopTipView) ZeusTransformUtils.preCheckCast(this.h.findViewById(ZeusTransformUtils.mapRes(R.id.top_tip_view, "id", "top_tip_view")), PkTopTipView.class, "com.byted.broadcast.lite");
        this.o.setVisibility(8);
        this.r.setVisibility(8);
        this.x.setVisibility(8);
        this.o.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$AOtcP3ZcIZjSSmU0Ii5108Fgr7I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.g(view);
            }
        });
        this.r.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$jvejR1UrMkqA5R-P2PqzH72Pgf8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.f(view);
            }
        });
        this.u.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$6aqRk5RTGEpFcs2ffnxTna1GocE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.e(view);
            }
        });
        com.bytedance.android.live.liveinteract.pk.c.b.a.a(new com.bytedance.android.live.liveinteract.pk.c.a() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$vT9LieN9hH22ioV1M10sqZOHr1U
            public final void onPreLoadSuccess(w wVar) {
                i.this.c(wVar);
            }
        });
        this.f4942a.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.i.3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (i2 > 0 && !i.this.mDataHolder.ar.a()) {
                    i.this.mDataHolder.ar.b(true);
                }
                if (i2 == 0 && !i.this.R) {
                    i.this.R = true;
                    i.this.a(true);
                }
                if (i.this.L && i2 > 0 && i.this.X) {
                    i.this.m.update(true, false, false);
                    i.this.X = false;
                }
                if (i2 != 0) {
                    if (i2 > 0) {
                        i.this.Y.setVisibility(8);
                    } else {
                        i.this.Y.setVisibility(0);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i != 0) {
                    return;
                }
                i.this.a(false);
            }
        });
        this.f4944c.b("cmd_pk_precision_match_switch_change", this);
        b(true);
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pksearch_click", new Object[]{Room.class});
        this.mDialog.a(glide.a(this.mDialog, this.f4944c, this.p.getText().toString(), this.G));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_start_feedback_icon_click", new Object[]{Room.class, new s()});
        PkFeedbackDialog.a(false, ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom(), PkFeedbackDialog.f4617b, this.f4944c, null).show(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), PkFeedbackDialog.f4616a);
        this.mDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_record_click", new Object[]{Room.class});
        this.mDialog.a(InteractPKRecordFragment.f4924a.a(this.mDialog, this.f4944c, this.H));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(w wVar) {
        a(wVar, false, false, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_INVITE_LIST_PREVIEW_STREAM_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.S) {
            a(c(z), false);
        }
    }

    private void a(int i, boolean z) {
        int i2 = this.T;
        if (i2 == i) {
            return;
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f4942a.findViewHolderForAdapterPosition(i2);
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class)) {
            ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).e();
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = this.f4942a.findViewHolderForAdapterPosition(i);
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition2, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class)) {
            ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition2, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).a(z);
        }
        this.T = i;
    }

    private void d(int i) {
        int i2 = this.T;
        if (i2 == i) {
            return;
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f4942a.findViewHolderForAdapterPosition(i2);
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class)) {
            ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).b();
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = this.f4942a.findViewHolderForAdapterPosition(i);
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition2, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class)) {
            ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition2, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).a(d.a_.USER_SELECT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        if (z && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_RULE_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.ad.setVisibility(0);
                com.bytedance.android.livesdk.ao.b.bB.setValue(false);
                this.f4942a.setPadding(0, 0, 0, an.a(57.0f));
                HashMap hashMap = new HashMap();
                hashMap.put("action_from", "banner");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_rule_show", hashMap, new Object[]{Room.class});
                return;
            }
            return;
        }
        if (this.ad.getVisibility() == 0) {
            this.ad.setVisibility(8);
            this.f4942a.setPadding(0, 0, 0, 0);
        }
    }

    private int c(boolean z) {
        RecyclerView.LayoutManager layoutManager = this.f4942a.getLayoutManager();
        if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            return -1;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite");
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        for (int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition(); findFirstCompletelyVisibleItemPosition <= findLastCompletelyVisibleItemPosition; findFirstCompletelyVisibleItemPosition++) {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f4942a.findViewHolderForAdapterPosition(findFirstCompletelyVisibleItemPosition);
            if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class)) {
                if (((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).f5165a == 1) {
                    if (i4 == -1) {
                        i4 = findFirstCompletelyVisibleItemPosition;
                    }
                    if (((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).d.h > i5) {
                        i5 = ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).d.h;
                        i3 = findFirstCompletelyVisibleItemPosition;
                    }
                } else if (((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).f5165a == 2) {
                    if (i == -1) {
                        i = findFirstCompletelyVisibleItemPosition;
                    }
                    if (((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).d.h > i6) {
                        i6 = ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).d.h;
                        i2 = findFirstCompletelyVisibleItemPosition;
                    }
                }
            }
        }
        return i == -1 ? z ? i4 : i3 : z ? i : i2;
    }

    public boolean a(int i) {
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f4942a.findViewHolderForAdapterPosition(i);
        if (findViewHolderForAdapterPosition == null) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, PKTitleViewHolder.class)) {
            return ((PKTitleViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, PKTitleViewHolder.class, "com.byted.broadcast.lite")).getD();
        }
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class)) {
            return ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d.class, "com.byted.broadcast.lite")).f5166b;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_PK_ANCHOR_PANEL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || this.E.isLiveTypeAudio()) {
            this.l.a();
            if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_PANEL_PRELOAD_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                ((h.b) ZeusTransformUtils.preCheckCast(this.mPresenter, h.b.class, "com.byted.broadcast.lite")).a(2, false, false, 0);
                this.P = true;
            }
        }
        this.U = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return bs.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * 1.2f) - 48;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().c()) {
            return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_matching, "string", "ttlive_interact_pk_matching"));
        }
        return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_start_pk, "string", "ttlive_interact_start_pk"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getRightButtonView() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_interact_pk_setting, "layout", "ttlive_view_interact_pk_setting"), (ViewGroup) ZeusTransformUtils.preCheckCast(getView(), ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.PK_FEEDBACK_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_interact_pk_feedback_setting, "layout", "ttlive_view_interact_pk_feedback_setting"), (ViewGroup) ZeusTransformUtils.preCheckCast(getView(), ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
            inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.setting, "id", "setting")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$tqNJzPJUuWmj-SGHkc5RsvIuHYk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i.this.d(view);
                }
            });
            this.s = inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.precision_match_setting, "id", "precision_match_setting"));
            this.t = (HSImageView) ZeusTransformUtils.preCheckCast(inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bells, "id", "iv_bells")), HSImageView.class, "com.byted.broadcast.lite");
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_ENABLE_PRECISION_MATCH.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.s.setVisibility(0);
                if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eP.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.t.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_precision_match_bells_on, "drawable", "ttlive_ic_pk_precision_match_bells_on"));
                } else {
                    this.t.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_precision_match_bells_off, "drawable", "ttlive_ic_pk_precision_match_bells_off"));
                }
            } else {
                this.s.setVisibility(8);
            }
            this.s.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$c01Vo7LJY_cWjxpRMRUoI5iUD1g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i.this.c(view);
                }
            });
            inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.feedback, "id", "feedback")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$IAhsP_sSwSsULjaSgz_2W8ayvdw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i.this.b(view);
                }
            });
            return inflate2;
        }
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$s8zFZP3brDJOt6j3uL73PMlK4T4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.a(view);
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        this.mDialog.a(g.a(this.mDialog));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_match_bell_click", new Object[]{Room.class, s.class});
        if (!this.K) {
            com.bytedance.android.livesdk.ao.b.eP.setValue(true);
            this.K = true;
            h();
            HashMap hashMap = new HashMap();
            hashMap.put("accept_precision_match", true);
            if (this.E != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(this.E.getId(), this.E.getOwner().getSecUid(), 6, hashMap).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$EYNk1_xPJBzvky9d70jm6pDZvRk
                    public final void accept(Object obj) {
                        i.this.a((com.bytedance.android.live.network.response.d) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$yi3YFVh_XvtPfcbKRXH-UqkDMmo
                    public final void accept(Object obj) {
                        i.this.b((Throwable) obj);
                    }
                });
                return;
            }
            return;
        }
        this.mDialog.a(InteractPkPrecisionMatchFragment.f4949a.a(this.mDialog, this.f4944c, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.eP.setValue(true);
        this.K = true;
        h();
        this.mDialog.a(InteractPkPrecisionMatchFragment.f4949a.a(this.mDialog, this.f4944c, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        com.bytedance.android.livesdk.ao.b.eP.setValue(false);
        this.K = false;
        h();
        th.printStackTrace();
        this.mDialog.a(InteractPkPrecisionMatchFragment.f4949a.a(this.mDialog, this.f4944c, true));
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_open_bells_failure, "string", "ttlive_interact_pk_precision_match_open_bells_failure"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_start_feedback_icon_click", new Object[]{Room.class, new s()});
        PkFeedbackDialog.a(false, ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom(), PkFeedbackDialog.f4617b, this.f4944c, null).show(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), PkFeedbackDialog.f4616a);
        this.mDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.mDialog.a(g.a(this.mDialog));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.h.c
    public void a(Throwable th) {
        if (this.mStatusViewValid) {
            this.P = false;
            this.l.a(1);
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.h.c
    public void a(w wVar, boolean z, boolean z2, int i) {
        if (this.mStatusViewValid) {
            this.P = false;
            if (com.bytedance.android.live.liveinteract.pk.c.b.a.a() > 0) {
                long currentTimeMillis = System.currentTimeMillis() - com.bytedance.android.live.liveinteract.pk.c.b.a.a();
                com.bytedance.android.live.liveinteract.pk.c.b.a.a(0L);
                HashMap hashMap = new HashMap();
                hashMap.put("pk_load_duration", String.valueOf(currentTimeMillis));
                com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_panel_time", hashMap, new Object[]{Room.class});
            }
            List list = null;
            this.F = null;
            if (this.E.isLiveTypeAudio() && !((f) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_SUPPORT_PK.getValue(), glide.class, "com.byted.broadcast.lite")).b()) {
                this.m.setVisibility(8);
            } else {
                this.m.setVisibility(0);
            }
            if (!z2 && d()) {
                com.bytedance.android.livesdk.log.h.a().a("livesdk_invite_pk_filtrate_show", new Object[]{Room.class, s.class});
            }
            if (!z && !z2) {
                this.Z.clear();
                this.aa.clear();
                this.ab.clear();
                this.z.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_selected_text_color, "color", "ttlive_pk_list_filter_selected_text_color")));
                this.A.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
                this.B.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
                this.N = wVar.j;
            }
            if (z) {
                int i2 = this.O;
                if (i2 == 0) {
                    this.Z.clear();
                } else if (i2 == 1) {
                    this.aa.clear();
                } else if (i2 == 2) {
                    this.ab.clear();
                }
            }
            this.H = wVar.e;
            this.S = wVar.g;
            if (wVar.b != null && wVar.b.c != null && wVar.b.c.get(Integer.valueOf(n.a.b.ordinal())) != null) {
                list = ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.b.ordinal())), n.class, "com.byted.broadcast.lite")).b;
            }
            if (!z2) {
                this.L = list == null || list.size() == 0;
            }
            if (z || z2) {
                this.m.update(this.L, true, false);
            } else {
                this.m.update(this.L, true, true);
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("is_on_ranklist", "0");
            hashMap2.put("ranklist_type", "");
            this.I.setData(wVar.f);
            if (wVar.c != null && l.c(this.f4944c)) {
                if (!wVar.c.b.isEmpty()) {
                    this.p.setText(wVar.c.b);
                }
                if (wVar.c.a != null && !wVar.c.a.getUrls().isEmpty()) {
                    this.G = true;
                    a(this.o, wVar.c.a);
                    this.p.setTextColor(Color.parseColor("#809C4800"));
                    this.q.setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_search_list_in_rank, "drawable", "ttlive_ic_pk_search_list_in_rank")));
                }
                if (wVar.c.c != null && !wVar.c.c.isEmpty()) {
                    hashMap2.put("is_on_ranklist", "1");
                    if (TextUtils.equals(wVar.c.c, "hourly_rank_global")) {
                        hashMap2.put("ranklist_type", "hourly_rank");
                    } else if (TextUtils.equals(wVar.c.c, "hourly_rank_region")) {
                        hashMap2.put("ranklist_type", "regional_rank");
                    } else if (TextUtils.equals(wVar.c.c, "popularity_rank")) {
                        hashMap2.put("ranklist_type", "popularity_rank");
                    }
                }
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_tab_show", hashMap2, new Object[]{Room.class});
            this.o.setVisibility(0);
            this.r.setVisibility(8);
            com.bytedance.android.livesdk.ao.b.eP.setValue(Boolean.valueOf(wVar.h));
            this.K = wVar.h;
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_ENABLE_PRECISION_MATCH.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.f4944c.a("cmd_pk_precision_match_switch_change", 0);
                View view = this.s;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
            this.u.setVisibility(0);
            this.v.setVisibility(8);
            this.l.a(0);
            a(wVar);
            this.k = wVar;
            if (this.d.a()) {
                new Handler().postDelayed(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.i.4
                    @Override // java.lang.Runnable
                    public void run() {
                        i.this.d.d();
                    }
                }, 1000L);
                if (this.f4943b != null) {
                    this.j = false;
                }
            }
            this.f4943b.a(a(wVar, z2));
            this.f4943b.notifyDataSetChanged();
            if (z2) {
                int i3 = this.O;
                if (i3 == 1) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_dialog_recommend_list_filter_nearby_toast, "string", "ttlive_interact_pk_dialog_recommend_list_filter_nearby_toast"));
                } else if (i3 == 2) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_dialog_recommend_list_filter_acceptable_toast, "string", "ttlive_interact_pk_dialog_recommend_list_filter_acceptable_toast"));
                }
            }
            this.g.setVisibility(8);
            this.mDataHolder.ar.a(System.currentTimeMillis());
            if (wVar.b == null || wVar.b.c == null || wVar.b.c.get(Integer.valueOf(n.a.e.ordinal())) == null || ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.e.ordinal())), n.class, "com.byted.broadcast.lite")).b == null || ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.e.ordinal())), n.class, "com.byted.broadcast.lite")).b.size() <= 0 || !this.W) {
                return;
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_connection_campaign_banner_show", new Object[]{Room.class, s.class});
            this.W = false;
        }
    }

    private void h() {
        String b2 = br.b(System.currentTimeMillis());
        if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eT.getValue(), CharSequence.class, "com.byted.broadcast.lite"), b2)) {
            com.bytedance.android.livesdk.ao.b.eS.setValue(1);
            com.bytedance.android.livesdk.ao.b.eT.setValue(b2);
        } else {
            com.bytedance.android.livesdk.ao.b.eS.setValue(Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eS.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() + 1));
        }
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eP.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.K = booleanValue;
        if (booleanValue) {
            HSImageView hSImageView = this.t;
            if (hSImageView != null) {
                hSImageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_precision_match_bells_on, "drawable", "ttlive_ic_pk_precision_match_bells_on"));
                return;
            }
            return;
        }
        HSImageView hSImageView2 = this.t;
        if (hSImageView2 != null) {
            hSImageView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_precision_match_bells_off, "drawable", "ttlive_ic_pk_precision_match_bells_off"));
            if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eS.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                this.t.postDelayed(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$hEIUsMNnH9-GBmYldGgNnyj_aj8
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.this.j();
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        com.bytedance.android.live.liveinteract.plantform.utils.m.a(this.t, "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_precision_match_bells_off_swing.webp");
    }

    private void a(final View view, ImageModel imageModel) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.chatroom.utils.l.a(imageModel).compose(j.a()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$TrvDamayLqFYIxyVi4KgYdjpJyY
            public final void accept(Object obj) {
                i.a(view, (Bitmap) obj);
            }
        }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(View view, Bitmap bitmap) throws Exception {
        view.setBackground(new BitmapDrawable(bitmap));
    }

    private List<com.bytedance.android.livesdk.chatroom.g_.a_.j> a(List<com.bytedance.android.livesdk.chatroom.g_.a_.j> list) {
        List<com.bytedance.android.livesdk.chatroom.g_.a_.j> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_FOLLOWED_LIST_SORT_BY_CLIENT.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return list2;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        Iterator<com.bytedance.android.livesdk.chatroom.g_.a_.j> it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.chatroom.g_.a_.j jVar = (com.bytedance.android.livesdk.chatroom.g_.a_.j) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.g_.a_.j.class, "com.byted.broadcast.lite");
            if (a(jVar)) {
                linkedList2.add(jVar);
            } else {
                linkedList3.add(jVar);
            }
        }
        linkedList.addAll(linkedList2);
        linkedList.addAll(linkedList3);
        return linkedList;
    }

    private boolean a(com.bytedance.android.livesdk.chatroom.g_.a_.j jVar) {
        if (jVar == null) {
            return false;
        }
        return jVar.h == null || !jVar.h.b;
    }

    private void a(w wVar) {
        if (wVar.b == null || wVar.b.c == null || wVar.b.c.get(Integer.valueOf(n.a.b.ordinal())) == null) {
            return;
        }
        List<com.bytedance.android.livesdk.chatroom.g_.a_.j> a2 = a(((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.b.ordinal())), n.class, "com.byted.broadcast.lite")).b);
        if (Lists.isEmpty(a2) || a2.size() <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= a2.size()) {
                break;
            }
            if (((com.bytedance.android.livesdk.chatroom.g_.a_.j) ZeusTransformUtils.preCheckCast(a2.get(i), com.bytedance.android.livesdk.chatroom.g_.a_.j.class, "com.byted.broadcast.lite")).h.b) {
                this.i = i;
                break;
            }
            i++;
        }
        if (i == a2.size()) {
            this.i = a2.size();
        }
    }

    private List<Object> a(w wVar, boolean z) {
        List list;
        String str;
        String str2;
        List<com.bytedance.android.livesdk.chatroom.g_.a_.j> list2;
        String str3;
        String str4;
        String str5;
        List list3;
        Room room;
        int i;
        Room room2;
        LinkedList linkedList = new LinkedList();
        if (wVar.d != null) {
            wVar.d.e = wVar.e;
            ((h.b) ZeusTransformUtils.preCheckCast(this.mPresenter, h.b.class, "com.byted.broadcast.lite")).a(wVar.d);
            linkedList.add(wVar.d);
        }
        if (wVar.i != null) {
            b(wVar);
        }
        if (wVar.b == null || wVar.b.c == null || wVar.b.c.get(Integer.valueOf(n.a.e.ordinal())) == null) {
            list = null;
            str = null;
            str2 = null;
        } else {
            list = ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.e.ordinal())), n.class, "com.byted.broadcast.lite")).b;
            str = ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.e.ordinal())), n.class, "com.byted.broadcast.lite")).c;
            if (TextUtils.isEmpty(((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.e.ordinal())), n.class, "com.byted.broadcast.lite")).d)) {
                str2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_activity_list_title, "string", "ttlive_interact_pk_activity_list_title"));
            } else {
                str2 = ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.e.ordinal())), n.class, "com.byted.broadcast.lite")).d;
            }
        }
        if (list != null && ((room2 = this.E) == null || !room2.isLiveTypeAudio() || ((f) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_SUPPORT_PK.getValue(), glide.class, "com.byted.broadcast.lite")).c())) {
            if (list.size() > 0) {
                PKTitleViewBinder.a aVar = new PKTitleViewBinder.a();
                aVar.a(str2);
                aVar.b(false);
                linkedList.add(aVar);
            }
            int size = list.size();
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                com.bytedance.android.livesdk.chatroom.g_.a_.j jVar = (com.bytedance.android.livesdk.chatroom.g_.a_.j) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.g_.a_.j.class, "com.byted.broadcast.lite");
                PKListUserViewBinder.a aVar2 = new PKListUserViewBinder.a();
                aVar2.a(jVar.a());
                aVar2.a(9);
                aVar2.a(jVar.b);
                aVar2.a(c(size, i2));
                aVar2.a(jVar.c);
                aVar2.a(jVar);
                aVar2.a(this);
                aVar2.b(this.S);
                aVar2.c(false);
                if (str != null) {
                    aVar2.a(str);
                }
                aVar2.b(2);
                aVar2.a(wVar.e);
                linkedList.add(aVar2);
                i2++;
            }
        }
        if (wVar.b == null || wVar.b.c == null || wVar.b.c.get(Integer.valueOf(n.a.b.ordinal())) == null) {
            list2 = null;
            str3 = null;
            str4 = null;
        } else {
            list2 = a(((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.b.ordinal())), n.class, "com.byted.broadcast.lite")).b);
            str3 = ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.b.ordinal())), n.class, "com.byted.broadcast.lite")).c;
            if (TextUtils.isEmpty(((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.b.ordinal())), n.class, "com.byted.broadcast.lite")).d)) {
                str4 = b(list2);
            } else {
                str4 = ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.b.ordinal())), n.class, "com.byted.broadcast.lite")).d;
            }
        }
        if (list2 != null) {
            if (list2.size() > 0) {
                PKTitleViewBinder.a aVar3 = new PKTitleViewBinder.a();
                aVar3.a(str4);
                aVar3.b(false);
                linkedList.add(aVar3);
            }
            int size2 = list2.size();
            Iterator<com.bytedance.android.livesdk.chatroom.g_.a_.j> it2 = list2.iterator();
            int i3 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                com.bytedance.android.livesdk.chatroom.g_.a_.j jVar2 = (com.bytedance.android.livesdk.chatroom.g_.a_.j) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.chatroom.g_.a_.j.class, "com.byted.broadcast.lite");
                if (!this.j && i3 == (i = this.i) && i < list2.size()) {
                    PKExpandCollapseViewBinder.a aVar4 = new PKExpandCollapseViewBinder.a();
                    aVar4.a(this.j);
                    linkedList.add(aVar4);
                    break;
                }
                PKListUserViewBinder.a aVar5 = new PKListUserViewBinder.a();
                aVar5.a(jVar2.a());
                aVar5.a(1);
                aVar5.a(jVar2.b);
                aVar5.a(b(size2, i3));
                aVar5.a(jVar2.c);
                aVar5.a(jVar2);
                aVar5.a(this);
                aVar5.b(this.S);
                aVar5.c(false);
                if (str3 != null) {
                    aVar5.a(str3);
                }
                aVar5.b(2);
                aVar5.a(wVar.e);
                linkedList.add(aVar5);
                i3++;
            }
            if (this.j) {
                PKExpandCollapseViewBinder.a aVar6 = new PKExpandCollapseViewBinder.a();
                aVar6.a(this.j);
                linkedList.add(aVar6);
            }
        }
        if (wVar.b == null || wVar.b.c == null || wVar.b.c.get(Integer.valueOf(n.a.c.ordinal())) == null) {
            str5 = null;
            list3 = null;
        } else {
            list3 = ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.c.ordinal())), n.class, "com.byted.broadcast.lite")).b;
            this.J = ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.c.ordinal())), n.class, "com.byted.broadcast.lite")).c;
            if (TextUtils.isEmpty(((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.c.ordinal())), n.class, "com.byted.broadcast.lite")).d)) {
                if (list2 == null || list2.size() == 0) {
                    str5 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_recommend_list_with_no_follow_title, "string", "ttlive_interact_pk_recommend_list_with_no_follow_title"));
                } else {
                    str5 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_recommend_list_title, "string", "ttlive_interact_pk_recommend_list_title"));
                }
            } else {
                str5 = ((n) ZeusTransformUtils.preCheckCast(wVar.b.c.get(Integer.valueOf(n.a.c.ordinal())), n.class, "com.byted.broadcast.lite")).d;
            }
            if (d() && !z) {
                this.y.setText(str5);
            }
        }
        if (list3 != null && ((room = this.E) == null || !room.isLiveTypeAudio() || ((f) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_SUPPORT_PK.getValue(), glide.class, "com.byted.broadcast.lite")).c())) {
            if (list3.size() > 0 || (d() && z)) {
                PKTitleViewBinder.a aVar7 = new PKTitleViewBinder.a();
                aVar7.a(str5);
                if (d()) {
                    aVar7.b(true);
                } else {
                    aVar7.b(false);
                }
                aVar7.a(this.O);
                aVar7.c(this.N);
                aVar7.a(list2 != null && list2.size() > 0);
                linkedList.add(aVar7);
                if (d() && !z) {
                    this.ac.clear();
                    this.ac.addAll(linkedList);
                }
                if (d() && z) {
                    linkedList.clear();
                    linkedList.addAll(this.ac);
                }
                this.Q = linkedList.size() > 0 ? linkedList.size() - 1 : 0;
            }
            int size3 = list3.size();
            List<Object> linkedList2 = new LinkedList<>();
            Iterator it3 = list3.iterator();
            int i4 = 0;
            while (it3.hasNext()) {
                com.bytedance.android.livesdk.chatroom.g_.a_.j jVar3 = (com.bytedance.android.livesdk.chatroom.g_.a_.j) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.livesdk.chatroom.g_.a_.j.class, "com.byted.broadcast.lite");
                PKListUserViewBinder.a aVar8 = new PKListUserViewBinder.a();
                aVar8.a(jVar3.a());
                aVar8.a(2);
                aVar8.a(jVar3.b);
                aVar8.a(a(size3, i4));
                aVar8.a(jVar3.c);
                aVar8.a(jVar3);
                aVar8.a(this);
                aVar8.b(this.S);
                aVar8.c(true);
                String str6 = this.J;
                if (str6 != null) {
                    aVar8.a(str6);
                }
                aVar8.b(2);
                aVar8.a(wVar.e);
                linkedList.add(aVar8);
                linkedList2.add(aVar8);
                i4++;
            }
            if (d()) {
                a(linkedList2, this.O);
            }
        }
        if (linkedList.isEmpty()) {
            this.f4942a.setVisibility(8);
            this.n.setVisibility(8);
            this.d.setVisibility(0);
        } else {
            this.f4942a.setVisibility(0);
            this.n.setVisibility(8);
            this.d.setVisibility(0);
        }
        return linkedList;
    }

    private void a(List<Object> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (i == 0) {
            this.Z.clear();
            this.Z.addAll(list2);
        } else if (i == 1) {
            this.aa.clear();
            this.aa.addAll(list2);
        } else if (i == 2) {
            this.ab.clear();
            this.ab.addAll(list2);
        }
    }

    private String b(List<com.bytedance.android.livesdk.chatroom.g_.a_.j> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        return (!c() || list2 == null) ? an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_follow_list_title, "string", "ttlive_interact_pk_follow_list_title")) : an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_follow_list_title_v2, "string", "ttlive_interact_pk_follow_list_title_v2"), Integer.valueOf(list2.size()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.android.live.core.widget.HSImageView, android.widget.ImageView, android.view.View] */
    private void b(final w wVar) {
        this.Y.setVisibility(0);
        this.Y.removeAllViews();
        var hSImageView = new HSImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.Y.addView((View) hSImageView, new ViewGroup.LayoutParams(-1, -1));
        com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) hSImageView, wVar.i.a);
        hSImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$vMhOgNBb99i36cxRAC2bR3SBb-s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.this.a(wVar, view);
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put("user_id", String.valueOf(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_banner_show", hashMap, new Object[]{Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(w wVar, View view) {
        if (TTLiveService.getLiveService() != null) {
            TTLiveService.getLiveService().handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(wVar.i.b));
        }
        HashMap hashMap = new HashMap();
        hashMap.put("user_id", String.valueOf(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_banner_click", hashMap, new Object[]{Room.class});
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.h.c
    public void a(Room room, Throwable th) {
        if (this.mStatusViewValid) {
            c.h().g();
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 31012) {
                this.mDialog.dismiss();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.h.c
    public void a(Room room) {
        if (this.mStatusViewValid) {
            this.mDataHolder.N = 0;
            this.mDataHolder.am = room;
            this.mDataHolder.av = room.getOwner();
            this.mDialog.dismiss();
            this.f4944c.a("data_pk_match_state", 1);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.h.c
    public void a(long j) {
        if (j <= 0) {
            this.d.c();
            return;
        }
        PKActivityBarViewHolder pKActivityBarViewHolder = this.F;
        if (pKActivityBarViewHolder != null) {
            pKActivityBarViewHolder.a(j);
        }
        for (int i = 0; i < this.f4942a.getLayoutManager().getItemCount(); i++) {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f4942a.findViewHolderForAdapterPosition(i);
            if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, PKActivityBarViewHolder.class)) {
                PKActivityBarViewHolder pKActivityBarViewHolder2 = (PKActivityBarViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, PKActivityBarViewHolder.class, "com.byted.broadcast.lite");
                this.F = pKActivityBarViewHolder2;
                pKActivityBarViewHolder2.a(j);
                return;
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.h.a
    public void a(Room room, int i, u uVar, int i2, com.bytedance.android.livesdk.chatroom.g_.a_.j jVar, d.a aVar) {
        if (this.mDialog.d() == null) {
            return;
        }
        if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, i, room.getOwnerUserId(), 0)) {
            this.mDialog.dismiss();
            return;
        }
        if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(String.valueOf(room.getOwnerUserId()), 2, i)) {
            this.mDialog.dismiss();
            return;
        }
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().c()) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().b();
            if (this.f4943b.getItemCount() > 0) {
                this.f4943b.notifyItemChanged(0);
            }
        }
        c.h().g = i;
        if (c.h().ao != null) {
            c.h().ao.a(jVar);
        }
        ((h.b) ZeusTransformUtils.preCheckCast(this.mPresenter, h.b.class, "com.byted.broadcast.lite")).a(room, this.mDialog.d().getId(), (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bp.getValue(), String.class, "com.byted.broadcast.lite"), ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bj.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue(), i, uVar, i2, aVar);
    }

    public void b(Room room) {
        ((h.b) ZeusTransformUtils.preCheckCast(this.mPresenter, h.b.class, "com.byted.broadcast.lite")).a(this.mDialog.d().getId(), this.mDataHolder.f4368c, room);
        this.f4944c.a("data_pk_match_state", 0);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.b.a
    public void e() {
        this.j = !this.j;
        this.f4943b.a(a(this.k, false));
        this.f4943b.notifyDataSetChanged();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkRandomView.b
    public void a() {
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().c()) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().b();
            com.bytedance.android.livesdk.log.h.a().a("match_cancel_click", new Object[]{c.h().l(), Room.class});
            return;
        }
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, -1, "", 1)) {
            if (this.mDataHolder.am != null) {
                b(this.mDataHolder.am);
            }
            this.mDataHolder.N = 1;
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().a(this.mDialog.d().getId());
            HashMap hashMap = new HashMap();
            hashMap.put("is_oncemore", "0");
            hashMap.put("connection_type", "random_pk");
            hashMap.put("request_id", this.mDataHolder.i());
            com.bytedance.android.livesdk.log.h.a().a("connection_invite", hashMap, new Object[]{new com.bytedance.android.livesdk.log.model.i().a(300), c.h().l(), Room.class});
        }
        if (this.mDialog != null) {
            this.mDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        com.bytedance.android.live.liveinteract.pk.c.b.a.c();
        super.onDestroy();
        this.C.removeCallbacksAndMessages(null);
        this.w.b(this);
        ((h.b) ZeusTransformUtils.preCheckCast(this.mPresenter, h.b.class, "com.byted.broadcast.lite")).detach();
        if (this.V) {
            HashMap hashMap = new HashMap();
            hashMap.put("request_id", this.J);
            hashMap.put("show_time", String.valueOf(System.currentTimeMillis() - this.U));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_page_close", hashMap, new Object[]{Room.class});
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        RecyclerView recyclerView = this.f4942a;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
            this.f4942a.requestLayout();
        }
        if (this.D && z && ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_PK_ANCHOR_PANEL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.C.post(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$i$tyT8eFpZgQvgE5u4G3JDXOiVVs4
                @Override // java.lang.Runnable
                public final void run() {
                    i.this.i();
                }
            });
            this.D = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        this.l.a();
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_PANEL_PRELOAD_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        ((h.b) ZeusTransformUtils.preCheckCast(this.mPresenter, h.b.class, "com.byted.broadcast.lite")).a(2, false, false, 0);
        this.P = true;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.d.b
    public void b(int i) {
        View childAt;
        if (c()) {
            d(i);
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_INVITE_LIST_PREVIEW_STREAM_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.S) {
            Rect rect = new Rect();
            RecyclerView.LayoutManager layoutManager = this.f4942a.getLayoutManager();
            if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class) && (childAt = layoutManager.getChildAt(i - ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).findFirstVisibleItemPosition())) != null) {
                childAt.getLocalVisibleRect(rect);
                int height = childAt.getHeight();
                if (rect.top == 0 && rect.bottom < height) {
                    this.f4942a.scrollBy(0, height - rect.bottom);
                } else if (height == rect.bottom && rect.top > 0) {
                    this.f4942a.scrollBy(0, rect.top - height);
                }
            }
            a(i, true);
        }
        this.T = i;
    }

    public void f() {
        this.U = System.currentTimeMillis();
        this.V = true;
    }

    public void g() {
        HashMap hashMap = new HashMap();
        hashMap.put("request_id", this.J);
        hashMap.put("show_time", String.valueOf(System.currentTimeMillis() - this.U));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_page_close", hashMap, new Object[]{Room.class});
        this.V = false;
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        if (a2.equals("cmd_pk_precision_match_switch_change")) {
            h();
        }
    }

    public void a(AppBarLayout appBarLayout, int i) {
        if (i < 0 && i > this.M && !this.X && this.L) {
            this.m.update(true, true, false);
            this.X = true;
        }
        this.M = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.pk_rule_text, "id", "pk_rule_text")) {
            ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_RULE_URL.getValue(), String.class, "com.byted.broadcast.lite"));
            HashMap hashMap = new HashMap();
            hashMap.put("action_from", "banner");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_rule_click", hashMap, new Object[]{Room.class});
            return;
        }
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.tv_recommend_filter_default, "id", "tv_recommend_filter_default")) {
            c(0);
        } else if (view.getId() == ZeusTransformUtils.mapRes(R.id.tv_recommend_filter_nearby, "id", "tv_recommend_filter_nearby")) {
            c(1);
        } else if (view.getId() == ZeusTransformUtils.mapRes(R.id.tv_recommend_filter_acceptable, "id", "tv_recommend_filter_acceptable")) {
            c(2);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.PKTitleViewHolder.b
    public void c(int i) {
        List<Object> list;
        List<Object> list2;
        List<Object> list3;
        if (this.P) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("click_tab", i == 0 ? "default" : i == 1 ? "near" : i == 2 ? "accept" : "");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_invite_pk_filtrate_click", hashMap, new Object[]{Room.class, s.class});
        if (this.O == i) {
            return;
        }
        if (i != 1 || this.N) {
            this.O = i;
            if (i == 0) {
                this.z.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_selected_text_color, "color", "ttlive_pk_list_filter_selected_text_color")));
                this.A.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
                this.B.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
            } else if (i == 1) {
                this.z.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
                this.A.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_selected_text_color, "color", "ttlive_pk_list_filter_selected_text_color")));
                this.B.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
            } else if (i == 2) {
                this.z.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
                this.A.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_unselected_text_color, "color", "ttlive_pk_list_filter_unselected_text_color")));
                this.B.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_list_filter_selected_text_color, "color", "ttlive_pk_list_filter_selected_text_color")));
            }
            this.T = -1;
            if (this.ac.size() > 0) {
                List<Object> list4 = this.ac;
                if (ZeusTransformUtils.instanceOf(list4.get(list4.size() - 1), PKTitleViewBinder.a.class)) {
                    List<Object> list5 = this.ac;
                    ((PKTitleViewBinder.a) ZeusTransformUtils.preCheckCast(list5.get(list5.size() - 1), PKTitleViewBinder.a.class, "com.byted.broadcast.lite")).a(this.O);
                    List<Object> list6 = this.ac;
                    ((PKTitleViewBinder.a) ZeusTransformUtils.preCheckCast(list6.get(list6.size() - 1), PKTitleViewBinder.a.class, "com.byted.broadcast.lite")).c(this.N);
                }
            }
            if (this.O == 0 && (list3 = this.Z) != null && !list3.isEmpty()) {
                LinkedList linkedList = new LinkedList(this.ac);
                linkedList.addAll(this.Z);
                this.f4943b.a(linkedList);
                this.f4943b.notifyDataSetChanged();
                this.f4942a.scrollToPosition(this.Q);
                return;
            }
            if (this.O == 1 && (list2 = this.aa) != null && !list2.isEmpty()) {
                LinkedList linkedList2 = new LinkedList(this.ac);
                linkedList2.addAll(this.aa);
                this.f4943b.a(linkedList2);
                this.f4943b.notifyDataSetChanged();
                this.f4942a.scrollToPosition(this.Q);
                return;
            }
            if (this.O == 2 && (list = this.ab) != null && !list.isEmpty()) {
                LinkedList linkedList3 = new LinkedList(this.ac);
                linkedList3.addAll(this.ab);
                this.f4943b.a(linkedList3);
                this.f4943b.notifyDataSetChanged();
                this.f4942a.scrollToPosition(this.Q);
                return;
            }
            LinkedList linkedList4 = new LinkedList(this.ac);
            PKListFilterLoadViewBinder.a aVar = new PKListFilterLoadViewBinder.a();
            aVar.a(true);
            linkedList4.add(aVar);
            this.f4943b.a(linkedList4);
            this.f4943b.notifyDataSetChanged();
            this.f4942a.scrollToPosition(this.Q);
            ((h.b) ZeusTransformUtils.preCheckCast(this.mPresenter, h.b.class, "com.byted.broadcast.lite")).a(2, false, true, this.O);
            this.P = true;
        }
    }
}
