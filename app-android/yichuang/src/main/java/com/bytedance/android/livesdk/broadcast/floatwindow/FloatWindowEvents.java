package com.bytedance.android.livesdk.broadcast.floatwindow;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.saas.middleware.login.imp.LoginStatusStub;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.MenuItemType;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType;
import com.bytedance.android.livesdk.broadcast.lottery.LotteryService;
import com.bytedance.android.livesdk.broadcast.lottery.model.JoinType;
import com.bytedance.android.livesdk.broadcast.lottery.model.MemberType;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: FloatWindowEvents.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\"J\u0010\u0010)\u001a\u00020 2\b\u0010*\u001a\u0004\u0018\u00010\u0004J\u000e\u0010+\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\fJ\u0016\u00100\u001a\u00020 2\u0006\u00101\u001a\u0002022\u0006\u0010/\u001a\u00020\fJ\u0016\u00103\u001a\u00020 2\u0006\u00101\u001a\u0002022\u0006\u0010/\u001a\u00020\fJ\u000e\u00104\u001a\u00020 2\u0006\u00105\u001a\u00020\fJ\u0006\u00106\u001a\u00020 J\u0006\u00107\u001a\u00020 J\u0006\u00108\u001a\u00020 J\u0006\u00109\u001a\u00020 J\u0006\u0010:\u001a\u00020 J\u000e\u0010;\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0018J\"\u0010<\u001a\u00020 2\u0006\u0010=\u001a\u00020\u00182\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u0004J \u0010@\u001a\u00020 2\u0006\u0010=\u001a\u00020\u00182\b\u0010A\u001a\u0004\u0018\u00010\u00042\u0006\u0010B\u001a\u00020\fJ\u000e\u0010C\u001a\u00020 2\u0006\u0010=\u001a\u00020\u0018J\u0018\u0010D\u001a\u00020 2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010E\u001a\u00020\fJ \u0010F\u001a\u00020 2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010G\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u0004J\u0016\u0010I\u001a\u00020 2\u0006\u0010J\u001a\u00020\u001c2\u0006\u0010K\u001a\u00020\u001cJ\u000e\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020\u001cJ&\u0010N\u001a\u00020 2\u0006\u0010O\u001a\u00020\u00042\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040QH\u0002R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006R\u0015\u0010\u0012\u001a\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0014\u001a\u00020\u0004*\u00020\f8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u00020\u0004*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u00020\u0004*\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006R"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/FloatWindowEvents;", "", "()V", "gameId", "", "getGameId", "()Ljava/lang/String;", "gameName", "getGameName", "hostName", "getHostName", "isGame", "", "()Z", "setGame", "(Z)V", "roomId", "getRoomId", "userId", "getUserId", "liveType", "getLiveType", "(Z)Ljava/lang/String;", "status", "", "getStatus", "(I)Ljava/lang/String;", "string", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayJoinType;", "getString", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayJoinType;)Ljava/lang/String;", "logCreateLotteryClick", "", "diamonds", "", "winner", "memberType", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType;", "joinType", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/JoinType;", "countDown", "logCreateLotteryFailed", "msg", "logFloatBallClick", "logFloatBallFunctionClick", "button", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "checked", "logFloatBallGamePlayClick", "type", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeGamePlay;", "logFloatBallGamePlayShow", "logFloatBallGamePromoteShow", "promoting", "logFloatBallIncome", "logFloatBallLotteryClick", "logFloatBallMessage", "logFloatBallMoreClick", "logFloatBallMoreShow", "logFloatBallShow", "logInteractionPlayItemClick", "tab", "beforePlayId", "afterPlayId", "logInteractionPlayOpen", "playId", "success", "logInteractionPlayTabClick", "logTeamPlayApplyPermit", "isPermit", "logTeamPlayConfirmDialog", "popName", "buttonName", "logTeamPlayModeClick", "beforeMode", "afterMode", "logTeamPlayOpen", "mode", "sendEvent", "eventName", "params", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FloatWindowEvents {
    public static final FloatWindowEvents a = new FloatWindowEvents();
    private static boolean b;

    private final String d(int i) {
        return i != 1 ? i != 2 ? "stick_edge" : "default" : "open";
    }

    private FloatWindowEvents() {
    }

    private final String f() {
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            return currentRoom.getIdStr();
        }
        return null;
    }

    private final String g() {
        String gameId = ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).gameId();
        return gameId != null ? gameId : "";
    }

    private final String h() {
        String gameName = ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).gameName();
        return gameName != null ? gameName : "";
    }

    private final String i() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        return context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
    }

    public final void a(boolean z) {
        b = z;
    }

    public final void a(int i) {
        n[] nVarArr = new n[4];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("ball_status", d(i));
        a("tobsdk_livesdk_live_ball_show", ak.a(nVarArr));
    }

    public final void b(int i) {
        n[] nVarArr = new n[4];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("ball_status", d(i));
        a("tobsdk_livesdk_live_ball_click", ak.a(nVarArr));
    }

    public final void a() {
        n[] nVarArr = new n[3];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        a("tobsdk_livesdk_live_ball_message", ak.a(nVarArr));
    }

    public final void b() {
        n[] nVarArr = new n[3];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        a("tobsdk_livesdk_live_ball_income", ak.a(nVarArr));
    }

    public final void b(boolean z) {
        n[] nVarArr = new n[5];
        nVarArr[0] = t.a("promote_scene", "live");
        nVarArr[1] = t.a("user_type", "creator");
        nVarArr[2] = t.a("user_id", LoginStatusStub.INSTANCE.getUid());
        nVarArr[3] = t.a("module_name", "sdk_promote_icon");
        StringBuilder sb = new StringBuilder();
        sb.append("{status:");
        sb.append(z ? "promoting" : "unpromote");
        sb.append('}');
        nVarArr[4] = t.a("attr", sb.toString());
        a("tobsdk_livesdk_dygame_module_show", ak.a(nVarArr));
    }

    public final void a(MenuItemType.b bVar, boolean z) {
        String str;
        l.d(bVar, "type");
        if (l.a(bVar, MenuItemType.b.C0048b.a)) {
            str = "tobsdk_livesdk_one_click_join_entry_show";
        } else {
            if (!l.a(bVar, MenuItemType.b.a.a)) {
                throw new kotlin.l();
            }
            str = "tobsdk_livesdk_interactive_command_show";
        }
        n[] nVarArr = new n[6];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("is_open_status", String.valueOf(z ? 1 : 0));
        a(str, ak.a(nVarArr));
    }

    public final void b(MenuItemType.b bVar, boolean z) {
        String str;
        l.d(bVar, "type");
        if (l.a(bVar, MenuItemType.b.C0048b.a)) {
            str = "tobsdk_livesdk_one_click_join_entry_click";
        } else {
            if (!l.a(bVar, MenuItemType.b.a.a)) {
                throw new kotlin.l();
            }
            str = "tobsdk_livesdk_interactive_command_click";
        }
        n[] nVarArr = new n[6];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("is_open_status", String.valueOf(z ? 1 : 0));
        a(str, ak.a(nVarArr));
    }

    public final void c() {
        n[] nVarArr = new n[6];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("host_name", i());
        a("tobsdk_livesdk_ball_more_show", ak.a(nVarArr));
    }

    public final void d() {
        n[] nVarArr = new n[6];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("host_name", i());
        a("tobsdk_livesdk_ball_more_click", ak.a(nVarArr));
    }

    public final void a(MenuItemType menuItemType, boolean z) {
        String str;
        l.d(menuItemType, "button");
        String str2 = "more";
        String str3 = "finish";
        if (l.a(menuItemType, MenuItemType.e.a)) {
            str3 = !z ? "open_message" : "close_message";
            str2 = "message";
        } else {
            if (l.a(menuItemType, MenuItemType.f.a)) {
                str = !z ? "promoting" : "unpromote";
            } else if (l.a(menuItemType, MenuItemType.c.a)) {
                str = "lottery";
            } else if (l.a(menuItemType, MenuItemType.b.C0048b.a)) {
                str = "team_play";
            } else if (l.a(menuItemType, MenuItemType.b.a.a)) {
                str = "interaction_play";
            } else if (l.a(menuItemType, MenuItemType.a.a)) {
                str2 = "finish";
            } else {
                if (!l.a(menuItemType, MenuItemType.d.a)) {
                    throw new kotlin.l();
                }
                str3 = "more";
            }
            str3 = str;
            str2 = "module";
        }
        n[] nVarArr = new n[5];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("click_type", str2);
        nVarArr[4] = t.a("button_type", str3);
        a("tobsdk_livesdk_live_ball_fuction_click", ak.a(nVarArr));
    }

    public final void e() {
        n[] nVarArr = new n[4];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("event_status", LotteryService.a.a() ? "after" : "before");
        a("tobsdk_livesdk_anchor_lottery_click_page_show", ak.a(nVarArr));
    }

    public final void a(long j, long j2, MemberType memberType, JoinType joinType, long j3) {
        String str;
        l.d(memberType, "memberType");
        l.d(joinType, "joinType");
        if (l.a(memberType, MemberType.a.a)) {
            str = "all";
        } else {
            str = l.a(memberType, MemberType.c.a) ? "member" : "fun";
        }
        String str2 = joinType == JoinType.b.b ? "share" : "comment";
        n[] nVarArr = new n[8];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("diamonds", String.valueOf(j));
        nVarArr[4] = t.a("winner", String.valueOf(j2));
        nVarArr[5] = t.a("object", str);
        nVarArr[6] = t.a("way", str2);
        nVarArr[7] = t.a("count_down", String.valueOf(j3));
        a("tobsdk_livesdk_lottery_launch_success", ak.a(nVarArr));
    }

    public final void a(String str) {
        n[] nVarArr = new n[4];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("message", str);
        a("tobsdk_livesdk_lottery_launch_fail", ak.a(nVarArr));
    }

    private final String b(TeamPlayJoinType teamPlayJoinType) {
        int i = b.a[teamPlayJoinType.ordinal()];
        if (i == 1) {
            return "";
        }
        if (i == 2) {
            return "grabbing_mode";
        }
        if (i == 3) {
            return "application_mode";
        }
        throw new kotlin.l();
    }

    public final void a(TeamPlayJoinType teamPlayJoinType, TeamPlayJoinType teamPlayJoinType2) {
        l.d(teamPlayJoinType, "beforeMode");
        l.d(teamPlayJoinType2, "afterMode");
        n[] nVarArr = new n[8];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("before_game_mode", b(teamPlayJoinType));
        nVarArr[6] = t.a("after_game_mode", b(teamPlayJoinType2));
        nVarArr[7] = t.a("is_open_status", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        a("tobsdk_livesdk_one_click_join_mode_click", ak.a(nVarArr));
    }

    public final void a(TeamPlayJoinType teamPlayJoinType) {
        l.d(teamPlayJoinType, "mode");
        n[] nVarArr = new n[7];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("game_mode", b(teamPlayJoinType));
        nVarArr[6] = t.a("is_open_status", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        a("tobsdk_livesdk_one_click_join_start_click", ak.a(nVarArr));
    }

    public final void a(String str, boolean z) {
        n[] nVarArr = new n[9];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("game_mode", "application_mode");
        nVarArr[6] = t.a("is_open_status", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        nVarArr[7] = t.a("player_user_id", str);
        nVarArr[8] = t.a("button_name", z ? "approval" : "remove");
        a("tobsdk_livesdk_one_click_join_approval_click", ak.a(nVarArr));
    }

    public final void a(String str, String str2, String str3) {
        l.d(str2, "popName");
        l.d(str3, "buttonName");
        n[] nVarArr = new n[10];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("game_mode", "application_mode");
        nVarArr[6] = t.a("is_open_status", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        nVarArr[7] = t.a("player_user_id", str);
        nVarArr[8] = t.a("button_name", str3);
        nVarArr[9] = t.a("pop_name", str2);
        a("tobsdk_livesdk_one_click_join_remove_pop_click", ak.a(nVarArr));
    }

    public final void c(int i) {
        String str = "intervention_mode";
        String str2 = "show_mode";
        if (i != 0) {
            str2 = "intervention_mode";
            str = "show_mode";
        }
        n[] nVarArr = new n[7];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("before_game_mode", str);
        nVarArr[6] = t.a("after_game_mode", str2);
        a("tobsdk_livesdk_interactive_command_mode_click", ak.a(nVarArr));
    }

    public final void a(int i, String str, String str2) {
        n[] nVarArr = new n[8];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("game_mode", i == 0 ? "show_mode" : "intervention_mode");
        nVarArr[6] = t.a("before_play_id", str);
        nVarArr[7] = t.a("after_play_id", str2);
        a("tobsdk_livesdk_interactive_command_gameplay_click", ak.a(nVarArr));
    }

    public final void a(int i, String str, boolean z) {
        n[] nVarArr = new n[8];
        nVarArr[0] = t.a("shoot_way", "direct_shoot");
        nVarArr[1] = t.a("live_type", b ? "game" : "video_live");
        nVarArr[2] = t.a(DefaultLivePlayerActivity.ROOM_ID, f());
        nVarArr[3] = t.a("game_id", g());
        nVarArr[4] = t.a("game_name", h());
        nVarArr[5] = t.a("game_mode", i == 0 ? "show_mode" : "intervention_mode");
        nVarArr[6] = t.a("play_id", str);
        nVarArr[7] = t.a("open_status", z ? "success" : "failure");
        a("tobsdk_livesdk_interactive_command_gameplay_result", ak.a(nVarArr));
    }

    private final void a(String str, Map<String, String> map) {
        h.a().a(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }
}
