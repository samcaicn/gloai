package com.bytedance.android.live.liveinteract.multianchor.d;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.linkpk.UserListInviteType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout;
import com.bytedance.android.live.liveinteract.multianchor.a.b;
import com.bytedance.android.live.liveinteract.multianchor.dialog.AnchorLinkSettingDialog;
import com.bytedance.android.live.liveinteract.multianchor.l.a;
import com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter;
import com.bytedance.android.live.liveinteract.multianchor.ui.AnchorLinkRandomView;
import com.bytedance.android.live.liveinteract.multianchor.viewbinder.AnchorLinkExpandViewBinder;
import com.bytedance.android.live.liveinteract.multianchor.viewbinder.AnchorLinkFootViewBinder;
import com.bytedance.android.live.liveinteract.multianchor.viewbinder.AnchorLinkNoFollowedViewBinder;
import com.bytedance.android.live.liveinteract.multianchor.viewbinder.AnchorLinkTitleViewBinder;
import com.bytedance.android.live.liveinteract.multianchor.viewbinder.AnchorLinkUserViewBinder;
import com.bytedance.android.live.liveinteract.plantform.a.b;
import com.bytedance.android.live.liveinteract.plantform.a.i;
import com.bytedance.android.live.liveinteract.plantform.d.t;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.g.a.o;
import com.bytedance.android.livesdk.chatroom.g.a.u;
import com.bytedance.android.livesdk.chatroom.g.a.x;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import me.a.a.e;

