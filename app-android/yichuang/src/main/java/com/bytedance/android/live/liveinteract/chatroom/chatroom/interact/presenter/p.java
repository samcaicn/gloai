package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.p;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.ad.f;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.model.c;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.h;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.LinkAudioGuideConfig;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.ugc.live.b.a.a_.b;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.Functions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: LinkInRoomAudioPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class p extends n<a> implements g {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5092a;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private Room s;
    private boolean t;
    private int u;
    private com.bytedance.ies.sdk.widgets.a w;

    /* renamed from: b, reason: collision with root package name */
    public int f5093b = com.bytedance.android.live.liveinteract.plantform.c.a.h;
    private boolean v = true;
    private ArrayList<User> x = new ArrayList<>();
    private HashSet<String> y = new HashSet<>();
    private Observer<d> z = new Observer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$D1nWvnGl9K5pqwlQhN5vZY2waZ8
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            p.this.a((d) obj);
        }
    };

    /* compiled from: LinkInRoomAudioPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends j {
        void a();

        void a(c cVar, int i);

        void a(com.bytedance.android.livesdk.chatroom.model.interact.a aVar, int i);

        void a(ca caVar);

        void a(String str, String str2);

        void a(String str, Throwable th);

        void a(List<Object> list, String str);

        void a(boolean z);

        void a(boolean z, String str);

        boolean a(int i, bz.a aVar);

        void b(Throwable th);

        void b(boolean z);

        void b_(Throwable th);

        void c();

        void c(Throwable th);

        void d();

        void d(Throwable th);

        void e();

        void e(Throwable th);

        void f();

        void f(Throwable th);

        void g();

        Context getContext();

        void h();

        void i();

        void j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(com.bytedance.android.live.network.response.d dVar) throws Exception {
    }

    public /* synthetic */ void a(j jVar) {
        a((a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public p(Room room, boolean z, com.bytedance.ies.sdk.widgets.a aVar) {
        this.s = room;
        this.t = z;
        this.w = aVar;
    }

    private void t() {
        this.w.a("cmd_interact_state_change", new v(4));
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 0);
        if (getViewInterface() == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a();
    }

    public void onMessage(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bz.class)) {
            bz bzVar = (bz) ZeusTransformUtils.preCheckCast(bVar2, bz.class, "com.byted.broadcast.lite");
            if (bzVar.c == 0 && !a(bzVar) && ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(bzVar.b, bzVar.a)) {
                this.v = false;
                ((y) ZeusTransformUtils.preCheckCast(Observable.timer(this.t ? ((LinkAudioGuideConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_LINK_GUIDE_CONFIG.getValue(), LinkAudioGuideConfig.class, "com.byted.broadcast.lite")).anchorRateLimit : ((LinkAudioGuideConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_LINK_GUIDE_CONFIG.getValue(), LinkAudioGuideConfig.class, "com.byted.broadcast.lite")).audienceRateLimit, TimeUnit.SECONDS).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$z7MdNq1_pZIZyggYRBEnJfpA8Qs
                    public final void accept(Object obj) {
                        p.this.a((Long) obj);
                    }
                });
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            ca caVar = (ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite");
            long messageId = caVar.getMessageId();
            int type = caVar.getType();
            if (type == 2) {
                com.bytedance.android.live.linkpk.d.h().m = caVar.I;
                com.bytedance.android.live.linkpk.d.h().i = caVar.F;
                com.bytedance.android.live.linkpk.d.h().f4398c = caVar.b;
                if (TextUtils.isEmpty(caVar.K)) {
                    com.bytedance.android.live.linkpk.d.h().d(String.valueOf(caVar.c));
                } else {
                    com.bytedance.android.live.linkpk.d.h().d(caVar.K);
                }
                com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.b(messageId);
                u();
                return;
            }
            if (type == 3) {
                if (getViewInterface() != null && this.j && !this.f5092a) {
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).j();
                }
                com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.c(messageId);
                if (this.n) {
                    return;
                }
                this.n = true;
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).i();
                return;
            }
            if (type != 15) {
                switch (type) {
                    case 10:
                        if (TextUtils.equals(caVar.v, ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(false);
                            return;
                        }
                        return;
                    case 11:
                        if (TextUtils.equals(caVar.v, ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(true);
                            return;
                        }
                        return;
                    case 12:
                        if (this.t) {
                            return;
                        }
                        if (TextUtils.isEmpty(caVar.K)) {
                            com.bytedance.android.live.linkpk.d.h().a(String.valueOf(caVar.c));
                        } else {
                            com.bytedance.android.live.linkpk.d.h().a(caVar.K);
                        }
                        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(messageId, caVar.d);
                        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(caVar);
                        return;
                    case 13:
                        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(messageId, caVar.n);
                        if (this.t) {
                            if (caVar.n == 1) {
                                if (o_()) {
                                    return;
                                }
                                n();
                                return;
                            } else if (!TextUtils.isEmpty(caVar.o)) {
                                au.a(caVar.o);
                                return;
                            } else {
                                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_battle_invite_reject, "string", "ttlive_live_interact_battle_invite_reject"));
                                return;
                            }
                        }
                        if (!((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h() || caVar.n == 1) {
                            return;
                        }
                        if (!TextUtils.isEmpty(caVar.o)) {
                            au.a(caVar.o);
                            return;
                        } else {
                            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_battle_invite_reject, "string", "ttlive_live_interact_battle_invite_reject"));
                            return;
                        }
                    default:
                        return;
                }
            }
            if (this.t) {
                if (!o_()) {
                    n();
                }
                com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(messageId);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ch.class) && ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a == 101) {
            com.bytedance.android.live.liveinteract.api.c_.c.b("server_sys_kickout", new HashMap(), com.bytedance.android.live.linkpk.d.h());
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        this.v = true;
    }

    private boolean a(bz bzVar) {
        if (!this.v) {
            com.bytedance.android.live.core.b_.a.e("ttlive_link", "intercept guide since message too often");
            return true;
        }
        if (this.t) {
            return false;
        }
        if (a()) {
            return true;
        }
        if (bzVar.a != null && bzVar.a.a != null && bzVar.a.a.size() == 3) {
            return false;
        }
        com.bytedance.android.live.core.b_.a.e("ttlive_link", "intercept guide since message not complete");
        return true;
    }

    public boolean a() {
        if (o_()) {
            com.bytedance.android.live.core.b_.a.b("ttlive_link", "intercept guide since user already online");
            return true;
        }
        if (this.h || this.f || this.r) {
            com.bytedance.android.live.core.b_.a.e("ttlive_link", "intercept guide since during request");
            return true;
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() != 1 && ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() != 2) {
            return false;
        }
        com.bytedance.android.live.core.b_.a.e("ttlive_link", "intercept guide since guest is not idle");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (this.h) {
            return;
        }
        this.h = true;
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).joinChannelV1(this.s.getId()).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$ajOtPzkoU97QrFvh-_iBl-Qcbys
            public final void accept(Object obj) {
                p.this.g((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$kNnL_2X6LHizdakE-dj2GwCtKH4
            public final void accept(Object obj) {
                p.this.h((Throwable) obj);
            }
        });
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.h = false;
        if (o_() || this.m) {
            com.bytedance.android.live.core.b_.a.e("ttlive_link", "duplicate start engine");
            return;
        }
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.walletCenter().c();
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 2);
        this.m = true;
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.b();
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Throwable th) throws Exception {
        a(th);
        this.h = false;
        if (this.m && !ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            v();
        }
        if (!o_() && !this.m) {
            t();
        } else {
            com.bytedance.android.live.core.b_.a.e("ttlive_link", "join channel failed when turning on engine");
        }
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.b(th);
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).f(th);
    }

    public boolean o_() {
        return this.j;
    }

    public String c() {
        return ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
    }

    public a.i d() {
        if (AppConstants.IS_I18N) {
            return a.i.c;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.INTERACT_VENDOR.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0 ? com.bytedance.android.live.linkpk.d.h().h : ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.INTERACT_VENDOR.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 1) {
            return a.i.b;
        }
        if (intValue == 2) {
            return a.i.c;
        }
        if (intValue == 4) {
            return a.i.d;
        }
        return a.i.b;
    }

    public String e() {
        return this.s.getStreamUrl().getRtmpPushUrl();
    }

    public void f() {
        this.j = true;
        this.f5092a = false;
        this.f5093b = com.bytedance.android.live.liveinteract.plantform.c.a.h;
        if (this.t) {
            this.l = false;
            Iterator<User> it = this.x.iterator();
            while (it.hasNext()) {
                User user = (User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite");
                b(user.getId(), user.getId());
            }
            this.x.clear();
            return;
        }
        this.m = false;
        this.w.a("cmd_interact_state_change", new v(3));
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 2);
    }

    public void g() {
        if (this.t) {
            this.l = false;
        } else {
            this.m = false;
        }
        this.x.clear();
        this.y.clear();
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).leave(this.s.getId()).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$WH1-IMNtsc8xK-XUgQh5irF-L2E
            public final void accept(Object obj) {
                p.f((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$5z5G_FTFcVWfWEN-EL_-IZk2Iro
            public final void accept(Object obj) {
                p.this.a((Throwable) obj);
            }
        });
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 0);
    }

    public void h() {
        this.n = false;
        this.j = false;
        if (this.t) {
            o();
        } else {
            v();
        }
    }

    public void i() {
        if (this.t) {
            this.n = false;
            if (this.k) {
                this.j = false;
                o();
                return;
            }
            return;
        }
        this.n = false;
        this.j = false;
        v();
    }

    private void v() {
        if (this.i) {
            return;
        }
        this.i = true;
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).leave(this.s.getId()).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$lRKRQhqN56Md2qHGgH-RgZR2J8I
            public final void accept(Object obj) {
                p.this.e((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$nk0uTBZwPEO_kNQjNdcPLuFsEk8
            public final void accept(Object obj) {
                p.this.g((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.i = false;
        t();
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.c();
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(Throwable th) throws Exception {
        a(th);
        this.i = false;
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.c(th);
        if (this.k) {
            t();
            if (getViewInterface() != null) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).f();
                return;
            }
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d(th);
    }

    public void j() {
        if (getViewInterface() == null || this.n) {
            return;
        }
        this.n = true;
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).i();
    }

    public void a(int i) {
        this.u = i;
        if (!this.t) {
            if (!((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_login_tip, "string", "ttlive_live_interact_login_tip"))).setSource("guest_connection").setFromType(0).build()).subscribe(new com.bytedance.android.livesdk.user.g());
                return;
            } else if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a(h.c)) {
                return;
            }
        }
        if (this.t || ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0) {
            return;
        }
        x();
        w();
    }

    private void w() {
        HashMap hashMap = new HashMap();
        Room room = this.s;
        if (room != null) {
            hashMap.put("room_type", room.getStreamType() == LiveMode.AUDIO ? "radio" : "video");
        }
        hashMap.put("audience_connection_type", "voice");
        com.bytedance.android.livesdk.log.h.a().a("audience_connection_apply", hashMap, new Object[]{new s().a("live_detail").b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("click"), s.class, Room.class});
    }

    private void x() {
        glide.a((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.ad.b_.f() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.1
            public void a(String... strArr) {
                p.this.w.a("cmd_interact_state_change", new v(1));
            }

            public void b(String... strArr) {
                if (p.this.getViewInterface() != null) {
                    com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((a) ZeusTransformUtils.preCheckCast(p.this.getViewInterface(), a.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_toast_audio_check, "string", "ttlive_live_interact_toast_audio_check"));
                }
            }
        }, new String[]{"android.permission.RECORD_AUDIO"});
    }

    public void k() {
        if (getViewInterface() == null) {
            return;
        }
        com.bytedance.android.live.liveinteract.api.c_.c.c();
        PluginType.LiveResource.checkInstall((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "interact", new IHostPlugin.Callback() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.2
            public void onCancel(String str) {
            }

            public void onSuccess(String str) {
                p.this.y();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        if (getViewInterface() == null) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        PluginType pluginType = PluginType.LiveResource;
        if (pluginType.isInstalled()) {
            ((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).init();
            z();
        } else {
            pluginType.checkInstall(context, "interact", new AnonymousClass3());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkInRoomAudioPresenter.java */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class AnonymousClass3 implements IHostPlugin.Callback {
        public void onCancel(String str) {
        }
public void onSuccess(String str) {
            ((y) ZeusTransformUtils.preCheckCast(((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).loadShortVideoRes().as(p.this.q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$3$WwPkQ8-Vi9u6W97b4X6dMxwMKvA
                public final void accept(Object obj) {
                    p.AnonymousClass3.this.a((Integer) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$3$aIPRWwaUJ27LyaeyUev3zFNiKf4
                public final void accept(Object obj) {
                    p.AnonymousClass3.this.a((Throwable) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Integer num) throws Exception {
            if (num.equals(2)) {
                ((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).init();
                p.this.z();
            } else if (num.equals(1)) {
                ((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).init();
                p.this.z();
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_res_copy_failed, "string", "ttlive_res_copy_failed"));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Throwable th) throws Exception {
            p.this.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        com.bytedance.android.live.liveinteract.api.c_.c.d();
        if (this.e) {
            return;
        }
        this.e = true;
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).checkPermissionV1(this.s.getId(), this.s.getOwnerUserId(), 8, 0).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$UAEXb3ruw8SN8vmazPIp72ZOxsA
            public final void accept(Object obj) {
                p.this.a((com.bytedance.android.live.network.response.b) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$ouvIvMl9N7IPbSkOCQHlSxnpqis
            public final void accept(Object obj) {
                p.this.f((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        this.e = false;
        if (bVar.extra == null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(new Exception());
        } else {
            p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(Throwable th) throws Exception {
        this.e = false;
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            a((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite"));
        } else {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.base.c_.b bVar) {
        if (bVar.b() == 31002) {
            com.bytedance.android.livesdk.chatroom.model.interact.c cVar = (com.bytedance.android.livesdk.chatroom.model.interact.c) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(bVar.e(), com.bytedance.android.livesdk.chatroom.model.interact.c.class), com.bytedance.android.livesdk.chatroom.model.interact.c.class, "com.byted.broadcast.lite");
            if (cVar == null) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(bVar);
                return;
            } else {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(cVar.a, cVar.b);
                return;
            }
        }
        if (bVar.b() == 31009) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).e();
            return;
        }
        if (bVar.b() == 20089) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c();
        } else if (bVar.b() == 20048) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d();
        } else {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(bVar);
        }
    }

    public void l() {
        this.k = true;
        j();
    }

    private void a(v vVar) {
        if (getViewInterface() == null) {
            return;
        }
        int i = vVar.a;
        if (i == 0) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(false, "bottom");
            return;
        }
        if (i == 1) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(true);
            k();
            return;
        }
        if (i == 5) {
            if (ZeusTransformUtils.instanceOf(vVar.b, Integer.class)) {
                this.f5093b = ((Integer) ZeusTransformUtils.preCheckCast(vVar.b, Integer.class, "com.byted.broadcast.lite")).intValue();
            }
            this.f5092a = true;
            j();
            return;
        }
        if (i == 9 && !this.h) {
            if (this.m || this.j) {
                this.f5092a = true;
                j();
            } else {
                m();
            }
        }
    }

    public void m() {
        if (this.g) {
            return;
        }
        this.g = true;
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).leave(this.s.getId()).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$fyFhsCfb_f3YhiB9QHI2LCAbDd8
            public final void accept(Object obj) {
                p.this.d((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$iiRs92Hzs66mbjbhX9fech0u6RA
            public final void accept(Object obj) {
                p.this.e((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.g = false;
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.c();
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 0);
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Throwable th) throws Exception {
        a(th);
        this.g = false;
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.c(th);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 0);
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).e(th);
    }

    public void n() {
        if (getViewInterface() == null || this.h || this.l) {
            return;
        }
        Logger.d("ttlive_link", "trulyTurnOn called");
        if (this.p) {
            Logger.d("ttlive_link", "already joined channel");
            if (this.j) {
                return;
            }
            Logger.d("ttlive_link", "engine is off, turning on");
            this.w.a("cmd_interact_state_change", new v(7));
            this.l = true;
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).h();
            return;
        }
        this.h = true;
        Logger.d("ttlive_link", "joining channel");
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).joinChannelV1(this.s.getId()).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$CwdTx2ba6Bg6blNOHAAvYZV-HFc
            public final void accept(Object obj) {
                p.this.c((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$T9SuMKwB2m_KzD55TspAm5dwtNg
            public final void accept(Object obj) {
                p.this.d((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.h = false;
        this.p = true;
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.b();
        n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Throwable th) throws Exception {
        a(th);
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.b(th);
        this.h = false;
    }

    public void o() {
        if (getViewInterface() == null || this.i || this.n || this.o) {
            return;
        }
        if (this.j) {
            this.n = true;
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).i();
        } else if (this.p) {
            this.i = true;
            ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).leave(this.s.getId()).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$DYpGG1I1Hke7A8TMuH4KQFP8DJ8
                public final void accept(Object obj) {
                    p.this.b((com.bytedance.android.live.network.response.d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$zxYCypu_kjcGl8GZCoQn4LPiCH4
                public final void accept(Object obj) {
                    p.this.c((Throwable) obj);
                }
            });
        } else {
            this.o = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.i = false;
        this.p = false;
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.c();
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Throwable th) throws Exception {
        a(th);
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.c(th);
        this.i = false;
    }

    public void a(String str, String str2) {
        Iterator<User> it = this.x.iterator();
        while (it.hasNext()) {
            User user = (User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite");
            if (str2.equals(user.getId()) && TextUtils.equals(user.getId(), str)) {
                com.bytedance.android.live.core.b_.a.e("ttlive_link", "user already in permitting list " + str);
                return;
            }
        }
        User user2 = new User();
        user2.setId(str);
        user2.setSecUid(str2);
        this.x.add(user2);
    }

    public void b(final String str, final String str2) {
        if (this.y.contains(str)) {
            com.bytedance.android.live.core.b_.a.e("ttlive_link", "permit request already sent for " + str);
            return;
        }
        this.y.add(str);
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).permit(this.s.getId(), str, str2).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$zslhpz11arKXLfcHLNHWPHbxWYw
            public final void accept(Object obj) {
                p.this.a(str, str2, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$00ylnRKGYrkEA4kEd0O5VNDYSIc
            public final void accept(Object obj) {
                p.this.a(str, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (dVar.data != null) {
            com.bytedance.android.livesdk.chatroom.model.interact.e eVar = (com.bytedance.android.livesdk.chatroom.model.interact.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.e.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.d.h().k.put(eVar.h, Long.valueOf(eVar.g));
        }
        this.y.remove(str);
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.b(str);
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Throwable th) throws Exception {
        this.y.remove(str);
        a(th);
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.b(str, th);
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(str, th);
    }

    private void A() {
        HashMap hashMap = new HashMap();
        Room room = this.s;
        if (room != null) {
            hashMap.put("room_type", room.getStreamType() == LiveMode.AUDIO ? "radio" : "video");
        }
        hashMap.put("audience_connection_type", "video");
        com.bytedance.android.livesdk.log.h.a().a("audience_connection_success", hashMap, new Object[]{new s().a("live_detail").b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("click"), s.class, Room.class});
    }

    public void c(String str, String str2) {
        if (this.q) {
            return;
        }
        this.q = true;
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(str, this.t ? "anchor" : "administrator", false, (List) null);
    }

    public void p() {
        if (this.f) {
            return;
        }
        this.f = true;
        HashMap hashMap = new HashMap();
        hashMap.put("link_type", String.valueOf(2));
        hashMap.put("guest_supported_vendor", String.valueOf(4));
        hashMap.put("position", String.valueOf(this.u));
        hashMap.put("layout", String.valueOf(8));
        ((ac) ZeusTransformUtils.preCheckCast(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).apply(this.s.getId(), this.s.getOwnerUserId(), hashMap).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$cjzASRPqa-Jj9f66gydc-4_Efn0
            public final void accept(Object obj) {
                p.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$p$nH8WUoybw0TVBBJPYo_IIX5_35c
            public final void accept(Object obj) {
                p.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        c cVar = (c) ZeusTransformUtils.preCheckCast(dVar.data, c.class, "com.byted.broadcast.lite");
        this.f = false;
        if (getViewInterface() == null || cVar == null) {
            return;
        }
        com.bytedance.android.live.linkpk.d.h().e = cVar.a;
        if (TextUtils.isEmpty(cVar.d)) {
            com.bytedance.android.live.linkpk.d.h().d = String.valueOf(cVar.a);
            com.bytedance.android.live.linkpk.d.h().f = false;
        } else {
            com.bytedance.android.live.linkpk.d.h().d = cVar.d;
            com.bytedance.android.live.linkpk.d.h().f = true;
        }
        com.bytedance.android.live.linkpk.d.h().h = cVar.c;
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 1);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g = 1;
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a();
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(cVar, this.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        this.f = false;
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(th);
        if (getViewInterface() != null && ZeusTransformUtils.instanceOf(th, Exception.class)) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c(th);
        }
    }

    public void a(long j, final String str, final int i) {
        if (this.r) {
            return;
        }
        this.r = true;
        ((y) ZeusTransformUtils.preCheckCast(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).reply(j, str, i, 8).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.a>>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.4
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.a> dVar) throws Exception {
                p.this.r = false;
                if (dVar == null || dVar.data == null) {
                    return;
                }
                com.bytedance.android.livesdk.chatroom.model.interact.a aVar = (com.bytedance.android.livesdk.chatroom.model.interact.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.a.class, "com.byted.broadcast.lite");
                if (i == dq.b.ordinal()) {
                    com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
                    h.m = aVar.e;
                    h.f4398c = aVar.a;
                    h.e = aVar.b;
                    if (TextUtils.isEmpty(aVar.g)) {
                        h.f = false;
                        h.d = String.valueOf(aVar.b);
                    } else {
                        h.f = true;
                        h.d = aVar.g;
                        h.a(aVar.g, Long.valueOf(aVar.b));
                        h.a(aVar.i, Long.valueOf(aVar.h));
                    }
                    h.i = aVar.f;
                    h.o = aVar.d;
                    p.this.u();
                }
                com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(str, i);
                ((a) ZeusTransformUtils.preCheckCast(p.this.getViewInterface(), a.class, "com.byted.broadcast.lite")).a(aVar, i);
            }
        }, new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.5
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public void a(Throwable th) throws Exception {
                p.this.r = false;
                com.bytedance.android.live.core.b_.a.b("ttlive_link", th);
                com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(str, i, th);
                if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                    p.this.a((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite"));
                } else {
                    ((a) ZeusTransformUtils.preCheckCast(p.this.getViewInterface(), a.class, "com.byted.broadcast.lite")).b_(th);
                }
            }
        });
    }

    public void a(a aVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.LINK_MIC.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
        }
        this.w.b("cmd_interact_state_change", this.z);
    }

    public void detachView() {
        if (2 == ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() || 1 == ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
            ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).leave(this.s.getId()).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(Functions.emptyConsumer(), new com.bytedance.android.live.liveinteract.api.c_.h());
        }
        this.w.c("cmd_interact_state_change", this.z);
        if (!this.t && ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0) {
            t();
        }
        super.detachView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar) {
        if (dVar == null || dVar.b() == null) {
            return;
        }
        a((v) ZeusTransformUtils.preCheckCast(dVar.b(), v.class, "com.byted.broadcast.lite"));
    }
}
