package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.aq;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.BaseLinkWidget;
import com.bytedance.android.live.liveinteract.api.b.b.a.a;
import com.bytedance.android.live.liveinteract.api.data.a.a.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.o;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LinkInRoomMuteView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.AnchorPkReMatchView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.GuestPkReMatchView;
import com.bytedance.android.live.liveinteract.plantform.a.k;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.widget.widget.PkGuestInfoLayout;
import com.bytedance.android.live.liveinteract.widget.widget.PkTitleLayout;
import com.bytedance.android.live.room.e;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.chatroom.n.l;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BanUser;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.android.livesdkapi.model.CropSeiData;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiCanvas;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.n;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LinkCrossRoomWidget extends BaseLinkWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, a.InterfaceC0110a, o.a {

    /* renamed from: a, reason: collision with root package name */
    private static int f4479a;

    /* renamed from: b, reason: collision with root package name */
    private static int f4480b;

    /* renamed from: c, reason: collision with root package name */
    private static int f4481c;
    private SeiAppData A;
    private CropSeiData B;
    private String C;
    private boolean D;
    private Disposable E;
    private com.bytedance.android.live.liveinteract.pk.b.a F;
    private HSImageView G;
    private ConstraintLayout H;
    private float I;
    private boolean d;
    private Room e;
    private boolean f;
    private int g;
    private int h;
    private Configuration i;
    private o j;
    private com.bytedance.android.live.linkpk.c k;
    private com.bytedance.android.live.liveinteract.api.c.f l;
    private com.bytedance.android.livesdk.chatroom.g.e m;
    private PkTitleLayout n;
    private View o;
    private Guideline p;
    private AnchorPauseTipsView q;
    private HSImageView r;
    private AnchorPauseTipsView s;
    private PkGuestInfoLayout t;
    private View u;
    private LinkInRoomMuteView v;
    private boolean w;
    private j x;
    private LinkPKWidget y;
    private e.b z;

    private void q() {
    }

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    @Override // com.bytedance.android.live.liveinteract.api.BaseLinkWidget
    public int getScene() {
        return 1;
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c2 = 65535;
        switch (a2.hashCode()) {
            case -2067384953:
                if (a2.equals("data_guest_user")) {
                    c2 = 0;
                    break;
                }
                break;
            case -612633460:
                if (a2.equals("data_pk_result")) {
                    c2 = 1;
                    break;
                }
                break;
            case 436641052:
                if (a2.equals("data_pk_steal_tower_state")) {
                    c2 = 2;
                    break;
                }
                break;
            case 872172481:
                if (a2.equals("data_link_state")) {
                    c2 = 3;
                    break;
                }
                break;
            case 986690842:
                if (a2.equals("data_pk_background_skin_type")) {
                    c2 = 4;
                    break;
                }
                break;
            case 1227596154:
                if (a2.equals("cmd_log_link")) {
                    c2 = 5;
                    break;
                }
                break;
            case 1505611330:
                if (a2.equals("data_pk_state")) {
                    c2 = 6;
                    break;
                }
                break;
            case 1757294228:
                if (a2.equals("cmd_pk_room_close_confirm")) {
                    c2 = 7;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                if (this.t == null || !ZeusTransformUtils.instanceOf(dVar.b(), User.class)) {
                    return;
                }
                User user = (User) ZeusTransformUtils.preCheckCast(dVar.b(), User.class, "com.byted.broadcast.lite");
                this.t.a(user, this.d);
                if (user == null || user.getAvatarMedium() == null) {
                    return;
                }
                if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.ENABLE_BITMAP_CROP.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    l.a(this.r, user.getAvatarMedium(), an.b() / 2, an.a() / 2, new aj(8));
                    return;
                } else {
                    l.a(this.r, user.getAvatarMedium(), new aj(8));
                    return;
                }
            case 1:
            case 2:
            case 6:
                a((Enum) ZeusTransformUtils.preCheckCast(dVar.b(), Enum.class, "com.byted.broadcast.lite"));
                return;
            case 3:
                c.EnumC0109c enumC0109c = (c.EnumC0109c) ZeusTransformUtils.preCheckCast(dVar.b(), c.EnumC0109c.class, "com.byted.broadcast.lite");
                a(enumC0109c);
                if (!c.EnumC0109c.CONNECTION_SUCCEED.equals(enumC0109c) || this.k.j <= 0) {
                    return;
                }
                a();
                return;
            case 4:
                if (ZeusTransformUtils.instanceOf(dVar.b(), Integer.class)) {
                    a(((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
                    return;
                }
                return;
            case 5:
                f((String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite"));
                return;
            case 7:
                r();
                return;
            default:
                return;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class SubWidget extends LiveWidget {

        /* renamed from: a, reason: collision with root package name */
        public com.bytedance.android.live.linkpk.c f4483a;

        /* renamed from: b, reason: collision with root package name */
        public Room f4484b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f4485c;

        public SubWidget(View view, ViewGroup viewGroup) {
            this.contentView = view;
            this.containerView = viewGroup;
        }

        public void onCreate() {
            super.onCreate();
            this.f4483a = com.bytedance.android.live.linkpk.c.h();
            this.f4484b = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
            this.f4485c = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
    }

    public LinkCrossRoomWidget(com.bytedance.android.livesdk.chatroom.g.e eVar) {
        com.bytedance.android.livesdk.chatroom.g.e eVar2 = (com.bytedance.android.livesdk.chatroom.g.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g.e.class, "com.byted.broadcast.lite");
        this.h = -1;
        this.i = null;
        this.w = false;
        this.D = false;
        this.I = ((Float) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PC_ANCHOR_INTERACT_VIDEO_MARGIN_TOP.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        this.m = eVar2;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_link_cross_room, "layout", "ttlive_view_link_cross_room");
    }

    public void onCreate() {
        k a2;
        super.onCreate();
        this.e = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.d = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.f = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        this.k = h;
        h.f4367b = true;
        this.F = new com.bytedance.android.live.liveinteract.pk.b.a(this.e, this.d, this.k);
        if (this.k.br == null) {
            com.bytedance.android.live.core.b.a.e("DATA_CENTER", "LifecycleOwner == null! ");
            return;
        }
        this.r = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.waiting_come, "id", "waiting_come")), HSImageView.class, "com.byted.broadcast.lite");
        o oVar = new o(this.dataCenter, this.m);
        this.j = oVar;
        oVar.a((o.a) this);
        if (this.k != com.bytedance.android.live.linkpk.c.f4366a) {
            this.k.b("data_link_state", this).b("cmd_log_link", this).a("data_guest_user", this).b("cmd_pk_room_close_confirm", this);
        }
        this.dataCenter.b("data_keyboard_status", this).b("data_pk_background_skin_type", this);
        p();
        u();
        this.o = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.content_layout, "id", "content_layout"));
        this.p = (Guideline) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.gl_content, "id", "gl_content")), Guideline.class, "com.byted.broadcast.lite");
        this.n = (PkTitleLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_title, "id", "layout_title")), PkTitleLayout.class, "com.byted.broadcast.lite");
        this.t = (PkGuestInfoLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guest_info, "id", "guest_info")), PkGuestInfoLayout.class, "com.byted.broadcast.lite");
        this.u = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.view_guest_window, "id", "view_guest_window"));
        AnchorPauseTipsView anchorPauseTipsView = (AnchorPauseTipsView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_right_cover, "id", "iv_right_cover")), AnchorPauseTipsView.class, "com.byted.broadcast.lite");
        this.q = anchorPauseTipsView;
        anchorPauseTipsView.a(15.0f, 11.0f);
        this.q.a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f));
        AnchorPauseTipsView anchorPauseTipsView2 = (AnchorPauseTipsView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_left_cover, "id", "iv_left_cover")), AnchorPauseTipsView.class, "com.byted.broadcast.lite");
        this.s = anchorPauseTipsView2;
        anchorPauseTipsView2.a(15.0f, 11.0f);
        this.s.a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f));
        this.G = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk_top_bg, "id", "iv_pk_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
        this.H = (ConstraintLayout) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_cross_room_parent_layout, "id", "ttlive_cross_room_parent_layout")), ConstraintLayout.class, "com.byted.broadcast.lite");
        n();
        if (aq.f3611a && aq.f3612b && !this.d && aq.b()) {
            UIUtils.updateLayoutMargin(this.H, -3, -aq.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), -3, -3);
        }
        this.v = (LinkInRoomMuteView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.mute_icon, "id", "mute_icon")), LinkInRoomMuteView.class, "com.byted.broadcast.lite");
        if (this.d) {
            UIUtils.setViewVisibility(this.contentView, 0);
            this.j.a();
            a(f4479a, f4481c);
        } else {
            UIUtils.setViewVisibility(this.contentView, 4);
            this.q.setVisibility(8);
            this.r.setVisibility(8);
            this.l = new com.bytedance.android.live.liveinteract.api.c.f(this);
            this.E = ((y) ZeusTransformUtils.preCheckCast(Observable.just(1).delay(((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SEI_OVER_TIME.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue(), TimeUnit.SECONDS).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkCrossRoomWidget$97IcvsNiRdsofFc1dnOeyv4VORc
                public final void accept(Object obj) {
                    LinkCrossRoomWidget.this.b((Integer) obj);
                }
            });
            if (this.k.j <= 0) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e.a();
            } else {
                a();
            }
        }
        if (this.k.j == 0) {
            if (this.d) {
                this.n.setVisibility(0);
            }
            this.n.a();
        }
        this.t.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkCrossRoomWidget$ATx_Tc72A3KYg_YbwD4mwxtd5UU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkCrossRoomWidget.this.b(view);
            }
        });
        this.u.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkCrossRoomWidget$5pI-WyuVRBoCn53ZjNFeUyi_ZtY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkCrossRoomWidget.this.a(view);
            }
        });
        this.v.setAnchorAndInit(this.d);
        Room room = this.e;
        if (room != null) {
            this.v.a(this.k, room.getId(), this.e.getOwnerUserId());
        }
        this.v.setMuteStateChangeListener(new AnonymousClass1());
        if (!this.k.bf && this.d && (a2 = k.a.a()) != null && a2.a() != null && a2.a().h() && this.k.aA) {
            this.v.setMute(true);
        }
        Object e = this.dataCenter.e("data_first_frame_sei");
        if (ZeusTransformUtils.instanceOf(e, String.class) && !TextUtils.isEmpty(this.k.e) && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_LOAD_OPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !TextUtils.isEmpty((String) ZeusTransformUtils.preCheckCast(e, String.class, "com.byted.broadcast.lite"))) {
            a((String) ZeusTransformUtils.preCheckCast(e, String.class, "com.byted.broadcast.lite"));
        }
        this.k.T = System.currentTimeMillis();
        this.dataCenter.a("data_link_cross_load", true);
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.chatroom.event.y.class).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$Ujq1z-jYjzBe9linrHm2S6_WQYU
            public final void accept(Object obj) {
                LinkCrossRoomWidget.this.a((com.bytedance.android.livesdk.chatroom.event.y) obj);
            }
        });
        f("LinkCrossRoomWidget loaded");
        if (this.k.j > 0 && this.d && this.k.bf) {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Integer num) throws Exception {
        com.bytedance.android.live.liveinteract.api.c.c.a(this.k, this.e);
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SEI_OVER_BACKUP_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || this.k.ac.containsKey(String.valueOf(3))) {
            return;
        }
        this.j.a();
        n nVar = (n) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_video_size", new n(0, 0)), n.class, "com.byted.broadcast.lite");
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 0) {
            intValue = Math.max(UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
        }
        float f = intValue;
        int intValue2 = ((int) (0.19f * f)) + ((Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
        int i = (int) (f * 0.415f);
        this.dataCenter.a("cmd_adjust_video_interact_stream_bottom", Integer.valueOf(intValue2 + i));
        a(intValue2, i);
        f("LinkCrossRoomWidget SeiTimeOutBackUp");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        t();
    }

    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class AnonymousClass1 implements LinkInRoomMuteView.b {
        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(Throwable th) throws Exception {
        }

        AnonymousClass1() {
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LinkInRoomMuteView.b
        public void a(boolean z) {
            if (LinkCrossRoomWidget.this.j == null || !LinkCrossRoomWidget.this.d) {
                return;
            }
            LinkCrossRoomWidget.this.j.b(z);
            if (z) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).mute(LinkCrossRoomWidget.this.e.getId(), 1, LinkCrossRoomWidget.this.k.e, LinkCrossRoomWidget.this.k.f4368c).as(LinkCrossRoomWidget.this.autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkCrossRoomWidget$1$JEGIrJNjsxLABDqIWF7uyHpQcZM
                    public final void accept(Object obj) {
                        LinkCrossRoomWidget.AnonymousClass1.a((com.bytedance.android.live.network.response.d) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkCrossRoomWidget$1$2zEhAo4xPRfDssgtEHvGOOJD-o4
                    public final void accept(Object obj) {
                        LinkCrossRoomWidget.AnonymousClass1.a((Throwable) obj);
                    }
                });
            }
        }
    }

    private void n() {
        if (this.d) {
            return;
        }
        l.a(this.G, (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_TOP_BG_URL.getValue(), String.class, "com.byted.broadcast.lite"));
        this.G.setVisibility(0);
    }

    private void a(int i) {
        if (i != 0 && LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE.getValue() != null) {
            long j = i;
            if (((Map) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE.getValue(), Map.class, "com.byted.broadcast.lite")).containsKey(Long.valueOf(j))) {
                com.bytedance.android.livesdk.config.an anVar = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                if (anVar != null && !TextUtils.isEmpty(anVar.o)) {
                    l.a(this.G, anVar.o);
                    return;
                } else {
                    l.a(this.G, (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_TOP_BG_URL.getValue(), String.class, "com.byted.broadcast.lite"));
                    return;
                }
            }
        }
        l.a(this.G, (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_TOP_BG_URL.getValue(), String.class, "com.byted.broadcast.lite"));
    }

    private void o() {
        HSImageView hSImageView = this.G;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
    }

    public void onResume() {
        super.onResume();
        if (this.d) {
            this.j.a(true);
        }
    }

    public void onPause() {
        super.onPause();
        if (this.d) {
            this.j.a(false);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.h = configuration.orientation;
        this.i = configuration;
        u();
        SeiAppData seiAppData = this.A;
        if (seiAppData != null) {
            a(seiAppData, this.B);
        }
        b(f4479a, f4481c);
    }

    public void onDestroy() {
        this.F.b();
        if (this.dataCenter != null) {
            this.dataCenter.a("data_first_frame_sei", "");
            this.dataCenter.a("data_link_cross_load", false);
            this.dataCenter.a("data_pk_match_state", 0);
            if (!this.d && !this.k.be) {
                this.dataCenter.a("cmd_pk_state_change", new u(1));
            }
            this.dataCenter.a(this);
        }
        try {
            this.j.detachView();
            this.k.a(this);
            if (!this.d) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e.b();
            }
            this.k.a("data_pk_time_left", (Object) 0);
            this.k.a("data_guest_user", (Object) null);
            this.k.g();
        } catch (Throwable unused) {
            com.bytedance.android.live.core.b.a.e("DATA_CENTER", "should crash at onDestroy()");
        }
        Disposable disposable = this.E;
        if (disposable != null && !disposable.isDisposed()) {
            this.E.dispose();
        }
        o();
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.liveinteract.api.data.a.a.a.InterfaceC0110a
    public boolean isVersionSupported(int i) {
        return !this.d && (i == 2 || i == 6);
    }

    private void p() {
        this.g = Math.min(an.b(), an.a());
        if (com.bytedance.android.live.core.utils.b.b.b() && com.bytedance.android.live.core.utils.b.b.a(this.i) == 0) {
            this.g = (int) (an.a() * 0.5625f);
        }
        if (this.e.getStreamType() == LiveMode.THIRD_PARTY) {
            f4479a = (int) (an.a() * this.I);
        } else {
            f4479a = (int) (((this.g * 1.0f) / 360.0f) * 108.0d);
        }
        f4480b = this.g / 2;
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_STREAM_SIZE_OPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            f4481c = (int) (((f4480b * 1.0f) / 9.0f) * 16.0f);
        } else {
            f4481c = (int) (((f4480b * 1.0f) / 9.0f) * 13.0f);
        }
        q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        if (this.d || this.l == null) {
            return;
        }
        this.C = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.D && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SEI_UPDATE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (TextUtils.equals(jSONObject.optString("source"), "TTLiveSDK_Android") || TextUtils.equals(jSONObject.optString("source"), "TTLiveSDK_IOS") || TextUtils.equals(jSONObject.optString("source"), "TTLiveSDK_Windows"))) {
                this.j.c();
            }
            this.l.a(jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.data.a.a.a.InterfaceC0110a
    public void onSeiUpdated(SeiAppData seiAppData) {
        a(seiAppData, CropSeiData.parseCropSeiFromStr(this.C));
    }

    private void a(SeiAppData seiAppData, CropSeiData cropSeiData) {
        if (this.d || !isViewValid() || seiAppData.getGrids() == null || seiAppData.getGrids().isEmpty()) {
            return;
        }
        SeiRegion seiRegion = (SeiRegion) ZeusTransformUtils.preCheckCast(seiAppData.getGrids().get(0), SeiRegion.class, "com.byted.broadcast.lite");
        if (seiRegion == null) {
            return;
        }
        if (!this.f) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_landscape_crossroom_switch_tip, "string", "ttlive_interact_landscape_crossroom_switch_tip"));
            ((y) ZeusTransformUtils.preCheckCast(Observable.just(1).delay(2L, TimeUnit.SECONDS).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkCrossRoomWidget$cRXIELDxLwkhcNwO_3YL5mfLryM
                public final void accept(Object obj) {
                    LinkCrossRoomWidget.a((Integer) obj);
                }
            });
            return;
        }
        this.A = seiAppData;
        this.B = cropSeiData;
        this.D = true;
        if (TextUtils.isEmpty(this.k.e)) {
            Iterator it = seiAppData.getGrids().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (!TextUtils.equals(((SeiRegion) ZeusTransformUtils.preCheckCast(it.next(), SeiRegion.class, "com.byted.broadcast.lite")).getInteractId(), this.k.o)) {
                    this.k.e = seiRegion.getAccount();
                    break;
                }
            }
        }
        this.j.a();
        if (this.k.j == 0) {
            UIUtils.setViewVisibility(this.n, 0);
        }
        if (!this.w || !((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_STATUS_BAR_FIX_CONFIG.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a(seiAppData, cropSeiData, seiRegion);
        }
        q();
        this.dataCenter.a("cmd_adjust_video_interact_stream_bottom", Integer.valueOf(f4479a + f4481c));
        if (this.y == null) {
            this.k.ax = seiAppData;
        }
        a(f4479a, f4481c);
        if (seiRegion.getStatus() == 0) {
            a(true, (View) this.q);
        } else if (seiRegion.getStatus() == 1) {
            a(false, (View) this.q);
            this.q.setVisibility(0);
        }
        this.v.a(seiRegion.isMuteAudio(), this.w);
        this.w = true;
        Disposable disposable = this.E;
        if (disposable != null && !disposable.isDisposed()) {
            this.E.dispose();
            com.bytedance.android.live.liveinteract.api.c.c.a(this.k, seiAppData, this.e.getIdStr());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SEI Updated, LinkPkWidget:");
        sb.append(String.valueOf(this.y == null));
        d(sb.toString());
        a("SEI Debug Stream Height", ",marginTop:" + f4479a + ",height:" + f4481c + ",region.getHeight()=" + seiRegion.getHeight() + ",region.getWidth()=" + seiRegion.getWidth() + ",region.getY()=" + seiRegion.getY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Integer num) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(1));
    }

    private void a(SeiAppData seiAppData, CropSeiData cropSeiData, SeiRegion seiRegion) {
        boolean z = false;
        if (cropSeiData != null && cropSeiData.isLegalCropSei()) {
            z = true;
        }
        if (z) {
            SeiCanvas canvas = seiAppData.getCanvas();
            double width = (this.g * 1.0f) / canvas.getWidth();
            f4479a = (int) ((canvas.getHeight() * seiRegion.getY() * width) + ((an.a() * this.I) - 0.0f));
            f4481c = (int) (seiRegion.getHeight() * canvas.getHeight() * width);
        } else {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("interaction_layer_margin_top", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (aq.f3611a && aq.f3612b && aq.b() && !this.d) {
                if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_VIDEO_OPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    n nVar = (n) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_video_size", new n(0, 0)), n.class, "com.byted.broadcast.lite");
                    int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, "com.byted.broadcast.lite")).intValue();
                    if (intValue2 == 0) {
                        intValue2 = Math.max(UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
                    }
                    double d = intValue2;
                    int y = ((int) (seiRegion.getY() * d)) + ((Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
                    f4479a = y;
                    if (y <= 0) {
                        f4479a = (int) (seiRegion.getY() * d);
                    }
                    f4481c = (int) (seiRegion.getHeight() * d);
                } else {
                    SeiCanvas canvas2 = seiAppData.getCanvas();
                    double width2 = (this.g * 1.0f) / canvas2.getWidth();
                    f4479a = (int) (canvas2.getHeight() * seiRegion.getY() * width2);
                    f4481c = (int) (seiRegion.getHeight() * canvas2.getHeight() * width2);
                }
            } else if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_VIDEO_OPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && intValue == 0) {
                n nVar2 = (n) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_video_size", new n(0, 0)), n.class, "com.byted.broadcast.lite");
                int intValue3 = ((Integer) ZeusTransformUtils.preCheckCast(nVar2.a(), Integer.class, "com.byted.broadcast.lite")).intValue();
                if (intValue3 == 0) {
                    intValue3 = Math.max(UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
                }
                double d2 = intValue3;
                int y2 = ((int) (seiRegion.getY() * d2)) + ((Integer) ZeusTransformUtils.preCheckCast(nVar2.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
                f4479a = y2;
                if (y2 <= 0) {
                    f4479a = (int) (seiRegion.getY() * d2);
                }
                f4481c = (int) (seiRegion.getHeight() * d2);
            } else {
                SeiCanvas canvas3 = seiAppData.getCanvas();
                double width3 = (this.g * 1.0f) / canvas3.getWidth();
                f4479a = (int) (canvas3.getHeight() * seiRegion.getY() * width3);
                f4481c = (int) (seiRegion.getHeight() * canvas3.getHeight() * width3);
            }
        }
        if (this.e.getStreamType() != LiveMode.THIRD_PARTY && seiRegion.getHeight() >= 0.5d) {
            this.k.be = true;
            SeiCanvas canvas4 = seiAppData.getCanvas();
            double width4 = (this.g * 1.0f) / canvas4.getWidth();
            f4479a = (int) (canvas4.getHeight() * seiRegion.getY() * width4);
            float j = f4480b * j();
            int height = (int) (seiRegion.getHeight() * canvas4.getHeight() * width4);
            f4481c = height;
            if (j < height) {
                f4479a = (int) (f4479a + ((height - j) / 2.0f));
            }
            f4479a = an.a(((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_STREAM_MIN_TOPMARGIN.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
            f4481c = (int) j;
            return;
        }
        if (this.e.getStreamType() == LiveMode.THIRD_PARTY) {
            float j2 = f4480b * j();
            int i = f4481c;
            if (j2 < i) {
                f4479a = (int) (f4479a + ((i - j2) / 2.0f));
                f4481c = (int) j2;
            }
        }
    }

    private void a(boolean z, View view) {
        if (z) {
            UIUtils.setViewVisibility(view, 4);
        } else {
            UIUtils.setViewVisibility(view, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(int r8, int r9) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget.a(int, int):void");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void a() {
        if (this.f && this.y == null) {
            enableSubWidgetManager();
            this.y = new LinkPKWidget(this.contentView, this.containerView);
            this.subWidgetManager.a(this.y);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void a(br brVar) {
        if (this.f && this.y == null) {
            a();
            this.y.a(brVar);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void a(BanUser banUser) {
        LinkBannedUtil.f4580a.a(this.context, banUser);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void a(boolean z) {
        LinkPKWidget linkPKWidget = this.y;
        if (linkPKWidget != null) {
            linkPKWidget.a(z);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void b(boolean z) {
        if (!z) {
            this.q.setVisibility(0);
        }
        a(z, (View) this.q);
        StringBuilder sb = new StringBuilder();
        sb.append("Guest entered");
        sb.append(z ? "foreground" : "background");
        d(sb.toString());
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void b(String str) {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_fatal_wrong_occurred, "string", "ttlive_interact_fatal_wrong_occurred"), 1);
        this.j.a(str);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void c(String str) {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_unrecoverable_error_happened, "string", "ttlive_live_interact_unrecoverable_error_happened"));
        this.j.a(str);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void h_() {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_invitation_canceled, "string", "ttlive_live_interact_invitation_canceled"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void c() {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_finish_failed, "string", "ttlive_interact_finish_failed"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void d() {
        UIUtils.setViewVisibility(this.r, 8);
        a(true, (View) this.q);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void a(long j, long j2) {
        e.b bVar = this.z;
        if (bVar != null) {
            bVar.a(j, j2);
        }
    }

    public void e() {
        o oVar = this.j;
        if (oVar != null) {
            oVar.a("receive_link_message_9");
        }
    }

    public void f() {
        s();
    }

    private void r() {
        com.bytedance.android.live.linkpk.c cVar = this.k;
        if (cVar != null) {
            c.EnumC0109c enumC0109c = (c.EnumC0109c) ZeusTransformUtils.preCheckCast(cVar.b("data_link_state", c.EnumC0109c.DISABLED), c.EnumC0109c.class, "com.byted.broadcast.lite");
            if (this.k.bf) {
                if (enumC0109c != c.EnumC0109c.SELF_JOIN_SUCCEED && enumC0109c != c.EnumC0109c.CONNECTION_SUCCEED) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_can_not_finish_during_init, "string", "ttlive_interact_can_not_finish_during_init"));
                    return;
                }
            } else {
                if (!(c.EnumC0109c.TURN_ON_ENGINE_SUCCEED.compareTo(enumC0109c) <= 0)) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_can_not_finish_during_init, "string", "ttlive_interact_can_not_finish_during_init"));
                    return;
                }
            }
        }
        LinkPKWidget linkPKWidget = this.y;
        if (linkPKWidget != null) {
            linkPKWidget.i();
        } else if (isViewValid()) {
            this.j.a("finish_pk");
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_close_interact, "string", "ttlive_interact_close_interact"));
        }
    }

    private void s() {
        com.bytedance.android.live.linkpk.c cVar = this.k;
        if (cVar != null) {
            c.EnumC0109c enumC0109c = (c.EnumC0109c) ZeusTransformUtils.preCheckCast(cVar.b("data_link_state", c.EnumC0109c.DISABLED), c.EnumC0109c.class, "com.byted.broadcast.lite");
            if (this.k.bf) {
                if (enumC0109c != c.EnumC0109c.TURN_ON_ENGINE_SUCCEED && enumC0109c != c.EnumC0109c.SELF_JOIN_SUCCEED && enumC0109c != c.EnumC0109c.CONNECTION_SUCCEED) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_can_not_finish_during_init, "string", "ttlive_interact_can_not_finish_during_init"));
                    return;
                }
            } else {
                if (!(c.EnumC0109c.TURN_ON_ENGINE_SUCCEED.compareTo(enumC0109c) <= 0)) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_can_not_finish_during_init, "string", "ttlive_interact_can_not_finish_during_init"));
                    return;
                }
            }
        }
        LinkPKWidget linkPKWidget = this.y;
        if (linkPKWidget != null) {
            linkPKWidget.j();
            return;
        }
        if (this.x == null) {
            com.bytedance.android.livesdk.widget.j a2 = new j.a(this.context).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_clean_dialog_title, "string", "ttlive_live_interact_clean_dialog_title"))).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkCrossRoomWidget$xJGC8-8HpVmgiFCkGGUp-BOzj9g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    LinkCrossRoomWidget.this.b(dialogInterface, i);
                }
            }).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkCrossRoomWidget$jP8zBJe_mCgYUfXyFWvt8ZofUj8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    LinkCrossRoomWidget.a(dialogInterface, i);
                }
            }).b(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_clean_dialog_title, "string", "ttlive_live_interact_clean_dialog_title")).a();
            this.x = a2;
            a2.b().setVisibility(8);
        }
        if (this.x.isShowing()) {
            return;
        }
        this.x.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        if (isViewValid()) {
            this.j.a("close_link");
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_close_interact, "string", "ttlive_interact_close_interact"));
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    private void t() {
        UserProfileEvent userProfileEvent = new UserProfileEvent(this.k.e);
        userProfileEvent.setClickUserPosition(this.k.j != 0 ? "pk_linked_anchor" : "linked_anchor");
        userProfileEvent.interactLogLabel = "right_anchor";
        userProfileEvent.setReportSource(this.k.j != 0 ? PkFeedbackDialog.f4617b : "anchor_linkmic");
        userProfileEvent.setReportType(this.k.j != 0 ? "data_card_pk_anchor" : "data_card_linked_anchor");
        this.dataCenter.a("cmd_show_user_profile", userProfileEvent);
        HashMap hashMap = new HashMap();
        hashMap.put("user_id", String.valueOf(this.e.getOwnerUserId()));
        if (this.k.j == 0) {
            hashMap.put("connection_type", "anchor");
        } else {
            hashMap.put("connection_type", PkFeedbackDialog.f4617b);
        }
        hashMap.put("click_anchor_id", String.valueOf(this.k.e));
        com.bytedance.android.livesdk.u.h.a().a("right_anchor_click", hashMap, new Object[]{new s().b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("click").a("live_detail").e("live_detail"), com.bytedance.android.live.linkpk.c.h().l(), Room.class, s.class});
    }

    private void u() {
        this.g = Math.min(an.b(), an.a());
        boolean z = com.bytedance.android.live.core.utils.b.b.b() && com.bytedance.android.live.core.utils.b.b.a(this.i) == 0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.contentView.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (z) {
            int a2 = (int) (an.a() * 0.5625f);
            this.g = a2;
            layoutParams.width = a2;
            layoutParams.gravity = 17;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
        f4480b = this.g / 2;
        this.contentView.setLayoutParams(layoutParams);
    }

    private void b(int i, int i2) {
        u uVar = new u(0);
        uVar.b = Integer.valueOf(i + i2 + an.a(32.0f) + an.a(16.0f));
        uVar.c = this.k.j > 0;
        if (this.dataCenter != null) {
            this.dataCenter.a("cmd_pk_state_change", uVar);
        }
        com.bytedance.android.live.core.performance.b.a().b(c.a.LivePk.name(), getLifecycle(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 10000);
        com.bytedance.android.live.core.performance.b.a().a(c.a.LivePk.name(), getLifecycle(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 10000);
    }

    public static int g() {
        return f4479a;
    }

    public static int h() {
        return f4480b;
    }

    public static int i() {
        return f4481c;
    }

    public static float j() {
        float a2 = (an.a() * 1.0f) / an.b();
        if (a2 >= 2.1666f) {
            return 1.7777778f;
        }
        float f = (a2 / 2.1666f) * 1.7777778f;
        if (f < 1.4444444f) {
            return 1.4444444f;
        }
        return f;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public void d(String str) {
        f(str);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.a
    public ViewGroup c(boolean z) {
        if (z) {
            return new AnchorPkReMatchView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.e, this.dataCenter);
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ei.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 1) {
            return new GuestPkReMatchView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.e, this.dataCenter);
        }
        return null;
    }

    private void a(Enum r1) {
        f(r1.name());
    }

    private void f(String str) {
        a(str, "");
    }

    private void a(String str, String str2) {
        String str3;
        if (this.d) {
            str3 = this.k.i ? "inviter" : "invitee";
        } else {
            str3 = "audience";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("event_name", str);
        hashMap.put("role", str3);
        hashMap.put("channel_id", Long.valueOf(this.k.f4368c));
        hashMap.put("room_id", Long.valueOf(this.e.getId()));
        hashMap.put("guest_uid", this.k.e);
        hashMap.put("start_time", Long.valueOf(this.k.m));
        hashMap.put("duration", Integer.valueOf(this.k.j));
        hashMap.put("pk_id", Long.valueOf(this.k.d));
        hashMap.put("link_mic_id", this.k.o);
        hashMap.put("guest_link_mic_id", this.k.h);
        hashMap.put("vendor", a.CC.a());
        hashMap.put("extra", str2);
        com.bytedance.android.livesdk.u.j.b().a("ttlive_pk", hashMap);
    }

    public void a(com.bytedance.android.livesdk.chatroom.event.y yVar) {
        if (yVar == null) {
            return;
        }
        if (yVar.b() == 30) {
            HashMap hashMap = new HashMap();
            hashMap.put("interact_function", PkFeedbackDialog.f4617b);
            hashMap.put("anchor_status", "background");
            com.bytedance.android.livesdk.u.h.a().a("livesdk_anchor_suspend_reminder_show", hashMap, new Object[]{s.class, Room.class});
            UIUtils.setViewVisibility(this.s, 0);
            return;
        }
        if (yVar.b() == 31) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("interact_function", PkFeedbackDialog.f4617b);
            hashMap2.put("anchor_status", "suspend");
            com.bytedance.android.livesdk.u.h.a().a("livesdk_anchor_suspend_reminder_show", hashMap2, new Object[]{s.class, Room.class});
            UIUtils.setViewVisibility(this.s, 4);
        }
    }

    public void k() {
        this.j.n_();
    }

    public void e(String str) {
        this.j.b(str);
    }

    public void l() {
        LinkPKWidget linkPKWidget = this.y;
        if (linkPKWidget != null) {
            linkPKWidget.l();
        }
    }

    public void m() {
        LinkPKWidget linkPKWidget = this.y;
        if (linkPKWidget != null) {
            linkPKWidget.m();
        }
    }
}