/* compiled from: AnchorLinkUserListFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends b.c implements b.a, a.InterfaceC0126a, AnchorLinkRandomView.a {

    /* renamed from: a, reason: collision with root package name */
    private RecyclerView f5605a;

    /* renamed from: b, reason: collision with root package name */
    private PkInviteUserListRefreshLayout f5606b;

    /* renamed from: c, reason: collision with root package name */
    private View f5607c;
    private View d;
    private View e;
    private AnchorLinkRandomView f;
    private com.bytedance.ies.sdk.widgets.a h;
    private Boolean j;
    private x m;
    private e n;
    private AnchorLinkUserCenter o;
    private t r;
    private boolean g = false;
    private boolean i = false;
    private int k = 1;
    private int l = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    private List<com.bytedance.android.live.liveinteract.multianchor.g.e> p = new ArrayList();
    private Room q = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
    private boolean s = true;
    private Handler t = new Handler();
    private boolean u = true;
    private com.bytedance.android.live.liveinteract.plantform.d.e v = new com.bytedance.android.live.liveinteract.plantform.d.e() { // from class: com.bytedance.android.live.liveinteract.multianchor.d.d.1
        public void a(Room room, o oVar, int i, long j) {
            d.this.o.a(room.getOwner());
            d.this.o.a(4, "invite_success_callback");
            d.this.n.notifyDataSetChanged();
            String d = UserListInviteType.f4399a.d(i);
            com.bytedance.android.live.linkpk.c.h().aE = d;
            HashMap hashMap = new HashMap();
            if (i.f.a() != null) {
                hashMap.put("anchor_connect_status", String.valueOf(i.f.a().f().o()));
            }
            hashMap.put("connection_type", "anchor");
            hashMap.put("invitee_id", String.valueOf(room.getOwnerUserId()));
            hashMap.put("invitee_status", "0");
            hashMap.put("invitee_list", d);
            if (d.this.mDataHolder.j() != null && d.this.mDataHolder.j().containsKey(Integer.valueOf(i))) {
                hashMap.put("request_id", d.this.mDataHolder.j().get(Integer.valueOf(i)));
            }
            hashMap.put("channel_id", String.valueOf(d.this.mDataHolder.e()));
            h.a().a("livesdk_connection_invite", hashMap, new Object[]{com.bytedance.android.live.linkpk.c.h().k(), Room.class});
        }

        public void b(Throwable th, long j) {
            d.this.n.notifyDataSetChanged();
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class) && ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b() == 31012) {
                d.this.mDialog.dismiss();
            }
        }

        public void a(Room room) {
            super.a(room);
            d.this.o.c(room.getOwner());
            d.this.o.a(4, "apply_success_callback");
            d.this.n.notifyDataSetChanged();
        }

        public void c_(Throwable th) {
            super.c_(th);
            d.this.n.notifyDataSetChanged();
        }

        public void c(ch chVar) {
            super.c(chVar);
            Iterator<User> it = d.this.o.j().iterator();
            while (it.hasNext()) {
                User user = (User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite");
                if (user.getId() == chVar.e.toUserId) {
                    d.this.o.b(user);
                }
            }
            Iterator<User> it2 = d.this.o.m().iterator();
            while (it2.hasNext()) {
                User user2 = (User) ZeusTransformUtils.preCheckCast(it2.next(), User.class, "com.byted.broadcast.lite");
                if (user2.getId() == chVar.e.toUserId) {
                    d.this.o.d(user2);
                }
            }
            d.this.n.notifyDataSetChanged();
        }

        public void a(long j, long j2, String str, int i, long j3) {
            d.this.n.notifyDataSetChanged();
        }
    };
    private b.a w = new b.a() { // from class: com.bytedance.android.live.liveinteract.multianchor.d.d.2
        public void c(List<com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            super.c(list2);
            d.this.p.clear();
            d.this.p.addAll(list2);
            d dVar = d.this;
            d.a(dVar, dVar.p);
        }
    };

    static /* synthetic */ void a(d dVar, List list) {
        dVar.a((List<com.bytedance.android.live.liveinteract.multianchor.g.e>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    private void a(List<com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.size() < 2) {
            if (this.g) {
                this.f.setVisibility(0);
                return;
            }
            return;
        }
        this.f.setVisibility(8);
    }

    public static d a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        d dVar = new d();
        dVar.setPresenter(new com.bytedance.android.live.liveinteract.multianchor.presenter.b(dVar));
        dVar.mDialog = bVar2;
        dVar.h = aVar;
        dVar.i = false;
        return dVar;
    }

    public static d a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        d dVar = new d();
        dVar.setPresenter(new com.bytedance.android.live.liveinteract.multianchor.presenter.b(dVar));
        dVar.mDialog = bVar2;
        dVar.h = aVar;
        dVar.i = z;
        return dVar;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((b.AbstractC0125b) ZeusTransformUtils.preCheckCast(this.mPresenter, b.AbstractC0125b.class, "com.byted.broadcast.lite")).attach(this);
        if (i.f.a() != null) {
            t e = i.f.a().e();
            this.r = e;
            e.a(this.v);
            AnchorLinkUserCenter f = i.f.a().f();
            this.o = f;
            f.a((b.b) this.w);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_anchor_link_user_list, "layout", "ttlive_fragment_anchor_link_user_list"), viewGroup, false, "com.byted.broadcast.lite");
        this.f5605a = (RecyclerView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.recycler_view, "id", "recycler_view")), RecyclerView.class, "com.byted.broadcast.lite");
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = (PkInviteUserListRefreshLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.userlist_swipe_refresh_layout, "id", "userlist_swipe_refresh_layout")), PkInviteUserListRefreshLayout.class, "com.byted.broadcast.lite");
        this.f5606b = pkInviteUserListRefreshLayout;
        pkInviteUserListRefreshLayout.setRecyclerView(this.f5605a);
        this.f5607c = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.userlist_refresh_progress_double_ball, "id", "userlist_refresh_progress_double_ball"));
        this.d = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.preload_progress_icon_double_ball, "id", "preload_progress_icon_double_ball"));
        this.f5607c.setVisibility(0);
        this.d.setVisibility(0);
        this.e = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_empty, "id", "tv_empty"));
        AnchorLinkRandomView anchorLinkRandomView = (AnchorLinkRandomView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_link_random, "id", "anchor_link_random")), AnchorLinkRandomView.class, "com.byted.broadcast.lite");
        this.f = anchorLinkRandomView;
        anchorLinkRandomView.setListener(this);
        this.f.setVisibility(8);
        this.j = true;
        this.f5606b.setOnRefreshListener(new PkInviteUserListRefreshLayout.b() { // from class: com.bytedance.android.live.liveinteract.multianchor.d.d.3
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.b
            public void b() {
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.b
            public void a() {
                if (d.this.j.booleanValue()) {
                    d.this.f5607c.setVisibility(0);
                    d.this.j = false;
                }
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.b
            public void c() {
                ((b.AbstractC0125b) ZeusTransformUtils.preCheckCast(d.this.mPresenter, b.AbstractC0125b.class, "com.byted.broadcast.lite")).a(d.this.k, true);
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.refreshlayout.PkInviteUserListRefreshLayout.b
            public void d() {
                d.this.j = true;
            }
        });
        this.f5605a.setLayoutManager(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
        e eVar = new e();
        this.n = eVar;
        eVar.a(AnchorLinkTitleViewBinder.a.class, new AnchorLinkTitleViewBinder());
        this.n.a(AnchorLinkFootViewBinder.a.class, new AnchorLinkFootViewBinder());
        this.n.a(AnchorLinkNoFollowedViewBinder.a.class, new AnchorLinkNoFollowedViewBinder());
        this.n.a(AnchorLinkExpandViewBinder.a.class, new AnchorLinkExpandViewBinder(this));
        this.n.a(AnchorLinkUserViewBinder.a.class, new AnchorLinkUserViewBinder(this, this.h));
        this.f5606b.setmIsDisable(false);
        this.f5605a.setAdapter(this.n);
        this.f5605a.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d.d.4
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (i2 <= 0 || d.this.mDataHolder.as.a()) {
                    return;
                }
                d.this.mDataHolder.as.b(true);
            }
        });
        return inflate;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_PK_ANCHOR_PANEL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || this.i) {
            this.o.a(4, "show_link_list_dialog");
            ((b.AbstractC0125b) ZeusTransformUtils.preCheckCast(this.mPresenter, b.AbstractC0125b.class, "com.byted.broadcast.lite")).a(this.k, false);
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.t.removeCallbacksAndMessages(null);
        ((b.AbstractC0125b) ZeusTransformUtils.preCheckCast(this.mPresenter, b.AbstractC0125b.class, "com.byted.broadcast.lite")).detach();
        t tVar = this.r;
        if (tVar != null) {
            tVar.b(this.v);
        }
        AnchorLinkUserCenter anchorLinkUserCenter = this.o;
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.b((b.b) this.w);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.a.b.c
    public void a(Throwable th) {
        if (this.mStatusViewValid) {
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.a.b.c
    public void a(x xVar, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f.c cVar) {
        if (this.mStatusViewValid) {
            a(xVar);
            this.m = xVar;
            if (this.f5606b.a()) {
                new Handler().postDelayed(new Runnable() { // from class: com.bytedance.android.live.liveinteract.multianchor.d.d.5
                    @Override // java.lang.Runnable
                    public void run() {
                        d.this.f5606b.d();
                    }
                }, 1000L);
            }
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_MULTI_LINKER_AUTO_MATCH_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && xVar.l != null) {
                this.g = true;
                this.f.update(xVar.l, xVar.m, cVar.now);
            } else {
                this.g = false;
            }
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_MULTI_LINKER_AUTO_MATCH_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && xVar.l != null) {
                this.f.setVisibility(0);
                HashMap hashMap = new HashMap();
                com.bytedance.android.livesdk.chatroom.i.b.a(this.h, 0L);
                hashMap.put("enter_from", "connection_panel");
                hashMap.put("user_id", String.valueOf(((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().b()));
                hashMap.put("event_page", "connection_panel");
                h.a().a("livesdk_random_connection_start_button_show", hashMap, new Object[]{Room.class, s.class});
            } else {
                this.f.setVisibility(8);
            }
            this.o.k();
            this.n.a(b(xVar));
            this.n.notifyDataSetChanged();
            this.d.setVisibility(8);
            this.mDataHolder.as.a(System.currentTimeMillis());
            if (xVar.k == null || xVar.k.c == null || xVar.k.c.size() <= 0 || !this.u) {
                return;
            }
            h.a().a("livesdk_connection_campaign_banner_show", new Object[]{Room.class, s.class});
            this.u = false;
        }
    }

    private void a(x xVar) {
        u uVar;
        if (xVar.a == null || Lists.isEmpty(xVar.a)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= xVar.a.size()) {
                break;
            }
            Room room = (Room) ZeusTransformUtils.preCheckCast(xVar.a.get(i), Room.class, "com.byted.broadcast.lite");
            List arrayList = new ArrayList();
            if (xVar.d != null && (uVar = (u) ZeusTransformUtils.preCheckCast(xVar.d.get(Long.valueOf(room.getId())), u.class, "com.byted.broadcast.lite")) != null && uVar.e != null) {
                arrayList = uVar.e.a;
            }
            if (room != null) {
                if (room.getLinkMicInfo() != null) {
                    this.l = i;
                    break;
                }
                Map map = room.linkMap;
                if (map != null && (map.containsKey(String.valueOf(8)) || (map.containsKey(String.valueOf(7)) && arrayList.size() == 4))) {
                    break;
                }
            }
            i++;
        }
        this.l = i;
        if (i == xVar.a.size()) {
            this.l = xVar.a.size();
        }
    }

    private List<Object> b(x xVar) {
        LinkedList linkedList = new LinkedList();
        if (xVar.k != null && xVar.k.c != null) {
            if (xVar.k.c.size() > 0) {
                AnchorLinkTitleViewBinder.a aVar = new AnchorLinkTitleViewBinder.a();
                aVar.a(xVar.k.b);
                linkedList.add(aVar);
            }
            Iterator it = xVar.k.c.iterator();
            while (it.hasNext()) {
                Room room = (Room) ZeusTransformUtils.preCheckCast(it.next(), Room.class, "com.byted.broadcast.lite");
                AnchorLinkUserViewBinder.a aVar2 = new AnchorLinkUserViewBinder.a();
                aVar2.a(room);
                aVar2.a(9);
                aVar2.a(xVar.d);
                linkedList.add(aVar2);
            }
        }
        if (xVar.a != null) {
            if (xVar.a.size() > 0) {
                AnchorLinkTitleViewBinder.a aVar3 = new AnchorLinkTitleViewBinder.a();
                aVar3.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_title_follow_anchor, "string", "ttlive_anchor_link_title_follow_anchor")));
                linkedList.add(aVar3);
            }
            Iterator it2 = xVar.a.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Room room2 = (Room) ZeusTransformUtils.preCheckCast(it2.next(), Room.class, "com.byted.broadcast.lite");
                int i2 = this.l;
                if (i == i2 && i2 < xVar.a.size()) {
                    AnchorLinkExpandViewBinder.a aVar4 = new AnchorLinkExpandViewBinder.a();
                    aVar4.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_expand_unavailable_followed_anchor, "string", "ttlive_anchor_link_expand_unavailable_followed_anchor"), Integer.valueOf(xVar.a.size() - i)));
                    linkedList.add(aVar4);
                    break;
                }
                AnchorLinkUserViewBinder.a aVar5 = new AnchorLinkUserViewBinder.a();
                aVar5.a(room2);
                aVar5.a(1);
                aVar5.a(xVar.d);
                linkedList.add(aVar5);
                i++;
            }
        }
        if (xVar.c != null) {
            if (xVar.c.size() > 0) {
                AnchorLinkTitleViewBinder.a aVar6 = new AnchorLinkTitleViewBinder.a();
                aVar6.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_title_recommend_anchor, "string", "ttlive_anchor_link_title_recommend_anchor")));
                linkedList.add(aVar6);
            }
            Iterator it3 = xVar.c.iterator();
            while (it3.hasNext()) {
                Room room3 = (Room) ZeusTransformUtils.preCheckCast(it3.next(), Room.class, "com.byted.broadcast.lite");
                AnchorLinkUserViewBinder.a aVar7 = new AnchorLinkUserViewBinder.a();
                aVar7.a(room3);
                aVar7.a(2);
                aVar7.a(xVar.d);
                linkedList.add(aVar7);
            }
            linkedList.add(new AnchorLinkFootViewBinder.a());
        }
        if (linkedList.isEmpty()) {
            this.f5605a.setVisibility(8);
            this.e.setVisibility(0);
            this.f5606b.setVisibility(8);
        } else {
            this.f5605a.setVisibility(0);
            this.e.setVisibility(8);
            this.f5606b.setVisibility(0);
        }
        return linkedList;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return getString(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_user_list_title, "string", "ttlive_anchor_link_user_list_title"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return bs.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * 1.2f) - 48;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getRightButtonView() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_interact_pk_setting, "layout", "ttlive_view_interact_pk_setting"), (ViewGroup) ZeusTransformUtils.preCheckCast(getView(), ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d.-$$Lambda$d$0hSTsJE7qt6bQSU2zFgiDMYbrLo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.a(view);
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        new AnchorLinkSettingDialog(currentRoom, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).show();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.a.b.a
    public void a(Room room, int i, u uVar, int i2) {
        this.mDataHolder.O = 0;
        this.mDataHolder.P = 0L;
        Room room2 = this.q;
        if (room2 != null) {
            this.r.a(room2.getId(), room.getId(), i, 0, room.getOwner().getSecUid(), room, "", 0, 0);
        }
        com.bytedance.android.live.linkpk.c.h().aD = room.getOwnerUserId();
        com.bytedance.android.live.linkpk.c.h().bb = "invite";
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.a.b.a
    public void b(Room room, int i, u uVar, int i2) {
        if (room.linkMap == null || room.linkMap.get(String.valueOf(7)) == null) {
            return;
        }
        long longValue = ((Long) ZeusTransformUtils.preCheckCast(room.linkMap.get(String.valueOf(7)), Long.class, "com.byted.broadcast.lite")).longValue();
        Room room2 = this.q;
        if (room2 != null) {
            this.r.a(room2.getId(), room.getId(), i, room.getOwner().getId(), longValue, room);
        }
        com.bytedance.android.live.linkpk.c.h().aD = room.getOwnerUserId();
        com.bytedance.android.live.linkpk.c.h().bb = "apply";
        com.bytedance.android.live.linkpk.c.h().aE = UserListInviteType.f4399a.d(i);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.a.b.a
    public void a(Room room, int i) {
        this.r.a(this.mDataHolder.f4368c, room.getId(), room.getOwnerUserId(), room.getOwner().getSecUid(), i, "click_item_cancel");
        HashMap hashMap = new HashMap();
        if (i.f.a() != null) {
            hashMap.put("anchor_connect_status", String.valueOf(i.f.a().f().o()));
        }
        hashMap.put("connection_type", "anchor");
        hashMap.put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().f4368c));
        h.a().a(i == 0 ? "livesdk_match_cancel_click" : "livesdk_connectapplycancel_click", hashMap, new Object[]{com.bytedance.android.live.linkpk.c.h().k(), Room.class});
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.l.a.InterfaceC0126a
    public void a() {
        if (this.m.a != null && !Lists.isEmpty(this.m.a)) {
            this.l = this.m.a.size();
        }
        this.n.a(b(this.m));
        this.n.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        RecyclerView recyclerView = this.f5605a;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
            this.f5605a.requestLayout();
        }
        if (this.s && z && ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_PK_ANCHOR_PANEL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.t.post(new Runnable() { // from class: com.bytedance.android.live.liveinteract.multianchor.d.-$$Lambda$d$7vvCCI2F3tioZuzlR0EDBp7D6cE
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.c();
                }
            });
            this.s = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        AnchorLinkUserCenter anchorLinkUserCenter = this.o;
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.a(4, "show_link_list_dialog");
        }
        ((b.AbstractC0125b) ZeusTransformUtils.preCheckCast(this.mPresenter, b.AbstractC0125b.class, "com.byted.broadcast.lite")).a(this.k, false);
    }

    public void b() {
        if (com.bytedance.android.live.liveinteract.multianchor.manager.a.a().c()) {
            com.bytedance.android.live.liveinteract.multianchor.manager.a.a().b();
            return;
        }
        this.mDataHolder.ai = false;
        this.mDataHolder.O = 1;
        com.bytedance.android.livesdk.chatroom.i.b.a(this.h, 0L);
        com.bytedance.android.live.liveinteract.multianchor.manager.a.a().a(this.mDialog.d().getId(), false);
        if (this.mDialog != null) {
            this.mDialog.dismiss();
        }
    }
}
