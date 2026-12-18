package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.b.b.a_.a;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.PkFeedbackApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.b;
import com.bytedance.android.live.liveinteract.pk.PkControlWidget;
import com.bytedance.android.live.liveinteract.plantform.a.k;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameMonitorService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.g_.e;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.cd;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BanUser;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LinkCrossRoomVideoPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class o extends n<a> implements Observer<d>, g {

    /* renamed from: a, reason: collision with root package name */
    private Room f5087a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5088b;
    private com.bytedance.ies.sdk.widgets.a e;
    private c f;
    private Disposable g;
    private boolean h;
    private boolean i;
    private boolean j;
    private com.bytedance.android.live.liveinteract.plantform.d.d k;
    private b l;
    private e m;
    private CompositeDisposable n;
    private long o;
    private boolean p;
    private f q;

    /* compiled from: LinkCrossRoomVideoPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends j {
        void a();

        void a(long j, long j2);

        void a(br brVar);

        void a(BanUser banUser);

        void a(boolean z);

        void b(String str);

        void b(boolean z);

        ViewGroup c(boolean z);

        void c();

        void c(String str);

        void d();

        void d(String str);

        void h_();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(com.bytedance.android.live.network.response.d dVar) throws Exception {
    }

    public /* synthetic */ void a(j jVar) {
        a((a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(d dVar) {
        a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public void a(d dVar) {
        if (dVar == null || dVar.b() == null) {
            return;
        }
        if ("cmd_stop_interact".equals(dVar.a())) {
            if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                if (getViewInterface() != null) {
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c("rtc_error");
                    return;
                }
                return;
            } else {
                if (this.f5088b) {
                    a("finish_pk");
                    return;
                }
                return;
            }
        }
        if ("data_interact_anchor_param_change".equals(dVar.a())) {
            if (this.f.bf) {
                if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() == null || com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i() == null) {
                    return;
                }
                com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i().c((String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite"));
                return;
            }
            com.bytedance.android.live.liveinteract.plantform.d.d dVar2 = this.k;
            if (dVar2 != null) {
                dVar2.c((String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public o(com.bytedance.ies.sdk.widgets.a aVar, e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        this.n = new CompositeDisposable();
        this.o = 0L;
        this.p = false;
        this.q = new f() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.1
            public void onStartSuccess() {
                super.onStartSuccess();
                o.this.d();
            }

            public void onPushStreamQuality(long j, long j2) {
                super.onPushStreamQuality(j, j2);
                o.this.a(j, j2);
            }

            public void onEndSuccess() {
                super.onEndSuccess();
                o.this.j();
            }

            public void onUserJoined(String str) {
                super.onUserJoined(str);
                o.this.d(str);
            }

            public void onUserLeaved(String str, long j) {
                super.onUserLeaved(str, j);
                o.this.b(str);
            }

            public void onFirstRemoteVideoFrame(String str, SurfaceView surfaceView, int i, int i2) {
                super.onFirstRemoteVideoFrame(str, surfaceView, i, i2);
            }

            public void onFirstRemoteVideoFrameRender(String str, SurfaceView surfaceView, int i, int i2) {
                super.onFirstRemoteVideoFrameRender(str, surfaceView, i, i2);
                o.this.a(str, surfaceView);
            }

            public void onTalkStateUpdated(String[] strArr, boolean[] zArr, int[] iArr) {
                super.onTalkStateUpdated(strArr, zArr, iArr);
                o.this.a(strArr, zArr);
            }

            public void onStartFailed(long j, Exception exc) {
                super.onStartFailed(j, exc);
                o.this.a((int) j, exc.getMessage());
            }

            public void onEndFailed(long j, Exception exc) {
                super.onEndFailed(j, exc);
                o.this.b((int) j, exc.getMessage());
            }

            public void onError(long j, Exception exc) {
                super.onError(j, exc);
                o.this.a(exc.getMessage(), j);
            }

            public void updateConfig(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
                super.updateConfig(bVar);
                a.l lVar = o.this.k() ? a.l.e : a.l.d;
                o.this.l = new b(lVar);
                bVar.i("#1F212C").h(o.this.f5087a.getStreamUrl().getRtmpPushUrl());
                bVar.a(o.this.l).a(a.e.a).a(lVar).a(a.d.a).a(300).d(2).a(a.h.b);
                if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ANCHOR_SEI_UPDATE_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    bVar.a(true).b(1000);
                }
                if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_CONTROL_CLIENT_MIX_STREAM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    bVar.d(false);
                    bVar.a(booleanValue ? a.g.c : a.g.b);
                }
                o.this.l.a((com.ss.avframework.livestreamv2.c_.b_.e_.a) bVar);
                o.this.f.aF = bVar.q() == a.g.c;
            }
        };
        this.e = aVar;
        this.m = eVar2;
        this.f5087a = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.f5088b = ((Boolean) ZeusTransformUtils.preCheckCast(this.e.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public void a(a aVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        c h = c.h();
        this.f = h;
        h.a("data_pk_state", c.f.DISABLED).a("data_pk_team_task_state", c.h.DISABLED).b("cmd_stop_interact", this);
        if (this.d != null) {
            this.d.a(MessageType.LINK_MIC.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_SIGNAL.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), this);
            this.d.a(MessageType.LINKER.getIntType(), this);
        }
        if (this.f5088b) {
            this.e.a("cmd_link_cross_room_before_start_pk", "");
            if (!this.f.bf) {
                k a2 = k.a.a();
                if (a2 != null && a2.a() != null && a2.a().h()) {
                    c.h().bo = true;
                    com.bytedance.android.live.liveinteract.plantform.d.d a3 = a2.a();
                    this.k = a3;
                    a3.a(a.e.a);
                    this.k.a(this.q);
                    d();
                    this.l = new b(a.l.e);
                    com.ss.avframework.livestreamv2.c_.b_.e_.a i = this.k.i();
                    i.d(2);
                    this.l.a(i);
                    this.k.a(this.l);
                    Map a4 = this.k.a();
                    Iterator it = a4.keySet().iterator();
                    while (it.hasNext()) {
                        String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                        if (!TextUtils.equals(str, this.f.o)) {
                            d(str);
                            if (ZeusTransformUtils.instanceOf(a4.get(str), SurfaceView.class)) {
                                a(str, (SurfaceView) ZeusTransformUtils.preCheckCast(a4.get(str), SurfaceView.class, "com.byted.broadcast.lite"));
                            }
                        }
                    }
                } else {
                    n_();
                }
            }
            com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
            if (aVar2 != null) {
                aVar2.b("data_interact_anchor_param_change", this);
            }
        }
    }

    public void detachView() {
        com.bytedance.android.live.liveinteract.plantform.d.d dVar;
        if (this.f5088b && (dVar = this.k) != null) {
            dVar.b(this.q);
        }
        u uVar = new u(3);
        if (this.f5088b && this.f.N == 1 && this.f.j > 0) {
            boolean z = ((long) (this.f.j * 1000)) + this.f.m > System.currentTimeMillis();
            if (this.f.Y) {
                if (this.f.ag && getViewInterface() != null) {
                    uVar.b = ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c(true);
                }
            } else if (z && getViewInterface() != null) {
                uVar.b = ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c(false);
            }
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (aVar != null) {
            aVar.a(this);
        }
        this.e.a("cmd_pk_state_change", uVar);
        if (this.f.bf) {
            if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() != null && com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i() != null) {
                com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i().d();
            }
        } else {
            com.bytedance.android.live.liveinteract.plantform.d.d dVar2 = this.k;
            if (dVar2 != null && dVar2.h()) {
                this.k.d();
            }
        }
        this.f.f4367b = false;
        this.f.a("data_pk_state", c.f.DISABLED).a("data_pk_team_task_state", c.h.DISABLED);
        c.EnumC0109c enumC0109c = (c.EnumC0109c) ZeusTransformUtils.preCheckCast(this.f.b("data_link_state", c.EnumC0109c.DISABLED), c.EnumC0109c.class, "com.byted.broadcast.lite");
        if (this.f5088b && c.EnumC0109c.FINISH_SUCCEED.compareTo(enumC0109c) <= 0) {
            a("finish_pk");
        }
        this.f.a(this);
        this.f.a("data_link_state", c.EnumC0109c.UNLOADED);
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        CompositeDisposable compositeDisposable = this.n;
        if (compositeDisposable != null && !compositeDisposable.isDisposed()) {
            this.n.dispose();
        }
        super.detachView();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        List list;
        BanUser banUser;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            int type = ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getType();
            if (type == 105) {
                c();
                return;
            }
            if (type == 205 && this.f.e("data_pk_state") == c.f.PENAL) {
                i iVar = new i();
                if (c.h().j > 0 && c.h().N == 0) {
                    iVar.a(c.h().g);
                }
                h.a().a("punish_end", new Object[]{iVar.e("disconnect").a(String.valueOf((System.currentTimeMillis() - this.f.W) / 1000)), this.f.l(), Room.class});
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, cd.class)) {
            if (this.f5088b) {
                cd cdVar = (cd) ZeusTransformUtils.preCheckCast(bVar2, cd.class, "com.byted.broadcast.lite");
                if (cdVar.b() == null) {
                    return;
                }
                com.bytedance.android.livesdk.message.f b2 = cdVar.b();
                try {
                    if (getViewInterface() == null) {
                        return;
                    }
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d(cdVar.a());
                    if (TextUtils.equals(b2.e, this.f.e)) {
                        if (this.f.bf || this.l != null) {
                            if (b2.i == 100102) {
                                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(true);
                                if (this.f.bf) {
                                    if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() != null && com.bytedance.android.live.liveinteract.plantform.a.j.e.a().j() != null) {
                                        com.bytedance.android.live.liveinteract.plantform.a.j.e.a().j().b(true);
                                    }
                                } else {
                                    this.l.b(true);
                                }
                            } else if (b2.i == 100101) {
                                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(false);
                                if (this.f.bf) {
                                    if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() != null && com.bytedance.android.live.liveinteract.plantform.a.j.e.a().j() != null) {
                                        com.bytedance.android.live.liveinteract.plantform.a.j.e.a().j().b(false);
                                    }
                                } else {
                                    this.l.b(false);
                                }
                            }
                            if (this.f.bf) {
                                if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() == null || com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i() == null) {
                                    return;
                                }
                                com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i().g();
                                return;
                            }
                            com.bytedance.android.live.liveinteract.plantform.d.d dVar = this.k;
                            if (dVar == null || !dVar.h()) {
                                return;
                            }
                            this.k.g();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (NumberFormatException e) {
                    Logger.e(e.toString());
                    return;
                }
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, br.class)) {
            if (!this.f5088b) {
                br brVar = (br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite");
                this.f.f4368c = brVar.a.channelId;
                this.f.j = brVar.a.duration;
                this.f.l = brVar.a.theme;
                this.f.m = brVar.a.startTimeMs;
                this.f.d = brVar.a.battleId;
                this.f.p = brVar.a.mode;
                if (getViewInterface() != null) {
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a();
                    return;
                }
                return;
            }
            if (this.f.j <= 0 || !this.f.i || getViewInterface() == null) {
                return;
            }
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ch.class)) {
            ch chVar = (ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite");
            if (chVar.a == 2) {
                if (chVar.c == 1) {
                    if (this.f5088b) {
                        a("receive_link_message_2");
                        if (this.f.j > 0) {
                            this.f.a("data_pk_result", c.e.LEFT_WON);
                            this.f.a("data_pk_team_task_state", c.h.DISABLED);
                            return;
                        }
                        return;
                    }
                    c();
                    return;
                }
                return;
            }
            if (chVar.a == 15 && chVar.c == 1) {
                if (this.f5088b) {
                    if (chVar.j == null || (list = chVar.j.banUsers) == null) {
                        return;
                    }
                    if (list.size() == 2) {
                        c();
                        String b3 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            BanUser banUser2 = (BanUser) ZeusTransformUtils.preCheckCast(it.next(), BanUser.class, "com.byted.broadcast.lite");
                            if (TextUtils.equals(b3, banUser2.userId)) {
                                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(banUser2);
                                return;
                            }
                        }
                        return;
                    }
                    if (list.size() != 1 || (banUser = (BanUser) ZeusTransformUtils.preCheckCast(list.get(0), BanUser.class, "com.byted.broadcast.lite")) == null) {
                        return;
                    }
                    if (banUser.userId.equals(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(true);
                        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(banUser);
                        return;
                    } else {
                        BanUser banUser3 = new BanUser();
                        banUser3.userId = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
                        banUser3.reason = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_finish_by_banned_tips, "string", "ttlive_pk_finish_by_banned_tips"));
                        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(banUser3);
                        return;
                    }
                }
                c();
            }
        }
    }

    public void a() {
        if (TextUtils.isEmpty(this.f.e) || this.p) {
            return;
        }
        ((ac) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b(this.f.e).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$o$cKl80cw9C7UgaduJwTc3rIlZBdo
            public final Object apply(Object obj) {
                User a2;
                a2 = o.a((com.bytedance.android.live.network.response.b) obj);
                return a2;
            }
        }).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$o$5wJjQpwHl2JdK67NXP9Q1Tm1MYM
            public final void accept(Object obj) {
                o.this.a((User) obj);
            }
        }, new $$Lambda$iRG6hD6pll76GSfc3ZOJr1Z_c(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ User a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        return (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(User user) throws Exception {
        this.f.a("data_guest_user", User.from(user));
        this.p = true;
    }

    public void a(boolean z) {
        if (e()) {
            if (this.f.bf) {
                if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() != null && com.bytedance.android.live.liveinteract.plantform.a.j.e.a().j() != null) {
                    com.bytedance.android.live.liveinteract.plantform.a.j.e.a().j().a(z);
                }
            } else {
                this.l.a(z);
            }
            com.bytedance.android.livesdk.message.f fVar = new com.bytedance.android.livesdk.message.f();
            fVar.i = z ? 100102 : 100101;
            fVar.e = String.valueOf(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b());
            fVar.g = this.f.o_;
            fVar.b = "0";
            fVar.c = "0";
            fVar.d = "0";
            ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).sendSignalV3(this.f.f4368c, GsonHelper.get().toJson(fVar), (long[]) null, 1).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$o$XUa5uZPS4pNqhmy-zmojFxiQlRw
                public final void accept(Object obj) {
                    o.b((com.bytedance.android.live.network.response.d) obj);
                }
            }, new $$Lambda$iRG6hD6pll76GSfc3ZOJr1Z_c(this));
        }
        if (this.f.bf) {
            if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() == null || com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i() == null) {
                return;
            }
            com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i().a(z);
            com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i().g();
            return;
        }
        com.bytedance.android.live.liveinteract.plantform.d.d dVar = this.k;
        if (dVar == null || !dVar.h()) {
            return;
        }
        this.k.a(z);
        this.k.g();
    }

    private boolean e() {
        if (this.f.bf) {
            if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() == null || com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i() == null) {
                return false;
            }
            return com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i().h();
        }
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String[] strArr, boolean[] zArr) {
        int length = strArr.length;
        String valueOf = String.valueOf(c.h().o);
        for (int i = 0; i < length; i++) {
            if (TextUtils.equals(strArr[i], valueOf) && zArr[i]) {
                e eVar = this.m;
                if (eVar == null || !ZeusTransformUtils.instanceOf(eVar, com.bytedance.android.livesdk.chatroom.g_.d.class)) {
                    return;
                }
                ((com.bytedance.android.livesdk.chatroom.g_.d) ZeusTransformUtils.preCheckCast(this.m, com.bytedance.android.livesdk.chatroom.g_.d.class, "com.byted.broadcast.lite")).c();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (getViewInterface() == null) {
            return;
        }
        com.bytedance.android.live.liveinteract.plantform.d.d dVar = this.k;
        if (dVar != null) {
            dVar.a(a.e.a);
            d();
        }
        this.k = new com.bytedance.android.live.liveinteract.plantform.d.d(this.f5087a, this.f, (com.bytedance.android.live.liveinteract.plantform.d.o) null, true);
        this.f.M = System.currentTimeMillis();
        this.e.a("cmd_interact_state_change", new v(7));
        h();
        this.g = ((y) ZeusTransformUtils.preCheckCast(Observable.timer(((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_INTERACT_MAX_TIMEOUT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$o$Juw0CEKY5B3RUoc7OUiYj6zXKv0
            public final void accept(Object obj) {
                o.this.a((Long) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$o$MZdvx8qN36gUNs-63q3bJb3hrI4
            public final void accept(Object obj) {
                o.this.d((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        if (!(c.EnumC0109c.CONNECTION_SUCCEED.compareTo((c.EnumC0109c) ZeusTransformUtils.preCheckCast(this.f.b("data_link_state", c.EnumC0109c.DISABLED), c.EnumC0109c.class, "com.byted.broadcast.lite")) <= 0)) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b("first_frame_timeout");
        }
        c("rtc_first_remote_video_fail");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Throwable th) throws Exception {
        a(th);
        if (c.EnumC0109c.CONNECTION_SUCCEED.compareTo((c.EnumC0109c) ZeusTransformUtils.preCheckCast(this.f.b("data_link_state", c.EnumC0109c.DISABLED), c.EnumC0109c.class, "com.byted.broadcast.lite")) <= 0) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b("first_frame_timeout");
    }

    private void c(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("room_id", Long.valueOf(this.f5087a.getId()));
        hashMap.put("channel_id", Long.valueOf(this.f.f4368c));
        hashMap.put("scene", PkFeedbackDialog.f4617b);
        hashMap.put("issue_category", "rtc");
        hashMap.put("issue_content", str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("room_scene", this.f5087a.getStreamType());
            jSONObject.put("link_mic_str", this.f.o);
            hashMap.put("extra_str", jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        ((y) ZeusTransformUtils.preCheckCast(((PkFeedbackApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PkFeedbackApi.class), PkFeedbackApi.class, "com.byted.broadcast.lite")).feedback(hashMap).as(r()), y.class, "com.byted.broadcast.lite")).a();
    }

    public void n_() {
        this.f.a("data_link_state", c.EnumC0109c.SELF_JOIN);
        boolean b2 = l.b(((Integer) ZeusTransformUtils.preCheckCast(this.e.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 2);
        final long currentTimeMillis = System.currentTimeMillis();
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).joinChannelV3(this.f.f4368c, b2 ? 1 : 0, 1, 0L).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$o$D77o5Bj6gHIkcFptC3zo_CMPKJc
            public final void accept(Object obj) {
                o.this.a(currentTimeMillis, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$o$6zDA8Y_Ve0_qVYN5TsSYAnVdaBw
            public final void accept(Object obj) {
                o.this.c((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.f.a("data_link_state", c.EnumC0109c.SELF_JOIN_SUCCEED);
        com.bytedance.android.live.liveinteract.api.c_.d.a(this.f.l, String.valueOf(dVar), System.currentTimeMillis() - j);
        if (((Boolean) ZeusTransformUtils.preCheckCast(this.e.b("data_is_need_wait_encoder_format_changed_msg", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !((Boolean) ZeusTransformUtils.preCheckCast(this.e.b("cdm_video_encoder_format_changed", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.e.a("cdm_video_encoder_format_changed", new Observer<d>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.2
                @Override // androidx.lifecycle.Observer
                public /* synthetic */ void onChanged(d dVar2) {
                    a((d) ZeusTransformUtils.preCheckCast(dVar2, d.class, "com.byted.broadcast.lite"));
                }

                public void a(d dVar2) {
                    if (dVar2 != null && ZeusTransformUtils.instanceOf(dVar2.b(), Boolean.class) && ((Boolean) ZeusTransformUtils.preCheckCast(dVar2.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        o.this.e.a(this);
                        o.this.e.a("cdm_video_encoder_format_changed", false);
                        o.this.e.a("data_is_need_wait_encoder_format_changed_msg", false);
                        if (o.this.f.bf) {
                            return;
                        }
                        o.this.f();
                    }
                }
            }, true);
            return;
        }
        this.e.a("cdm_video_encoder_format_changed", false);
        this.e.a("data_is_need_wait_encoder_format_changed_msg", false);
        if (this.f.bf) {
            return;
        }
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Throwable th) throws Exception {
        Object th2;
        a(th);
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b("join_channel_error");
        }
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            th2 = Integer.valueOf(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b());
        } else {
            th2 = th.toString();
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(1, TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_PROCESSING, th2, "anchor", PkFeedbackDialog.f4617b, a.CC.a().toString());
    }

    public void a(String str) {
        if (getViewInterface() == null) {
            return;
        }
        this.f.a("data_link_state", c.EnumC0109c.FINISH);
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.a("data_pk_team_task_state", c.h.DISABLED);
        boolean b2 = l.b(((Integer) ZeusTransformUtils.preCheckCast(this.e.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 2);
        System.currentTimeMillis();
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).finishV3(this.f.f4368c, b2 ? 1 : 0, str).as(s()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$o$qJXZRR3gbzziq4z_maIRTmr_CEE
            public final void accept(Object obj) {
                o.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$o$OW5vHdw9y2x4lkPWv2WBYB6h_Fk
            public final void accept(Object obj) {
                o.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.f.a("data_link_state", c.EnumC0109c.FINISH_SUCCEED);
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        a(th);
        if (!this.j) {
            if (getViewInterface() != null) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c();
            }
            this.i = false;
            return;
        }
        c();
    }

    public void b(boolean z) {
        if (this.f.bf) {
            if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() == null || com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i() == null) {
                return;
            }
            this.f.aA = z;
            if (this.f.h != null) {
                com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i().a(this.f.h, z);
            }
            com.bytedance.android.live.liveinteract.plantform.a.j.e.a().i().g();
            HashMap hashMap = new HashMap();
            hashMap.put("target_linkmic_id", this.f.h);
            com.bytedance.android.live.liveinteract.api.c_.c.a("rtc_mute_other", hashMap, c.h());
            return;
        }
        if (this.k == null || this.f.h == null) {
            return;
        }
        this.f.aA = z;
        this.k.a(this.f.h, z);
        this.k.g();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("target_linkmic_id", this.f.h);
        com.bytedance.android.live.liveinteract.api.c_.c.a("rtc_mute_other", hashMap2, c.h());
    }

    public void c() {
        if (getViewInterface() == null) {
            return;
        }
        this.j = false;
        if (this.f5088b) {
            i();
        } else {
            g();
        }
    }

    private void g() {
        if (this.f5088b) {
            this.e.a("cmd_interact_state_change", new v(8));
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.liveinteract.api.b.event.a(2));
        u uVar = new u(1);
        if (this.f5088b && this.f.N == 1 && this.f.j > 0) {
            boolean z = ((long) (this.f.j * 1000)) + this.f.m > System.currentTimeMillis();
            if (this.f.Y) {
                if (this.f.ag) {
                    uVar.b = true;
                }
            } else if (z) {
                uVar.b = Boolean.valueOf(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ei.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 1);
            }
        }
        this.e.a("cmd_pk_state_change", uVar);
        com.bytedance.android.live.core.performance.b.a().a(c.a.LivePk.name(), com.bytedance.android.live.core.performance.c.a("isAnchor", String.valueOf(this.f5088b)));
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SHOW_LINK_CROSS_ROOM_RESET_STACKTRACE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || this.f5088b) {
            return;
        }
        com.bytedance.android.live.core.b_.a.a("ttlive_pk", "LinkCrossRoomDataHolder.unloadModule", new IllegalStateException());
    }

    private void h() {
        if (this.f.f4368c == 0) {
            if (getViewInterface() != null) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).h_();
            }
            g();
        } else if (this.k != null) {
            this.o = System.currentTimeMillis();
            com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(this.f);
            this.k.a(this.q);
            this.k.a(this.m, this.q, true, true);
            this.f.a("data_link_state", c.EnumC0109c.TURN_ON_ENGINE);
            this.e.a("data_join_channel_finished", c.EnumC0109c.TURN_ON_ENGINE);
            com.bytedance.android.live.liveinteract.api.c_.d.a(String.valueOf(this.f.l));
            LinkControlWidget.b(PkFeedbackDialog.f4617b, this.f.aF);
        }
    }

    private void i() {
        this.f.a("data_link_state", c.EnumC0109c.TURN_OFF_ENGINE);
        if (this.f.bf) {
            if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() != null) {
                com.bytedance.android.live.liveinteract.plantform.a.j.e.a().a(new PkControlWidget.a() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.o.3
                    public void a() {
                        o.this.j();
                    }

                    public void a(int i, String str) {
                        o.this.b(i, str);
                    }
                });
                return;
            }
            return;
        }
        com.bytedance.android.live.liveinteract.plantform.d.d dVar = this.k;
        if (dVar != null && dVar.h()) {
            this.k.d();
            com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.c(this.f);
        } else {
            j();
        }
    }

    public void d() {
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.b(this.f, this.o);
        if (this.f.j > 0) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(0, 0, null, "anchor", PkFeedbackDialog.f4617b, a.CC.a().toString());
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(a.CC.a().toString(), 0, 0);
        this.f.a("data_link_state", c.EnumC0109c.TURN_ON_ENGINE_SUCCEED);
        com.bytedance.android.live.liveinteract.api.c_.d.c(this.f.l);
        this.h = true;
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (aVar != null) {
            aVar.a("data_interact_debug_info", new com.bytedance.android.live.liveinteract.api.b.event.b(true, a.CC.a().name()));
        }
        if (this.f.j <= 0 || !this.f5088b || !this.f.i || getViewInterface() == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(i, str, this.f);
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(a.CC.a().toString(), 1, i);
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b("rtc_start_error");
        }
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(1, TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_FAILED, "code: " + i + ", desc: " + str, "anchor", PkFeedbackDialog.f4617b, a.CC.a().toString());
        this.f.M = 0L;
        com.bytedance.android.live.liveinteract.api.c_.d.a(this.f.l, i);
        c("rtc_join_channel_error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.e(this.f);
        this.f.a("data_link_state", c.EnumC0109c.TURN_OFF_ENGINE_SUCCEED);
        this.h = false;
        g();
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (aVar != null) {
            aVar.a("data_interact_debug_info", new com.bytedance.android.live.liveinteract.api.b.event.b(false, null));
        }
        com.bytedance.android.live.liveinteract.api.c_.d.d(this.f.l, String.valueOf(this.f.e));
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(0, 0, null, "anchor", PkFeedbackDialog.f4617b, a.CC.a().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, String str) {
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.b(i, str, this.f);
        g();
        com.bytedance.android.live.liveinteract.api.c_.d.a(this.f.l, i);
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(1, 207, "code: " + i + ", desc: " + str, "anchor", PkFeedbackDialog.f4617b, a.CC.a().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j) {
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.c(j, str, this.f);
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c("rtc_error");
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d("STREAM_ON_ERROR" + str);
        }
        this.j = true;
        com.bytedance.android.live.liveinteract.api.c_.d.a(this.f.l, 401);
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(1, TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_CALLBACK, "code: 401, desc: " + str, "anchor", PkFeedbackDialog.f4617b, a.CC.a().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.b(str, this.f);
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d("STREAM_ON_USER_JOINED");
        }
        if (this.f.j <= 0 || !this.f5088b || this.f.i || getViewInterface() == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, SurfaceView surfaceView) {
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(str, this.f, this.o);
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        com.bytedance.android.live.liveinteract.api.c_.d.a(this.f.l, System.currentTimeMillis() - this.f.M);
        if (this.f.M > 0) {
            this.f.M = 0L;
        }
        u uVar = new u(2);
        uVar.b = surfaceView;
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        if (aVar != null) {
            aVar.a("cmd_pk_state_change", uVar);
        }
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d();
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d("STREAM_ON_FIRST_REMOTE_VIDEO_FRAME");
        }
        this.f.a("data_link_state", c.EnumC0109c.CONNECTION_SUCCEED);
    }

    public void b(String str) {
        if (str != null) {
            com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(str, this.f);
        }
        if (this.f5088b && this.f.j == 0) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_finish, "string", "ttlive_live_interact_finish"));
        }
        a("rtc_user_leaved_callback");
        if (this.f.j > 0) {
            this.f.a("data_pk_result", c.e.LEFT_WON);
            this.f.a("data_pk_team_task_state", c.h.DISABLED);
        }
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d("STREAM_ON_USER_LEAVED");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, long j2) {
        Logger.d("bitrate_callback", j + " " + j2);
        if (getViewInterface() == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k() {
        return this.f5087a.getStreamUrlExtraSafely().getAnchorInteractProfile() > 0;
    }
}
