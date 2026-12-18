package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideCallback;
import com.bytedance.android.live.liveinteract.api.b.event.a;
import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApis;
import com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog;
import com.bytedance.android.live.network.b_;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.event.bc;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.chatroom.g_.a_.r;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.bt;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.cb;
import com.bytedance.android.livesdk.message.model.cf;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattlePrecisionMatcher;
import com.bytedance.android.livesdkapi.depend.model.live.BattleScorePair;
import com.bytedance.android.livesdkapi.depend.model.live.ChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ChannelInfoInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerFollowStrongGuideContent;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: LinkControlPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class n extends com.bytedance.android.livesdk.chatroom.presenter.n<a> implements k.a, g {

    /* renamed from: a, reason: collision with root package name */
    private int f5084a;

    /* renamed from: b, reason: collision with root package name */
    private c f5085b;
    private Room e;
    private boolean f;
    private boolean g;
    private LiveMode h;
    private boolean i;
    private boolean j;
    private i k;
    private t l;
    private LinkUserFollowGuideCallback m;
    private boolean n;
    private boolean o;
    private e p;

    /* compiled from: LinkControlPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends j {
        void a();

        void a(int i);

        void a(com.bytedance.android.livesdk.message.linker.e eVar);

        void a(bt btVar);

        void a(ca caVar);

        void a(String str, boolean z);

        void a_(Throwable th);

        void b(Throwable th);

        void d();

        void e();

        void f();

        void g();

        void h();

        void i();

        int k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Throwable th) throws Exception {
    }

    public /* synthetic */ void a(j jVar) {
        a((a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public n(Room room, boolean z, boolean z2, LiveMode liveMode, boolean z3, i iVar, LinkUserFollowGuideCallback linkUserFollowGuideCallback) {
        LinkUserFollowGuideCallback linkUserFollowGuideCallback2 = (LinkUserFollowGuideCallback) ZeusTransformUtils.wrapperContextForParams(linkUserFollowGuideCallback, LinkUserFollowGuideCallback.class, "com.byted.broadcast.lite");
        this.f5084a = 0;
        this.f5085b = c.h();
        this.n = false;
        this.p = new e() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.n.1
            public void a(Room room2, o oVar, int i, long j) {
                if (n.this.l != null) {
                    n.this.l.b(n.this.p);
                }
            }

            public void b(Throwable th, long j) {
                if (c.h().X) {
                    n.this.c.a("cmd_chiji_match_status", 0);
                }
                if (n.this.getViewInterface() != null) {
                    com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((a) ZeusTransformUtils.preCheckCast(n.this.getViewInterface(), a.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
                } else {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_server_error, "string", "ttlive_interact_server_error"));
                }
                n.this.c.a("data_pk_match_state", 0);
                if (n.this.l != null) {
                    n.this.l.b(n.this.p);
                }
            }
        };
        this.e = room;
        this.f = z;
        this.n = z2;
        this.h = liveMode;
        this.i = z3;
        this.k = iVar;
        this.m = linkUserFollowGuideCallback2;
    }

    public void a(long j) {
        if (getViewInterface() == null || this.g) {
            return;
        }
        this.g = true;
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getLinkmicInfoWithRtcInfo(j).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$gzqTlHqLB8nOc_VOmpt8D2Z7bxA
            public final void accept(Object obj) {
                n.this.i((d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$vqtca08EAfll1K4vwshy-_410gw
            public final void accept(Object obj) {
                n.this.j((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(d dVar) throws Exception {
        this.g = false;
        if (dVar == null || dVar.data == null) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_server_error, "string", "ttlive_interact_server_error"));
            HashMap hashMap = new HashMap();
            hashMap.put("error", "rtcResponse.data is Empty");
            com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(hashMap);
            return;
        }
        ((com.bytedance.android.livesdk.chatroom.o.b) ZeusTransformUtils.preCheckCast(this.k.r().c(), com.bytedance.android.livesdk.chatroom.o.b.class, "com.byted.broadcast.lite")).a(new f(((com.bytedance.android.livesdk.message.linker.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.message.linker.e.class, "com.byted.broadcast.lite")).a, ((com.bytedance.android.livesdk.message.linker.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.message.linker.e.class, "com.byted.broadcast.lite")).h));
        a((com.bytedance.android.livesdk.message.linker.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.message.linker.e.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Throwable th) throws Exception {
        int b2;
        this.g = false;
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class) && ((b2 = ((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b()) == 10001 || b2 == 31001)) {
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_server_error, "string", "ttlive_interact_server_error"));
    }

    private void a(com.bytedance.android.livesdk.message.linker.e eVar) {
        if (eVar.a == 5 || eVar.a == 8) {
            if (!eVar.a()) {
                HashMap hashMap = new HashMap();
                hashMap.put("error", "rtcResponse.data checkIsLegal is false");
                if (eVar.c == null) {
                    hashMap.put("errorMsg", "mainAnchorLinkmicInfo is null");
                } else {
                    hashMap.put("rtcExtInfo", eVar.c.a);
                    hashMap.put("linkmicIdStr", eVar.c.b);
                }
                com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(hashMap);
                return;
            }
            com.bytedance.android.livesdk.chatroom.model.interact.e eVar2 = new com.bytedance.android.livesdk.chatroom.model.interact.e();
            eVar2.f = eVar.c.b;
            eVar2.c = eVar.e;
            eVar2.i = eVar.c.a;
            eVar2.j = eVar.g;
            eVar2.k = eVar.f;
            a(eVar2, true, eVar.a, true, true, "");
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(eVar);
        }
    }

    public void a(a aVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.liveinteract.api.b.event.a.class).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$Iz4Y_hSCA4QWp4Pdx3PdOEy2vvM
            public final void accept(Object obj) {
                n.this.a((a) obj);
            }
        });
        if (this.d != null) {
            this.d.a(MessageType.LINK_MIC.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), this);
            this.d.a(MessageType.LINK_SETTING_NOTIFY_MESSAGE.getIntType(), this);
            this.d.a(MessageType.LINKMIC_CHANNEL_NOTIFY.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE_PRECISION_MATCH.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
            this.d.a(MessageType.LINKER.getIntType(), this);
        }
        final int a2 = a(this.e, this.h == LiveMode.THIRD_PARTY && this.f5085b.aB);
        if (this.f && ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_INTERACT_AUDIENCE_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getSetting(this.e.getId(), this.e.getOwner().getSecUid()).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$TZRbMnkZMhjulLHoubNZAysHNdI
                public final void accept(Object obj) {
                    n.this.a(a2, (d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$PDSEFS4i1m7RjKumi1b9FmCkKSw
                public final void accept(Object obj) {
                    n.i((Throwable) obj);
                }
            });
        }
        if (this.f && this.h == LiveMode.AUDIO) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getSetting(this.e.getId(), this.e.getOwner().getId()).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$CY9B9wM1tbt2qBTwv7_wE8YZj7Y
                public final void accept(Object obj) {
                    n.h((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$1WkYTdgHqgMPzAm4ktgXu-JDgeI
                public final void accept(Object obj) {
                    n.h((Throwable) obj);
                }
            });
        } else if (!this.f && (l.b(a2, 2) || l.b(a2, 8) || l.b(a2, 32))) {
            a();
        }
        if (this.f || l.b(a2, 64)) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAnchorLinkSetting(this.e.getId(), this.e.getOwner().getSecUid()).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$QyI2Dr2nY8dXOMw4hcKAYebmk5o
                public final void accept(Object obj) {
                    n.g((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$zwDDsko4knHACO1I8o21UWqOcec
                public final void accept(Object obj) {
                    n.g((Throwable) obj);
                }
            });
        }
        if (this.f || l.b(a2, 4)) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).getAnchorBattleSetting(this.e.getId(), this.e.getOwner().getSecUid(), this.e.getOwner().getId(), 0).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$gRqAYL-WnLffTTso2AGp0Uxy20M
                public final void accept(Object obj) {
                    n.f((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$8pTx3RjpgDLO3Who96qvOLjqocw
                public final void accept(Object obj) {
                    n.f((Throwable) obj);
                }
            });
        }
        if (this.f) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).getAnchorBattleSetting(this.e.getId(), this.e.getOwner().getSecUid(), this.e.getOwner().getId(), 1).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$FoRszMVEVdEbiSllxCZU57g0e10
                public final void accept(Object obj) {
                    n.e((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
                public final void accept(Object obj) {
                    ((Throwable) obj).printStackTrace();
                }
            });
        }
        com.bytedance.android.live.core.b_.a.c("ttlive_link", "room linkMap=" + this.e.linkMap);
        if (this.e.linkMap != null) {
            this.e.linkMap.containsKey(String.valueOf(9));
        }
        if (this.e.linkMap != null) {
            boolean containsKey = this.e.linkMap.containsKey(String.valueOf(5));
            Iterator it = com.bytedance.android.livesdk.chatroom.o.c.a.a().iterator();
            int i = 0;
            while (it.hasNext()) {
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")).intValue();
                if (intValue != 5 && this.e.linkMap.containsKey(String.valueOf(intValue))) {
                    i = intValue;
                }
            }
            int i2 = (i == 0 && containsKey) ? 5 : i;
            i iVar = this.k;
            if (iVar != null && iVar.s().c() != null) {
                ((com.bytedance.android.livesdk.chatroom.o.c) ZeusTransformUtils.preCheckCast(this.k.s().c(), com.bytedance.android.livesdk.chatroom.o.c.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.chatroom.o.e(i2, false));
            }
        }
        if (this.e.linkInitResult != null) {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, d dVar) throws Exception {
        if (dVar == null || dVar.data == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.model.interact.b bVar = (com.bytedance.android.livesdk.chatroom.model.interact.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.b.class, "com.byted.broadcast.lite");
        Iterator it = bVar.d.iterator();
        while (it.hasNext()) {
            r rVar = (r) ZeusTransformUtils.preCheckCast(it.next(), r.class, "com.byted.broadcast.lite");
            int i2 = rVar.a;
            if (i2 == 11) {
                com.bytedance.android.livesdk.ao.b.ey.setValue(Boolean.valueOf(rVar.a()));
                if (l.b(i, 32)) {
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_big_party_support_send_gift_to_linker", rVar.a());
                }
            } else if (i2 == 13) {
                com.bytedance.android.livesdk.ao.b.ez.setValue(Boolean.valueOf(rVar.a()));
                if (l.b(i, 2)) {
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_intimate_chat_support_send_gift_to_linker", rVar.a());
                }
            } else if (i2 == 18) {
                com.bytedance.android.livesdk.ao.b.eA.setValue(Boolean.valueOf(rVar.a()));
                if (l.b(i, 8)) {
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_audio_chat_support_send_gift_to_linker", rVar.a());
                }
            } else if (i2 == 40) {
                com.bytedance.android.livesdk.ao.b.gl.setValue(Boolean.valueOf(rVar.a()));
            } else if (i2 == 37) {
                com.bytedance.android.livesdk.ao.b.gh.setValue(Integer.valueOf(rVar.b));
            } else if (i2 != 38) {
                switch (i2) {
                    case 22:
                        com.bytedance.android.livesdk.ao.b.ew.setValue(Boolean.valueOf(rVar.a()));
                        break;
                    case 23:
                        com.bytedance.android.livesdk.ao.b.ex.setValue(Boolean.valueOf(rVar.a()));
                        break;
                    case 24:
                        com.bytedance.android.livesdk.ao.b.ev.setValue(Boolean.valueOf(rVar.a()));
                        c(rVar.a());
                        break;
                }
            } else {
                this.f5084a = rVar.b;
            }
        }
        if (!this.n && this.f && ((com.bytedance.android.livesdk.chatroom.model.interact.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.b.class, "com.byted.broadcast.lite")).a > 0 && this.h == LiveMode.VIDEO && com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.e()) {
            com.bytedance.android.live.linkpk.d.h().s = true;
            a(false, "auto");
        }
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(bVar.toString(), this.f);
        com.bytedance.android.livesdk.ao.b.et.setValue(Boolean.valueOf(bVar.b));
        com.bytedance.android.livesdk.ao.b.eu.setValue(Boolean.valueOf(bVar.c));
        com.bytedance.android.livesdk.ao.b.eH.setValue(Boolean.valueOf(bVar.g));
        com.bytedance.android.livesdk.ao.b.eG.setValue(Boolean.valueOf(bVar.f));
        com.bytedance.android.livesdk.ao.b.eF.setValue(Boolean.valueOf(bVar.e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(Throwable th) throws Exception {
        com.bytedance.android.live.core.b_.a.e("ttlive_link", "anchor fetchAudienceLinkSetting failed " + th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(d dVar) throws Exception {
        if (dVar == null || dVar.data == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.model.interact.b bVar = (com.bytedance.android.livesdk.chatroom.model.interact.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ao.b.eD.setValue(Boolean.valueOf(bVar.h));
        com.bytedance.android.livesdk.ao.b.eE.setValue(Boolean.valueOf(bVar.i));
        Iterator it = bVar.d.iterator();
        while (it.hasNext()) {
            r rVar = (r) ZeusTransformUtils.preCheckCast(it.next(), r.class, "com.byted.broadcast.lite");
            if (rVar.a == 23) {
                com.bytedance.android.livesdk.ao.b.ex.setValue(Boolean.valueOf(rVar.a()));
            }
        }
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(d dVar) throws Exception {
        if (dVar == null || dVar.data == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.g_.a_.f fVar = ((com.bytedance.android.livesdk.chatroom.g_.a_.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.g_.a_.e.class, "com.byted.broadcast.lite")).a;
        com.bytedance.android.livesdk.ao.b.eJ.setValue(Boolean.valueOf(fVar.a));
        com.bytedance.android.livesdk.ao.b.eK.setValue(Boolean.valueOf(fVar.b));
        com.bytedance.android.livesdk.ao.b.eL.setValue(Boolean.valueOf(fVar.c));
        com.bytedance.android.livesdk.ao.b.eC.setValue(Boolean.valueOf(fVar.d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(d dVar) throws Exception {
        if (dVar == null || dVar.data == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.g_.a_.b bVar = ((com.bytedance.android.livesdk.chatroom.g_.a_.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.g_.a_.a.class, "com.byted.broadcast.lite")).a;
        com.bytedance.android.livesdk.ao.b.eM.setValue(Boolean.valueOf(bVar.a));
        com.bytedance.android.livesdk.ao.b.eN.setValue(Long.valueOf(bVar.b));
        com.bytedance.android.livesdk.ao.b.eB.setValue(Boolean.valueOf(bVar.f));
        com.bytedance.android.livesdk.ao.b.gu.setValue(Boolean.valueOf(bVar.d));
        com.bytedance.android.livesdk.ao.b.gv.setValue(Boolean.valueOf(bVar.g));
        com.bytedance.android.livesdk.ao.b.gw.setValue(Boolean.valueOf(bVar.e));
        com.bytedance.android.livesdk.ao.b.gx.setValue(Boolean.valueOf(bVar.c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(d dVar) throws Exception {
        if (dVar == null || dVar.data == null || ((com.bytedance.android.livesdk.chatroom.g_.a_.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.g_.a_.a.class, "com.byted.broadcast.lite")).b == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.g_.a_.g gVar = ((com.bytedance.android.livesdk.chatroom.g_.a_.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.g_.a_.a.class, "com.byted.broadcast.lite")).b;
        com.bytedance.android.livesdk.ao.b.eP.setValue(Boolean.valueOf(gVar.a));
        com.bytedance.android.livesdk.ao.b.eQ.setValue(Integer.valueOf(gVar.b));
        com.bytedance.android.livesdk.ao.b.eR.setValue(Integer.valueOf(gVar.c));
    }

    private void e() {
        com.bytedance.android.livesdk.chatroom.model.interact.e eVar = this.e.linkInitResult;
        int i = this.e.linkMicScene;
        com.bytedance.android.live.core.b_.a.e("ttlive_link", "attach initResult=" + eVar.b + " accessToken=" + eVar.a + " initScene=" + i);
        if (TextUtils.isEmpty(eVar.a)) {
            return;
        }
        if (eVar.b > 0 || !TextUtils.isEmpty(eVar.f)) {
            a(eVar, i == 5 || i == 9 || i == 10, i, true, false, "");
            a();
        }
    }

    private void f() {
        ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).getAnchorBattleSetting(this.e.getId(), this.e.getOwner().getId(), this.e.getOwner().getUnionId(), 0).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$w-Lh91WFX5amXPGBtcEiNQx70Kk
            public final void accept(Object obj) {
                n.d((d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$XuQsJmogCwjOf7mH8rvhKFuwP9w
            public final void accept(Object obj) {
                n.e((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(d dVar) throws Exception {
        if (dVar == null || dVar.data == null) {
            return;
        }
        com.bytedance.android.livesdk.ao.b.eB.setValue(Boolean.valueOf(((com.bytedance.android.livesdk.chatroom.g_.a_.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.g_.a_.a.class, "com.byted.broadcast.lite")).a.f));
    }

    public void a() {
        Room room = this.e;
        if (room == null || room.getOwner() == null) {
            return;
        }
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getSetting(this.e.getId(), this.e.getOwner().getSecUid()).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$ra9EiB-DrZX57CgORFGxWqBR_qA
            public final void accept(Object obj) {
                n.this.c((d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$H7AuoSGGqoKcqaKebf6Uj26qlLM
            public final void accept(Object obj) {
                n.d((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(d dVar) throws Exception {
        if (dVar == null || dVar.data == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.model.interact.b bVar = (com.bytedance.android.livesdk.chatroom.model.interact.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(bVar.toString(), this.f);
        com.bytedance.android.livesdk.ao.b.eE.setValue(Boolean.valueOf(bVar.i));
        com.bytedance.android.livesdk.ao.b.eD.setValue(Boolean.valueOf(bVar.h));
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_voice_talk_apply_need_verify", bVar.h);
        com.bytedance.android.livesdk.ao.b.eu.setValue(Boolean.valueOf(bVar.c));
        com.bytedance.android.livesdk.ao.b.et.setValue(Boolean.valueOf(bVar.b));
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_video_talk_apply_need_verify", bVar.b);
        Iterator it = bVar.d.iterator();
        while (it.hasNext()) {
            r rVar = (r) ZeusTransformUtils.preCheckCast(it.next(), r.class, "com.byted.broadcast.lite");
            int i = rVar.a;
            if (i == 11) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_big_party_support_send_gift_to_linker", rVar.a());
            } else if (i == 13) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_intimate_chat_support_send_gift_to_linker", rVar.a());
            } else if (i == 18) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_audio_chat_support_send_gift_to_linker", rVar.a());
            } else if (i == 22) {
                com.bytedance.android.livesdk.ao.b.ew.setValue(Boolean.valueOf(rVar.a()));
            } else if (i == 24) {
                com.bytedance.android.livesdk.ao.b.ev.setValue(Boolean.valueOf(rVar.a()));
                c(rVar.a());
            } else if (i == 33) {
                com.bytedance.android.livesdk.ao.b.gf.setValue(Boolean.valueOf(rVar.a()));
            } else if (i == 28) {
                com.bytedance.android.livesdk.ao.b.gm.setValue(Boolean.valueOf(rVar.a()));
            } else if (i == 29) {
                com.bytedance.android.livesdk.ao.b.gn.setValue(Boolean.valueOf(rVar.a()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Throwable th) throws Exception {
        com.bytedance.android.live.core.b_.a.e("ttlive_link", "fetchAudienceLinkSetting failed " + th);
    }

    public void detachView() {
        t tVar = this.l;
        if (tVar != null) {
            tVar.b(this.p);
        }
        if (this.f && !TextUtils.isEmpty(this.f5085b.e)) {
            c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(this.f5085b.e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
            if (this.f && fVar == c.f.PK) {
                final long j = this.f5085b.f4368c;
                final long uptimeMillis = SystemClock.uptimeMillis();
                ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).finish(j, this.f5085b.N, 1, this.f5085b.Q, this.f5085b.p, this.f5085b.aI).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$raPb5yBnCjdYR5YWX_pt1ElSP2U
                    public final void accept(Object obj) {
                        n.this.a(j, uptimeMillis, (d) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$4DKEM6hYRCyojOWwoaoZXsWNTgo
                    public final void accept(Object obj) {
                        n.this.b(j, (Throwable) obj);
                    }
                });
            } else {
                a(this.f5085b.f4368c, "unusual_close");
            }
        }
        this.f5085b.g();
        super.detachView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j2, d dVar) throws Exception {
        a(j, "unusual_close");
        com.bytedance.android.live.liveinteract.api.c_.c.b(SystemClock.uptimeMillis() - j2);
        com.bytedance.android.live.liveinteract.api.c_.d.b(this.f5085b.l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(long j, Throwable th) throws Exception {
        a(j, "unusual_close");
        com.bytedance.android.live.liveinteract.api.c_.c.b(th);
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        int i;
        String str;
        i iVar;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            ca caVar = (ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite");
            int type = caVar.getType();
            if (type == 1) {
                com.bytedance.android.live.core.b_.a.c("ttlive_link", "TYPE_TURN_ON layout=" + caVar.h + " scene=" + caVar.O);
                this.j = true;
                if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(caVar)) {
                    boolean z = this.f;
                    if (z) {
                        a();
                        return;
                    }
                    i iVar2 = this.k;
                    if (iVar2 != null && !z) {
                        if (iVar2.s().c() != null) {
                            ((com.bytedance.android.livesdk.chatroom.o.c) ZeusTransformUtils.preCheckCast(this.k.s().c(), com.bytedance.android.livesdk.chatroom.o.c.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.chatroom.o.e(caVar.a(), false));
                        }
                        a(caVar);
                    }
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(8);
                } else if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.c(caVar)) {
                    if (this.e.getStreamType() != LiveMode.THIRD_PARTY || ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PC_AUDIENCE_INTERACT_ADAPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(2);
                        if (((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).U == 1 && !this.f) {
                            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_turn_on_audience_interact, "string", "ttlive_live_interact_guest_turn_on_audience_interact"));
                        }
                    }
                } else if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.b(caVar) && !this.f) {
                    com.bytedance.android.live.linkpk.d.h().a(caVar.P);
                    if (this.k.r().c() != null) {
                        ((com.bytedance.android.livesdk.chatroom.o.b) ZeusTransformUtils.preCheckCast(this.k.r().c(), com.bytedance.android.livesdk.chatroom.o.b.class, "com.byted.broadcast.lite")).a(new f(caVar.a(), caVar.Q));
                    }
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(32);
                    if (!this.f) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_turn_on_invite, "string", "ttlive_live_interact_guest_turn_on_invite"));
                    }
                }
                a();
                HashMap hashMap = new HashMap();
                hashMap.put("room_id", this.e.getIdStr());
                hashMap.put(NotificationCompat.CATEGORY_EVENT, "LinkControlPresenter LinkMicMessageExtra.TYPE_TURN_ON");
                hashMap.put("anchor_id", String.valueOf(this.e.getOwnerUserId()));
                com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", hashMap);
                return;
            }
            if (type == 4) {
                LinkControlWidget.r();
                com.bytedance.android.live.core.b_.a.c("ttlive_link", "TYPE_TURN_FINISH layout=" + caVar.h + " scene=" + caVar.O);
                if (caVar.s != 2) {
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(caVar);
                    return;
                }
                return;
            }
            if (type == 17) {
                if (this.f) {
                    return;
                }
                com.bytedance.android.live.core.b_.a.c("ttlive_link", "TYPE_SWITCH_SCENE layout=" + caVar.h + " scene=" + caVar.O);
                if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(caVar) && (iVar = this.k) != null) {
                    ((com.bytedance.android.livesdk.chatroom.o.c) ZeusTransformUtils.preCheckCast(iVar.s().c(), com.bytedance.android.livesdk.chatroom.o.c.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.chatroom.o.e(caVar.a(), false));
                    a(caVar);
                }
                if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.b(caVar) || com.bytedance.android.live.liveinteract.plantform.a.n.b.a() == null) {
                    return;
                }
                com.bytedance.android.live.liveinteract.plantform.a.n.b.a().switchScene(caVar);
                return;
            }
            if (type != 100 || caVar.s == 2 || this.f) {
                return;
            }
            com.bytedance.android.live.core.b_.a.c("ttlive_pk", "TYPE_ANCHOR_INTERACT_TURN_ON " + caVar.getMessageId());
            this.f5085b.at = true;
            this.f5085b.e = ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).L;
            f();
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).e();
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, cf.class)) {
            cf cfVar = (cf) ZeusTransformUtils.preCheckCast(bVar2, cf.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.i(cfVar.toString());
            Iterator it = cfVar.a.iterator();
            while (it.hasNext()) {
                r rVar = (r) ZeusTransformUtils.preCheckCast(it.next(), r.class, "com.byted.broadcast.lite");
                if (rVar != null) {
                    int i2 = rVar.a;
                    if (i2 == 4) {
                        com.bytedance.android.livesdk.ao.b.eC.setValue(Boolean.valueOf(rVar.a()));
                    } else if (i2 == 7) {
                        com.bytedance.android.livesdk.ao.b.eB.setValue(Boolean.valueOf(rVar.a()));
                    } else if (i2 == 13) {
                        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_intimate_chat_support_send_gift_to_linker", rVar.a());
                        au.a(rVar.a() ? ZeusTransformUtils.mapRes(R.string.ttlive_send_to_guest_switch_on, "string", "ttlive_send_to_guest_switch_on") : ZeusTransformUtils.mapRes(R.string.ttlive_send_to_guest_switch_off, "string", "ttlive_send_to_guest_switch_off"));
                    } else if (i2 == 24) {
                        com.bytedance.android.livesdk.ao.b.ev.setValue(Boolean.valueOf(rVar.a()));
                        b(rVar.a());
                        c(rVar.a());
                        a(rVar.a());
                    } else if (i2 != 33) {
                        if (i2 == 17) {
                            com.bytedance.android.livesdk.ao.b.eE.setValue(Boolean.valueOf(rVar.a()));
                        } else if (i2 == 18) {
                            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_audio_chat_support_send_gift_to_linker", rVar.a());
                            au.a(rVar.a() ? ZeusTransformUtils.mapRes(R.string.ttlive_send_to_guest_switch_on, "string", "ttlive_send_to_guest_switch_on") : ZeusTransformUtils.mapRes(R.string.ttlive_send_to_guest_switch_off, "string", "ttlive_send_to_guest_switch_off"));
                        } else {
                            switch (i2) {
                                case 9:
                                    com.bytedance.android.livesdk.ao.b.et.setValue(Boolean.valueOf(rVar.a()));
                                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_video_talk_apply_need_verify", rVar.a());
                                    break;
                                case 10:
                                    com.bytedance.android.livesdk.ao.b.eu.setValue(Boolean.valueOf(rVar.a()));
                                    break;
                                case 11:
                                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a("data_big_party_support_send_gift_to_linker", rVar.a());
                                    au.a(rVar.a() ? ZeusTransformUtils.mapRes(R.string.ttlive_send_to_guest_switch_on, "string", "ttlive_send_to_guest_switch_on") : ZeusTransformUtils.mapRes(R.string.ttlive_send_to_guest_switch_off, "string", "ttlive_send_to_guest_switch_off"));
                                    break;
                            }
                        }
                    } else if (!this.f) {
                        com.bytedance.android.livesdk.ao.b.gf.setValue(Boolean.valueOf(rVar.a()));
                        if (rVar.a()) {
                            i = R.string.ttlive_interact_anchor_open_camera;
                            str = "ttlive_interact_anchor_open_camera";
                        } else {
                            i = R.string.ttlive_interact_anchor_close_camera;
                            str = "ttlive_interact_anchor_close_camera";
                        }
                        au.a(ZeusTransformUtils.mapRes(i, "string", str));
                        com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager a2 = com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager.a.a();
                        if (a2 != null && !rVar.a() && a2.a(com.bytedance.android.live.linkpk.d.h().d)) {
                            a2.a(false, false, true, true, (com.bytedance.android.live.liveinteract.plantform.b.a) null);
                        }
                    }
                }
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, cb.class)) {
            int i3 = ((cb) ZeusTransformUtils.preCheckCast(bVar2, cb.class, "com.byted.broadcast.lite")).a;
            if (i3 != 1) {
                if (i3 == 0) {
                    new glide.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).d(((cb) ZeusTransformUtils.preCheckCast(bVar2, cb.class, "com.byted.broadcast.lite")).b).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$RlwlK72-D_Hrsv5EPa3sLQ_TFtQ
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            n.b(dialogInterface, i4);
                        }
                    }).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_confirm, "string", "ttlive_confirm")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$izPaJkIKIukzBxlDEfbf37XqUAA
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            n.a(dialogInterface, i4);
                        }
                    }).f();
                    return;
                }
                return;
            } else {
                if (this.f && ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).k() == 0 && c.h().f4368c == 0) {
                    com.bytedance.android.live.linkpk.d.h().g = true;
                    a(true, "auto");
                    return;
                }
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bt.class)) {
            if (this.f) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((bt) ZeusTransformUtils.preCheckCast(bVar2, bt.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bz.class)) {
            if (!this.f && ((bz) ZeusTransformUtils.preCheckCast(bVar2, bz.class, "com.byted.broadcast.lite")).c == 3) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a();
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ch.class)) {
            ch chVar = (ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite");
            if (chVar.a == 27 && ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_LINK_FOLLOW_GUIDE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !this.o) {
                this.o = true;
                new k((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (LifecycleOwner) ZeusTransformUtils.preCheckCast(getViewInterface(), LifecycleOwner.class, "com.byted.broadcast.lite"), chVar.u, this.m, this).show();
                a(chVar.u);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    private void a(boolean z) {
        if (!((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().g() || z) {
            return;
        }
        this.c.a("data_interact_number_dot_show", "");
        this.c.a("data_audio_talk_dot_with_number_show", "");
        this.c.a("data_video_talk_dot_with_number_show", "");
    }

    private void a(ca caVar) {
        if (!this.f) {
            if (((Room) ZeusTransformUtils.preCheckCast(this.k.a().a(), Room.class, "com.byted.broadcast.lite")).linkerDetail == null) {
                ((Room) ZeusTransformUtils.preCheckCast(this.k.a().a(), Room.class, "com.byted.broadcast.lite")).linkerDetail = new LinkerDetail();
            }
            ArrayList arrayList = new ArrayList();
            if (!CollectionUtils.isEmpty(caVar.Q)) {
                Iterator it = caVar.Q.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")).intValue()));
                }
            }
            ((Room) ZeusTransformUtils.preCheckCast(this.k.a().a(), Room.class, "com.byted.broadcast.lite")).linkerDetail.playModes = arrayList;
        }
        if (CollectionUtils.isEmpty(caVar.Q)) {
            return;
        }
        Iterator it2 = caVar.Q.iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(it2.next(), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (intValue == 24 || intValue == 25 || intValue == 26) {
                this.c.a("data_room_audio_chat_play_mode", Integer.valueOf(Long.valueOf(intValue).intValue()));
                return;
            }
        }
    }

    private void b(boolean z) {
        int i;
        String str;
        if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().g()) {
            if (z) {
                i = R.string.ttlive_admin_operate_guest_switch_on;
                str = "ttlive_admin_operate_guest_switch_on";
            } else {
                i = R.string.ttlive_admin_operate_guest_switch_off;
                str = "ttlive_admin_operate_guest_switch_off";
            }
            au.a(ZeusTransformUtils.mapRes(i, "string", str));
        }
    }

    private void c(boolean z) {
        if (this.f && z) {
            this.c.a("data_talk_room_admin_allowed_flag", true);
        }
    }

    public void a(boolean z, String str) {
        a(false, z, 0, str);
    }

    private void a(final boolean z, boolean z2, int i, final String str) {
        int i2;
        int i3;
        if (this.g || getViewInterface() == null) {
            return;
        }
        if (((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).k() != 0) {
            com.bytedance.android.live.core.b_.a.e("ttlive_link", "intercept current mode " + ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).k() + ", targetMode " + i);
            return;
        }
        if (((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isMatching()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_cannot_interact_while_pking, "string", "ttlive_live_interact_cannot_interact_while_pking"));
            return;
        }
        this.g = true;
        int i4 = this.e.isLiveTypeAudio() ? 8 : 1;
        if (i == 1) {
            i3 = 9;
            i2 = 64;
        } else if (i == 2) {
            i3 = 10;
            i2 = 32;
        } else if (this.e.isLiveTypeAudio()) {
            i2 = i4;
            i3 = 5;
        } else {
            i2 = i4;
            i3 = 4;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        final int i5 = i3;
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApis) ZeusTransformUtils.preCheckCast(b.a().a(LinkApis.class), LinkApis.class, "com.byted.broadcast.lite")).initV2(this.e.getId(), 4, i2, z2, i3, String.valueOf(i3), i2 == 1 ? z2 ? 2 : 1 : 0).as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$yYKeAe5NqJJep4c-oToxxMiFuPs
            public final void accept(Object obj) {
                n.this.a(currentTimeMillis, z, i5, str, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$hlLMcXWMhYykWNPptklvT7BHGVc
            public final void accept(Object obj) {
                n.this.a(currentTimeMillis, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, boolean z, int i, String str, d dVar) throws Exception {
        this.g = false;
        com.bytedance.android.livesdk.chatroom.model.interact.e eVar = (com.bytedance.android.livesdk.chatroom.model.interact.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.e.class, "com.byted.broadcast.lite");
        if (eVar == null) {
            return;
        }
        com.bytedance.android.live.liveinteract.plantform.g.d.a("init success" + GsonHelper.get().toJson(eVar));
        com.bytedance.android.live.linkpk.d.h().a(eVar.k);
        if (!TextUtils.isEmpty(eVar.a) && (eVar.b > 0 || !TextUtils.isEmpty(eVar.f))) {
            com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.f(System.currentTimeMillis() - j);
            a(eVar, z, i, false, false, str);
        } else {
            com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.d(new Exception("response invalid"), System.currentTimeMillis() - j);
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a_(new Exception());
        }
        if (CollectionUtils.isEmpty(eVar.l)) {
            return;
        }
        ((Room) ZeusTransformUtils.preCheckCast(this.k.a().a(), Room.class, "com.byted.broadcast.lite")).linkInitResult = eVar;
        Iterator it = eVar.l.iterator();
        while (it.hasNext()) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (intValue == 24 || intValue == 25 || intValue == 26) {
                this.c.a("data_room_audio_chat_play_mode", Integer.valueOf(intValue));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, Throwable th) throws Exception {
        this.g = false;
        a(th);
        com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.d(th, System.currentTimeMillis() - j);
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a_(th);
    }

    private void a(com.bytedance.android.livesdk.chatroom.model.interact.e eVar, boolean z, int i, boolean z2, boolean z3, String str) {
        com.bytedance.android.live.core.b_.a.e("ttlive_link", "onInitV2Success " + z + " " + i + " " + z2 + " " + z3);
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        if (TextUtils.isEmpty(eVar.f)) {
            h.d = String.valueOf(eVar.b);
            h.d(String.valueOf(eVar.b));
        } else {
            h.d(eVar.f);
            h.d = eVar.f;
        }
        h.h = eVar.c;
        h.c(eVar.i);
        h.j = eVar.j;
        com.bytedance.android.live.linkpk.d.h().a(eVar.k);
        i iVar = this.k;
        if (iVar != null) {
            ((com.bytedance.android.livesdk.chatroom.o.c) ZeusTransformUtils.preCheckCast(iVar.s().c(), com.bytedance.android.livesdk.chatroom.o.c.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.chatroom.o.d(i, z2, eVar.i, eVar.j));
        }
        if (this.e.isLiveTypeAudio()) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(8);
        } else if (i == 8) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(32);
        } else {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(2);
            if (((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).k() == 2) {
                com.bytedance.android.livesdk.ak.a.a().a(new v(14));
            }
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 2);
        ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().j().subscribe(new com.bytedance.android.livesdk.user.g());
        if (z) {
            a(eVar, i, z3);
        } else if (i == 4) {
            InteractAudienceAnchorLog.f5395a.b(str);
        } else if (i == 8 || i == 12) {
            HashMap hashMap = new HashMap();
            hashMap.put("live_type", "video_live");
            hashMap.put("function_type", "radio");
            if (i == 12) {
                hashMap.put("function_type", "party");
            }
            if (eVar.l != null && eVar.l.contains(1)) {
                hashMap.put("play_type", "video_friend");
            }
            hashMap.put("is_camera_allow", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gf.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
            hashMap.put("shoot_way", "live_take_page");
            h.a().a("anchor_audience_connection_open_success", hashMap, new Object[]{Room.class});
        }
        if (z2) {
            this.c.a("data_room_shoot_way_exact", "live_take_page");
        }
    }

    private void a(com.bytedance.android.livesdk.chatroom.model.interact.e eVar, int i, boolean z) {
        HashMap hashMap = new HashMap();
        if (this.e.linkInitResult != null) {
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.c(hashMap);
        }
        hashMap.put("live_type", "voice_live");
        hashMap.put("room_type", "radio");
        if (z) {
            hashMap.put("is_continue", "continue");
        }
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(hashMap, Integer.valueOf(i));
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(hashMap);
        h.a().a("anchor_audience_connection_open_success", hashMap, new Object[]{new s().a("live_detail").b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("click"), Room.class});
    }

    public void a(com.bytedance.android.live.liveinteract.api.b.event.a aVar) {
        if (getViewInterface() == null) {
            return;
        }
        int i = aVar.f4414a;
        if (i == 1) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d();
        } else {
            if (i != 2) {
                return;
            }
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).f();
        }
    }

    private void a(long j, String str) {
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).finishV3(j, l.b(((Integer) ZeusTransformUtils.preCheckCast(this.c.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 2) ? 1 : 0, str).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$AqJvx5qa5f7UCgErbWEG9uYQAzc
            public final void accept(Object obj) {
                n.this.b((d) obj);
            }
        }, new $$Lambda$J0Y3_DLb__nbN7XB_v_9jjpkPnQ(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(d dVar) throws Exception {
        this.c.a("cmd_inroompk_state_change", new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b(2));
    }

    public void a(int i) {
        final long currentTimeMillis = System.currentTimeMillis();
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).checkPermissionV3(this.e.getId(), i).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$7lvpFFpsQ6MAYICdZ1CW4xXNxys
            public final void accept(Object obj) {
                n.this.b(currentTimeMillis, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$ZbXVlMTy581d3KSMC4zDRGUsY-g
            public final void accept(Object obj) {
                n.this.c((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(long j, d dVar) throws Exception {
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).i();
        com.bytedance.android.live.liveinteract.api.c_.c.d(System.currentTimeMillis() - j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Throwable th) throws Exception {
        a(th);
        com.bytedance.android.live.liveinteract.api.c_.c.d(th);
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(th);
    }

    public int a(Room room, boolean z) {
        int i;
        this.e = room;
        if (z) {
            return 0;
        }
        if (!room.isLiveTypeAudio() && (this.e.linkMap == null || this.e.linkMap.size() >= 2 || !this.e.linkMap.containsKey(String.valueOf(8)))) {
            if (l.b(((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).k(), 32)) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).h();
            }
            this.c.a("cmd_video_talkroom_state_change", new bc(1));
        }
        if (this.e.linkMap != null) {
            Map map = this.e.linkMap;
            if (map.containsKey(String.valueOf(8)) || map.containsKey(String.valueOf(12))) {
                if (this.k.r().c() != null) {
                    ArrayList arrayList = new ArrayList();
                    if (room.linkerDetail != null && room.linkerDetail.playModes != null) {
                        Iterator it = room.linkerDetail.playModes.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf((int) ((Long) ZeusTransformUtils.preCheckCast(it.next(), Long.class, "com.byted.broadcast.lite")).longValue()));
                        }
                    }
                    if (map.containsKey(String.valueOf(12))) {
                        com.bytedance.android.livesdk.chatroom.o.b bVar = (com.bytedance.android.livesdk.chatroom.o.b) ZeusTransformUtils.preCheckCast(this.k.r().c(), com.bytedance.android.livesdk.chatroom.o.b.class, "com.byted.broadcast.lite");
                        if (room.linkerDetail == null) {
                            arrayList = null;
                        }
                        bVar.a(new com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent(12, arrayList));
                    } else {
                        com.bytedance.android.livesdk.chatroom.o.b bVar2 = (com.bytedance.android.livesdk.chatroom.o.b) ZeusTransformUtils.preCheckCast(this.k.r().c(), com.bytedance.android.livesdk.chatroom.o.b.class, "com.byted.broadcast.lite");
                        if (room.linkerDetail == null) {
                            arrayList = null;
                        }
                        bVar2.a(new com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent(8, arrayList));
                    }
                }
                com.bytedance.android.live.linkpk.d.h().a((Boolean) true);
                com.bytedance.android.live.linkpk.d.h().a(this.e.isSupportCamera());
                int a2 = l.a(0, 32);
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(32);
                return a2;
            }
            i = map.containsKey(String.valueOf(1)) ? l.a(0, 4) : 0;
            if (map.containsKey(String.valueOf(7))) {
                i = l.a(i, 64);
            }
        } else {
            i = 0;
        }
        com.bytedance.android.live.core.b_.a.c("ttlive_link", "syncRoomStats isWithLinkMic " + this.e.isWithLinkMic());
        if (this.e.isWithLinkMic()) {
            if (this.e.getLinkMicInfo() != null && (this.e.getStreamType() != LiveMode.THIRD_PARTY || this.f || ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PC_ANCHOR_INTERACT_ADAPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue())) {
                c h = c.h();
                RoomLinkInfo linkMicInfo = this.e.getLinkMicInfo();
                h.a(linkMicInfo, this.e);
                if (!this.f && linkMicInfo != null && linkMicInfo.battleSetting != null && linkMicInfo.battleSetting.matchType == 2) {
                    return i;
                }
            }
            com.bytedance.android.live.linkpk.d.h().a((Boolean) true);
            if (this.e.isLiveTypeAudio()) {
                i = l.a(i, 8);
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(8);
            } else if (this.e.getStreamType() != LiveMode.THIRD_PARTY || ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PC_AUDIENCE_INTERACT_ADAPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                i = l.a(i, 2);
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(2);
            }
        }
        if (this.e.getLinkMicInfo() != null) {
            if (this.e.getStreamType() == LiveMode.THIRD_PARTY && !this.f && !((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PC_ANCHOR_INTERACT_ADAPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return i;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("room_id", this.e.getIdStr());
            hashMap.put(NotificationCompat.CATEGORY_EVENT, "LinkControlPresenter syncRoomStats");
            hashMap.put("anchor_id", String.valueOf(this.e.getOwnerUserId()));
            hashMap.put("link_mic", GsonHelper.get().toJson(this.e.getLinkMicInfo()));
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", hashMap);
            c h2 = c.h();
            RoomLinkInfo linkMicInfo2 = this.e.getLinkMicInfo();
            h2.e = linkMicInfo2.guestId;
            h2.a(linkMicInfo2, this.e);
            if (linkMicInfo2 != null) {
                ChannelInfoInRoom channelInfoInRoom = linkMicInfo2.channelInfo;
                if ((linkMicInfo2.battleSetting != null && linkMicInfo2.battleSetting.matchType == 2) || h2.f4368c <= 0 || channelInfoInRoom == null) {
                    return i;
                }
                if (((ChannelInfo) channelInfoInRoom).dimension == 1 && ((ChannelInfo) channelInfoInRoom).layout == 4) {
                    this.f5085b.at = false;
                    this.f5085b.ap = true;
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).e();
                }
            }
        }
        if (this.f) {
            com.bytedance.android.livesdk.ao.b.r.setValue(Integer.valueOf(this.e.getOwner().getLinkMicStats()));
            ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).cutShortCount().as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$zRei-vLlhfJ0GcHhsqjXeqphNok
                public final void accept(Object obj) {
                    n.a((d) obj);
                }
            }, new $$Lambda$J0Y3_DLb__nbN7XB_v_9jjpkPnQ(this));
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.bd.setValue(Integer.valueOf(((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.a.class, "com.byted.broadcast.lite")).f5034a));
        com.bytedance.android.livesdk.ao.b.j.setValue(Integer.valueOf(((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.a.class, "com.byted.broadcast.lite")).f5035b));
        com.bytedance.android.livesdk.ao.b.l.setValue(br.b(System.currentTimeMillis()));
    }

    public void a(Room room) {
        if (this.f) {
            return;
        }
        int a2 = a(room, false);
        if (l.b(a2, 2) || l.b(a2, 8) || l.b(a2, 32)) {
            a();
        }
        if (this.c != null) {
            this.c.a("data_interact_update_room_done", room);
        }
    }

    public void b(Room room) {
        if (getViewInterface() == null) {
            return;
        }
        final long uptimeMillis = SystemClock.uptimeMillis();
        ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).battleStats(room.getOwner().getId(), room.getId()).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$YaGJ0vEbGB09fvFgZOtOEOYKmmA
            public final void accept(Object obj) {
                n.this.a(uptimeMillis, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$F07_GJw-JNgr6nIA9aRHUtk92M0
            public final void accept(Object obj) {
                n.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, d dVar) throws Exception {
        com.bytedance.android.live.liveinteract.api.c_.c.c(SystemClock.uptimeMillis() - j);
        this.f5085b.a("cmd_log_link", "LinkControlPresenter getBattleStats" + GsonHelper.get().toJson(dVar));
        this.f5085b.a((RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite"), this.e).a("data_pk_current_room_interact_info", dVar);
        RoomLinkInfo roomLinkInfo = (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite");
        if (roomLinkInfo != null && roomLinkInfo.battleSetting != null && roomLinkInfo.battleSetting.matchType != 2) {
            ChannelInfoInRoom channelInfoInRoom = roomLinkInfo.channelInfo;
            if (roomLinkInfo.channelId <= 0 || channelInfoInRoom == null) {
                return;
            }
            if (((ChannelInfo) channelInfoInRoom).dimension == 1 && ((ChannelInfo) channelInfoInRoom).layout == 4) {
                this.f5085b.at = false;
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).e();
            }
        }
        if (roomLinkInfo == null || roomLinkInfo.battleScorePairList == null || roomLinkInfo.battleScorePairList.isEmpty()) {
            return;
        }
        Iterator it = roomLinkInfo.battleScorePairList.iterator();
        while (it.hasNext()) {
            BattleScorePair battleScorePair = (BattleScorePair) ZeusTransformUtils.preCheckCast(it.next(), BattleScorePair.class, "com.byted.broadcast.lite");
            if (battleScorePair.userId == this.e.getOwner().getId()) {
                i a2 = i.b.a(this.c, 0L);
                if (a2 != null) {
                    a2.z().a(Boolean.valueOf(!battleScorePair.scoreRelative));
                    a2.B().a(Boolean.valueOf(battleScorePair.isHugeRewardPk));
                }
                if (battleScorePair.roomLikeTrigger && !this.f5085b.I) {
                    this.f5085b.a("cmd_pk_team_task_like_bonus", (Object) 0);
                    this.f5085b.I = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        a(th);
        com.bytedance.android.live.liveinteract.api.c_.c.c(th);
    }

    public void a(final Long l) {
        if (getViewInterface() == null || l.longValue() == 0) {
            return;
        }
        ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getLinkAnchorList(l.longValue(), 2L, 0L, -1L, 7, !this.f, "multi_anchor_sei_back_up").as(r()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$n$3wKogCyELbM528Stn0s3IWlKpjU
            public final void accept(Object obj) {
                n.this.a(l, (d) obj);
            }
        }, new $$Lambda$J0Y3_DLb__nbN7XB_v_9jjpkPnQ(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l, d dVar) throws Exception {
        if (dVar.data == null || ((com.bytedance.android.live.liveinteract.multianchor.g.f) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.multianchor.g.f.class, "com.byted.broadcast.lite")).f5659a == null || ((com.bytedance.android.live.liveinteract.multianchor.g.f) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.multianchor.g.f.class, "com.byted.broadcast.lite")).f5659a.size() < 2) {
            return;
        }
        this.f5085b.f4368c = l.longValue();
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).g();
    }

    public void a(LinkAutoMatchModel linkAutoMatchModel, int i) {
        if (linkAutoMatchModel.getRivalRoom() == null || linkAutoMatchModel.getRivalRoom().getOwner() == null || this.e == null) {
            return;
        }
        this.f5085b.j = 300;
        this.f5085b.l = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_pk_invite, "string", "ttlive_live_pk_invite"));
        this.f5085b.e = linkAutoMatchModel.getRivalRoom().getOwner().getId();
        if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() != null) {
            this.l = com.bytedance.android.live.liveinteract.plantform.a.j.e.a().h();
        }
        t tVar = this.l;
        if (tVar != null) {
            tVar.a(this.p);
            this.l.a(this.e.getId(), linkAutoMatchModel.getRivalRoom().getId(), 0, i, linkAutoMatchModel.getRivalRoom().getOwner().getSecUid(), linkAutoMatchModel.getRivalRoom(), this.f5085b.l, 300, 0);
        }
    }

    public void a(BattlePrecisionMatcher battlePrecisionMatcher) {
        if (TextUtils.equals(this.e.getOwner().getId(), this.f5085b.aO)) {
            this.f5085b.j = 300;
            this.f5085b.l = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_pk_invite, "string", "ttlive_live_pk_invite"));
            this.f5085b.e = battlePrecisionMatcher.userId;
            this.f5085b.am = battlePrecisionMatcher.room;
            if (com.bytedance.android.live.liveinteract.plantform.a.j.e.a() != null) {
                this.l = com.bytedance.android.live.liveinteract.plantform.a.j.e.a().h();
            }
            t tVar = this.l;
            if (tVar != null) {
                tVar.a(this.p);
                this.l.a(this.e.getId(), battlePrecisionMatcher.room.getId(), 0, 3, battlePrecisionMatcher.room.getOwner().getId(), battlePrecisionMatcher.room, this.f5085b.l, 300, 0);
                HashMap hashMap = new HashMap();
                hashMap.put("is_oncemore", "0");
                hashMap.put("connection_type", "match_bell");
                hashMap.put("request_id", this.f5085b.i());
                h.a().a("connection_invite", hashMap, new Object[]{new com.bytedance.android.livesdk.log.model.i().a(300), c.h().l(), Room.class});
            }
            this.f5085b.m();
        }
    }

    public void a(com.bytedance.android.live.liveinteract.multianchor.g.a aVar) {
        if (aVar.f5650b == null || aVar.f5650b.getOwner() == null || this.e == null) {
            return;
        }
        this.f5085b.an = aVar.f5650b;
        boolean d = com.bytedance.android.live.liveinteract.multianchor.manager.a.a().d();
        this.f5085b.P = com.bytedance.android.live.liveinteract.multianchor.manager.a.a().d() ? 1L : 0L;
        if (com.bytedance.android.live.liveinteract.plantform.a.i.f.a() != null) {
            this.l = com.bytedance.android.live.liveinteract.plantform.a.i.f.a().e();
        }
        t tVar = this.l;
        if (tVar != null) {
            tVar.a(this.p);
            this.l.a(this.e.getId(), aVar.f5650b.getId(), 0, 1, aVar.f5650b.getOwner().getSecUid(), aVar.f5650b, "", 0, d ? 1 : 0);
        }
    }

    public boolean m_() {
        return this.j;
    }

    public void c() {
        this.j = false;
    }

    public void d() {
        this.o = false;
    }

    private void a(LinkerFollowStrongGuideContent linkerFollowStrongGuideContent) {
        HashMap hashMap = new HashMap();
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(hashMap, currentScene);
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(hashMap, Integer.valueOf(currentScene));
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.b(hashMap, linkerFollowStrongGuideContent.fromUserType);
        hashMap.put("action_type", "click");
        hashMap.put("to_user_id", String.valueOf(linkerFollowStrongGuideContent.user.getId()));
        h.a().a("livesdk_guest_connection_follow_popup_show", hashMap, new Object[]{new s(), Room.class});
    }
}
