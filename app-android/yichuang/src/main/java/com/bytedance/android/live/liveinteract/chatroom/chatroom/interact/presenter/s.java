package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.pk.b.b;
import com.bytedance.android.live.liveinteract.pk.LinkPkState;
import com.bytedance.android.live.liveinteract.pk.PkEndAction;
import com.bytedance.android.live.liveinteract.pk.PkEndOptimizeAction;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.bo;
import com.bytedance.android.livesdk.message.model.bp;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdk.message.model.bx;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleOperationalPlay;
import com.bytedance.android.livesdkapi.depend.model.live.BattleScorePair;
import com.bytedance.android.livesdkapi.depend.model.live.BattleScorePairInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTask;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTaskInfo;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: LinkPkPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class s extends n<a> implements Observer<d>, g {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5107a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5108b;
    private Room e;
    private boolean f;
    private boolean h;
    private b j;
    private Disposable k;
    private Disposable l;
    private Disposable m;
    private Disposable o;
    private Disposable p;
    private Disposable q;
    private final e i = new e();
    private List<BattleScorePair> n = new ArrayList();
    private Handler r = null;
    private boolean s = false;
    private boolean t = false;
    private c g = c.h();

    /* compiled from: LinkPkPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends j {
        void b();

        void c();

        void d();

        void e();

        void f();

        void g();
    }

    private void j() {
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

    public s(com.bytedance.ies.sdk.widgets.a aVar) {
        this.f5108b = aVar;
        this.e = (Room) ZeusTransformUtils.preCheckCast(this.f5108b.e("data_room"), Room.class, "com.byted.broadcast.lite");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.f5108b.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.f = booleanValue;
        this.j = new b(booleanValue, this.e, this.g);
    }

    public void a(d dVar) {
        if (dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        if (a2.equals("cmd_pk_finish")) {
            k();
        } else if (a2.equals("cmd_pk_open_another_pk")) {
            this.i.a(c.f.FINISHED);
            f();
        }
    }

    public void a(a aVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.LINK_MIC.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE_FINISH.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE_TEAM_TASK.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE_FRONT_RANK.getIntType(), this);
            this.d.a(MessageType.LINKER.getIntType(), this);
        }
        this.g.a("data_pk_relative_score", "").a("data_pk_anchor_score", 0).a("data_pk_guest_score", 0).a("data_pk_result", c.e.UNFINISHED).b("cmd_pk_finish", this).b("cmd_pk_open_another_pk", this);
        i a2 = i.b.a(this.f5108b, 0L);
        if (a2 != null) {
            a2.A().a(false);
            a2.B().a(false);
        }
        this.g.I = false;
        if (this.f && !this.g.i && !this.g.bf) {
            f();
        } else {
            if (this.f || this.g.f4368c <= 0 || this.g.j <= 0) {
                return;
            }
            this.g.a("cmd_log_link", "Entered_Pk_Halfway");
            c(false);
        }
    }

    public void detachView() {
        if (this.d != null) {
            this.d.a(this);
        }
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
            this.k = null;
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
            this.l = null;
        }
        Disposable disposable3 = this.o;
        if (disposable3 != null) {
            disposable3.dispose();
            this.o = null;
        }
        Disposable disposable4 = this.q;
        if (disposable4 != null) {
            disposable4.dispose();
            this.q = null;
        }
        Disposable disposable5 = this.p;
        if (disposable5 != null) {
            disposable5.dispose();
            this.p = null;
        }
        this.g.a(this);
        super.detachView();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        int i;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            ca caVar = (ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite");
            if (caVar.g != 0) {
                this.g.f4368c = caVar.g;
                this.f5108b.a("data_interact_debug_info", new com.bytedance.android.live.liveinteract.api.b.event.b(true, ""));
            }
            switch (caVar.getType()) {
                case TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_FAILED /* 202 */:
                    if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_MESSAGE_UPDATE_OPT.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        this.n.clear();
                        this.n.addAll(caVar.r);
                        return;
                    } else {
                        a(caVar.r);
                        return;
                    }
                case TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_CANCELED /* 203 */:
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d();
                    return;
                case 204:
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).e();
                    return;
                default:
                    return;
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar2, br.class)) {
            final br brVar = (br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite");
            this.g.bn = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a;
            this.g.az = "normal";
            this.f5107a = false;
            c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
            if (!this.f && (fVar == c.f.PENAL || fVar == c.f.FINISHED)) {
                this.g.ap = true;
            }
            if (brVar.f != null && brVar.f.operationalPlayType == BattleOperationalPlay.OperationalPlayType.OperationalPlayType_MultipleMatches3.ordinal() && brVar.timestamp < brVar.a.startTimeMs) {
                long j = brVar.a.startTimeMs - brVar.timestamp;
                if (this.r == null) {
                    if (brVar.f.multipleMatches3.currentMatch == 1) {
                        this.g.a("data_pk_operational_play_ready_time", Long.valueOf(j));
                    }
                    Handler handler = new Handler();
                    this.r = handler;
                    handler.postDelayed(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$Ic9N-ljDBIkrOdOWS2tdA_okrmI
                        @Override // java.lang.Runnable
                        public final void run() {
                            s.this.b(brVar);
                        }
                    }, j);
                }
            } else {
                a(brVar);
            }
            if (brVar.c == null || !brVar.c.enableTask) {
                return;
            }
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c();
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bo.class)) {
            final BattleSetting battleSetting = ((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).a;
            this.g.bn = battleSetting;
            if (((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).b != null) {
                this.g.aa = ((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).b;
            }
            if (((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).c != null) {
                this.g.s = ((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).c;
            }
            if (((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).d == bo.a.f.ordinal()) {
                return;
            }
            boolean z = ((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).d == bo.a.g.ordinal();
            final bo boVar = (bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite");
            if ((((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_HANDLE_BATTLE_FINISH_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() & (!this.f5107a)) && ((boVar.d == bo.a.a.ordinal() || boVar.d == bo.a.g.ordinal()) && this.i.a() == c.f.OPERATIONAL_PLAY && boVar.c != null && boVar.c.multipleMatches3 != null && boVar.i == bo.b.c.ordinal())) {
                this.g.aa = boVar.b;
                this.g.r = boVar.h;
                this.g.s = boVar.c;
                if (boVar != null && boVar.h != null && boVar.h.containsKey(this.e.getOwnerUserId())) {
                    int i2 = ((BattleUserInfo) ZeusTransformUtils.preCheckCast(boVar.h.get(this.e.getOwnerUserId()), BattleUserInfo.class, "com.byted.broadcast.lite")).pkResult;
                    if (i2 == BattleUserInfo.PKResult.PKUnCompute.ordinal()) {
                        this.g.a("data_pk_result", c.e.UNFINISHED);
                    } else if (i2 == BattleUserInfo.PKResult.PKVictory.ordinal()) {
                        this.g.a("data_pk_result", c.e.LEFT_WON);
                    } else if (i2 == BattleUserInfo.PKResult.PKFail.ordinal()) {
                        this.g.a("data_pk_result", c.e.RIGHT_WON);
                    } else if (i2 == BattleUserInfo.PKResult.PKTie.ordinal()) {
                        this.g.a("data_pk_result", c.e.EVEN);
                    }
                }
                if (boVar.c.multipleMatches3.end) {
                    this.g.a("cmd_pk_team_task_instant_kill", (Object) 0);
                    a((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite"));
                    Disposable disposable = this.p;
                    if (disposable != null) {
                        disposable.dispose();
                        this.p = null;
                    }
                    this.p = ((y) ZeusTransformUtils.preCheckCast(Observable.timer(3000L, TimeUnit.MILLISECONDS).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$AsPvVdmX-SiylWrHTQ7w3TXlobw
                        public final void accept(Object obj) {
                            s.this.a(battleSetting, boVar, (Long) obj);
                        }
                    });
                } else {
                    a((com.bytedance.android.live.liveinteract.pk.b) new k((RoomLinkInfo) null, (com.bytedance.android.livesdk.message.model.j) null, boVar, boVar.timestamp));
                }
                if (boVar.a != null) {
                    this.g.w = boVar.a.punishStartTimeMs;
                    return;
                }
                return;
            }
            if (battleSetting != null) {
                long j2 = battleSetting.startTimeMs + (battleSetting.duration * 1000);
                this.g.a("cmd_log_link", ((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).timestamp + ", endTime:" + j2 + ", isSecKill:" + z);
                if (((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).timestamp / 1000 < j2 / 1000 && !z) {
                    if (this.f) {
                        return;
                    }
                    a((com.bytedance.android.live.liveinteract.pk.b) new com.bytedance.android.live.liveinteract.pk.j());
                    return;
                }
            }
            if (this.f5107a) {
                return;
            }
            if (boVar.d == bo.a.g.ordinal() && this.f) {
                if (boVar.c != null && boVar.c.multipleMatches3 != null) {
                    this.j.a(boVar.c.multipleMatches3.end, false, true);
                } else if (!this.g.Y) {
                    HashMap hashMap = new HashMap();
                    com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
                    if (this.g.j > 0 && this.g.N == 0) {
                        iVar.a(this.g.g);
                    }
                    hashMap.put("end_type", boVar.i == bo.b.c.ordinal() ? "top_smash" : "seckill");
                    hashMap.put("is_top_smash", (this.g.bm || boVar.i == bo.b.c.ordinal()) ? "1" : "0");
                    hashMap.put("pk_mode", "normal");
                    hashMap.put("end_anchor_type", "passive");
                    int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.g.b("data_pk_anchor_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
                    int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(this.g.b("data_pk_guest_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
                    hashMap.put("total_diamond", String.valueOf(intValue + intValue2));
                    hashMap.put("invitor_diamond", String.valueOf(intValue));
                    hashMap.put("right_user_diamond", String.valueOf(intValue2));
                    hashMap.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
                    hashMap.put("is_cutoff", "1");
                    hashMap.put("is_transform", this.g.bo ? "1" : "0");
                    hashMap.put("pk_type", "0");
                    hashMap.put("pk_anchor_cnt", "2");
                    hashMap.put("connection_anchor_cnt", "2");
                    hashMap.put("guest_in", "0");
                    h.a().a("livesdk_pk_end", hashMap, new Object[]{new com.bytedance.android.livesdk.log.model.s().a("live_detail").b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("other"), iVar.e("disconnect").a(String.valueOf((System.currentTimeMillis() - this.g.U) / 1000)), this.g.l(), Room.class});
                }
            }
            if (z) {
                this.f5107a = true;
                if (((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite")).g) {
                    this.g.a("data_pk_result", c.e.LEFT_WON);
                } else {
                    this.g.a("data_pk_result", c.e.RIGHT_WON);
                }
                this.g.a("cmd_pk_team_task_instant_kill", (Object) 0);
                a((bo) ZeusTransformUtils.preCheckCast(bVar2, bo.class, "com.byted.broadcast.lite"));
                Disposable disposable2 = this.p;
                if (disposable2 != null) {
                    disposable2.dispose();
                    this.p = null;
                }
                this.p = ((y) ZeusTransformUtils.preCheckCast(Observable.timer(3000L, TimeUnit.MILLISECONDS).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$e-OiJsTcmFpSWyHmJKYAYSpAaAA
                    public final void accept(Object obj) {
                        s.this.c((Long) obj);
                    }
                });
                return;
            }
            if (this.f) {
                return;
            }
            c(true);
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bx.class)) {
            this.g.a("cmd_log_link", ((bx) ZeusTransformUtils.preCheckCast(bVar2, bx.class, "com.byted.broadcast.lite")).timestamp + ", teamTask:" + GsonHelper.get().toJson(((bx) ZeusTransformUtils.preCheckCast(bVar2, bx.class, "com.byted.broadcast.lite")).a));
            this.g.a("data_pk_team_task_data", ((bx) ZeusTransformUtils.preCheckCast(bVar2, bx.class, "com.byted.broadcast.lite")).b);
            TeamTask teamTask = ((bx) ZeusTransformUtils.preCheckCast(bVar2, bx.class, "com.byted.broadcast.lite")).a;
            if (teamTask == null) {
                return;
            }
            this.g.A = teamTask;
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            String id = currentRoom != null ? currentRoom.getOwner().getId() : "";
            if (teamTask.teamTaskConfig == null || teamTask.teamTaskConfig.taskType != TeamTask.Type.TypeSummitInstantKill.ordinal()) {
                i = 1;
            } else {
                i = 1;
                this.g.bm = true;
            }
            if (teamTask.teamTaskConfig != null) {
                c cVar = this.g;
                Locale locale = Locale.getDefault();
                Object[] objArr = new Object[i];
                objArr[0] = Float.valueOf(((float) teamTask.teamTaskConfig.rewardBuffMultiple) / 100.0f);
                cVar.B = String.format(locale, "%.1f", objArr);
            }
            TeamTaskInfo teamTaskInfo = (TeamTaskInfo) ZeusTransformUtils.preCheckCast(teamTask.teamTaskInfoMap.get(String.valueOf(id)), TeamTaskInfo.class, "com.byted.broadcast.lite");
            if (teamTaskInfo != null) {
                this.g.a("data_pk_team_task_result", Long.valueOf(teamTaskInfo.teamTaskResult));
                this.g.C = teamTaskInfo.targetUserCount;
                this.g.a("data_pk_team_task_remain_user_num", Long.valueOf(teamTaskInfo.targetUserCount - teamTaskInfo.finishUserCount));
                if (teamTaskInfo.teamTaskReward != null) {
                    this.g.D = teamTaskInfo.teamTaskReward.rewardScore;
                    if (teamTaskInfo.teamTaskReward.beginSecond != 0) {
                        this.g.E = teamTaskInfo.teamTaskReward.beginSecond;
                    }
                    if (teamTaskInfo.teamTaskReward.endSecond != 0) {
                        this.g.F = teamTaskInfo.teamTaskReward.endSecond;
                    }
                }
                this.g.G = a(teamTaskInfo);
                if (c.h().e("data_pk_team_task_state") == c.h.DISABLED) {
                    this.g.a("data_pk_team_task_ratio_update", (Object) 0);
                    return;
                }
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bp.class)) {
            i a2 = i.b.a(this.f5108b, 0L);
            if (a2 != null) {
                a2.A().a(true);
                this.g.a("cmd_pk_score_force_update", (Object) true);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ch.class) && this.f && !this.g.i && this.g.bf) {
            ch chVar = (ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite");
            if (chVar.a == 11) {
                if (chVar.m == null || chVar.m.mLinkUsers == null || chVar.m.mLinkUsers.size() != 2) {
                    return;
                }
                this.g.bh = true;
                a();
                return;
            }
            if (chVar.a != 6 || chVar.h == null || chVar.h.mLinkUsers == null || chVar.h.mLinkUsers.size() != 2) {
                return;
            }
            this.g.bh = true;
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(br brVar) {
        if (this.i.a() != c.f.PENAL || brVar.f.multipleMatches3.currentMatch <= 1) {
            a(brVar);
        }
        this.r = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BattleSetting battleSetting, bo boVar, Long l) throws Exception {
        if (battleSetting == null || battleSetting.battleId != this.g.d) {
            return;
        }
        if (battleSetting.needSkipPenal()) {
            a((com.bytedance.android.live.liveinteract.pk.b) new l());
        } else {
            a((com.bytedance.android.live.liveinteract.pk.b) new k((RoomLinkInfo) null, (com.bytedance.android.livesdk.message.model.j) null, boVar, boVar.timestamp + 3000));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Long l) throws Exception {
        if (this.f) {
            b(true);
        }
        if (this.f) {
            return;
        }
        b(true, false);
    }

    public void a() {
        if (this.g.bh && this.g.bi) {
            if (!this.s) {
                f();
                this.s = true;
            }
            this.g.bi = false;
            this.g.bh = false;
        }
    }

    public void p_() {
        if (this.s) {
            return;
        }
        f();
        this.s = true;
    }

    private float a(TeamTaskInfo teamTaskInfo) {
        if (teamTaskInfo == null) {
            return 0.0f;
        }
        if (teamTaskInfo.role == TeamTask.Role.RoleAttacker.ordinal()) {
            return (((float) teamTaskInfo.ratio) * 1.0f) / ((float) (teamTaskInfo.ratio + 100));
        }
        if (teamTaskInfo.role == TeamTask.Role.RoleDefender.ordinal()) {
            return 1.0f - ((((float) teamTaskInfo.ratio) * 1.0f) / ((float) (teamTaskInfo.ratio + 100)));
        }
        return 0.0f;
    }

    private void i() {
        Disposable disposable = this.m;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.m.dispose();
    }

    public void a(br brVar) {
        if (getViewInterface() == null) {
            return;
        }
        this.n.clear();
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        this.g.bn = brVar.a;
        this.g.m = brVar.a.startTimeMs;
        this.g.j = brVar.a.duration;
        this.g.l = brVar.a.theme;
        this.g.d = brVar.a.battleId;
        this.g.N = (int) brVar.a.matchType;
        this.g.p = brVar.a.mode;
        if (brVar.f != null && brVar.f.operationalPlayType == BattleOperationalPlay.OperationalPlayType.OperationalPlayType_MultipleMatches3.ordinal()) {
            this.g.aG = true;
            this.g.aH = (int) brVar.f.multipleMatches3.currentMatch;
            this.g.bl = c.b.PLAYBOE3ROUND_PK.ordinal();
        } else {
            this.g.aG = false;
            this.g.aH = 1;
        }
        if (this.g.p == 0 && !this.g.aG) {
            this.g.k = brVar.a.duration;
        }
        if (c.h().b("data_pk_state", c.f.DISABLED) == c.f.DISABLED && !this.g.aG && this.g.j > 0) {
            new com.bytedance.android.live.liveinteract.pk.b.a(this.e, this.f, this.g).a();
        }
        this.g.q = brVar.d;
        this.f5108b.a("data_pk_background_skin_type", Integer.valueOf(this.g.q));
        this.g.r = brVar.e;
        this.g.s = brVar.f;
        this.g.t = brVar.a.titleConfig;
        this.g.u = brVar.a.punishConfig;
        this.g.v = brVar.a.punishDuration;
        this.g.w = brVar.a.punishStartTimeMs;
        this.g.ab = brVar.a.notifySchemeUrl;
        this.g.a("cmd_log_link", "another game");
        this.g.a("data_pk_relative_score", "");
        this.g.a("data_pk_anchor_score", (Object) 0);
        this.g.a("data_pk_guest_score", (Object) 0);
        this.g.a("data_pk_team_task_state", c.h.DISABLED);
        i a2 = i.b.a(this.f5108b, 0L);
        if (a2 != null) {
            a2.A().a(false);
            a2.B().a(false);
        }
        this.g.I = false;
        this.g.H = false;
        this.g.J = false;
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b();
        this.g.a("data_pk_result", c.e.UNFINISHED);
        if (!this.f && this.g.j != 0) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).f();
        }
        this.f5108b.a("cmd_pk_state_change", new u(5));
        if (this.g.p == 0) {
            this.j.a(fVar);
        }
        this.i.a(c.f.DISABLED);
        this.g.aK = false;
        this.g.aJ = false;
        this.g.aN = false;
        this.g.z = false;
        this.g.m();
        this.g.A = null;
        this.g.bm = false;
        a((com.bytedance.android.live.liveinteract.pk.b) new com.bytedance.android.live.liveinteract.pk.m((RoomLinkInfo) null, brVar, brVar.timestamp));
    }

    private <T extends BattleScorePair> void a(List<T> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || getViewInterface() == null) {
            return;
        }
        Iterator it = list2.iterator();
        String str = "";
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            BattleScorePair battleScorePair = (BattleScorePair) ZeusTransformUtils.preCheckCast(it.next(), BattleScorePair.class, "com.byted.broadcast.lite");
            if (TextUtils.equals(battleScorePair.userId, this.e.getOwner().getId())) {
                i = battleScorePair.score;
                if (battleScorePair.scoreRelativeText != null) {
                    str = battleScorePair.scoreRelativeText;
                }
                i a2 = i.b.a(this.f5108b, 0L);
                if (a2 != null) {
                    a2.B().a(Boolean.valueOf(battleScorePair.isHugeRewardPk));
                }
                if (battleScorePair.roomLikeTrigger && !this.g.I) {
                    this.g.H = true;
                    this.g.a("cmd_log_link", "Pk huge reward like trigger from updateScore");
                    this.g.a("cmd_pk_team_task_like_bonus", (Object) 0);
                    this.g.I = true;
                    j();
                }
            } else if (TextUtils.equals(battleScorePair.userId, this.g.e)) {
                i2 = battleScorePair.score;
            }
        }
        this.g.a("cmd_log_link", "update score left:" + i + ", right:" + i2 + ", relative text:" + str);
        this.g.a("data_pk_relative_score", str);
        if (!((Integer) ZeusTransformUtils.preCheckCast(this.g.b("data_pk_anchor_score", 0), Integer.class, "com.byted.broadcast.lite")).equals(Integer.valueOf(i))) {
            this.g.a("data_pk_anchor_score", Integer.valueOf(i));
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(this.g.b("data_pk_guest_score", 0), Integer.class, "com.byted.broadcast.lite")).equals(Integer.valueOf(i2))) {
            return;
        }
        this.g.a("data_pk_guest_score", Integer.valueOf(i2));
    }

    private void a(long j) {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.a();
        if (this.g.j <= 0 || this.g.m <= 0 || getViewInterface() == null) {
            return;
        }
        long j2 = (this.g.m - j) + (this.g.j * 1000);
        int i = (int) j2;
        final int i2 = i / 1000;
        int i3 = i % 1000;
        if (j2 > 0) {
            if (this.g.m > j && this.g.aG) {
                i3 = 0;
                i2 = this.g.j;
            }
            this.g.a("data_pk_time_left", Integer.valueOf(i2 + 1));
        }
        this.g.a("data_pk_result", c.e.UNFINISHED);
        this.g.a("cmd_log_link", "startTimeDown :" + j2);
        if (j2 > 0) {
            Disposable disposable = this.k;
            if (disposable != null) {
                disposable.dispose();
                this.k = null;
            }
            Disposable disposable2 = this.l;
            if (disposable2 != null) {
                disposable2.dispose();
                this.l = null;
            }
            long j3 = i3;
            this.k = com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(i2 + 1).delay(j3, TimeUnit.MILLISECONDS).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$YprZVyLsLzOGDV4cpNuc0pdfzuE
                public final Object apply(Object obj) {
                    Long b2;
                    b2 = s.b(i2, (Long) obj);
                    return b2;
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$Xg5KWmLTNbxDFNj5eGtI_VEkxGs
                public final void accept(Object obj) {
                    s.this.b((Long) obj);
                }
            }, new $$Lambda$tUw1PugD0XW9oiRelDWoOdTbMXA(this));
            this.l = com.bytedance.android.livesdk.utils.c.b.a(0L, ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_SCORE_REFRESH_INTERVAL.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue(), TimeUnit.MILLISECONDS).delay(j3, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$_V463f4kO_cg4WpGwyMQPijrb-I
                public final void accept(Object obj) {
                    s.this.a((Long) obj);
                }
            }, new $$Lambda$tUw1PugD0XW9oiRelDWoOdTbMXA(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long b(int i, Long l) throws Exception {
        return Long.valueOf(i - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Long l) throws Exception {
        if (getViewInterface() == null) {
            return;
        }
        this.g.a("data_pk_time_left", Integer.valueOf(l.intValue()));
        if (l.longValue() <= 0) {
            b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        if (getViewInterface() != null && ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_MESSAGE_UPDATE_OPT.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a(this.n);
        }
    }

    private void a(bo boVar) {
        Room room;
        if (TextUtils.isEmpty(boVar.e) || (room = this.e) == null) {
            return;
        }
        dy a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(room.getId(), boVar.e);
        a2.setBaseMessage(boVar.getBaseMessage());
        if (this.d != null) {
            this.d.a(a2, true);
        }
    }

    private void b(boolean z) {
        final c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        if (fVar == c.f.PK || fVar == c.f.OPERATIONAL_PLAY) {
            if (z) {
                c();
            } else {
                k();
            }
            if (z) {
                return;
            }
            this.m = ((y) ZeusTransformUtils.preCheckCast(Observable.timer(3L, TimeUnit.SECONDS).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$hdaKBk7S1R11mGy75UZ6eR2TYgA
                public final void accept(Object obj) {
                    s.this.a(fVar, (Long) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c.f fVar, Long l) throws Exception {
        if (getViewInterface() == null || fVar != c.f.PK) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).g();
    }

    public void c() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
            this.k = null;
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
            this.l = null;
        }
        b(true, false);
    }

    private void k() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
            this.k = null;
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
            this.l = null;
        }
        if (this.f) {
            a(false, false);
        } else {
            c(true);
        }
    }

    public void d() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
            this.k = null;
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
            this.l = null;
        }
        a(true, true);
    }

    public void a(boolean z) {
        if (getViewInterface() == null) {
            return;
        }
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        if (this.h || fVar == c.f.DISABLED) {
            return;
        }
        this.g.S = true;
        this.g.N = 0;
        this.h = true;
        this.j.b(true);
        System.currentTimeMillis();
        ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).battleInvite(this.g.f4368c, z, 0).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$I-KwZDT8IKPBf-DKjPvQst7IM90
            public final void accept(Object obj) {
                s.this.b((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$M9BHfcus-aPyLfo2Hf24DCp9HdA
            public final void accept(Object obj) {
                s.this.d((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.android.live.network.response.d dVar) throws Exception {
        b bVar = this.j;
        if (bVar != null) {
            bVar.a((Throwable) null);
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_have_done_another_invite, "string", "ttlive_pk_have_done_another_invite"));
        this.h = false;
        this.g.aK = true;
        this.g.bl = c.b.AGAIN_PK.ordinal();
        this.g.a("data_pk_invite_another_status", (Object) true);
        this.g.a("cmd_log_link", "INVITE_ANOTHER_GAME_SUCCEED");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Throwable th) throws Exception {
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && !TextUtils.isEmpty(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c())) {
            au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
        }
        b bVar = this.j;
        if (bVar != null) {
            bVar.a(th);
        }
        a(th);
        this.h = false;
        this.g.aK = false;
        this.g.a("data_pk_invite_another_status", (Object) false);
    }

    public void e() {
        if (getViewInterface() == null) {
            return;
        }
        System.currentTimeMillis();
        ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).battleReject(this.g.f4368c, 0).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$Vk0j8h6Zdv0SqewcF_sza495ssQ
            public final void accept(Object obj) {
                s.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$f1s7oxuqX3Hu3QU0SIvQ58QwU6s
            public final void accept(Object obj) {
                s.this.c((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.g.a("cmd_log_link", "REJECT_ANOTHER_GAME_SUCCEED");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Throwable th) throws Exception {
        a(th);
    }

    public void f() {
        if (getViewInterface() == null) {
            return;
        }
        final long uptimeMillis = SystemClock.uptimeMillis();
        this.s = true;
        ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).openBattle(this.g.f4368c, this.g.j, this.g.l, this.g.p, "", 0).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$cY6OBDcqXai12NRdfnM2ij1OgCk
            public final void accept(Object obj) {
                s.this.a(uptimeMillis, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$lWl-SF81MqF7Jx1_z6_RiGtxCho
            public final void accept(Object obj) {
                s.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, com.bytedance.android.live.network.response.d dVar) throws Exception {
        com.bytedance.android.live.liveinteract.api.c_.c.a(SystemClock.uptimeMillis() - j);
        this.g.a("cmd_log_link", "OPEN_BATTLE_SUCCEED");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        a(th);
        com.bytedance.android.live.liveinteract.api.c_.c.a(th);
    }

    public long g() {
        com.bytedance.android.live.network.response.d dVar = (com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(this.g.b("data_pk_current_room_interact_info", new com.bytedance.android.live.network.response.d()), com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite");
        if (dVar != null && dVar.data != null) {
            Iterator it = ((RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite")).battleScorePairList.iterator();
            while (it.hasNext()) {
                BattleScorePairInRoom battleScorePairInRoom = (BattleScorePairInRoom) ZeusTransformUtils.preCheckCast(it.next(), BattleScorePairInRoom.class, "com.byted.broadcast.lite");
                if (battleScorePairInRoom.userId == this.e.getOwnerUserId() && battleScorePairInRoom.grade != null) {
                    return battleScorePairInRoom.grade.starCount;
                }
            }
        }
        return 0L;
    }

    public void a(final boolean z, final boolean z2) {
        if (getViewInterface() == null) {
            return;
        }
        this.j.a(z);
        final long uptimeMillis = SystemClock.uptimeMillis();
        if (z && this.g.i) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a();
        }
        if (z2) {
            this.g.aI = 2;
            this.g.aJ = true;
        }
        ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).finish(this.g.f4368c, this.g.N, z ? 1 : 0, this.g.Q, this.g.p, this.g.aI).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$VbwvfZ-eD0vr1B9yQtRCrogvVGY
            public final void accept(Object obj) {
                s.this.b(uptimeMillis, z, z2, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$gjlcbhpwfRNRSTbwOsi0HC3AHRk
            public final void accept(Object obj) {
                s.this.a(z, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(long j, boolean z, boolean z2, com.bytedance.android.live.network.response.d dVar) throws Exception {
        com.bytedance.android.live.liveinteract.api.c_.c.b(SystemClock.uptimeMillis() - j);
        com.bytedance.android.live.liveinteract.api.c_.d.b(this.g.l);
        if (!z) {
            c(true);
        } else if (!z2) {
            this.g.a("data_pk_result", c.e.RIGHT_WON).a("cmd_stop_interact", false);
            this.g.a("data_pk_state", c.f.DISABLED);
        }
        this.g.aI = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Throwable th) throws Exception {
        a(th);
        com.bytedance.android.live.liveinteract.api.c_.c.b(th);
        if (z) {
            return;
        }
        c(true);
    }

    private void c(boolean z) {
        b(z, true);
    }

    private void b(final boolean z, final boolean z2) {
        if (getViewInterface() == null) {
            return;
        }
        final long uptimeMillis = SystemClock.uptimeMillis();
        ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).battleStats(this.e.getOwner().getId(), this.e.getId()).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$1SEI1e4a-7GiTGq7I-tDrPr3ycw
            public final void accept(Object obj) {
                s.this.a(uptimeMillis, z, z2, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$_Wv8EpV7afB37VlKYHBHgB3RNzA
            public final void accept(Object obj) {
                s.this.a(z, z2, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, boolean z, boolean z2, com.bytedance.android.live.network.response.d dVar) throws Exception {
        com.bytedance.android.live.liveinteract.api.c_.c.c(SystemClock.uptimeMillis() - j);
        this.g.a("cmd_log_link", "battle_states" + GsonHelper.get().toJson(dVar));
        this.g.a((RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite"), this.e).a("data_pk_current_room_interact_info", dVar);
        RoomLinkInfo roomLinkInfo = (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite");
        boolean z3 = true;
        if (roomLinkInfo != null) {
            this.g.bn = roomLinkInfo.battleSetting;
            this.g.q = roomLinkInfo.skinType;
            this.f5108b.a("data_pk_background_skin_type", Integer.valueOf(this.g.q));
            this.g.r = roomLinkInfo.battleUserInfoMap;
            this.g.s = roomLinkInfo.multipleMatches;
            if (roomLinkInfo.multipleMatches != null) {
                this.g.aH = (int) roomLinkInfo.multipleMatches.multipleMatches3.currentMatch;
            }
            this.g.t = roomLinkInfo.battleSetting.titleConfig;
            this.g.u = roomLinkInfo.battleSetting.punishConfig;
            this.g.v = roomLinkInfo.battleSetting.punishDuration;
            this.g.w = roomLinkInfo.battleSetting.punishStartTimeMs;
            this.g.A = roomLinkInfo.teamTask;
            this.g.ab = roomLinkInfo.battleSetting.notifySchemeUrl;
            if (!TextUtils.isEmpty(roomLinkInfo.guestId)) {
                this.g.e = roomLinkInfo.guestId;
            }
            if (roomLinkInfo.channelInfo != null) {
                this.g.n = roomLinkInfo.channelInfo.vendor;
            }
            if (roomLinkInfo.battleSetting != null) {
                this.f5107a = roomLinkInfo.battleSetting.finished > 0;
            }
            if (roomLinkInfo.battleScorePairList != null && !roomLinkInfo.battleScorePairList.isEmpty()) {
                Iterator it = roomLinkInfo.battleScorePairList.iterator();
                while (it.hasNext()) {
                    BattleScorePair battleScorePair = (BattleScorePair) ZeusTransformUtils.preCheckCast(it.next(), BattleScorePair.class, "com.byted.broadcast.lite");
                    if (battleScorePair.userId == this.e.getOwner().getId()) {
                        i a2 = i.b.a(this.f5108b, 0L);
                        if (a2 != null) {
                            a2.z().a(Boolean.valueOf(!battleScorePair.scoreRelative));
                            a2.B().a(Boolean.valueOf(battleScorePair.isHugeRewardPk));
                        }
                        this.g.H = battleScorePair.roomLikeTrigger;
                    }
                }
            }
            if (!z && !TextUtils.isEmpty(roomLinkInfo.teamTaskJson)) {
                this.g.a("data_pk_team_task_data", roomLinkInfo.teamTaskJson);
            }
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_MESSAGE_UPDATE_OPT.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.n.clear();
                this.n.addAll(roomLinkInfo.battleScorePairList);
                a(this.n);
            } else {
                a(roomLinkInfo.battleScorePairList);
            }
        }
        if (z) {
            if (roomLinkInfo != null && roomLinkInfo.battleSetting != null && roomLinkInfo.battleSetting.needSkipPenal() && (roomLinkInfo.multipleMatches == null || (roomLinkInfo.multipleMatches.multipleMatches3 != null && roomLinkInfo.multipleMatches.multipleMatches3.end))) {
                com.bytedance.android.live.core.b_.a.e("ttlive_pk", "skip penal " + roomLinkInfo.battleSetting.toString());
                a((com.bytedance.android.live.liveinteract.pk.b) new l());
                this.t = true;
            } else {
                a((com.bytedance.android.live.liveinteract.pk.b) new k((RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.message.model.j) null, (bo) null, dVar.extra.now));
            }
        } else {
            a((com.bytedance.android.live.liveinteract.pk.b) new com.bytedance.android.live.liveinteract.pk.m((RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite"), (br) null, dVar.extra.now));
        }
        if (roomLinkInfo != null && roomLinkInfo.teamTask != null) {
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            TeamTaskInfo teamTaskInfo = (TeamTaskInfo) ZeusTransformUtils.preCheckCast(roomLinkInfo.teamTask.teamTaskInfoMap.get(String.valueOf(currentRoom != null ? currentRoom.getOwner().getId() : "")), TeamTaskInfo.class, "com.byted.broadcast.lite");
            if (roomLinkInfo.teamTask.teamTaskConfig != null) {
                this.g.B = String.format(Locale.getDefault(), "%.1f", Float.valueOf(((float) roomLinkInfo.teamTask.teamTaskConfig.rewardBuffMultiple) / 100.0f));
            }
            if (teamTaskInfo != null && !z) {
                this.g.a("data_pk_team_task_result", Long.valueOf(teamTaskInfo.teamTaskResult));
                this.g.C = teamTaskInfo.targetUserCount;
                this.g.a("data_pk_team_task_remain_user_num", Long.valueOf(teamTaskInfo.targetUserCount - teamTaskInfo.finishUserCount));
                if (teamTaskInfo.teamTaskReward != null) {
                    this.g.D = teamTaskInfo.teamTaskReward.rewardScore;
                    if (teamTaskInfo.teamTaskReward.beginSecond != 0) {
                        this.g.E = teamTaskInfo.teamTaskReward.beginSecond;
                    }
                    if (teamTaskInfo.teamTaskReward.endSecond != 0) {
                        this.g.F = teamTaskInfo.teamTaskReward.endSecond;
                    }
                }
                this.g.G = a(teamTaskInfo);
                this.g.a("data_pk_team_task_ratio_update", (Object) 0);
            }
            if (!z && !TextUtils.isEmpty(roomLinkInfo.teamTaskJson)) {
                this.g.a("data_pk_team_task_data", roomLinkInfo.teamTaskJson);
            }
        }
        if (roomLinkInfo != null && roomLinkInfo.battleScorePairList != null && !roomLinkInfo.battleScorePairList.isEmpty()) {
            Iterator it2 = roomLinkInfo.battleScorePairList.iterator();
            while (it2.hasNext()) {
                BattleScorePair battleScorePair2 = (BattleScorePair) ZeusTransformUtils.preCheckCast(it2.next(), BattleScorePair.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(battleScorePair2.userId, this.e.getOwner().getId()) && battleScorePair2.roomLikeTrigger && !this.g.I) {
                    this.g.H = true;
                    this.g.a("cmd_log_link", "Pk huge reward like trigger from battle/stats");
                    this.g.a("cmd_pk_team_task_like_bonus", (Object) 0);
                    this.g.I = true;
                    j();
                }
            }
        }
        this.g.a("cmd_log_link", this.i.a() + ", isFinish:" + this.f5107a);
        if ((this.i.a() != c.f.PENAL || !this.f5107a || getViewInterface() == null) && ((roomLinkInfo == null || roomLinkInfo.multipleMatches == null || !roomLinkInfo.multipleMatches.multipleMatches3.end || getViewInterface() == null || this.i.a() == c.f.FINISHED) && !this.t)) {
            z3 = false;
        }
        if (z3 && z2) {
            this.t = false;
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).g();
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, boolean z2, Throwable th) throws Exception {
        a(th);
        if (z) {
            this.f5107a = true;
            a((com.bytedance.android.live.liveinteract.pk.b) new k((RoomLinkInfo) null, (com.bytedance.android.livesdk.message.model.j) null, (bo) null, System.currentTimeMillis()));
        }
        if ((this.i.a() == c.f.PENAL && this.f5107a && getViewInterface() != null) & z2) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).g();
            i();
        }
        com.bytedance.android.live.liveinteract.api.c_.c.c(th);
    }

    private void b(final long j) {
        if (getViewInterface() == null) {
            return;
        }
        this.g.W = System.currentTimeMillis();
        final int i = (int) (j / 1000);
        int i2 = (int) (j % 1000);
        int i3 = i + 1;
        this.g.a("data_pk_time_left", Integer.valueOf(i3));
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
            this.k = null;
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
            this.l = null;
        }
        this.k = com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(i3).delay(i2, TimeUnit.MILLISECONDS).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$of61ki6kaIWM80yd2ooCcTJkW0Q
            public final Object apply(Object obj) {
                Long a2;
                a2 = s.a(i, (Long) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$s$SqBuw2PWiv8Sydpc3k7ZWBgB1Dk
            public final void accept(Object obj) {
                s.this.a(j, (Long) obj);
            }
        }, new $$Lambda$tUw1PugD0XW9oiRelDWoOdTbMXA(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long a(int i, Long l) throws Exception {
        return Long.valueOf(i - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, Long l) throws Exception {
        if (getViewInterface() == null) {
            return;
        }
        this.g.a("data_pk_time_left", Integer.valueOf(l.intValue()));
        if (l.longValue() <= 0) {
            b bVar = this.j;
            if (bVar != null) {
                bVar.a(j);
            }
            a((com.bytedance.android.live.liveinteract.pk.b) new com.bytedance.android.live.liveinteract.pk.h());
        }
    }

    private void a(com.bytedance.android.live.liveinteract.pk.b bVar) {
        long b2;
        com.bytedance.android.live.liveinteract.pk.b bVar2 = (com.bytedance.android.live.liveinteract.pk.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.liveinteract.pk.b.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return;
        }
        c.f a2 = this.i.a();
        com.bytedance.android.live.liveinteract.pk.n.a(this.i, bVar2);
        this.g.a("cmd_log_link", "from:" + a2 + " ,to:" + this.i.a());
        if (a2 == this.i.a()) {
            return;
        }
        if (this.i.a() == c.f.PENAL || ZeusTransformUtils.instanceOf(bVar2, l.class)) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.g.b("data_pk_anchor_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(this.g.b("data_pk_guest_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (intValue > intValue2) {
                this.g.a("data_pk_result", c.e.LEFT_WON);
            } else if (intValue < intValue2) {
                this.g.a("data_pk_result", c.e.RIGHT_WON);
            } else {
                this.g.a("data_pk_result", c.e.EVEN);
            }
        }
        this.g.a("data_pk_state", this.i.a());
        int i = AnonymousClass1.f5109a[this.i.a().ordinal()];
        if (i == 1 || i == 2) {
            a(this.i.b());
            return;
        }
        if (i != 3) {
            return;
        }
        if (this.i.b() != 0 && this.g.w != 0) {
            b2 = this.g.w - this.i.b();
        } else {
            b2 = (this.i.b() == 0 || this.g.m == 0) ? 0L : (this.g.m - this.i.b()) + (this.g.j * 1000);
        }
        long optimizePunishDuration = this.g.bn.getOptimizePunishDuration();
        if (optimizePunishDuration == 0) {
            optimizePunishDuration = this.g.bn.getDefaultPunishDuration();
        }
        long j = optimizePunishDuration * 1000;
        long j2 = b2 + j;
        if (j2 > 0) {
            j = j2;
        }
        b(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkPkPresenter.java */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.s$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5109a;

        static {
            int[] iArr = new int[c.f.values().length];
            f5109a = iArr;
            try {
                iArr[c.f.PK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5109a[c.f.OPERATIONAL_PLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5109a[c.f.PENAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5109a[c.f.OPERATIONAL_PLAY_OVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5109a[c.f.FINISHED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5109a[c.f.DISABLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public b h() {
        return this.j;
    }
}
