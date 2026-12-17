package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.event.OpenAnchorLinkUserListEvent;
import com.bytedance.android.live.browser.jsbridge.event.ab;
import com.bytedance.android.live.browser.jsbridge.event.m;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.BaseLinkControlWidget;
import com.bytedance.android.live.liveinteract.api.HandleInteractCallback;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideCallback;
import com.bytedance.android.live.liveinteract.api.b.event.VideoTalkApplyVerifyModeChangeEvent;
import com.bytedance.android.live.liveinteract.api.b.event.VoiceTalkApplyVerifyModeChangeEvent;
import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.liveinteract.b.method.GetFansClubStatusMethod;
import com.bytedance.android.live.liveinteract.b.method.NotifyPKEventMethod;
import com.bytedance.android.live.liveinteract.b.method.PkInfoMethod;
import com.bytedance.android.live.liveinteract.b.method.PkStatusMethod;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkCancelMatchDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkCancelMatchDialogV2;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.h;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.n;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.vm.MicRoomHostViewModel;
import com.bytedance.android.live.liveinteract.commontalkroom.CommonTalkRoomLoadUtils;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.multianchor.MultiAnchorControlWidget;
import com.bytedance.android.live.liveinteract.multianchor.MultiAnchorLinkWidget;
import com.bytedance.android.live.liveinteract.multianchor.dialog.AnchorLinkRandomFinishDialog;
import com.bytedance.android.live.liveinteract.multianchor.manager.c;
import com.bytedance.android.live.liveinteract.pk.PkControlWidget;
import com.bytedance.android.live.liveinteract.plantform.a.o;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.plantform.widgt.RtcLinkerWidget;
import com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomAnchorWidget;
import com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.chatroom.event.af;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.bt;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.BattlePrecisionMatcher;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.WeakReferenceWrapper;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import kotlin.jvm.functions.Function0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LinkControlWidget extends BaseLinkControlWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, h.a, ToolbarVideoInteractBehavior.a, InRoomControlWidget.a, n.a, com.bytedance.android.live.liveinteract.plantform.a.g {
    private Disposable A;
    private final h B;
    private ToolbarAudioInteractBehavior C;
    private ToolbarVideoInteractBehavior D;
    private com.bytedance.android.live.liveinteract.voicechat.b.a E;
    private long F;
    private View G;
    private ViewGroup H;
    private View I;
    private Disposable J;
    private CompositeDisposable K;
    private com.bytedance.android.live.liveinteract.plantform.g.f L;
    private CommonTalkRoomLoadUtils M;
    private String N;
    private boolean O;
    private LinkUserFollowGuideCallback P;
    private c.a Q;
    private c.a R;
    private b.a S;
    private IHostPlugin.Callback T;

    /* renamed from: a, reason: collision with root package name */
    public n f4468a;

    /* renamed from: b, reason: collision with root package name */
    private int f4469b;

    /* renamed from: c, reason: collision with root package name */
    private InteractAudienceAnchorWidget f4470c;
    private InteractAudienceGuestWidget d;
    private LinkCrossRoomWidget e;
    private LinkInRoomAudioWidget f;
    private MultiAnchorLinkWidget g;
    private MultiAnchorControlWidget h;
    private VideoTalkRoomAnchorWidget i;
    private VideoTalkRoomGuestWidget j;
    private MicRoomHostViewModel k;
    private Room l;
    private LiveMode m;
    private boolean n;
    private boolean o;
    private BaseLinkControlWidget.a p;
    private int q;
    private int r;
    private boolean s;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a t;
    private com.bytedance.android.livesdk.LiveDialogFragment u;
    private com.bytedance.android.livesdk.LiveDialogFragment v;
    private j w;
    private LinkAutoMatchModel x;
    private com.bytedance.android.live.liveinteract.multianchor.g.a y;
    private Disposable z;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
    }

    private boolean b(ca caVar) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) throws Exception {
    }

    private boolean c(ca caVar) {
        return false;
    }

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public void c() {
    }

    public void g_() {
    }

    public String getSpm() {
        return "a100.a100.a151";
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!isViewValid() || dVar == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c2 = 65535;
        switch (a2.hashCode()) {
            case -1540323875:
                if (a2.equals("cmd_pk_state_change")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1424680449:
                if (a2.equals("cmd_pk_start_random")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1091008631:
                if (a2.equals("cmd_multi_state_change")) {
                    c2 = 2;
                    break;
                }
                break;
            case -793150208:
                if (a2.equals("cmd_interact_audience_invite")) {
                    c2 = 3;
                    break;
                }
                break;
            case 45161096:
                if (a2.equals("data_pk_match_state")) {
                    c2 = 4;
                    break;
                }
                break;
            case 674788158:
                if (a2.equals("cmd_audience_turn_off_engine")) {
                    c2 = 5;
                    break;
                }
                break;
            case 757444085:
                if (a2.equals("cmd_mic_room_anchor_status")) {
                    c2 = 6;
                    break;
                }
                break;
            case 1292690301:
                if (a2.equals("data_interact_update_room")) {
                    c2 = 7;
                    break;
                }
                break;
            case 1505611330:
                if (a2.equals("data_pk_state")) {
                    c2 = '\b';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                a((u) ZeusTransformUtils.preCheckCast(dVar.b(), u.class, "com.byted.broadcast.lite"));
                return;
            case 1:
                u();
                return;
            case 2:
                a((af) ZeusTransformUtils.preCheckCast(dVar.b(), af.class, "com.byted.broadcast.lite"));
                return;
            case 3:
                HashMap hashMap = new HashMap();
                hashMap.put("page", "card");
                hashMap.put("invite_type", this.o ? "anchor" : "administrator");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_anchor_invite", hashMap, new Object[]{Room.class});
                User user = (User) ZeusTransformUtils.preCheckCast(dVar.b(), User.class, "com.byted.broadcast.lite");
                if (user == null) {
                    return;
                }
                InteractAudienceAnchorLog.f5395a.a(String.valueOf(user.getId()), "card", this.o);
                if (this.o) {
                    if (com.bytedance.android.live.liveinteract.plantform.a.d.a.a() != null) {
                        Log.e("LinkControlWidget", "anchor invite audience");
                        com.bytedance.android.live.liveinteract.plantform.a.d.a.a().a(this.l.getId(), "", user.getSecUid(), 1);
                        return;
                    }
                    return;
                }
                if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
                    if (com.bytedance.android.live.liveinteract.plantform.a.c.a.a() != null) {
                        Log.e("LinkControlWidget", "admin invite audience");
                        com.bytedance.android.live.liveinteract.plantform.a.c.a.a().invite(this.l.getId(), "", user.getSecUid(), 1);
                        return;
                    }
                    return;
                }
                if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().g()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_admin_not_allow_operate_for_talk_room, "string", "ttlive_admin_not_allow_operate_for_talk_room"));
                } else {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
                }
                com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(k.a);
                return;
            case 4:
                if (this.o) {
                    this.B.a(((Integer) ZeusTransformUtils.preCheckCast(dVar.a(0), Integer.class, "com.byted.broadcast.lite")).intValue());
                    return;
                }
                return;
            case 5:
                if (l.b(this.q, 4)) {
                    if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        y();
                    } else {
                        c(4);
                    }
                }
                if (l.b(this.q, 64)) {
                    if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        z();
                        return;
                    } else {
                        c(64);
                        return;
                    }
                }
                return;
            case 6:
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(dVar.a(0), Integer.class, "com.byted.broadcast.lite")).intValue();
                if (intValue == 1) {
                    this.B.a(0.5f);
                    this.D.a(0.5f);
                    this.E.a(0.5f);
                } else {
                    this.B.a(1.0f);
                    this.D.a(1.0f);
                    this.E.a(1.0f);
                }
                if (intValue == 3 && l.b(this.q, 2) && com.bytedance.android.live.linkpk.d.h().g) {
                    com.bytedance.android.live.linkpk.d.h().g = false;
                    com.bytedance.android.live.liveinteract.plantform.a.d a3 = com.bytedance.android.live.liveinteract.plantform.a.d.a.a();
                    if (a3 != null) {
                        a3.d("mic_room_end");
                        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 0);
                    }
                }
                if (intValue == 2) {
                    this.f4468a.a();
                    return;
                }
                return;
            case 7:
                Room room = (Room) ZeusTransformUtils.preCheckCast(dVar.b(), Room.class, "com.byted.broadcast.lite");
                if (room != null) {
                    this.f4468a.a(room);
                    return;
                }
                return;
            case '\b':
                a((c.f) ZeusTransformUtils.preCheckCast(dVar.b(), c.f.class, "com.byted.broadcast.lite"));
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class AnonymousClass2 implements c.a {
@Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.c.a
        public void a(bt btVar) {
            LinkControlWidget.this.B.a(btVar);
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.c.a
        public void a() {
            LinkControlWidget.this.B.c();
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.c.a
        public void a(long j) {
            ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).replyPrecisionMatch(1, j).as(LinkControlWidget.this.autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$2$mkXs3_bYWmOKfpkHUdD_ZK6tC4E
                public final void accept(Object obj) {
                    LinkControlWidget.AnonymousClass2.this.a((com.bytedance.android.live.network.response.d) obj);
                }
            }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
            LinkControlWidget.this.B.c();
            com.bytedance.android.live.linkpk.c.h().aM = false;
            com.bytedance.android.live.linkpk.c.h().aN = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LinkControlWidget(BaseLinkControlWidget.a aVar, ViewGroup viewGroup, Boolean bool) {
        BaseLinkControlWidget.a aVar2 = (BaseLinkControlWidget.a) ZeusTransformUtils.wrapperContextForParams(aVar, BaseLinkControlWidget.a.class, "com.byted.broadcast.lite");
        this.f4469b = 0;
        this.q = 0;
        this.r = 0;
        this.s = false;
        this.B = new h(this, this);
        this.C = new ToolbarAudioInteractBehavior(this);
        this.D = new ToolbarVideoInteractBehavior(this, this);
        this.E = new com.bytedance.android.live.liveinteract.voicechat.b.a(this, this);
        this.K = new CompositeDisposable();
        this.O = false;
        this.P = new LinkUserFollowGuideCallback() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget.1
            @Override // com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideCallback
            public void a(String str) {
                au.a(str);
            }
        };
        this.Q = new AnonymousClass2();
        this.R = new c.a() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget.3
            @Override // com.bytedance.android.live.liveinteract.multianchor.f.c.a
            public boolean a() {
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.multianchor.f.c.a
            public boolean a(com.bytedance.android.live.base.c.b bVar) {
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.multianchor.f.c.a
            public boolean a(com.bytedance.android.live.liveinteract.multianchor.g.a aVar3, boolean z) {
                LinkControlWidget.this.y = aVar3;
                if (!z) {
                    return false;
                }
                LinkControlWidget.this.B.a(aVar3);
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.multianchor.f.c.a
            public boolean a(com.bytedance.android.live.liveinteract.multianchor.g.a aVar3) {
                LinkControlWidget.this.y = null;
                LinkControlWidget.this.B.f();
                com.bytedance.android.live.linkpk.c.h().aW = System.currentTimeMillis();
                if (aVar3.f5650b != null) {
                    com.bytedance.android.live.linkpk.c.h().an = aVar3.f5650b;
                }
                if (com.bytedance.android.live.linkpk.c.h().O != 1) {
                    if (LinkControlWidget.this.t == null || LinkControlWidget.this.t.isViewValid()) {
                    }
                    return false;
                }
                com.bytedance.android.live.linkpk.c.h().O = 1;
                LinkControlWidget.this.f4468a.a(aVar3);
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.multianchor.f.c.a
            public boolean b() {
                LinkControlWidget.this.B.f();
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_random_match_failed, "string", "ttlive_interact_anchor_link_random_match_failed"), 1);
                com.bytedance.android.live.liveinteract.multianchor.manager.a.a().b();
                if (LinkControlWidget.this.v != null && LinkControlWidget.this.v.isShowing()) {
                    LinkControlWidget.this.v.dismiss();
                    LinkControlWidget.this.v = null;
                }
                LinkControlWidget.this.y = null;
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.multianchor.f.c.a
            public boolean c() {
                if (LinkControlWidget.this.v != null && LinkControlWidget.this.v.isShowing()) {
                    LinkControlWidget.this.v.dismiss();
                    LinkControlWidget.this.v = null;
                }
                LinkControlWidget.this.y = null;
                LinkControlWidget.this.B.f();
                return false;
            }
        };
        this.S = new b.a() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget.4
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a(com.bytedance.android.live.base.c.b bVar, boolean z) {
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a() {
                if (LinkControlWidget.this.G != null) {
                    return false;
                }
                LinkControlWidget.this.B.a(2);
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a(LinkAutoMatchModel linkAutoMatchModel, boolean z, boolean z2) {
                LinkControlWidget.this.x = linkAutoMatchModel;
                if (!z) {
                    return false;
                }
                if (z2) {
                    LinkControlWidget.this.B.b(linkAutoMatchModel);
                    return false;
                }
                LinkControlWidget.this.B.a(linkAutoMatchModel);
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a(LinkAutoMatchModel linkAutoMatchModel) {
                LinkControlWidget.this.x = null;
                LinkControlWidget.this.B.d();
                LinkControlWidget.this.B.e();
                if (linkAutoMatchModel.getRivalRoom() != null) {
                    com.bytedance.android.live.linkpk.c.h().am = linkAutoMatchModel.getRivalRoom();
                }
                if (com.bytedance.android.live.linkpk.c.h().N != 1) {
                    if ((LinkControlWidget.this.t == null || !LinkControlWidget.this.t.isViewValid()) && !com.bytedance.android.live.linkpk.c.h().X) {
                        LinkControlWidget linkControlWidget = LinkControlWidget.this;
                        linkControlWidget.t = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(linkControlWidget.dataCenter, (LifecycleOwner) LinkControlWidget.this).a(linkAutoMatchModel);
                        LinkControlWidget.this.t.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(LinkControlWidget.this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
                    }
                    return false;
                }
                com.bytedance.android.live.linkpk.c.h().N = 1;
                LinkControlWidget.this.f4468a.a(linkAutoMatchModel, 1);
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a(boolean z, boolean z2) {
                if (z) {
                    LinkControlWidget.this.B.e();
                    if (z2) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_random_toast_flash_random_failure, "string", "ttlive_pk_random_toast_flash_random_failure"), 1);
                    }
                    com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b();
                } else {
                    LinkControlWidget.this.B.d();
                    if (z2) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_random_toast_flash_random_failure, "string", "ttlive_pk_random_toast_flash_random_failure"), 1);
                    }
                    com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b();
                    if (LinkControlWidget.this.u != null && LinkControlWidget.this.u.isShowing()) {
                        LinkControlWidget.this.u.dismiss();
                    }
                }
                LinkControlWidget.this.B.a(0);
                LinkControlWidget.this.x = null;
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a(boolean z) {
                if (LinkControlWidget.this.t != null && LinkControlWidget.this.t.isShowing() && !z) {
                    LinkControlWidget.this.t.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_start_pk, "string", "ttlive_interact_start_pk")));
                }
                if (LinkControlWidget.this.u != null && LinkControlWidget.this.u.isShowing()) {
                    LinkControlWidget.this.u.dismiss();
                }
                LinkControlWidget.this.x = null;
                LinkControlWidget.this.B.d();
                LinkControlWidget.this.B.e();
                if (com.bytedance.android.live.linkpk.c.h().f4368c == 0) {
                    LinkControlWidget.this.B.a(0);
                }
                if (z) {
                    com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().a(LinkControlWidget.this.l.getId(), true);
                }
                return false;
            }
        };
        this.T = new IHostPlugin.Callback() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget.8
            public void onCancel(String str) {
            }

            public void onSuccess(String str) {
            }
        };
        this.p = aVar2;
        this.H = viewGroup;
        this.s = bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class AnonymousClass5 extends BaseJsBridgeMethodFactory {
@Override // com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory
        public Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> b(IJsBridgeManager iJsBridgeManager) {
            HashMap hashMap = new HashMap();
            hashMap.put("interactInvite", new com.bytedance.android.live.liveinteract.b.method.d(LinkControlWidget.this.dataCenter));
            hashMap.put("interactAudienceInvite", new com.bytedance.android.live.liveinteract.b.method.b(LinkControlWidget.this.dataCenter));
            hashMap.put("interactAudioInvite", new com.bytedance.android.live.liveinteract.b.method.c(LinkControlWidget.this.dataCenter));
            hashMap.put("getPKStatus", new PkStatusMethod());
            hashMap.put("getCurrentPKInfo", new PkInfoMethod());
            return hashMap;
        }

        @Override // com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory
        public Map<String, e.b> c(IJsBridgeManager iJsBridgeManager) {
            HashMap hashMap = new HashMap();
            hashMap.put("getFansClubStatus", new e.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$5$fXZUX5rxaepUqC4z-wBWnEqOeoU
                public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                    com.bytedance.ies.web.jsbridge2.e b2;
                    b2 = LinkControlWidget.AnonymousClass5.this.b();
                    return b2;
                }
            });
            hashMap.put("notifyPKEvent", new e.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$5$lOnO9NfqWMdmMS3poRCriijq_8c
                public final com.bytedance.ies.web.jsbridge2.e provideMethod() {
                    com.bytedance.ies.web.jsbridge2.e a2;
                    a2 = LinkControlWidget.AnonymousClass5.a();
                    return a2;
                }
            });
            return hashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e b() {
            return new GetFansClubStatusMethod(LinkControlWidget.this.dataCenter);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.bytedance.ies.web.jsbridge2.e a() {
            return new NotifyPKEventMethod();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super.onCreate();
        ((y) ZeusTransformUtils.preCheckCast(((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).registerExternalMethodFactory(new AnonymousClass5()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a();
        this.l = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.o = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.m = (LiveMode) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_live_mode"), LiveMode.class, "com.byted.broadcast.lite");
        this.n = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        MicRoomHostViewModel micRoomHostViewModel = (MicRoomHostViewModel) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).get(MicRoomHostViewModel.class), MicRoomHostViewModel.class, "com.byted.broadcast.lite");
        this.k = micRoomHostViewModel;
        micRoomHostViewModel.a(this.dataCenter);
        ak a2 = al.a();
        a2.a(ToolbarButton.INTERACTION, this.D);
        if (this.n) {
            a2.a(ToolbarButton.PK, this.B);
        }
        if (!this.o && this.m == LiveMode.AUDIO) {
            al.a().a(ToolbarButton.INTERACTION_AUDIENCE, this.C);
            al.a().b(ToolbarButton.INTERACTION_AUDIENCE.extended());
        }
        if (!this.o) {
            al.a().b(ToolbarButton.INTERACTION.extended());
        }
        E();
        n nVar = new n(this.l, this.o, this.s, this.m, this.n, getRoomContext(), this.P);
        this.f4468a = nVar;
        nVar.a((n.a) this);
        this.L = new com.bytedance.android.live.liveinteract.plantform.g.f(this.l, this.f4468a);
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_COMMON_TALK_ROOM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !this.o) {
            this.M = new CommonTalkRoomLoadUtils(this.l, this.p, this);
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().a(this.S);
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.d.a().a(this.Q);
        this.dataCenter.b("cmd_pk_state_change", this).b("cmd_multi_state_change", this).b("data_interact_debug_info", this).b("data_interact_update_room", this).a("cmd_audience_turn_off_engine", this).a("data_pk_match_state", this).b("cmd_mic_room_anchor_status", this).a("cmd_interact_audience_invite", this);
        if (com.bytedance.android.live.linkpk.c.h() != com.bytedance.android.live.linkpk.c.f4366a) {
            com.bytedance.android.live.linkpk.c.h().a("data_pk_state", this);
            com.bytedance.android.live.linkpk.c.h().a("cmd_pk_start_random", this);
        }
        kotlin.n a3 = com.bytedance.live.datacontext.DataContexts.a(new Function0() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$4M0pVKZH07WGxGHf3a9R2Y_iP-4
            public final Object invoke() {
                o H;
                H = LinkControlWidget.H();
                return H;
            }
        });
        ((o) ZeusTransformUtils.preCheckCast(a3.a(), o.class, "com.byted.broadcast.lite")).a().b(this);
        com.bytedance.live.datacontext.h.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(a3.a(), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), "ILinkInternalService");
        this.J = (Disposable) ZeusTransformUtils.preCheckCast(a3.b(), Disposable.class, "com.byted.broadcast.lite");
        enableSubWidgetManager();
        this.h = new MultiAnchorControlWidget();
        this.subWidgetManager.a(this.h);
        this.subWidgetManager.a(new PkControlWidget(this.p));
        this.subWidgetManager.a(new RtcLinkerWidget());
        a(OpenAnchorLinkUserListEvent.class);
        a(m.class);
        a(ab.class);
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ o H() {
        return new o();
    }

    private void t() {
        n nVar;
        if (!this.O || (nVar = this.f4468a) == null) {
            return;
        }
        nVar.a(this.l.getRoomId());
        this.O = false;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void a(com.bytedance.android.livesdk.message.linker.e eVar) {
        VideoTalkRoomAnchorWidget videoTalkRoomAnchorWidget = this.i;
        if (videoTalkRoomAnchorWidget != null) {
            videoTalkRoomAnchorWidget.continueAnchorLinkmic();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void a() {
        if (this.q == 2) {
            this.D.b();
        }
    }

    private void u() {
        com.bytedance.android.live.linkpk.c.h().az = "bottom_message";
        int i = this.q;
        if ((i != 0 && i != 2) || com.bytedance.android.live.linkpk.c.h().f4368c != 0) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_started, "string", "ttlive_interact_pk_started"));
            return;
        }
        if (this.q == 2 && ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService().a()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_audience_reject, "string", "ttlive_interact_pk_audience_reject"));
            return;
        }
        if (((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_draw_quit_close, "string", "ttlive_pk_draw_quit_close"));
            return;
        }
        if (((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_game_quit_close, "string", "ttlive_pk_game_quit_close"));
            return;
        }
        com.bytedance.android.live.linkpk.c.h().ay = true;
        com.bytedance.android.live.linkpk.c.h().N = 1;
        HashMap hashMap = new HashMap();
        hashMap.put("is_oncemore", "0");
        hashMap.put("connection_type", "random_pk");
        hashMap.put("request_id", com.bytedance.android.live.linkpk.c.h().i());
        com.bytedance.android.livesdk.log.h.a().a("connection_invite", hashMap, new Object[]{new com.bytedance.android.livesdk.log.model.i().a(300), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().a(this.l.getId());
    }

    public void b(String str) {
        this.f4468a.a(false, str);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void a(int i) {
        com.bytedance.android.live.linkpk.d.h().a((Boolean) true);
        b(i);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void a_(Throwable th) {
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class) && ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b() == 31011) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_inroom_video_ban_title, "string", "ttlive_inroom_video_ban_title"));
        } else {
            com.bytedance.android.live.core.utils.o.a(this.context, th, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_turn_on_error, "string", "ttlive_live_interact_turn_on_error"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void d() {
        com.bytedance.android.live.linkpk.d.h().a((Boolean) false);
        if (l.b(this.q, 2)) {
            c(2);
        }
        if (l.b(this.q, 8)) {
            c(8);
        }
        if (l.b(this.q, 32)) {
            c(32);
        }
        if (this.o) {
            return;
        }
        al.a().b(ToolbarButton.INTERACTION.extended());
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void e() {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar = this.t;
        if (aVar != null && aVar.isVisible()) {
            this.t.dismiss();
        }
        if (this.m != LiveMode.THIRD_PARTY || this.o || ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PC_ANCHOR_INTERACT_ADAPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (this.o && com.bytedance.android.live.linkpk.c.h().f4368c == 0) {
                return;
            }
            b(4);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void f() {
        c(4);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void g() {
        if (this.o || com.bytedance.android.live.linkpk.c.h().f4368c == 0) {
            return;
        }
        b(64);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void a(ca caVar) {
        if (isViewValid() && caVar != null) {
            boolean b2 = b(caVar);
            boolean c2 = c(caVar);
            int i = 8;
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(caVar)) {
                if (!l.b(this.q, 8) || this.o) {
                    return;
                }
                if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_close_hint, "string", "ttlive_live_interact_guest_close_hint"));
                } else {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_audience_close_hint, "string", "ttlive_live_interact_audience_close_hint"));
                }
                c(8);
                return;
            }
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.c(caVar)) {
                if (!l.b(this.q, 2) || this.o) {
                    return;
                }
                c(2);
                return;
            }
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.b(caVar) && l.b(this.q, 32)) {
                if (getRoomContext() != null && getRoomContext().r().c() != null) {
                    i = ((com.bytedance.android.livesdk.chatroom.o.b) ZeusTransformUtils.preCheckCast(getRoomContext().r().c(), com.bytedance.android.livesdk.chatroom.o.b.class, "com.byted.broadcast.lite")).a().a();
                }
                if (i == 13) {
                    if (!this.o && ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_ktv_close_hint, "string", "ttlive_live_interact_guest_ktv_close_hint"));
                    } else if (!this.o) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_ktv_close_hint, "string", "ttlive_live_interact_ktv_close_hint"));
                    }
                } else if (!this.o && ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_close_hint, "string", "ttlive_live_interact_guest_close_hint"));
                } else if (!this.o) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_audience_close_hint, "string", "ttlive_live_interact_audience_close_hint"));
                }
                if (!this.o || b2 || c2) {
                    c(32);
                }
                if (this.o) {
                    c(32);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void a(bt btVar) {
        List list = btVar.a.matcherList;
        if (((BattlePrecisionMatcher) ZeusTransformUtils.preCheckCast(list.get(0), BattlePrecisionMatcher.class, "com.byted.broadcast.lite")).status == BattlePrecisionMatcher.Status.StatusReady.ordinal() && ((BattlePrecisionMatcher) ZeusTransformUtils.preCheckCast(list.get(1), BattlePrecisionMatcher.class, "com.byted.broadcast.lite")).status == BattlePrecisionMatcher.Status.StatusReady.ordinal()) {
            w();
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.d.a().b();
            com.bytedance.android.live.linkpk.c.h().aM = false;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BattlePrecisionMatcher battlePrecisionMatcher = (BattlePrecisionMatcher) ZeusTransformUtils.preCheckCast(it.next(), BattlePrecisionMatcher.class, "com.byted.broadcast.lite");
                if (!TextUtils.equals(this.l.getOwner().getId(), battlePrecisionMatcher.userId)) {
                    this.f4468a.a(battlePrecisionMatcher);
                    return;
                }
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            BattlePrecisionMatcher battlePrecisionMatcher2 = (BattlePrecisionMatcher) ZeusTransformUtils.preCheckCast(it2.next(), BattlePrecisionMatcher.class, "com.byted.broadcast.lite");
            if (TextUtils.equals(this.l.getOwner().getId(), battlePrecisionMatcher2.userId) && battlePrecisionMatcher2.status == BattlePrecisionMatcher.Status.StatusRejected.ordinal()) {
                w();
                return;
            } else if (!TextUtils.equals(this.l.getOwner().getId(), battlePrecisionMatcher2.userId) && battlePrecisionMatcher2.status == BattlePrecisionMatcher.Status.StatusRejected.ordinal()) {
                w();
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_oppo_reject, "string", "ttlive_interact_pk_precision_match_oppo_reject"));
                com.bytedance.android.live.linkpk.c.h().aN = false;
                com.bytedance.android.live.linkpk.c.h().m();
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.d.a().b();
            }
        }
        if (com.bytedance.android.live.linkpk.c.h().aM || btVar.a.precisionMatchId == com.bytedance.android.live.linkpk.c.h().aU) {
            return;
        }
        if (!v()) {
            ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).replyPrecisionMatch(2, btVar.a.precisionMatchId).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$Tq4_qcF0YFKBwp7cH_OEfe8VEPA
                public final void accept(Object obj) {
                    LinkControlWidget.a((com.bytedance.android.live.network.response.d) obj);
                }
            }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
            return;
        }
        com.bytedance.android.live.linkpk.c.h().aU = btVar.a.precisionMatchId;
        com.bytedance.android.live.linkpk.c.h().aM = true;
        com.bytedance.android.live.linkpk.c.h().aN = false;
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).a(btVar);
        this.t = a2;
        a2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.d.a().a(btVar);
        w();
        this.A = ((y) ZeusTransformUtils.preCheckCast(Observable.timer(20L, TimeUnit.SECONDS).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$XJBtNVZmdlmVBi8ZMOi9VWtG-sM
            public final void accept(Object obj) {
                LinkControlWidget.a((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Long l) throws Exception {
        if (com.bytedance.android.live.linkpk.c.h().aN) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_occur_throwable, "string", "ttlive_interact_pk_precision_match_occur_throwable"));
            com.bytedance.android.live.linkpk.c.h().m();
            com.bytedance.android.live.linkpk.c.h().aN = false;
        }
    }

    private boolean v() {
        int intValue;
        return (!l.b(((Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 0) || com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().c() || com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().d() || (intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_pk_match_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue()) == 1 || intValue == 2 || intValue == 5 || this.r != 0) ? false : true;
    }

    private void w() {
        Disposable disposable = this.A;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.A.dispose();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void h() {
        if (isViewValid() && l.b(this.q, 32) && !this.o) {
            c(32);
        }
    }

    private void x() {
        try {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar = this.t;
            if (aVar == null || !aVar.isVisible()) {
                return;
            }
            this.t.dismiss();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.ILinkControlWidget
    public void a(String str) {
        VideoTalkRoomGuestWidget videoTalkRoomGuestWidget;
        MultiAnchorLinkWidget multiAnchorLinkWidget;
        LinkInRoomAudioWidget linkInRoomAudioWidget;
        LinkCrossRoomWidget linkCrossRoomWidget;
        InteractAudienceGuestWidget interactAudienceGuestWidget;
        if (this.o) {
            return;
        }
        if (TextUtils.equals(str, this.N) && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEI_DUPLICATE_REMOVE_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        if (this.f4469b % ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_SEI_LOG_FREQUENCY.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", str);
        }
        this.f4469b++;
        if (this.M != null && !this.l.isLiveTypeAudio()) {
            this.M.a(str);
        }
        if (l.b(this.q, 2) && (interactAudienceGuestWidget = this.d) != null) {
            interactAudienceGuestWidget.a(str);
            this.N = str;
        }
        if (l.b(this.q, 4) && (linkCrossRoomWidget = this.e) != null) {
            linkCrossRoomWidget.a(str);
            this.N = str;
        }
        if (l.b(this.q, 8) && (linkInRoomAudioWidget = this.f) != null) {
            linkInRoomAudioWidget.a(str);
        }
        if (l.b(this.q, 64) && (multiAnchorLinkWidget = this.g) != null) {
            multiAnchorLinkWidget.a(str);
            this.N = str;
        }
        if (l.b(this.q, 32) && (videoTalkRoomGuestWidget = this.j) != null) {
            videoTalkRoomGuestWidget.onSei(str);
            this.N = str;
        }
        if (this.L == null || !((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_OPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        this.L.a(str);
    }

    public void b(int i) {
        if (isViewValid()) {
            com.bytedance.android.live.core.b.a.e("ttlive_link", "switchMode " + i + " " + l.b(this.q, i));
            if (l.b(this.q, i)) {
                com.bytedance.android.live.core.b.a.c("ktv", "duplicate switchMode " + this.q + " target=" + i);
                return;
            }
            i(i);
            int i2 = this.q;
            if (i2 != 0) {
                if (i2 != 2) {
                    c(i2);
                } else if (i != 4 && i != 64) {
                    c(i2);
                }
            }
            if (i == 4 || i == 64) {
                this.dataCenter.a("data_interact_audience_guest_state", false);
            }
            if (i == 4 || i == 64) {
                this.dataCenter.a("data_interact_audience_video_translation", false);
            }
            if (this.o) {
                al.a().a(ToolbarButton.INTERACTION.extended());
                this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 1.0f);
                if (this.G != null) {
                    u uVar = new u(1);
                    uVar.b = false;
                    com.bytedance.android.live.linkpk.c.h().ah = false;
                    this.dataCenter.a("cmd_pk_state_change", uVar);
                } else {
                    View view = this.I;
                }
            } else if (!l.b(this.q, 2)) {
                al.a().b(ToolbarButton.INTERACTION.extended());
                j(0);
            } else {
                al.a().a(ToolbarButton.INTERACTION.extended());
                this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"), 1.0f);
            }
            this.q = l.a(this.q, i);
            this.dataCenter.a("data_link_state", Integer.valueOf(this.q));
            com.bytedance.android.live.liveinteract.plantform.g.d.a("switch", "target: " + i + " ,current:" + this.q);
            if (i == 2) {
                if (this.o) {
                    this.f4470c = (InteractAudienceAnchorWidget) ZeusTransformUtils.preCheckCast(this.p.a(0), InteractAudienceAnchorWidget.class, "com.byted.broadcast.lite");
                } else {
                    this.d = (InteractAudienceGuestWidget) ZeusTransformUtils.preCheckCast(this.p.a(1), InteractAudienceGuestWidget.class, "com.byted.broadcast.lite");
                    if (p()) {
                        this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), 1.0f);
                        HashMap hashMap = new HashMap();
                        a(this.l, hashMap);
                        com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection", hashMap, new Object[]{Room.class});
                    } else {
                        this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"), 1.0f);
                    }
                }
                ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).unloadChijiBanner();
                al.a().a(ToolbarButton.INTERACTION.extended());
            } else if (i == 4) {
                com.bytedance.android.livesdk.LiveDialogFragment hVar = this.u;
                if (hVar != null && hVar.isShowing()) {
                    this.u.dismiss();
                }
                x();
                this.F = SystemClock.elapsedRealtime();
                if (com.bytedance.android.live.linkpk.c.h().j > 0) {
                    com.bytedance.android.live.linkpk.c.h().U = this.F;
                }
                InteractAudienceAnchorWidget interactAudienceAnchorWidget = this.f4470c;
                if (interactAudienceAnchorWidget != null && interactAudienceAnchorWidget.b()) {
                    this.f4470c.a(new HandleInteractCallback() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget.6
                        @Override // com.bytedance.android.live.liveinteract.api.HandleInteractCallback
                        public void a() {
                            LinkControlWidget.this.y();
                        }

                        @Override // com.bytedance.android.live.liveinteract.api.HandleInteractCallback
                        public void a(int i3) {
                            LinkControlWidget.this.c(4);
                        }
                    });
                    this.f4470c.d();
                } else {
                    y();
                }
            } else if (i == 8) {
                LinkInRoomAudioWidget linkInRoomAudioWidget = (LinkInRoomAudioWidget) ZeusTransformUtils.preCheckCast(this.p.a(3), LinkInRoomAudioWidget.class, "com.byted.broadcast.lite");
                this.f = linkInRoomAudioWidget;
                this.C.a(linkInRoomAudioWidget);
                this.f.a(this.C);
                if (!this.o && this.f4468a.m_()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_turn_on_invite, "string", "ttlive_live_interact_guest_turn_on_invite"));
                    this.f4468a.c();
                }
                j(this.q);
                al.a().b(ToolbarButton.INTERACTION.extended());
            } else if (i == 64) {
                com.bytedance.android.livesdk.LiveDialogFragment hVar2 = this.v;
                if (hVar2 != null && hVar2.isShowing()) {
                    this.v.dismiss();
                    this.v = null;
                }
                com.bytedance.android.livesdk.widget.j jVar = this.w;
                if (jVar != null && jVar.isShowing()) {
                    this.w.dismiss();
                    this.w = null;
                }
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b();
                InteractAudienceAnchorWidget interactAudienceAnchorWidget2 = this.f4470c;
                if (interactAudienceAnchorWidget2 != null && interactAudienceAnchorWidget2.b()) {
                    this.f4470c.a(new HandleInteractCallback() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget.7
                        @Override // com.bytedance.android.live.liveinteract.api.HandleInteractCallback
                        public void a() {
                            LinkControlWidget.this.z();
                        }

                        @Override // com.bytedance.android.live.liveinteract.api.HandleInteractCallback
                        public void a(int i3) {
                            LinkControlWidget.this.c(64);
                        }
                    });
                    this.f4470c.d();
                } else {
                    z();
                }
            } else if (i == 32) {
                b("big_party", this.o);
                if (this.o) {
                    this.i = (VideoTalkRoomAnchorWidget) ZeusTransformUtils.preCheckCast(this.p.a(5), VideoTalkRoomAnchorWidget.class, "com.byted.broadcast.lite");
                    this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_video_talkroom_opened, "drawable", "ttlive_video_talkroom_opened"), ZeusTransformUtils.mapRes(R.drawable.ttlive_video_talkroom_opened, "drawable", "ttlive_video_talkroom_opened"), 1.0f);
                } else {
                    this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"), 1.0f);
                    this.j = (VideoTalkRoomGuestWidget) ZeusTransformUtils.preCheckCast(this.p.a(5), VideoTalkRoomGuestWidget.class, "com.byted.broadcast.lite");
                }
                h hVar3 = this.B;
                if (hVar3 != null) {
                    hVar3.a(0.34f);
                    this.B.a();
                }
                al.a().a(ToolbarButton.INTERACTION.extended());
            } else if (this.o) {
                al.a().a(ToolbarButton.INTERACTION.extended());
                this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 1.0f);
            } else {
                al.a().b(ToolbarButton.INTERACTION.extended());
                j(0);
            }
            this.dataCenter.a("data_link_state", Integer.valueOf(this.q));
        }
    }

    private void i(int i) {
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.ENABLE_LINK_PLUGIN_PRE_LOAD.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 1) {
            return;
        }
        if (i == 2 || i == 8 || i == 32) {
            System.currentTimeMillis();
            if (PluginType.LiveResource.isInstalled()) {
                return;
            }
            PluginType.LiveResource.checkInstall(this.context, "interact", (IHostPlugin.Callback) ZeusTransformUtils.preCheckCast(WeakReferenceWrapper.wrap(this.T), IHostPlugin.Callback.class, "com.byted.broadcast.lite"), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        this.e = (LinkCrossRoomWidget) ZeusTransformUtils.preCheckCast(this.p.a(2), LinkCrossRoomWidget.class, "com.byted.broadcast.lite");
        b(PkFeedbackDialog.f4617b, this.o);
        if (this.o) {
            al.a().a(ToolbarButton.INTERACTION.extended());
            this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_interact_close, "drawable", "ttlive_ic_live_interact_close"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_interact_close_broadcast, "drawable", "ttlive_ic_live_interact_close_broadcast"), 1.0f);
        } else if (this.d != null) {
            al.a().a(ToolbarButton.INTERACTION.extended());
        } else {
            al.a().b(ToolbarButton.INTERACTION.extended());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        this.g = (MultiAnchorLinkWidget) ZeusTransformUtils.preCheckCast(this.p.a(6), MultiAnchorLinkWidget.class, "com.byted.broadcast.lite");
        b("multi_linker", this.o);
        if (this.o) {
            this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 0.34f);
        } else {
            this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"), 0.34f);
        }
        this.B.c(2);
    }

    public void c(int i) {
        if (l.b(this.q, i)) {
            ArrayList arrayList = new ArrayList((List) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_online_changed_list", new ArrayList()), List.class, "com.byted.broadcast.lite"));
            arrayList.clear();
            this.dataCenter.a("data_online_changed_list", arrayList);
            this.q = l.c(this.q, i);
            this.dataCenter.a("data_link_state", Integer.valueOf(this.q));
            if (i == 2) {
                this.p.a((Widget) this.f4470c);
                this.f4470c = null;
                this.p.a((Widget) this.d);
                this.d = null;
                if (!this.o) {
                    al.a().b(ToolbarButton.INTERACTION.extended());
                }
                r();
                ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).reloadChijiBanner();
            } else if (i == 32) {
                this.p.a((Widget) this.i);
                this.p.a((Widget) this.j);
                this.i = null;
                this.j = null;
                if (!this.o) {
                    al.a().b(ToolbarButton.INTERACTION.extended());
                }
                h hVar = this.B;
                if (hVar != null) {
                    hVar.a(1.0f);
                }
                r();
                if (this.o && ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_INTIMATE_CHAT_USE_NEW_PANEL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_need_restore_video_interact", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.dataCenter.a("data_need_restore_video_interact", false);
                    com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.f();
                    b("auto");
                }
            } else if (i == 4) {
                if (this.o) {
                    HashMap hashMap = new HashMap();
                    com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
                    hashMap.put("event_page", "live_detail");
                    hashMap.put("room_id", String.valueOf(this.l.getId()));
                    hashMap.put("anchor_id", String.valueOf(this.l.getOwnerUserId()));
                    if (this.l.getId() == com.bytedance.android.live.linkpk.c.h().f4368c) {
                        hashMap.put("inviter_id", String.valueOf(this.l.getOwner().getId()));
                        hashMap.put("invitee_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().e));
                    } else {
                        hashMap.put("inviter_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().e));
                        hashMap.put("invitee_id", String.valueOf(this.l.getOwner().getId()));
                    }
                    hashMap.put("match_type", com.bytedance.android.live.linkpk.c.h().N == 1 ? "random" : "manual");
                    if (com.bytedance.android.live.linkpk.c.h().j > 0) {
                        hashMap.put("pk_time", String.valueOf(com.bytedance.android.live.linkpk.c.h().j));
                    }
                    hashMap.put("is_oncemore", com.bytedance.android.live.linkpk.c.h().S ? "1" : "0");
                    hashMap.put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().f4368c));
                    hashMap.put("pk_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().d));
                    if (com.bytedance.android.live.linkpk.c.h().j > 0 && com.bytedance.android.live.linkpk.c.h().N == 0) {
                        iVar.a(com.bytedance.android.live.linkpk.c.h().g);
                    }
                    hashMap.put("connection_time", String.valueOf((System.currentTimeMillis() - this.F) / 1000));
                }
                this.p.a((Widget) this.e);
                this.e = null;
                com.bytedance.android.live.linkpk.c.h().g();
                ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).reloadChijiBanner();
                r();
            } else if (i == 8) {
                this.p.a((Widget) this.f);
                this.f = null;
                if (!this.o) {
                    al.a().b(ToolbarButton.INTERACTION.extended());
                    j(0);
                } else {
                    al.a().a(ToolbarButton.INTERACTION.extended());
                }
                r();
            } else if (i == 64) {
                this.p.a((Widget) this.g);
                this.g = null;
                h(0);
                h hVar2 = this.B;
                if (hVar2 != null) {
                    hVar2.b();
                }
                r();
            }
            if (this.D != null) {
                if (l.b(this.q, 2)) {
                    this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), 1.0f);
                } else if (l.b(this.q, 32)) {
                    if (this.o) {
                        this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_video_talkroom_opened, "drawable", "ttlive_video_talkroom_opened"), ZeusTransformUtils.mapRes(R.drawable.ttlive_video_talkroom_opened, "drawable", "ttlive_video_talkroom_opened"), 1.0f);
                    } else {
                        this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 1.0f);
                    }
                } else {
                    this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 1.0f);
                }
            }
            if (i != 2 && this.o && ((IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite")).isMicRoom(this.l)) {
                com.bytedance.android.live.linkpk.d.h().g = true;
                this.f4468a.a(true, "");
            }
        }
    }

    private void j(int i) {
        if (this.o || this.m != LiveMode.AUDIO) {
            return;
        }
        if (l.b(i, 8)) {
            al.a().a(ToolbarButton.INTERACTION_AUDIENCE.extended());
        } else if (i == 0) {
            al.a().b(ToolbarButton.INTERACTION_AUDIENCE.extended());
        }
    }

    private void a(u uVar) {
        if (uVar.a == 4) {
            b(4);
            return;
        }
        if (uVar.a == 5) {
            this.B.l();
            return;
        }
        if (uVar.a == 1) {
            this.B.m();
            if (!this.o || this.H == null) {
                return;
            }
            View view = this.G;
            if (view != null) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = this.H;
                if (parent == viewGroup) {
                    viewGroup.removeView(this.G);
                    this.G = null;
                    this.B.b();
                }
            }
            A();
            return;
        }
        if (uVar.a == 0) {
            View view2 = this.G;
            if (view2 != null) {
                ViewParent parent2 = view2.getParent();
                ViewGroup viewGroup2 = this.H;
                if (parent2 == viewGroup2) {
                    viewGroup2.removeView(this.G);
                    this.G = null;
                    return;
                }
                return;
            }
            return;
        }
        if (uVar.a == 3 && this.o) {
            if (ZeusTransformUtils.instanceOf(uVar.b, ViewGroup.class)) {
                this.G = (View) ZeusTransformUtils.preCheckCast(uVar.b, View.class, "com.byted.broadcast.lite");
                a((View) ZeusTransformUtils.preCheckCast(uVar.b, View.class, "com.byted.broadcast.lite"));
                this.G.post(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$ry4Rc6wtNUmYaks8_96zY8L3zHI
                    @Override // java.lang.Runnable
                    public final void run() {
                        LinkControlWidget.this.G();
                    }
                });
            }
            A();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        this.B.b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_pk_close_broadcast, "drawable", "ttlive_ic_live_pk_close_broadcast"));
    }

    private void a(af afVar) {
        if (this.o) {
            if (afVar.c == 1) {
                com.bytedance.android.live.linkpk.c.h().aj = false;
                View view = this.I;
                if (view != null) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = this.H;
                    if (parent == viewGroup) {
                        viewGroup.removeView(this.I);
                        this.I = null;
                        return;
                    }
                    return;
                }
                return;
            }
            if (afVar.c == 2) {
                if (this.H == null) {
                    return;
                }
                if (ZeusTransformUtils.instanceOf(afVar.h, Boolean.class) && ((Boolean) ZeusTransformUtils.preCheckCast(afVar.h, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    return;
                }
                com.bytedance.android.live.linkpk.c.h().aj = false;
                View view2 = this.I;
                if (view2 != null) {
                    ViewParent parent2 = view2.getParent();
                    ViewGroup viewGroup2 = this.H;
                    if (parent2 == viewGroup2) {
                        viewGroup2.removeView(this.I);
                        this.I = null;
                        this.B.b();
                    }
                }
                A();
                return;
            }
            if (afVar.c == 3 && ZeusTransformUtils.instanceOf(afVar.h, ViewGroup.class)) {
                com.bytedance.android.live.linkpk.c.h().aj = true;
                this.I = (View) ZeusTransformUtils.preCheckCast(afVar.h, View.class, "com.byted.broadcast.lite");
                a((View) ZeusTransformUtils.preCheckCast(afVar.h, View.class, "com.byted.broadcast.lite"), afVar.g);
                this.I.post(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$goYmIz9xoZEq1MejBKxZlAMm_Xw
                    @Override // java.lang.Runnable
                    public final void run() {
                        LinkControlWidget.this.F();
                    }
                });
                A();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        this.B.b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_anchor_link_close_broadcast, "drawable", "ttlive_ic_live_anchor_link_close_broadcast"));
    }

    private void a(View view, FrameLayout.LayoutParams layoutParams) {
        view.setLayoutParams(layoutParams);
        this.H.addView(view, 0);
    }

    private void a(View view) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).linkCrossRoomWidget().a(), ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).linkCrossRoomWidget().b());
        if (com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            layoutParams.topMargin = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).linkCrossRoomWidget().c() + an.c();
        } else {
            layoutParams.topMargin = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).linkCrossRoomWidget().c();
            if (com.bytedance.android.live.liveinteract.api.c.g.a()) {
                layoutParams.topMargin += an.c();
            }
        }
        layoutParams.leftMargin = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).linkCrossRoomWidget().a();
        view.setLayoutParams(layoutParams);
        this.H.addView(view, 0);
    }

    private void a(c.f fVar) {
        if (this.o) {
            al.a().a(ToolbarButton.INTERACTION.extended());
            if (E()) {
                al.a().b(ToolbarButton.INTERACTION.extended());
            }
            this.B.g();
            if (com.bytedance.android.live.linkpk.c.h().f4367b) {
                if (fVar != c.f.DISABLED) {
                    this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 0.34f);
                    this.E.a(0.34f);
                    this.B.b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_pk_close_broadcast, "drawable", "ttlive_ic_live_pk_close_broadcast"));
                    return;
                } else {
                    this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_interact_close, "drawable", "ttlive_ic_live_interact_close"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_interact_close_broadcast, "drawable", "ttlive_ic_live_interact_close_broadcast"), 1.0f);
                    this.B.b(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_pk, "drawable", "ttlive_selector_action_btn_pk"));
                    return;
                }
            }
            A();
        }
    }

    private void A() {
        if (l.b(this.q, 2)) {
            this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), 1.0f);
            return;
        }
        if (this.G == null && this.I == null) {
            this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 1.0f);
            if (E()) {
                this.E.a(1.0f);
                return;
            }
            return;
        }
        this.D.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 0.34f);
        if (E()) {
            this.E.a(0.34f);
        }
    }

    public boolean intercept(Runnable runnable, boolean z) {
        LinkInRoomAudioWidget linkInRoomAudioWidget;
        InteractAudienceGuestWidget interactAudienceGuestWidget;
        VideoTalkRoomGuestWidget videoTalkRoomGuestWidget;
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        boolean z2 = this.o;
        if (!z2 && (videoTalkRoomGuestWidget = this.j) != null) {
            return videoTalkRoomGuestWidget.interceptCloseRoom(runnable2, z);
        }
        if (!z2 && (interactAudienceGuestWidget = this.d) != null) {
            return interactAudienceGuestWidget.a(runnable2, z);
        }
        if (!z2 && (linkInRoomAudioWidget = this.f) != null) {
            return linkInRoomAudioWidget.a(runnable2, z);
        }
        VideoTalkRoomGuestWidget videoTalkRoomGuestWidget2 = this.j;
        if (videoTalkRoomGuestWidget2 != null) {
            return videoTalkRoomGuestWidget2.interceptCloseRoom(runnable2, z);
        }
        return false;
    }

    public void onDestroy() {
        if (this.o) {
            HashMap hashMap = new HashMap();
            if (l.b(this.q, 2)) {
                hashMap.put("anchor_action_type", "open");
            } else {
                hashMap.put("anchor_action_type", ILivePushWrapper.ClickTypeWrapper.CLOSE);
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_button_anchor", hashMap, new Object[]{Room.class});
        }
        r();
        com.bytedance.android.live.liveinteract.plantform.g.f fVar = this.L;
        if (fVar != null) {
            fVar.a();
        }
        this.dataCenter.a(this);
        if (com.bytedance.android.live.linkpk.c.h() != com.bytedance.android.live.linkpk.c.f4366a) {
            com.bytedance.android.live.linkpk.c.h().a(this);
        }
        if (!this.o && this.m == LiveMode.AUDIO) {
            al.e().b(ToolbarButton.INTERACTION_AUDIENCE, this.C);
        }
        this.p = null;
        this.f4468a.detachView();
        x();
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b(this.S);
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.d.a().b(this.Q);
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b();
        Disposable disposable = this.J;
        if (disposable != null && !disposable.isDisposed()) {
            this.J.dispose();
        }
        CompositeDisposable compositeDisposable = this.K;
        if (compositeDisposable != null && !compositeDisposable.isDisposed()) {
            this.K.dispose();
            this.K = null;
        }
        com.bytedance.android.livesdk.ao.b.go.setValue(0L);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void i() {
        if (isViewValid()) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar = this.t;
            if ((aVar == null || !aVar.isVisible()) && B()) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).a();
                this.t = a2;
                a2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void b(Throwable th) {
        if (isViewValid()) {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
                int b2 = ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b();
                if (b2 == 31012) {
                    final WeakReference weakReference = new WeakReference((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getLatestBanRecord(14L).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$SXTF_hoOPtB1nE_1Ay1g64qEmkI
                        public final void accept(Object obj) {
                            LinkControlWidget.a(weakReference, (com.bytedance.android.live.network.response.d) obj);
                        }
                    }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$wquC9YnfdfRh7BPk_PSyqSKVqRs
                        public final void accept(Object obj) {
                            LinkControlWidget.c((Throwable) obj);
                        }
                    });
                    return;
                } else if (b2 == 32001 || b2 == 32002 || b2 == 32003) {
                    i();
                    return;
                }
            }
            com.bytedance.android.live.core.utils.o.a(this.context, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(WeakReference weakReference, com.bytedance.android.live.network.response.d dVar) throws Exception {
        LinkBannedUtil.f4580a.a((Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite"), dVar, ZeusTransformUtils.mapRes(R.string.ttlive_pk_ban_title, "string", "ttlive_pk_ban_title"), ZeusTransformUtils.mapRes(R.string.ttlive_pk_ban_time_left_content, "string", "ttlive_pk_ban_time_left_content"), PkFeedbackDialog.f4617b);
    }

    private boolean B() {
        if (Build.VERSION.SDK_INT >= 21) {
            return true;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_system_not_supported, "string", "ttlive_live_interact_system_not_supported"));
        return false;
    }

    private boolean C() {
        com.bytedance.android.livesdk.chatroom.event.e eVar = (com.bytedance.android.livesdk.chatroom.event.e) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_broadcast_pause_state"), com.bytedance.android.livesdk.chatroom.event.e.class, "com.byted.broadcast.lite");
        return eVar != null && (eVar.a() == 1 || eVar.a() == 2);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.h.a
    public void j() {
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(h.e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        hashMap.put("current_mode", String.valueOf(this.q));
        if (fVar != null) {
            hashMap.put("pk_state", fVar.toString());
        }
        com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", hashMap);
        View view = this.G;
        if (view != null && view.getParent() == this.H) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b();
            u uVar = new u(1);
            uVar.b = false;
            com.bytedance.android.live.linkpk.c.h().ah = false;
            this.dataCenter.a("cmd_pk_state_change", uVar);
            return;
        }
        View view2 = this.I;
        if (view2 != null && view2.getParent() == this.H) {
            if (com.bytedance.android.live.liveinteract.multianchor.manager.a.a().c()) {
                this.w = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(4).b(false).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_cancel_random_match_message, "string", "ttlive_interact_anchor_link_cancel_random_match_message"), Integer.valueOf(this.B.j()))).a(0, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_cancel_random_match_wait, "string", "ttlive_interact_anchor_link_cancel_random_match_wait")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$5cm5LDvJ_R1QS8Ty19zLxC0WKCQ
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        LinkControlWidget.d(dialogInterface, i);
                    }
                }).a(1, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_cancel_random_match_quit, "string", "ttlive_interact_anchor_link_cancel_random_match_quit")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$4DCb1v_0PoxmbZ6HMjyvI-c0B1A
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        LinkControlWidget.this.c(dialogInterface, i);
                    }
                }).b();
                return;
            } else {
                new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(4).b(false).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_finish_random_match_message, "string", "ttlive_interact_anchor_link_finish_random_match_message"))).a(0, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_cancel_random_match_wait, "string", "ttlive_interact_anchor_link_cancel_random_match_wait")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$s9FuB5mYiyd0c0BiJpHJLZnhjKI
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        LinkControlWidget.b(dialogInterface, i);
                    }
                }).a(1, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_cancel_random_match_finish, "string", "ttlive_interact_anchor_link_cancel_random_match_finish")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$WJ10ve4cRDJZ6DSGNH3XbGF3cOk
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        LinkControlWidget.this.a(dialogInterface, i);
                    }
                }).b();
                return;
            }
        }
        if (Build.VERSION.SDK_INT < 17) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_system_not_supported, "string", "ttlive_live_interact_system_not_supported"));
            return;
        }
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            au.a((String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_DISABLE_TOAST.getValue(), String.class, "com.byted.broadcast.lite"));
            return;
        }
        Room room = this.l;
        if (room != null && room.getMosaicStatus() == 1) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_please_ensure_correction, "string", "ttlive_live_please_ensure_correction"));
            return;
        }
        if (((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_draw_quit_close, "string", "ttlive_pk_draw_quit_close"));
            return;
        }
        if (((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_game_quit_close, "string", "ttlive_pk_game_quit_close"));
            return;
        }
        if (h.aK) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_invite_another_waiting, "string", "ttlive_pk_invite_another_waiting"));
            return;
        }
        if (((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).inOperationalPlayInviting()) {
            if (((Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_operational_play_invite_count_down", 0), Integer.class, "com.byted.broadcast.lite")).intValue() > 0) {
                ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).showOperationalPlayInviteDialog(((Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_operational_play_invite_count_down", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 2);
                return;
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_operational_play_no_support_in_inviting, "string", "ttlive_interact_pk_operational_play_no_support_in_inviting"));
                return;
            }
        }
        int i = this.q;
        if (i == 0) {
            D();
            return;
        }
        if (l.b(i, 64)) {
            if (h.O == 1) {
                AnchorLinkRandomFinishDialog anchorLinkRandomFinishDialog = new AnchorLinkRandomFinishDialog();
                anchorLinkRandomFinishDialog.a(this.dataCenter);
                anchorLinkRandomFinishDialog.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "AnchorLinkRandomFinishDialog");
                return;
            }
            this.g.b();
            return;
        }
        if (l.b(this.q, 4)) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("room_status", "2pk");
            hashMap2.put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().f4368c));
            hashMap2.put("anchor_cnt", "2");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_interact_icon_click", hashMap2, new Object[]{this.l});
            if (fVar != c.f.DISABLED) {
                LinkCrossRoomWidget linkCrossRoomWidget = this.e;
                if (linkCrossRoomWidget != null) {
                    linkCrossRoomWidget.f();
                    return;
                }
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_reject_while_interact, "string", "ttlive_pk_reject_while_interact"));
            return;
        }
        if (l.b(this.q, 16)) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_cannot_interact_while_pking, "string", "ttlive_live_interact_cannot_interact_while_pking"));
            return;
        }
        if (l.b(this.q, 32)) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_start_pk_in_video_talk, "string", "ttlive_start_pk_in_video_talk"));
            return;
        }
        if (l.b(this.q, 2)) {
            if (((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService().a()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_audience_reject, "string", "ttlive_interact_pk_audience_reject"));
                return;
            } else {
                D();
                return;
            }
        }
        if (l.b(this.q, 8)) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_start_pk_in_audio_interact, "string", "ttlive_start_pk_in_audio_interact"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        com.bytedance.android.live.linkpk.c.h().ai = false;
        com.bytedance.android.live.liveinteract.multianchor.manager.a.a().b();
        af afVar = new af();
        afVar.c = 2;
        afVar.h = false;
        this.dataCenter.a("cmd_multi_state_change", afVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        com.bytedance.android.live.linkpk.c.h().ai = false;
        com.bytedance.android.live.liveinteract.multianchor.manager.a.a().b();
        af afVar = new af();
        afVar.c = 2;
        afVar.h = false;
        this.dataCenter.a("cmd_multi_state_change", afVar);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.h.a
    public void d(int i) {
        com.bytedance.android.livesdk.widget.j jVar = this.w;
        if (jVar == null || !jVar.isShowing()) {
            return;
        }
        this.w.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_cancel_random_match_message, "string", "ttlive_interact_anchor_link_cancel_random_match_message"), Integer.valueOf(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void D() {
        Disposable disposable;
        HashMap hashMap = new HashMap();
        if (com.bytedance.android.live.liveinteract.plantform.a.i.f.a() != null) {
            hashMap.put("anchor_connect_status", String.valueOf(com.bytedance.android.live.liveinteract.plantform.a.i.f.a().f().o()));
        }
        hashMap.put("room_status", ILivePushWrapper.ClickTypeWrapper.LIVE);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_interact_icon_click", hashMap, new Object[]{this.l});
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        h.ah = false;
        if (h.aM) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a d = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).d();
            this.t = d;
            d.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
            return;
        }
        if (h.aN) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_waiting_connect, "string", "ttlive_interact_pk_precision_match_waiting_connect"));
            return;
        }
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().d()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_random_toast_flash_random_in_progress, "string", "ttlive_pk_random_toast_flash_random_in_progress"), 1);
            return;
        }
        if ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().c() || h.am != null) && h.N != 2) {
            if (h.N == 0) {
                if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.i.b()) {
                    PkCancelMatchDialogV2 pkCancelMatchDialogV2 = new PkCancelMatchDialogV2();
                    pkCancelMatchDialogV2.a(this.dataCenter);
                    pkCancelMatchDialogV2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "PkCancelMatchDialogV2");
                    this.u = pkCancelMatchDialogV2;
                    return;
                }
                PkCancelMatchDialog pkCancelMatchDialog = new PkCancelMatchDialog();
                pkCancelMatchDialog.a(this.dataCenter);
                pkCancelMatchDialog.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "PkCancelMatchDialog");
                this.u = pkCancelMatchDialog;
                return;
            }
            this.u = this.B.h();
            return;
        }
        if (com.bytedance.android.live.liveinteract.multianchor.manager.a.a().c()) {
            this.v = this.B.i();
            return;
        }
        if (this.B.k() != 0) {
            this.h.b();
            return;
        }
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().c() || ((disposable = this.z) != null && !disposable.isDisposed())) {
            if (com.bytedance.android.live.linkpk.c.h().N != 2) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).a();
                this.t = a2;
                a2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
                return;
            } else {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a a3 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).a(this.x);
                this.t = a3;
                a3.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
                return;
            }
        }
        if (this.l.isLiveTypeAudio()) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_icon_click", new Object[]{this.l});
        }
        com.bytedance.android.live.liveinteract.pk.c.b.a.b();
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_CHECKPERMISSION_BACK.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            i();
        } else {
            this.f4468a.a(1);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget.a
    public void e(int i) {
        if (i == 0) {
            this.q = 0;
            if (this.dataCenter != null) {
                this.dataCenter.a("data_link_state", Integer.valueOf(this.q));
            }
            this.B.b(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_pk, "drawable", "ttlive_selector_action_btn_pk"));
            return;
        }
        if (l.b(this.q, i)) {
            return;
        }
        b(i);
        this.B.b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_pk_close_broadcast, "drawable", "ttlive_ic_live_pk_close_broadcast"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior.a, com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget.a, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public int k() {
        return this.q;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.a
    public void a(String str, boolean z) {
        this.dataCenter.a(str, Boolean.valueOf(z));
        if (l.b(this.q, 32)) {
            if (TextUtils.equals(str, "data_big_party_support_send_gift_to_linker")) {
                ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).setAllowSendToGuest(z);
            }
            if (TextUtils.equals(str, "data_video_talk_apply_need_verify")) {
                com.bytedance.android.livesdk.ak.a.a().a(new VideoTalkApplyVerifyModeChangeEvent(z));
                return;
            }
            return;
        }
        if (l.b(this.q, 2)) {
            if (TextUtils.equals(str, "data_intimate_chat_support_send_gift_to_linker")) {
                ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).setAllowSendToGuest(z);
            }
        } else if (l.b(this.q, 8)) {
            if (TextUtils.equals(str, "data_audio_chat_support_send_gift_to_linker")) {
                ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).setAllowSendToGuest(z);
            }
            if (TextUtils.equals(str, "data_voice_talk_apply_need_verify")) {
                com.bytedance.android.livesdk.ak.a.a().a(new VoiceTalkApplyVerifyModeChangeEvent(z));
            }
        }
    }

    public boolean f(int i) {
        return l.b(this.q, i);
    }

    @Nullable
    public LiveWidget g(int i) {
        if (i == 2) {
            if (this.o) {
                return this.f4470c;
            }
            return this.d;
        }
        if (i == 4) {
            return this.e;
        }
        if (i == 8) {
            return this.f;
        }
        if (i != 64) {
            return null;
        }
        return this.g;
    }

    public com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a l() {
        return this.t;
    }

    public void h(int i) {
        h hVar = this.B;
        if (hVar == null) {
            return;
        }
        hVar.c(i);
        this.r = i;
    }

    public void m() {
        LinkCrossRoomWidget linkCrossRoomWidget = this.e;
        if (linkCrossRoomWidget == null || !this.o) {
            return;
        }
        linkCrossRoomWidget.e();
    }

    public com.bytedance.android.livesdk.LiveDialogFragment n() {
        return this.u;
    }

    public void o() {
        a(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior.a
    public void a(boolean z) {
        int i;
        if (C()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_broadcast_paused_enable_toast, "string", "ttlive_interact_pk_broadcast_paused_enable_toast"));
            return;
        }
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        View view = this.G;
        if (view != null && view.getParent() == this.H) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_cannot_interact_while_pking, "string", "ttlive_live_interact_cannot_interact_while_pking"));
            return;
        }
        View view2 = this.I;
        if (view2 != null && view2.getParent() == this.H) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_in_progress, "string", "ttlive_live_interact_in_progress"));
            return;
        }
        if (Build.VERSION.SDK_INT < 17) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_system_not_supported, "string", "ttlive_live_interact_system_not_supported"));
            return;
        }
        if (!AppConstants.IS_I18N && this.m == LiveMode.VIDEO && !((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENABLE_LIVE_INTERACT.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            au.a(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_off_toast, "string", "ttlive_live_interact_off_toast")));
            return;
        }
        Room room = this.l;
        if (room != null && room.getMosaicStatus() == 1) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_please_ensure_correction, "string", "ttlive_live_please_ensure_correction"));
            return;
        }
        if (((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_draw_quit_close, "string", "ttlive_pk_draw_quit_close"));
            return;
        }
        if (com.bytedance.android.live.linkpk.c.h().f4368c != 0 || l.b(this.q, 4)) {
            if (z) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_reject_audio_interact_when_pk, "string", "ttlive_interact_reject_audio_interact_when_pk"));
                return;
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_reject_when_pk_waiting, "string", "ttlive_interact_reject_when_pk_waiting"));
                return;
            }
        }
        if (p() && (i = this.q) != 0 && i != 2) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_microom_reject, "string", "ttlive_interact_microom_reject"));
            return;
        }
        if (this.o && ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_game_quit_close, "string", "ttlive_interact_game_quit_close"));
            return;
        }
        if (this.m == LiveMode.AUDIO) {
            int i2 = this.q;
            if (i2 == 0) {
                g_();
                return;
            } else if (l.b(i2, 4)) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_cannot_interact_while_pking, "string", "ttlive_live_interact_cannot_interact_while_pking"));
                return;
            } else {
                this.f.i_();
                return;
            }
        }
        int i3 = this.q;
        if (i3 == 0) {
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().c()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_cannot_interact_while_pking, "string", "ttlive_live_interact_cannot_interact_while_pking"));
                return;
            }
            if (this.o) {
                com.bytedance.android.livesdk.log.h.a().a("connection_icon_click", new Object[]{this.l});
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a c2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).c();
                this.t = c2;
                c2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
                Disposable disposable = this.z;
                if (disposable != null) {
                    disposable.dispose();
                    return;
                }
                return;
            }
            return;
        }
        if (l.b(i3, 64)) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_in_progress, "string", "ttlive_live_interact_in_progress"));
            return;
        }
        if (l.b(this.q, 16)) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_cannot_pk_while_interacting, "string", "ttlive_live_interact_cannot_pk_while_interacting"));
            return;
        }
        if (l.b(this.q, 4)) {
            if (this.o) {
                if (fVar != c.f.DISABLED) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_interact_reject, "string", "ttlive_pk_interact_reject"));
                    return;
                }
                LinkCrossRoomWidget linkCrossRoomWidget = this.e;
                if (linkCrossRoomWidget != null) {
                    linkCrossRoomWidget.f();
                    return;
                }
                return;
            }
            if (l.b(this.q, 2)) {
                HashMap hashMap = new HashMap();
                hashMap.put("action_type", "click");
                hashMap.put("is_carousel_room_host", p() ? "1" : "0");
                hashMap.put("request_page", com.bytedance.android.live.linkpk.d.h().r);
                com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection", hashMap, new Object[]{Room.class, s.class});
                InteractAudienceGuestWidget interactAudienceGuestWidget = this.d;
                if (interactAudienceGuestWidget != null) {
                    interactAudienceGuestWidget.a(false);
                    return;
                }
                return;
            }
            return;
        }
        if (l.b(this.q, 2)) {
            if (this.o) {
                if (((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isMatching()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_cannot_interact_while_pking, "string", "ttlive_live_interact_cannot_interact_while_pking"));
                    return;
                }
                if (TextUtils.isEmpty((String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_interact_number_dot_show"), String.class, "com.byted.broadcast.lite"))) {
                    this.t = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).c();
                } else {
                    this.t = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).b();
                }
                this.t.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
                return;
            }
            if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a b2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).b();
                this.t = b2;
                b2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
                return;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("action_type", "click");
            hashMap2.put("request_page", com.bytedance.android.live.linkpk.d.h().r);
            a(this.l, hashMap2);
            com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection", hashMap2, new Object[]{Room.class, s.class});
            InteractAudienceGuestWidget interactAudienceGuestWidget2 = this.d;
            if (interactAudienceGuestWidget2 != null) {
                interactAudienceGuestWidget2.a(true);
                return;
            }
            return;
        }
        if (l.b(this.q, 32)) {
            if (this.o) {
                if (com.bytedance.android.live.liveinteract.plantform.a.m.a.a() != null) {
                    com.bytedance.android.live.liveinteract.plantform.a.m.a.a().showInviteAndPermitDialog(0, "bottom", -1);
                }
            } else {
                if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
                    if (com.bytedance.android.live.liveinteract.plantform.a.l.a.a() != null) {
                        com.bytedance.android.live.liveinteract.plantform.a.l.a.a().showInviteAndPermitDialog(0, "bottom", -1);
                        return;
                    }
                    return;
                }
                this.j.onInteractIconClick();
            }
        }
    }

    public boolean p() {
        MicRoomHostViewModel micRoomHostViewModel = this.k;
        return (micRoomHostViewModel == null || micRoomHostViewModel.a() == null || !((IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite")).isMicRoom(this.l) || !((Boolean) ZeusTransformUtils.preCheckCast(this.k.a().getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || this.o) ? false : true;
    }

    public boolean c(String str) {
        return this.k != null && ((IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite")).isMicRoom(this.l) && this.k.a(str);
    }

    public com.bytedance.android.livesdk.LiveDialogFragment q() {
        return this.v;
    }

    public static void b(String str, boolean z) {
        a(str, z, false);
    }

    public static void a(String str, boolean z, boolean z2) {
        HashMap hashMap = new HashMap();
        hashMap.put("mode", str);
        String str2 = "1";
        hashMap.put("stream_mix_on_client", z2 ? "1" : "0");
        if (!z && ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() != 2) {
            str2 = "0";
        }
        hashMap.put("is_in", str2);
        if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) != null) {
            ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStart("link_mic", hashMap);
        }
    }

    public static void r() {
        if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) == null) {
            return;
        }
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStop("link_mic");
    }

    private <T> void a(Class<T> cls) {
        this.K.add(com.bytedance.android.livesdk.ak.a.a().a(cls).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkControlWidget$2P-ydrDm9YripXJZBtS5TbtLWF0
            public final void accept(Object obj) {
                LinkControlWidget.this.a(obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(Object obj) {
        this.t = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).e();
        b.AbstractC0119b a2 = ZeusTransformUtils.instanceOf(obj, OpenAnchorLinkUserListEvent.class) ? com.bytedance.android.live.liveinteract.multianchor.d.d.a(this.t, this.dataCenter, true) : null;
        if (ZeusTransformUtils.instanceOf(obj, m.class)) {
            com.bytedance.android.live.liveinteract.pk.c.b.a.b();
            a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.i.a(this.t, this.dataCenter);
        }
        if (ZeusTransformUtils.instanceOf(obj, ab.class)) {
            com.bytedance.android.live.linkpk.c.h().N = 2;
            com.bytedance.android.live.linkpk.c.h().j = 300;
            b.AbstractC0119b a3 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.c.a(this.t, this.dataCenter, true);
            com.bytedance.android.livesdk.log.h.a().a("connection_invite", new Object[]{new com.bytedance.android.livesdk.log.model.i().a(false), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
            a2 = a3;
        }
        if (a2 != null) {
            this.t.b(a2);
            this.t.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
        }
    }

    private boolean E() {
        return this.o && this.l.isLiveTypeAudio();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_interact_debug_info, "layout", "ttlive_view_interact_debug_info");
    }

    private void a(Room room, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService == null || !iMicRoomService.isMicRoom(this.l)) {
            return;
        }
        map2.put("is_carousel_room_host", p() ? "1" : "0");
        if (this.l.officialChannelInfo != null) {
            map2.put("carousel_room_id", String.valueOf(this.l.officialChannelInfo.backupRoomId));
            if (this.l.officialChannelInfo.channelUser != null) {
                map2.put("channel_uid", this.l.officialChannelInfo.channelUser.getId());
            }
        }
    }
}
