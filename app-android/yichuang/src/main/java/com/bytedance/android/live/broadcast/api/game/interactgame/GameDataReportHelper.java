package com.bytedance.android.live.broadcast.api.game.interactgame;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: GameDataReportHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\fJ(\u0010\r\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014J(\u0010\u0015\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011J0\u0010\u0017\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011J0\u0010\u0018\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011J(\u0010\u001a\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ \u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fJ*\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameDataReportHelper;", "", "()V", "TAG", "", "reportCancelGameInvite", "", "inviteId", "gameId", "", "enterFrom", "errCode", "", "reportGameDuration", "gameName", "duration", "isInPk", "", "reportGameGeneralEvent", "obj", "Lorg/json/JSONObject;", "reportGameIntroDialogShow", "isPlayAgain", "reportGameIntroDialogStartGameClick", "reportGameOver", "normalExit", "reportGameStart", "reportReceiveGameInvite", "reportReceiveGameInviteAction", "reportSendGameInvite", "reportTwoPlayerGameIconShow", "inviteeId", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.game.interactgame.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GameDataReportHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final GameDataReportHelper f2325a = new GameDataReportHelper();

    private GameDataReportHelper() {
    }

    public final void a(long j, String str, boolean z, boolean z2) {
        com.bytedance.android.livesdk.u.h a2 = com.bytedance.android.livesdk.u.h.a();
        kotlin.n[] nVarArr = new kotlin.n[4];
        if (str == null) {
            str = "";
        }
        nVarArr[0] = t.a("game_name", str);
        nVarArr[1] = t.a("game_id", String.valueOf(j));
        nVarArr[2] = t.a(NotificationCompat.CATEGORY_STATUS, z ? "play_again" : "first_start");
        nVarArr[3] = t.a("is_pk", z2 ? "1" : "0");
        a2.a("livesdk_live_game_intro_show", ak.a(nVarArr), new Object[]{Room.class});
    }

    public final void a(long j, String str, boolean z, long j2, boolean z2) {
        com.bytedance.android.livesdk.u.h a2 = com.bytedance.android.livesdk.u.h.a();
        kotlin.n[] nVarArr = new kotlin.n[5];
        if (str == null) {
            str = "";
        }
        nVarArr[0] = t.a("game_name", str);
        nVarArr[1] = t.a("game_id", String.valueOf(j));
        nVarArr[2] = t.a(NotificationCompat.CATEGORY_STATUS, z ? "play_again" : "first_start");
        nVarArr[3] = t.a("duration", String.valueOf(j2));
        nVarArr[4] = t.a("is_pk", z2 ? "1" : "0");
        a2.a("livesdk_live_game_intro_click", ak.a(nVarArr), new Object[]{Room.class});
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "inviteeId");
        kotlin.jvm.internal.l.d(str2, "enterFrom");
        com.bytedance.android.livesdk.u.h.a().a("livesdk_game_pinball_show", ak.a(new kotlin.n[]{t.a("invitee", str), t.a("enter_from", str2)}), new Object[]{Room.class});
    }
}
