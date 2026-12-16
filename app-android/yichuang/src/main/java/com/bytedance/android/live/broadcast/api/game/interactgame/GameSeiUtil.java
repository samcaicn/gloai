package com.bytedance.android.live.broadcast.api.game.interactgame;

import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: GameSeiUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u0004J\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameSeiUtil;", "", "()V", "KEY_EXTRA", "", "KEY_GAME_RESULT", "KEY_GAME_SEI", "KEY_STATE", "KEY_TOAST_TEXT", "STATE_COUNTDOWN_START", "STATE_END_PROP_PK", "STATE_GAME_LEAVE", "STATE_GAME_PLAYING", "STATE_GAME_REMATCH", "STATE_GAME_RESULT_END", "STATE_GAME_START", "STATE_START_PROP_PK", "createCountdownStartSeiData", "extraToast", "createGameOverSeiData", "createGamePlayAgainSeiData", "createGamePlayingSeiData", "createGameResultSeiData", "gameResult", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameResult;", "createGameStartSeiData", "createStartPkSeiData", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.game.interactgame.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GameSeiUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final GameSeiUtil f2332a = new GameSeiUtil();

    private GameSeiUtil() {
    }

    public final String a(String str) {
        kotlin.jvm.internal.l.d(str, "extraToast");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("toast_text", str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("state", "countdownStart");
        jSONObject2.put("extra", jSONObject);
        String jSONObject3 = jSONObject2.toString();
        kotlin.jvm.internal.l.b(jSONObject3, "json.toString()");
        return jSONObject3;
    }
}
