package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.setting.TTHostSettingCache;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.b.viewmodule.LoadPkTaskWidgetEvent;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.s;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PkLastBattleResultWidget;
import com.bytedance.android.live.liveinteract.pk.PkTeamTaskState;
import com.bytedance.android.live.liveinteract.pk.p;
import com.bytedance.android.live.liveinteract.pk.TaskAdditionFinishAction;
import com.bytedance.android.live.liveinteract.pk.TaskEggTipAction;
import com.bytedance.android.live.liveinteract.pk.TaskInAdditionAction;
import com.bytedance.android.live.liveinteract.pk.TaskNoticeAction;
import com.bytedance.android.live.liveinteract.pk.TaskStartAction;
import com.bytedance.android.live.liveinteract.pk.TaskSucceedAction;
import com.bytedance.android.live.liveinteract.pk.TaskWaitingAdditionAction;
import com.bytedance.android.live.liveinteract.widget.widget.LinkPKLynxTaskInfoWidget;
import com.bytedance.android.live.liveinteract.widget.widget.PkBattleUserInfoLayout;
import com.bytedance.android.live.liveinteract.widget.widget.PkGuestInfoLayout;
import com.bytedance.android.live.liveinteract.widget.widget.PkProgressBarV2;
import com.bytedance.android.live.liveinteract.widget.widget.PkResultLayout;
import com.bytedance.android.live.liveinteract.widget.widget.PkStarActivityInfoLayout;
import com.bytedance.android.live.liveinteract.widget.widget.PkStartConsecutiveVictoryInfoLayout;
import com.bytedance.android.live.liveinteract.widget.widget.PkTitleLayout;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.BattleOperationalPlay;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTask;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTaskPeriodConfig;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LinkPKWidget extends LinkCrossRoomWidget.SubWidget implements View.OnClickListener, Observer<com.bytedance.ies.sdk.widgets.d>, s.a, PkProgressBarV2.c {
    private s A;
    private LinkPkTaskWidget B;
    private com.bytedance.android.live.broadcast.api.a.b C;
    private com.bytedance.android.livesdk.gift.effect.b.b D;
    private Random E;
    private long F;
    private LinkPKMvpWidget G;
    private PkLastBattleResultWidget H;
    private Boolean I;
    private View J;
    private View K;
    private HSImageView L;
    private HSImageView M;
    private boolean N;
    private final o O;
    private boolean P;
    private View d;
    private PkTitleLayout e;
    private PkResultLayout f;
    private SimpleDraweeView g;
    private TextView h;
    private View i;
    private j j;
    private com.bytedance.android.livesdk.LiveDialogFragment k;
    private PkGuestInfoLayout l;
    private View m;
    private Space n;
    private PkBattleUserInfoLayout o;
    private PkStartConsecutiveVictoryInfoLayout p;
    private LinkPKLynxTaskInfoWidget q;
    private LinkCrossRoomWidget.SubWidget r;
    private PkStarActivityInfoLayout s;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.d.b t;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a<PkProgressBarV2> u;
    private j v;
    private boolean w;
    private Disposable x;
    private Disposable y;
    private Disposable z;

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        com.bytedance.android.livesdk.LiveDialogFragment hVar;
        if (dVar == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c2 = 65535;
        switch (a2.hashCode()) {
            case -2082923311:
                if (a2.equals("cmd_show_steal_tower_info")) {
                    c2 = 0;
                    break;
                }
                break;
            case -2049894351:
                if (a2.equals("data_pk_team_task_data")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1738399659:
                if (a2.equals("data_pk_invite_another_status")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1333609168:
                if (a2.equals("cmd_pk_team_task_state_transfer")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1153842669:
                if (a2.equals("cmd_pk_team_task_instant_kill")) {
                    c2 = 4;
                    break;
                }
                break;
            case -736219570:
                if (a2.equals("cmd_pk_team_task_like_bonus")) {
                    c2 = 5;
                    break;
                }
                break;
            case -141483277:
                if (a2.equals("cmd_pk_operational_play_over")) {
                    c2 = 6;
                    break;
                }
                break;
            case -87383517:
                if (a2.equals("cmd_pk_operational_play_start")) {
                    c2 = 7;
                    break;
                }
                break;
            case 208701290:
                if (a2.equals("data_pk_time_left")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 855900630:
                if (a2.equals("cmd_show_gift_task_info")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 872172481:
                if (a2.equals("data_link_state")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 1505611330:
                if (a2.equals("data_pk_state")) {
                    c2 = 11;
                    break;
                }
                break;
            case 1845054424:
                if (a2.equals("data_pk_team_task_running")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 1846012644:
                if (a2.equals("data_pk_team_task_result")) {
                    c2 = '\r';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                a("https://hotsoon.snssdk.com/falcon/live_inroom/page/pk_task_intro/index.html");
                return;
            case 1:
                LinkPKLynxTaskInfoWidget linkPKLynxTaskInfoWidget = this.q;
                if (linkPKLynxTaskInfoWidget != null) {
                    linkPKLynxTaskInfoWidget.a((String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            case 2:
                if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (hVar = this.k) != null && hVar.isShowing()) {
                    this.k.dismiss();
                    return;
                }
                return;
            case 3:
                if (((c.h) ZeusTransformUtils.preCheckCast(dVar.b(), c.h.class, "com.byted.broadcast.lite")) == c.h.WAITING) {
                    a((com.bytedance.android.live.liveinteract.pk.c) new y());
                    return;
                }
                return;
            case 4:
                h();
                return;
            case 5:
                c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
                if (fVar == c.f.DISABLED || fVar == c.f.PK || fVar == c.f.OPERATIONAL_PLAY) {
                    String str = (String) ZeusTransformUtils.preCheckCast(this.f4483a.b("data_pk_team_task_data", ""), String.class, "com.byted.broadcast.lite");
                    LinkPKLynxTaskInfoWidget linkPKLynxTaskInfoWidget2 = this.q;
                    if (linkPKLynxTaskInfoWidget2 != null) {
                        linkPKLynxTaskInfoWidget2.b(str);
                    }
                    this.f4483a.a("cmd_log_link", "Pk huge reward like trigger refreshLikeReword");
                    return;
                }
                return;
            case 6:
                s();
                return;
            case 7:
                r();
                return;
            case '\b':
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
                c.f fVar2 = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
                if (intValue == 0 && this.f4483a.b("data_pk_state", c.f.PK) == c.f.OPERATIONAL_PLAY) {
                    this.e.a(0L);
                }
                if (intValue != 0 && fVar2 != c.f.FINISHED) {
                    LinkPKLynxTaskInfoWidget linkPKLynxTaskInfoWidget3 = this.q;
                    if (linkPKLynxTaskInfoWidget3 != null) {
                        linkPKLynxTaskInfoWidget3.a(intValue);
                    }
                    if (this.f4483a.b("data_pk_state", c.f.PK) == c.f.OPERATIONAL_PLAY) {
                        this.e.a(intValue);
                    } else {
                        long j = intValue;
                        this.e.c(j, this.F);
                        if (this.f4483a.A != null && this.f4483a.A.teamTaskConfig != null && this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig != null && fVar2 == c.f.PK) {
                            if (j <= ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTips.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).beginSecond && j > ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTips.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).endSecond) {
                                a((com.bytedance.android.live.liveinteract.pk.c) new r());
                            } else if (j <= ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodNotice.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).beginSecond && j > ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodNotice.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).endSecond) {
                                a((com.bytedance.android.live.liveinteract.pk.c) new v());
                                com.bytedance.android.live.linkpk.c.h().a("cmd_pk_team_task_notice_is_showing", (Object) true);
                            } else if (j <= ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTask.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).beginSecond && j > ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTask.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).endSecond) {
                                a((com.bytedance.android.live.liveinteract.pk.c) new w());
                                com.bytedance.android.live.linkpk.c.h().a("cmd_pk_team_task_notice_is_showing", (Object) false);
                            } else if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().b("cmd_pk_team_task_notice_is_showing", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                                com.bytedance.android.live.linkpk.c.h().a("cmd_pk_team_task_notice_is_showing", (Object) false);
                            }
                            if (j <= this.f4483a.E && j >= this.f4483a.F && this.f4483a.A.teamTaskConfig.taskType != TeamTask.Type.TypeInstantKill.ordinal() && ((Long) ZeusTransformUtils.preCheckCast(this.f4483a.b("data_pk_team_task_result", 0L), Long.class, "com.byted.broadcast.lite")).longValue() == 1 && (this.f4483a.A.teamTaskConfig.taskType != TeamTask.Type.TypeFansClubUserCount.ordinal() || this.f4483a.E - j <= 1)) {
                                a((com.bytedance.android.live.liveinteract.pk.c) new u());
                            }
                            if (j <= ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTask.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).endSecond - 5 && ((Long) ZeusTransformUtils.preCheckCast(this.f4483a.b("data_pk_team_task_result", 0L), Long.class, "com.byted.broadcast.lite")).longValue() != 1) {
                                a((com.bytedance.android.live.liveinteract.pk.c) new com.bytedance.android.live.liveinteract.pk.s());
                            }
                            if (j <= this.f4483a.F && j >= this.f4483a.F - 3 && ((Long) ZeusTransformUtils.preCheckCast(this.f4483a.b("data_pk_team_task_result", 0L), Long.class, "com.byted.broadcast.lite")).longValue() == 1) {
                                a((com.bytedance.android.live.liveinteract.pk.c) new q());
                            }
                        }
                    }
                }
                if (intValue == 0 || fVar2 != c.f.PENAL || this.I.booleanValue()) {
                    return;
                }
                BattleSetting battleSetting = com.bytedance.android.live.linkpk.c.h().bn;
                if (battleSetting.needHide(battleSetting.getBloodDisplayDuration(), intValue)) {
                    com.bytedance.android.live.core.b.a.e("ttlive_pk", "hide progressbar in pk penal state " + battleSetting);
                    this.I = true;
                    ((PkProgressBarV2) ZeusTransformUtils.preCheckCast(this.u.b(), PkProgressBarV2.class, "com.byted.broadcast.lite")).setVisibility(8);
                    this.d.setVisibility(8);
                    return;
                }
                return;
            case '\t':
                a("https://hotsoon.snssdk.com/falcon/live_inroom/page/pk_task_intro/index.html?show_task=true");
                return;
            case '\n':
                if (!c.EnumC0109c.UNLOADED.equals((c.EnumC0109c) ZeusTransformUtils.preCheckCast(dVar.b(), c.EnumC0109c.class, "com.byted.broadcast.lite")) || this.f4483a.j <= 0) {
                    return;
                }
                y();
                return;
            case 11:
                c.f fVar3 = (c.f) ZeusTransformUtils.preCheckCast(dVar.b(), c.f.class, "com.byted.broadcast.lite");
                if (fVar3 == c.f.PK) {
                    q();
                } else if (fVar3 == c.f.PENAL) {
                    t();
                } else if (fVar3 == c.f.FINISHED) {
                    u();
                }
                if (c.d.SHOW == this.f4483a.bp && fVar3 != c.f.PENAL) {
                    y();
                }
                if (fVar3 == c.f.PK) {
                    this.I = false;
                    return;
                }
                return;
            case '\f':
                if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.p.setVisibility(8);
                    return;
                }
                return;
            case '\r':
                long longValue = ((Long) ZeusTransformUtils.preCheckCast(dVar.b(), Long.class, "com.byted.broadcast.lite")).longValue();
                c.f fVar4 = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
                long intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().b("data_pk_time_left", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
                if (longValue == 1 && this.f4483a.A != null && this.f4483a.A.teamTaskConfig != null && this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig != null && this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTask.ordinal())) != null && intValue2 <= ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTask.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).beginSecond && intValue2 >= ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTask.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).endSecond - 5 && fVar4 == c.f.PK) {
                    a((com.bytedance.android.live.liveinteract.pk.c) new x());
                }
                if (longValue != 2 || this.f4483a.A == null || this.f4483a.A.teamTaskConfig == null || this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig == null || this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTask.ordinal())) == null || intValue2 > ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTask.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).endSecond + 5 || intValue2 < ((TeamTaskPeriodConfig) ZeusTransformUtils.preCheckCast(this.f4483a.A.teamTaskConfig.teamTaskPeriodConfig.get(Long.valueOf(TeamTask.Period.PeriodTask.ordinal())), TeamTaskPeriodConfig.class, "com.byted.broadcast.lite")).endSecond - 5 || fVar4 != c.f.PK) {
                    return;
                }
                a((com.bytedance.android.live.liveinteract.pk.c) new com.bytedance.android.live.liveinteract.pk.s());
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LinkPKWidget(View view, ViewGroup viewGroup) {
        super(view, viewGroup);
        this.w = true;
        this.I = false;
        this.N = false;
        this.O = new o();
        this.P = false;
        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).initImageLib();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_link_cross_room, "layout", "ttlive_view_link_cross_room");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget.SubWidget
    public void onCreate() {
        super.onCreate();
        this.d = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.bg_progress, "id", "bg_progress"));
        this.e = (PkTitleLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_title, "id", "layout_title")), PkTitleLayout.class, "com.byted.broadcast.lite");
        this.f = (PkResultLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_result, "id", "layout_result")), PkResultLayout.class, "com.byted.broadcast.lite");
        this.i = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.content_layout, "id", "content_layout"));
        this.g = (SimpleDraweeView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk_animation, "id", "iv_pk_animation")), SimpleDraweeView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_another_game, "id", "tv_another_game")), TextView.class, "com.byted.broadcast.lite");
        this.h = textView;
        textView.setOnClickListener(this);
        this.d.setVisibility(4);
        this.N = false;
        this.l = (PkGuestInfoLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guest_info, "id", "guest_info")), PkGuestInfoLayout.class, "com.byted.broadcast.lite");
        this.m = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.view_guest_window, "id", "view_guest_window"));
        this.n = (Space) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.progress_space, "id", "progress_space")), Space.class, "com.byted.broadcast.lite");
        this.o = (PkBattleUserInfoLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_battle_user_info, "id", "layout_battle_user_info")), PkBattleUserInfoLayout.class, "com.byted.broadcast.lite");
        this.p = (PkStartConsecutiveVictoryInfoLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_consecutive_victory_info, "id", "layout_consecutive_victory_info")), PkStartConsecutiveVictoryInfoLayout.class, "com.byted.broadcast.lite");
        this.s = (PkStarActivityInfoLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_pk_rank_battle_info, "id", "layout_pk_rank_battle_info")), PkStarActivityInfoLayout.class, "com.byted.broadcast.lite");
        this.L = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.pk_atmosphere_left_anim, "id", "pk_atmosphere_left_anim")), HSImageView.class, "com.byted.broadcast.lite");
        this.M = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.pk_atmosphere_right_anim, "id", "pk_atmosphere_right_anim")), HSImageView.class, "com.byted.broadcast.lite");
        this.J = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.left_mvp_container, "id", "left_mvp_container"));
        this.K = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.right_mvp_container, "id", "right_mvp_container"));
        n();
        this.f4483a.a("data_pk_state", this).a("data_link_state", this).a("data_pk_result", this).a("data_pk_time_left", this).a("cmd_show_gift_task_info", this).a("cmd_show_steal_tower_info", this).a("data_pk_current_room_interact_info", this).a("cmd_pk_team_task_instant_kill", this).a("data_pk_team_task_state", this).a("cmd_pk_team_task_state_transfer", this).a("data_pk_team_task_result", this).a("data_pk_team_task_data", this).a("data_pk_team_task_remain_user_num", this).a("data_pk_invite_another_status", this).a("cmd_pk_operational_play_start", this).a("cmd_pk_operational_play_over", this).a("cmd_pk_team_task_like_bonus", this).a("data_pk_team_task_running", this);
        this.dataCenter.a("data_gift_send_success", this);
        s sVar = new s(this.dataCenter);
        this.A = sVar;
        sVar.a((s.a) this);
        this.s.setDataCenter(this.dataCenter);
        enableSubWidgetManager();
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_MVP_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            LinkPKMvpWidget linkPKMvpWidget = new LinkPKMvpWidget(this.contentView, this.containerView);
            this.subWidgetManager.a(linkPKMvpWidget);
            if (ZeusTransformUtils.instanceOf(linkPKMvpWidget, LinkPKMvpWidget.class)) {
                this.G = (LinkPKMvpWidget) ZeusTransformUtils.preCheckCast(linkPKMvpWidget, LinkPKMvpWidget.class, "com.byted.broadcast.lite");
            }
        }
        this.r = new LinkPKOperationalPlayWidget(this.contentView, this.containerView);
        this.subWidgetManager.a(this.r);
        this.q = new LinkPKLynxTaskInfoWidget((View) null, (ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_lynx_pk_task_info, "id", "layout_lynx_pk_task_info")), ViewGroup.class, "com.byted.broadcast.lite"));
        this.subWidgetManager.a(this.q);
        this.H = new PkLastBattleResultWidget();
        this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.pk_last_battle_result_container, "id", "pk_last_battle_result_container"), this.H);
        this.f4483a.a("cmd_log_link", "LinkPkWidget loaded");
        this.dataCenter.a("data_pk_match_state", 5);
    }

    public void onDestroy() {
        if (this.u.b() != null) {
            ((PkProgressBarV2) ZeusTransformUtils.preCheckCast(this.u.b(), PkProgressBarV2.class, "com.byted.broadcast.lite")).c();
        }
        com.bytedance.android.livesdk.LiveDialogFragment hVar = this.k;
        if (hVar != null && hVar.isShowing()) {
            this.k.dismiss();
        }
        com.bytedance.android.livesdk.widget.j jVar = this.j;
        if (jVar != null && jVar.isShowing()) {
            this.j.dismiss();
        }
        this.A.detachView();
        if (this.f4483a != null) {
            this.f4483a.a(this);
        }
        this.t.a();
        Disposable disposable = this.x;
        if (disposable != null) {
            disposable.dispose();
        }
        LinkPkTaskWidget linkPkTaskWidget = this.B;
        if (linkPkTaskWidget != null) {
            linkPkTaskWidget.b();
        }
        Disposable disposable2 = this.y;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.z;
        if (disposable3 != null && !disposable3.isDisposed()) {
            this.z.dispose();
        }
        super.onDestroy();
    }

    public LinkPKMvpWidget a() {
        return this.G;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z;
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.tv_another_game, "id", "tv_another_game")) {
            c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
            HashMap hashMap = new HashMap();
            if (fVar == c.f.PENAL) {
                hashMap.put("oncemore_click_from", "pk_punish");
            } else if (fVar == c.f.FINISHED) {
                hashMap.put("oncemore_click_from", "post_pk_interaction");
                z = true;
                com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_oncemore_click", hashMap, new Object[]{Room.class});
                this.A.a(z);
            }
            z = false;
            com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_oncemore_click", hashMap, new Object[]{Room.class});
            this.A.a(z);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.s.a
    public void b() {
        if (this.u.b() != null) {
            ((PkProgressBarV2) ZeusTransformUtils.preCheckCast(this.u.b(), PkProgressBarV2.class, "com.byted.broadcast.lite")).b();
        }
    }

    private void n() {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.d.b bVar = new com.bytedance.android.live.liveinteract.chatroom.chatroom.d.b(this.f4483a, this.contentView);
        this.t = bVar;
        this.u = bVar.a(ZeusTransformUtils.mapRes(R.id.pk_progress, "id", "pk_progress")).a(new a.c() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$fZ1nEM2i56kwMgTssuNuF7WjRwk
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.c
            public final void onInit(View view) {
                LinkPKWidget.this.a((PkProgressBarV2) view);
            }
        }).a("data_pk_relative_score", new a.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$GlEFUjl1-MqrVcRZxwtkn0dyXFU
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.b
            public final void onChanged(View view, Object obj) {
                LinkPKWidget.this.a((PkProgressBarV2) view, (String) obj);
            }
        }).a("data_pk_anchor_score", new a.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$VsaBME2hjLAnkpiPC-lxXc-57y0
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.b
            public final void onChanged(View view, Object obj) {
                LinkPKWidget.b((PkProgressBarV2) view, (Integer) obj);
            }
        }).a("data_pk_guest_score", new a.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$1g4PQVR8J8FmHL2Bl6e0Cj6zkEU
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.b
            public final void onChanged(View view, Object obj) {
                LinkPKWidget.a((PkProgressBarV2) view, (Integer) obj);
            }
        }).a("cmd_pk_score_force_update", new a.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$V_4bhssMopbj7jtR1FzBVh0Hzvo
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.b
            public final void onChanged(View view, Object obj) {
                LinkPKWidget.this.a((PkProgressBarV2) view, (Boolean) obj);
            }
        }).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PkProgressBarV2 pkProgressBarV2) {
        if (!o()) {
            pkProgressBarV2.setLayerType(1, (Paint) null);
        }
        pkProgressBarV2.setDataholder(this.f4483a);
        pkProgressBarV2.setIsAnchor(this.f4485c);
        pkProgressBarV2.setMShowPkStarAnimationListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PkProgressBarV2 pkProgressBarV2, String str) {
        com.bytedance.android.livesdk.chatroom.RoomContext a2 = com.bytedance.android.livesdk.chatroom.RoomContext.b.a(this.dataCenter, 0L);
        boolean z = false;
        if (a2 != null && !((Boolean) ZeusTransformUtils.preCheckCast(a2.z().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !((Boolean) ZeusTransformUtils.preCheckCast(a2.A().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((Boolean) ZeusTransformUtils.preCheckCast(a2.B().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            z = true;
        }
        pkProgressBarV2.a(z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(PkProgressBarV2 pkProgressBarV2, Integer num) {
        if (pkProgressBarV2.getLeftValue() != num.intValue()) {
            pkProgressBarV2.a(num.intValue(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(PkProgressBarV2 pkProgressBarV2, Integer num) {
        if (pkProgressBarV2.getRightValue() != num.intValue()) {
            pkProgressBarV2.b(num.intValue(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PkProgressBarV2 pkProgressBarV2, Boolean bool) {
        if (bool.booleanValue()) {
            pkProgressBarV2.a(((Integer) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_anchor_score"), Integer.class, "com.byted.broadcast.lite")).intValue(), false);
            pkProgressBarV2.b(((Integer) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_guest_score"), Integer.class, "com.byted.broadcast.lite")).intValue(), false);
        }
    }

    private boolean o() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(TTHostSettingCache.f3594a.a("TT_APP_SETTING", "allow_pk_bar_hw_draw", Integer.TYPE, 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        com.bytedance.android.live.core.b.a.c("chh_sw", "isAllowPkProgressBarHardwareAccelerate() called value:" + intValue);
        return intValue == 1;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.s.a
    public void c() {
        if (this.B == null) {
            this.B = new LinkPkTaskWidget(true);
            if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_PACKUP_BANNER.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                com.bytedance.android.livesdk.ak.a.a().a(new LoadPkTaskWidgetEvent(this.B));
            } else {
                this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.web_view_container, "id", "web_view_container"), this.B);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.s.a
    public void d() {
        if (isViewValid()) {
            c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_battle_invite_tip, "string", "ttlive_live_interact_battle_invite_tip");
            if (fVar == c.f.OPERATIONAL_PLAY || fVar == c.f.OPERATIONAL_PLAY_OVER) {
                mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_battle_invite_bo1_tip, "string", "ttlive_live_interact_battle_invite_bo1_tip");
            }
            com.bytedance.android.livesdk.widget.j jVar = this.v;
            if (jVar == null) {
                this.v = new j.a(this.context).a(5).b(mapRes).a(false).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_accept, "string", "ttlive_live_interact_accept"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$49HPnzMegOnnMbLVvr_PPWYL3Ec
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        LinkPKWidget.this.b(dialogInterface, i);
                    }
                }).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_refuse, "string", "ttlive_live_interact_refuse"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$7Zr441utBz1ZQewe7-KmnKblcDI
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        LinkPKWidget.this.a(dialogInterface, i);
                    }
                }).a(new DialogInterface.OnCancelListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$a_7oM3KDDdT-K32ZX6l1u8Cfr_Q
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        LinkPKWidget.this.a(dialogInterface);
                    }
                }).a();
            } else {
                jVar.setTitle(mapRes);
            }
            if (this.v.isShowing()) {
                return;
            }
            this.v.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        this.f4483a.j = this.f4483a.k;
        if (fVar == c.f.PK || fVar == c.f.OPERATIONAL_PLAY || fVar == c.f.OPERATIONAL_PLAY_OVER) {
            this.A.d();
        }
        com.bytedance.android.live.linkpk.c.h().S = true;
        if (fVar != c.f.PK && fVar != c.f.OPERATIONAL_PLAY && fVar != c.f.OPERATIONAL_PLAY_OVER) {
            this.A.f();
        }
        if (this.A.h() != null) {
            this.A.h().a();
        }
        this.f4483a.bl = c.b.AGAIN_PK.ordinal();
        dialogInterface2.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        this.A.e();
        if (this.A.h() != null) {
            this.A.h().b();
        }
        dialogInterface2.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        this.A.e();
        if (this.A.h() != null) {
            this.A.h().b();
        }
        dialogInterface2.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.s.a
    public void e() {
        if (isViewValid()) {
            this.f4483a.aK = false;
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_battle_invite_reject, "string", "ttlive_live_interact_battle_invite_reject"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.s.a
    public void f() {
        UIUtils.setViewVisibility(this.d, 0);
        UIUtils.setViewVisibility(this.u.b(), 0);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.s.a
    public void g() {
        if (this.f4483a.aG && this.r != null) {
            ((LinkPKOperationalPlayWidget) ZeusTransformUtils.preCheckCast(this.r, LinkPKOperationalPlayWidget.class, "com.byted.broadcast.lite")).a(Boolean.valueOf((this.f4483a.bn == null || this.f4483a.bn.needSkipPenal()) ? false : true));
            this.y = ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.timer(3L, TimeUnit.SECONDS).as(autoDisposeWithTransformer()), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$u65iFCL72e-kP4MGxOe601jYJ44
                public final void accept(Object obj) {
                    LinkPKWidget.this.g((Long) obj);
                }
            });
        } else {
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(Long l) throws Exception {
        h();
    }

    public void h() {
        BattleUserInfo battleUserInfo;
        c.e eVar = (c.e) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_result"), c.e.class, "com.byted.broadcast.lite");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        String id = currentRoom != null ? currentRoom.getOwner().getId() : "";
        if (this.f4483a.r == null || this.f4483a.r.size() < 2) {
            battleUserInfo = null;
        } else {
            battleUserInfo = (BattleUserInfo) ZeusTransformUtils.preCheckCast(this.f4483a.r.get(id), BattleUserInfo.class, "com.byted.broadcast.lite");
            BattleUserInfo battleUserInfo2 = (BattleUserInfo) ZeusTransformUtils.preCheckCast(this.f4483a.r.get(this.f4483a.e), BattleUserInfo.class, "com.byted.broadcast.lite");
            if (a(battleUserInfo2)) {
                if (eVar == c.e.LEFT_WON && battleUserInfo2.battleConsecutiveRecordInfo.consecutiveCount >= 2) {
                    this.l.a();
                } else if (eVar == c.e.RIGHT_WON && battleUserInfo2.battleConsecutiveRecordInfo.consecutiveCount >= 1) {
                    this.l.setConsecutiveWinCount(battleUserInfo2.battleConsecutiveRecordInfo.consecutiveCount + 1);
                } else if (battleUserInfo2.battleConsecutiveRecordInfo.consecutiveCount >= 2) {
                    this.l.setConsecutiveWinCount(battleUserInfo2.battleConsecutiveRecordInfo.consecutiveCount);
                }
            }
        }
        BattleUserInfo battleUserInfo3 = battleUserInfo;
        this.f4483a.aG = false;
        if (this.f4483a.s != null && this.f4483a.s.operationalPlayType == BattleOperationalPlay.OperationalPlayType.OperationalPlayType_MultipleMatches3.ordinal() && this.f4483a.s.multipleMatches3.end) {
            eVar = TextUtils.equals(this.f4483a.s.multipleMatches3.winnerUid, id) ? c.e.LEFT_WON : TextUtils.equals(this.f4483a.s.multipleMatches3.winnerUid, this.f4483a.e) ? c.e.RIGHT_WON : c.e.EVEN;
        }
        this.f.setVisibility(0);
        this.f.setResult(eVar, this.F, this.A.g(), battleUserInfo3, this.f4485c);
        if (this.f4485c && eVar == c.e.RIGHT_WON) {
            x();
        }
        LinkPKLynxTaskInfoWidget linkPKLynxTaskInfoWidget = this.q;
        if (linkPKLynxTaskInfoWidget != null) {
            linkPKLynxTaskInfoWidget.a(eVar);
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_BRAND_OPT_AUDIENCE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 2 || this.f4485c) {
            return;
        }
        A();
    }

    private boolean a(BattleUserInfo battleUserInfo) {
        return (battleUserInfo == null || battleUserInfo.battleConsecutiveRecordInfo == null || battleUserInfo.battleConsecutiveRecordInfo.battleResultType != 1) ? false : true;
    }

    private void p() {
        if (!this.f4483a.at) {
            com.bytedance.android.live.liveinteract.api.c.c.b();
        }
        ((PkProgressBarV2) ZeusTransformUtils.preCheckCast(this.u.b(), PkProgressBarV2.class, "com.byted.broadcast.lite")).setVisibility(0);
        this.d.setVisibility(0);
        if (((Integer) ZeusTransformUtils.preCheckCast(this.f4483a.b("data_pk_battle_mode", 0), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            this.e.setVisibility(0);
        }
        this.f4483a.a("cmd_pk_show_interface", (Object) 0);
    }

    private void q() {
        float f;
        float f2;
        LinkPKLynxTaskInfoWidget linkPKLynxTaskInfoWidget = this.q;
        if (linkPKLynxTaskInfoWidget != null) {
            this.P = true;
            linkPKLynxTaskInfoWidget.a();
        }
        if (this.f4485c && this.i.getHeight() == 0) {
            int screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_STREAM_SIZE_OPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                f = ((screenWidth / 2) * 1.0f) / 9.0f;
                f2 = 16.0f;
            } else {
                f = ((screenWidth / 2) * 1.0f) / 9.0f;
                f2 = 13.0f;
            }
            UIUtils.updateLayout(this.i, screenWidth, (int) (f * f2));
        }
        if (this.f4485c || this.f4483a.ap) {
            this.w = true;
            k();
        }
        this.F = this.f4483a.q;
        this.e.a(((Integer) ZeusTransformUtils.preCheckCast(this.f4483a.b("data_pk_time_left", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), this.F);
        this.e.setVisibility(0);
        this.h.setVisibility(8);
        this.f.setVisibility(4);
        p();
        com.bytedance.android.livesdk.widget.j jVar = this.v;
        if (jVar != null && jVar.isShowing()) {
            this.v.dismiss();
        }
        p.a(this.O);
    }

    private void r() {
        this.e.setOperationalPlayState(((Integer) ZeusTransformUtils.preCheckCast(this.f4483a.b("data_pk_time_left", 0), Integer.class, "com.byted.broadcast.lite")).intValue());
        this.e.setVisibility(0);
        this.h.setVisibility(8);
        this.f.setVisibility(4);
        this.l.setVisibility(0);
        this.m.setVisibility(0);
        p();
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_BRAND_OPT_AUDIENCE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2 && !this.f4485c) {
            A();
        }
        LinkPKLynxTaskInfoWidget linkPKLynxTaskInfoWidget = this.q;
        if (linkPKLynxTaskInfoWidget != null) {
            this.P = true;
            linkPKLynxTaskInfoWidget.a();
        }
        p.a(this.O);
    }

    private void s() {
        this.e.setVisibility(0);
        this.h.setVisibility(8);
        this.f.setVisibility(4);
        p();
    }

    private void t() {
        if (isViewValid()) {
            this.F = this.f4483a.q;
            p();
            this.e.b(((Integer) ZeusTransformUtils.preCheckCast(this.f4483a.b("data_pk_time_left", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), this.F);
            this.l.setVisibility(0);
            if (!this.N && !this.f4485c) {
                this.l.b();
                this.N = true;
            }
            this.m.setVisibility(0);
            LinkPKLynxTaskInfoWidget linkPKLynxTaskInfoWidget = this.q;
            if (linkPKLynxTaskInfoWidget != null && !this.P) {
                linkPKLynxTaskInfoWidget.a();
            }
            com.bytedance.android.live.linkpk.c.h().a("cmd_pk_team_task_notice_is_showing", (Object) false);
        }
    }

    private void u() {
        BattleUserInfo battleUserInfo;
        float f;
        float f2;
        if (this.f4485c) {
            int screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_STREAM_SIZE_OPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                f = ((screenWidth / 2) * 1.0f) / 9.0f;
                f2 = 16.0f;
            } else {
                f = ((screenWidth / 2) * 1.0f) / 9.0f;
                f2 = 13.0f;
            }
            UIUtils.updateLayout(this.i, screenWidth, (int) (f * f2));
            this.h.setVisibility(8);
        }
        this.f.setVisibility(4);
        ((PkProgressBarV2) ZeusTransformUtils.preCheckCast(this.u.b(), PkProgressBarV2.class, "com.byted.broadcast.lite")).a();
        this.e.a();
        this.l.setVisibility(0);
        if (!this.N && !this.f4485c) {
            if (this.f4483a.r != null && this.f4483a.r.size() >= 2 && (battleUserInfo = (BattleUserInfo) ZeusTransformUtils.preCheckCast(this.f4483a.r.get(this.f4483a.e), BattleUserInfo.class, "com.byted.broadcast.lite")) != null && battleUserInfo.battleConsecutiveRecordInfo != null && battleUserInfo.battleConsecutiveRecordInfo.battleResultType == 1 && battleUserInfo.battleConsecutiveRecordInfo.consecutiveCount >= 2) {
                this.l.setConsecutiveWinCount(battleUserInfo.battleConsecutiveRecordInfo.consecutiveCount);
            }
            this.l.b();
            this.N = true;
        }
        this.m.setVisibility(0);
        this.e.setVisibility(0);
        ((PkProgressBarV2) ZeusTransformUtils.preCheckCast(this.u.b(), PkProgressBarV2.class, "com.byted.broadcast.lite")).setVisibility(8);
        this.d.setVisibility(8);
        com.bytedance.android.livesdk.widget.j jVar = this.v;
        if (jVar != null && jVar.isShowing()) {
            this.v.dismiss();
        }
        ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
        layoutParams.height = an.a(0.0f);
        this.n.setLayoutParams(layoutParams);
        if (this.f4485c) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("connection_type", "anchor");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_connection_transform", hashMap, new Object[]{com.bytedance.android.live.linkpk.c.h().l(), Room.class});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        if (fVar == c.f.PK || fVar == c.f.OPERATIONAL_PLAY || fVar == c.f.OPERATIONAL_PLAY_OVER) {
            com.bytedance.android.livesdk.ao.b.bd.setValue(Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bd.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() - 1));
            com.bytedance.android.livesdk.ao.b.l.setValue(br.b(System.currentTimeMillis()));
            s sVar = this.A;
            if (sVar != null) {
                sVar.a(true, false);
                return;
            }
            return;
        }
        if (this.f4485c && fVar == c.f.PENAL) {
            com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                iVar.a(com.bytedance.android.live.linkpk.c.h().g);
            }
            com.bytedance.android.livesdk.log.h.a().a("punish_end", new Object[]{iVar.e("disconnect").a(String.valueOf((System.currentTimeMillis() - this.f4483a.W) / 1000)), this.f4483a.l(), Room.class});
        }
        this.f4483a.a("data_pk_result", c.e.RIGHT_WON).a("cmd_stop_interact", false);
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_close_interact, "string", "ttlive_interact_close_interact"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.A.a(z, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        final c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        if (fVar == c.f.PK || fVar == c.f.OPERATIONAL_PLAY || fVar == c.f.OPERATIONAL_PLAY_OVER || fVar == c.f.PENAL || fVar == c.f.FINISHED) {
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.PK_FEEDBACK_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            String str = PkFeedbackDialog.f4618c;
            if (booleanValue && (fVar == c.f.PK || fVar == c.f.OPERATIONAL_PLAY || fVar == c.f.OPERATIONAL_PLAY_OVER)) {
                if (this.f4483a.j != 0) {
                    str = PkFeedbackDialog.f4617b;
                }
                PkFeedbackDialog a2 = PkFeedbackDialog.a(true, this.f4484b, str, this.dataCenter, null);
                this.k = a2;
                ((PkFeedbackDialog) ZeusTransformUtils.preCheckCast(a2, PkFeedbackDialog.class, "com.byted.broadcast.lite")).a(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$dxo6HhT8gtZMluEZeeLaVc1I2lE
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkPKWidget.this.c(fVar, view);
                    }
                });
                ((PkFeedbackDialog) ZeusTransformUtils.preCheckCast(this.k, PkFeedbackDialog.class, "com.byted.broadcast.lite")).b(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$Q-vo3glgiJFKPdWEIDGUPzWHYj4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkPKWidget.this.e(view);
                    }
                });
                ((PkFeedbackDialog) ZeusTransformUtils.preCheckCast(this.k, PkFeedbackDialog.class, "com.byted.broadcast.lite")).c(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$c4JdWhGVYQtZuh42-A0CUMuTj58
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkPKWidget.this.d(view);
                    }
                });
            } else if (fVar == c.f.PENAL || fVar == c.f.FINISHED) {
                if (this.f4483a.j != 0) {
                    str = PkFeedbackDialog.f4617b;
                }
                PkFeedbackDialog a3 = PkFeedbackDialog.a(true, this.f4484b, str, this.dataCenter, null);
                this.k = a3;
                ((PkFeedbackDialog) ZeusTransformUtils.preCheckCast(a3, PkFeedbackDialog.class, "com.byted.broadcast.lite")).a(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$eOkuOAPs3eqO3XsN4cq8kftzh8w
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkPKWidget.this.b(fVar, view);
                    }
                });
                ((PkFeedbackDialog) ZeusTransformUtils.preCheckCast(this.k, PkFeedbackDialog.class, "com.byted.broadcast.lite")).b(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$reRUKekx5Q4uK7f2R5Y4PBnoqtM
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkPKWidget.this.c(view);
                    }
                });
                ((PkFeedbackDialog) ZeusTransformUtils.preCheckCast(this.k, PkFeedbackDialog.class, "com.byted.broadcast.lite")).c(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$FMtqbU8QEJcBfo9MTDaA_KudNMQ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkPKWidget.this.b(view);
                    }
                });
            } else {
                c cVar = new c();
                this.k = cVar;
                ((c) ZeusTransformUtils.preCheckCast(cVar, c.class, "com.byted.broadcast.lite")).a(fVar);
                ((c) ZeusTransformUtils.preCheckCast(this.k, c.class, "com.byted.broadcast.lite")).a(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$atkUYglgoefjKtLoIBkdhjYQRPU
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkPKWidget.this.a(fVar, view);
                    }
                });
                ((c) ZeusTransformUtils.preCheckCast(this.k, c.class, "com.byted.broadcast.lite")).b(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$dM5V5i73GZhwlK3YJON_gt_39kw
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkPKWidget.this.a(view);
                    }
                });
            }
            this.k.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), PkFeedbackDialog.f4616a);
            return;
        }
        com.bytedance.android.livesdk.widget.j a4 = com.bytedance.android.live.liveinteract.widget.widget.b.a(this.context, fVar, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$rMfrCkCsv3SKOT5MDQXWSn5Ypig
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LinkPKWidget.this.a(fVar, dialogInterface, i);
            }
        });
        this.j = a4;
        if (a4.isShowing()) {
            return;
        }
        this.j.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(c.f fVar, View view) {
        a((DialogInterface) null, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(c.f fVar, View view) {
        a((DialogInterface) null, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c.f fVar, View view) {
        a((DialogInterface) null, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.k.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c.f fVar, DialogInterface dialogInterface, int i) {
        a((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite"), fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void v() {
        /*
            r8 = this;
            com.bytedance.android.live.linkpk.c r0 = r8.f4483a
            java.lang.String r1 = "data_pk_state"
            java.lang.Object r0 = r0.e(r1)
            java.lang.Class<com.bytedance.android.live.linkpk.c$f> r1 = com.bytedance.android.live.linkpk.c.f.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.bytedance.android.live.linkpk.c$f r0 = (com.bytedance.android.live.linkpk.c.f) r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            com.bytedance.android.live.linkpk.c$f r2 = com.bytedance.android.live.linkpk.c.f.PENAL
            r3 = 1
            java.lang.String r4 = "oncemore_click_from"
            r5 = 0
            if (r0 != r2) goto L26
            java.lang.String r2 = "pk_punish"
            r1.put(r4, r2)
        L24:
            r2 = 0
            goto L37
        L26:
            com.bytedance.android.live.linkpk.c$f r2 = com.bytedance.android.live.linkpk.c.f.FINISHED
            if (r0 != r2) goto L31
            java.lang.String r2 = "post_pk_interaction"
            r1.put(r4, r2)
            r2 = 1
            goto L37
        L31:
            java.lang.String r2 = ""
            r1.put(r4, r2)
            goto L24
        L37:
            com.bytedance.android.live.linkpk.c r4 = r8.f4483a
            boolean r4 = r4.i
            if (r4 == 0) goto L40
            java.lang.String r4 = "inviter"
            goto L42
        L40:
            java.lang.String r4 = "invitee"
        L42:
            java.lang.String r6 = "anchor_type"
            r1.put(r6, r4)
            com.bytedance.android.live.linkpk.c$f r4 = com.bytedance.android.live.linkpk.c.f.OPERATIONAL_PLAY
            java.lang.String r6 = "button_type"
            if (r0 == r4) goto L58
            com.bytedance.android.live.linkpk.c$f r4 = com.bytedance.android.live.linkpk.c.f.OPERATIONAL_PLAY_OVER
            if (r0 != r4) goto L52
            goto L58
        L52:
            java.lang.String r0 = "oncemore"
            r1.put(r6, r0)
            goto L5d
        L58:
            java.lang.String r0 = "1in1_oncemore"
            r1.put(r6, r0)
        L5d:
            com.bytedance.android.live.linkpk.c r0 = r8.f4483a
            boolean r0 = r0.i
            if (r0 == 0) goto L68
            com.bytedance.android.live.linkpk.c r0 = r8.f4483a
            java.lang.String r0 = r0.e
            goto L6e
        L68:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.f4484b
            java.lang.String r0 = r0.getOwnerUserId()
        L6e:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r4 = "invitee_id"
            r1.put(r4, r0)
            com.bytedance.android.live.linkpk.c r0 = r8.f4483a
            boolean r0 = r0.i
            if (r0 == 0) goto L84
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.f4484b
            java.lang.String r0 = r0.getOwnerUserId()
            goto L88
        L84:
            com.bytedance.android.live.linkpk.c r0 = r8.f4483a
            java.lang.String r0 = r0.e
        L88:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r4 = "inviter_id"
            r1.put(r4, r0)
            com.bytedance.android.livesdk.log.model.i r0 = new com.bytedance.android.livesdk.log.model.i
            r0.<init>()
            com.bytedance.android.live.linkpk.c r4 = com.bytedance.android.live.linkpk.c.h()
            int r4 = r4.N
            if (r4 != 0) goto La7
            com.bytedance.android.live.linkpk.c r4 = com.bytedance.android.live.linkpk.c.h()
            long r6 = r4.g
            r0.a(r6)
        La7:
            com.bytedance.android.livesdk.log.h r4 = com.bytedance.android.livesdk.log.h.a()
            r6 = 3
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r6[r5] = r0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            r6[r3] = r0
            r0 = 2
            com.bytedance.android.live.linkpk.c r3 = r8.f4483a
            com.bytedance.android.livesdk.log.model.h r3 = r3.l()
            r6[r0] = r3
            java.lang.String r0 = "livesdk_pk_oncemore_click"
            r4.a(r0, r1, r6)
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.s r0 = r8.A
            r0.a(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPKWidget.v():void");
    }

    private void w() {
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        if (fVar == c.f.PENAL) {
            hashMap.put("oncemore_click_from", "pk_punish");
        } else if (fVar == c.f.FINISHED) {
            hashMap.put("oncemore_click_from", "post_pk_interaction");
        } else {
            hashMap.put("oncemore_click_from", "");
        }
        hashMap.put("anchor_type", this.f4483a.i ? "inviter" : "invitee");
        if (fVar == c.f.OPERATIONAL_PLAY || fVar == c.f.OPERATIONAL_PLAY_OVER) {
            hashMap.put("button_type", "oncemore");
        } else {
            hashMap.put("button_type", "2in3_oncemore");
        }
        hashMap.put("invitee_id", String.valueOf(this.f4483a.i ? this.f4483a.e : this.f4484b.getOwner().getId()));
        hashMap.put("inviter_id", String.valueOf(this.f4483a.i ? this.f4484b.getOwner().getId() : this.f4483a.e));
        com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
        if (com.bytedance.android.live.linkpk.c.h().N == 0) {
            iVar.a(com.bytedance.android.live.linkpk.c.h().g);
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_oncemore_click", hashMap, new Object[]{iVar, Room.class, this.f4483a.l()});
        if (((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).inOperationalPlayBeInvited()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_operational_play_no_support_being_invited, "string", "ttlive_interact_pk_operational_play_no_support_being_invited"));
            return;
        }
        this.f4483a.x = true;
        this.dataCenter.a("cmd_pk_operational_play_startup", 0);
        com.bytedance.android.livesdk.LiveDialogFragment hVar = this.k;
        if (hVar == null || !hVar.isShowing()) {
            return;
        }
        this.k.dismiss();
    }

    private void a(DialogInterface dialogInterface, c.f fVar) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        if (isViewValid() && !this.f4483a.aL) {
            this.f4483a.Y = true;
            if (fVar == c.f.PK || fVar == c.f.OPERATIONAL_PLAY || fVar == c.f.OPERATIONAL_PLAY_OVER) {
                com.bytedance.android.livesdk.ao.b.bd.setValue(Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bd.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() - 1));
                com.bytedance.android.livesdk.ao.b.l.setValue(br.b(System.currentTimeMillis()));
                s sVar = this.A;
                if (sVar != null) {
                    sVar.a(true, false);
                }
            } else {
                if (this.f4485c && fVar == c.f.PENAL) {
                    com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
                    if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                        iVar.a(com.bytedance.android.live.linkpk.c.h().g);
                    }
                    com.bytedance.android.livesdk.log.h.a().a("punish_end", new HashMap(), new Object[]{iVar.e("disconnect").a(String.valueOf((System.currentTimeMillis() - this.f4483a.W) / 1000)), this.f4483a.l(), Room.class});
                }
                this.f4483a.a("data_pk_result", c.e.RIGHT_WON).a("cmd_stop_interact", false);
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_close_interact, "string", "ttlive_interact_close_interact"));
            }
            if (dialogInterface2 == null) {
                this.k.dismiss();
            } else {
                dialogInterface2.dismiss();
            }
            this.dataCenter.a("data_pk_chiji_stage", 4);
        }
    }

    private void x() {
        Integer[] numArr;
        if (this.C == null) {
            this.C = (com.bytedance.android.live.broadcast.api.a.b) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_sticker_message_manager"), com.bytedance.android.live.broadcast.api.a.b.class, "com.byted.broadcast.lite");
        }
        if (this.C == null || (numArr = (Integer[]) LiveConfigSettingKeys.PK_PANEL_STICKER.getValue()) == null || numArr.length <= 0) {
            return;
        }
        if (this.E == null) {
            this.E = new Random();
        }
        com.bytedance.android.livesdk.gift.effect.b.b a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(numArr[this.E.nextInt(numArr.length)].intValue(), true, ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PK_PANEL_STICKER_DURATION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue(), false);
        this.D = a2;
        if (a2 == null) {
            return;
        }
        this.f4483a.bp = c.d.SHOW;
        this.C.a(this.D);
        com.bytedance.android.livesdk.gift.effect.b.a a3 = this.C.a();
        if (a3 == null || a3.a() == this.D.a()) {
            return;
        }
        this.C.b();
    }

    private void y() {
        com.bytedance.android.live.broadcast.api.a.b bVar;
        com.bytedance.android.livesdk.gift.effect.b.a a2;
        if (this.f4485c && this.D != null && (bVar = this.C) != null && (a2 = bVar.a()) != null && a2.a() == this.D.a()) {
            this.C.b();
        }
        this.f4483a.bp = c.d.HIDE;
        this.D = null;
    }

    private void a(String str) {
        com.bytedance.android.livesdk.LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite"), ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(str).c(280).d(384).a());
    }

    public void k() {
        if (this.w && this.f4483a.b("data_pk_state", c.f.DISABLED) == c.f.PK) {
            this.w = false;
            long j = this.f4483a.q;
            if (j != 0 && LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE.getValue() != null && ((Map) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE.getValue(), Map.class, "com.byted.broadcast.lite")).containsKey(Long.valueOf(j))) {
                com.bytedance.android.livesdk.config.an anVar = (com.bytedance.android.livesdk.config.an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), com.bytedance.android.livesdk.config.an.class, "com.byted.broadcast.lite");
                if (anVar != null) {
                    ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
                    if (PkStarActivityInfoLayout.a.a()) {
                        layoutParams.width = an.a(100.0f);
                        layoutParams.height = an.a(100.0f);
                    } else {
                        layoutParams.width = an.a(375.0f);
                        layoutParams.height = an.a(248.0f);
                    }
                    this.g.setLayoutParams(layoutParams);
                    com.bytedance.android.live.liveinteract.plantform.utils.m.a(this.g, anVar.q);
                }
            } else {
                ViewGroup.LayoutParams layoutParams2 = this.g.getLayoutParams();
                layoutParams2.width = an.a(100.0f);
                layoutParams2.height = an.a(100.0f);
                this.g.setLayoutParams(layoutParams2);
                com.bytedance.android.live.liveinteract.plantform.utils.m.a(this.g, LiveSettingKeys.ASSET_ANIM_ID_MAP.getValue() == null ? 0L : ((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(LiveSettingKeys.ASSET_ANIM_ID_MAP.getValue(), com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).a());
            }
            this.g.setVisibility(0);
            this.dataCenter.a("cmd_pk_start_animation_showing", true);
            if (this.f4483a.r != null && this.f4483a.r.size() >= 2) {
                Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                String id = currentRoom != null ? currentRoom.getOwner().getId() : "";
                TeamTask teamTask = this.f4483a.A;
                if (teamTask != null && teamTask.teamTaskConfig != null) {
                    int i = (teamTask.teamTaskConfig.taskType > 0L ? 1 : (teamTask.teamTaskConfig.taskType == 0L ? 0 : -1));
                }
                BattleUserInfo battleUserInfo = (BattleUserInfo) ZeusTransformUtils.preCheckCast(this.f4483a.r.get(id), BattleUserInfo.class, "com.byted.broadcast.lite");
                BattleUserInfo battleUserInfo2 = (BattleUserInfo) ZeusTransformUtils.preCheckCast(this.f4483a.r.get(this.f4483a.e), BattleUserInfo.class, "com.byted.broadcast.lite");
                if (battleUserInfo != null && battleUserInfo.battleConsecutiveRecordInfo != null && battleUserInfo.battleConsecutiveRecordInfo.battleResultType == 1 && battleUserInfo.battleConsecutiveRecordInfo.consecutiveCount >= 1 && z()) {
                    if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_PK_HYBRID_REFACTORING.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        this.p.setVisibility(8);
                        LinkPKLynxTaskInfoWidget linkPKLynxTaskInfoWidget = this.q;
                        if (linkPKLynxTaskInfoWidget != null) {
                            linkPKLynxTaskInfoWidget.c(String.valueOf(battleUserInfo.battleConsecutiveRecordInfo.consecutiveCount + 1));
                        }
                    } else {
                        this.p.setVisibility(0);
                        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_TEAM_TASK_LYNX_HANDLE_VISIBLE_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                            this.q.b(4);
                        }
                        this.p.a(battleUserInfo.battleConsecutiveRecordInfo.consecutiveCount, this.f4485c);
                        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.timer(2600L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$2_nrQntEjRRDw_Aej1fZYUmdl2Y
                            public final void accept(Object obj) {
                                LinkPKWidget.this.e((Long) obj);
                            }
                        }, new $$Lambda$UhflsWsHxMdZbcrkTBn8ug1F8aU(this));
                    }
                } else {
                    this.p.setVisibility(8);
                }
                this.s.a(j, battleUserInfo, this.f4485c);
                if (battleUserInfo2 != null && battleUserInfo2.battleConsecutiveRecordInfo != null && battleUserInfo2.battleConsecutiveRecordInfo.battleResultType == 1 && battleUserInfo2.battleConsecutiveRecordInfo.consecutiveCount >= 2) {
                    this.l.setConsecutiveWinCount(battleUserInfo2.battleConsecutiveRecordInfo.consecutiveCount);
                }
                if (battleUserInfo != null && battleUserInfo2 != null) {
                    this.o.a(battleUserInfo, battleUserInfo2, this.f4485c);
                }
                if (battleUserInfo2 != null) {
                    this.l.a(battleUserInfo2);
                }
            }
            if (this.f4483a.q != 0) {
                this.l.setVisibility(8);
                this.o.setVisibility(0);
                this.o.a(this.f4483a.q);
                ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.timer(1800L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$ujRVkfmiaS1CxKHAGG0GDsE56eU
                    public final void accept(Object obj) {
                        LinkPKWidget.this.d((Long) obj);
                    }
                }, new $$Lambda$UhflsWsHxMdZbcrkTBn8ug1F8aU(this));
            }
            this.x = Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$WojleTFdViGEguAs8VvSUKfPzBc
                public final void accept(Object obj) {
                    LinkPKWidget.this.c((Long) obj);
                }
            }, new $$Lambda$UhflsWsHxMdZbcrkTBn8ug1F8aU(this));
            if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_BRAND_OPT_AUDIENCE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2 && !this.f4485c) {
                A();
            }
            this.f4483a.a("cmd_pk_team_task_notice_is_showing", (Object) false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Long l) throws Exception {
        this.p.a();
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_TEAM_TASK_LYNX_HANDLE_VISIBLE_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            Disposable disposable = this.z;
            if (disposable != null) {
                disposable.dispose();
                this.z = null;
            }
            this.z = ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.timer(400L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$sar88RqDY_gOlENwE3UFhrsnJrQ
                public final void accept(Object obj) {
                    LinkPKWidget.this.f((Long) obj);
                }
            }, new $$Lambda$UhflsWsHxMdZbcrkTBn8ug1F8aU(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(Long l) throws Exception {
        this.q.b(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Long l) throws Exception {
        this.o.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Long l) throws Exception {
        this.g.setVisibility(8);
        this.o.setVisibility(8);
        this.l.setVisibility(0);
        if (!this.N && !this.f4485c) {
            this.l.b();
            this.N = true;
        }
        this.m.setVisibility(0);
        this.dataCenter.a("cmd_pk_start_animation_showing", false);
    }

    private boolean z() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_PK_HYBRID_REFACTORING.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return true;
        }
        return (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_PK_HYBRID_REFACTORING.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || this.f4483a.J || this.f4483a.H) ? false : true;
    }

    private void A() {
        this.J.setVisibility(8);
        this.K.setVisibility(8);
        final int visibility = this.s.getVisibility();
        this.s.setVisibility(8);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.J, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(this.K, "alpha", 0.0f, 1.0f));
        animatorSet.setStartDelay(1500L);
        animatorSet.setDuration(150L);
        animatorSet.start();
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPKWidget.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LinkPKWidget.this.J.setVisibility(0);
                LinkPKWidget.this.K.setVisibility(0);
                LinkPKWidget.this.s.setVisibility(visibility);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                LinkPKWidget.this.J.setVisibility(8);
                LinkPKWidget.this.K.setVisibility(8);
            }
        });
    }

    private void c(boolean z) {
        if (z) {
            if (this.L.getVisibility() == 0) {
                return;
            }
            if (this.M.getVisibility() == 0) {
                this.M.setVisibility(8);
            }
            com.bytedance.android.live.liveinteract.plantform.utils.m.a(this.L, ((com.bytedance.android.livesdk.model.j) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS.getValue(), com.bytedance.android.livesdk.model.j.class, "com.byted.broadcast.lite")).h());
            this.L.setVisibility(0);
            ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.timer(3000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$quBKYCZd_dObhSkgDUWobeKn0jg
                public final void accept(Object obj) {
                    LinkPKWidget.this.b((Long) obj);
                }
            }, new $$Lambda$UhflsWsHxMdZbcrkTBn8ug1F8aU(this));
            return;
        }
        if (this.M.getVisibility() == 0) {
            return;
        }
        if (this.L.getVisibility() == 0) {
            this.L.setVisibility(8);
        }
        com.bytedance.android.live.liveinteract.plantform.utils.m.a(this.M, ((com.bytedance.android.livesdk.model.j) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_ATMOSPHERE_ANIMATION_URLS.getValue(), com.bytedance.android.livesdk.model.j.class, "com.byted.broadcast.lite")).i());
        this.M.setVisibility(0);
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.timer(3000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKWidget$wzrXSGZRU8KjfIcbe5CtVY2mE5U
            public final void accept(Object obj) {
                LinkPKWidget.this.a((Long) obj);
            }
        }, new $$Lambda$UhflsWsHxMdZbcrkTBn8ug1F8aU(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Long l) throws Exception {
        this.L.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        this.M.setVisibility(8);
    }

    public void b(boolean z) {
        c(z);
    }

    public void a(com.bytedance.android.livesdk.message.model.br brVar) {
        this.f4483a.az = "normal";
        this.A.f5107a = false;
        this.A.a(brVar);
        if (brVar.c == null || !brVar.c.enableTask) {
            return;
        }
        c();
    }

    public void a(com.bytedance.android.live.liveinteract.pk.c cVar) {
        com.bytedance.android.live.liveinteract.pk.c cVar2 = (com.bytedance.android.live.liveinteract.pk.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.live.liveinteract.pk.c.class, "com.byted.broadcast.lite");
        if (cVar2 == null) {
            return;
        }
        c.h a2 = this.O.a();
        p.a(this.O, cVar2);
        this.f4483a.a("cmd_log_link", "pk team task from: " + a2 + " to: " + this.O.a());
        if (a2 == this.O.a()) {
            return;
        }
        this.f4483a.a("data_pk_team_task_state", this.O.a());
    }

    public void l() {
        this.A.a();
    }

    public void m() {
        this.A.p_();
    }
}
