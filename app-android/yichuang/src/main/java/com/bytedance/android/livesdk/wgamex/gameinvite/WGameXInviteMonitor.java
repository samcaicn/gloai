package com.bytedance.android.livesdk.wgamex.gameinvite;

import com.bytedance.android.livesdk.message.model.au;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: WGameXInviteMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ>\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013J2\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$J2\u0010%\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0019\u001a\u00020\u001aJ4\u0010&\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameXInviteMonitor;", "", "()V", "KEY_HTTP_STATUS_CODE", "", "SERVICE_WGAMEXINVITE_ALL_INVITE_TRACK", "SERVICE_WGAMEXINVITE_AUDIENCE_OPENGAME_ALL", "SERVICE_WGAMEXINVITE_AUDIENCE_OPENGAME_ERROR", "SERVICE_WGAMEXINVITE_FETCH_CONFIG_ERROR", "SERVICE_WGAMEXINVITE_SINGLE_INVITE_TRACK", "STATUS_ANCHOR_CANCEL", "", "STATUS_ANCHOR_INVITE", "STATUS_AUDIENCE_AGREE", "STATUS_AUDIENCE_IGNORE", "STATUS_AUDIENCE_RECEIVE_INVITE", "monitorFetchConfigError", "", "gameId", "", "roomId", "switchId", "inviteId", "userID", "playKind", "throwable", "", "monitorInviteTrack", "isSingle", "", "status", "monitorOpenGame", "success", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "gameInvite", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "monitorOpenGameFail", "monitorOpenGameNotInstall", "schemaForCheck", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WGameXInviteMonitor {
    public static final WGameXInviteMonitor a = new WGameXInviteMonitor();

    private WGameXInviteMonitor() {
    }

    public final void a(boolean z, int i, long j, String str, long j2, long j3, long j4) {
        kotlin.jvm.internal.l.d(str, "inviteId");
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "game_id", j3);
        com.bytedance.android.live.core.c.a.a(jSONObject, "play_kind", j4);
        com.bytedance.android.live.core.c.a.a(jSONObject, IPerformanceManager.Params.room_id, j2);
        com.bytedance.android.live.core.c.a.a(jSONObject, "switch_id", j);
        com.bytedance.android.live.core.c.a.a(jSONObject, "invite_id", str);
        com.bytedance.android.live.core.c.f.a(z ? "ttlive_wgamex_single_invite_track" : "ttlive_wgamex_all_invite_track", i, jSONObject);
    }

    public final void a(boolean z, long j, String str, au.b bVar, au.a aVar) {
        String str2;
        kotlin.jvm.internal.l.d(str, "userID");
        int i = !z ? 1 : 0;
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "game_id", bVar != null ? bVar.c : 0L);
        com.bytedance.android.live.core.c.a.a(jSONObject, "play_kind", bVar != null ? bVar.d : 0);
        com.bytedance.android.live.core.c.a.a(jSONObject, IPerformanceManager.Params.room_id, j);
        com.bytedance.android.live.core.c.a.a(jSONObject, "switch_id", bVar != null ? bVar.a : 0L);
        com.bytedance.android.live.core.c.a.a(jSONObject, Api.KEY_USER_ID, str);
        if (aVar == null || (str2 = aVar.a) == null) {
            str2 = "";
        }
        com.bytedance.android.live.core.c.a.a(jSONObject, "invite_id", str2);
        com.bytedance.android.live.core.c.f.a("ttlive_wgamex_invite_audience_open_game_all", i, jSONObject);
    }

    public final void a(long j, String str, au.b bVar, au.a aVar, Throwable th) {
        String str2;
        kotlin.jvm.internal.l.d(str, "userID");
        kotlin.jvm.internal.l.d(th, "throwable");
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "game_id", bVar != null ? bVar.c : 0L);
        com.bytedance.android.live.core.c.a.a(jSONObject, "play_kind", bVar != null ? bVar.d : 0);
        com.bytedance.android.live.core.c.a.a(jSONObject, IPerformanceManager.Params.room_id, j);
        com.bytedance.android.live.core.c.a.a(jSONObject, "switch_id", bVar != null ? bVar.a : 0L);
        com.bytedance.android.live.core.c.a.a(jSONObject, Api.KEY_USER_ID, str);
        if (aVar == null || (str2 = aVar.a) == null) {
            str2 = "";
        }
        com.bytedance.android.live.core.c.a.a(jSONObject, "invite_id", str2);
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.a.class)) {
            com.bytedance.android.live.core.c.a.a(jSONObject, "error_code", ((com.bytedance.android.live.base.c.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b());
        } else if (ZeusTransformUtils.instanceOf(th, com.ss.android.a.a.a.b.class)) {
            com.bytedance.android.live.core.c.a.a(jSONObject, "http_status_code", ((com.ss.android.a.a.a.b) ZeusTransformUtils.preCheckCast(th, com.ss.android.a.a.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
        } else {
            com.bytedance.android.live.core.c.a.a(jSONObject, "error_code", 0);
        }
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_msg", th.getMessage());
        com.bytedance.android.live.core.c.f.a("ttlive_wgamex_invite_audience_open_game_error", 1, jSONObject);
    }

    public final void a(long j, long j2, long j3, String str, String str2, long j4, Throwable th) {
        kotlin.jvm.internal.l.d(str, "inviteId");
        kotlin.jvm.internal.l.d(str2, "userID");
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "game_id", j);
        com.bytedance.android.live.core.c.a.a(jSONObject, IPerformanceManager.Params.room_id, j2);
        com.bytedance.android.live.core.c.a.a(jSONObject, "play_kind", j4);
        com.bytedance.android.live.core.c.a.a(jSONObject, "switch_id", j3);
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.a.class)) {
            com.bytedance.android.live.core.c.a.a(jSONObject, "error_code", ((com.bytedance.android.live.base.c.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b());
        } else if (ZeusTransformUtils.instanceOf(th, com.ss.android.a.a.a.b.class)) {
            com.bytedance.android.live.core.c.a.a(jSONObject, "http_status_code", ((com.ss.android.a.a.a.b) ZeusTransformUtils.preCheckCast(th, com.ss.android.a.a.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
        } else {
            com.bytedance.android.live.core.c.a.a(jSONObject, "error_code", 0);
        }
        if (th != null) {
            com.bytedance.android.live.core.c.a.a(jSONObject, "error_msg", th.getMessage());
        }
        com.bytedance.android.live.core.c.f.a("ttlive_wgamex_invite_fetch_config_error", 1, jSONObject);
    }

    public final void a(long j, String str, au.b bVar, au.a aVar, String str2) {
        String str3;
        kotlin.jvm.internal.l.d(str, "userID");
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "game_id", bVar != null ? bVar.c : 0L);
        com.bytedance.android.live.core.c.a.a(jSONObject, "play_kind", bVar != null ? bVar.d : 0);
        com.bytedance.android.live.core.c.a.a(jSONObject, IPerformanceManager.Params.room_id, j);
        com.bytedance.android.live.core.c.a.a(jSONObject, "switch_id", bVar != null ? bVar.a : 0L);
        com.bytedance.android.live.core.c.a.a(jSONObject, Api.KEY_USER_ID, str);
        if (aVar == null || (str3 = aVar.a) == null) {
            str3 = "";
        }
        com.bytedance.android.live.core.c.a.a(jSONObject, "invite_id", str3);
        if (str2 == null) {
            str2 = "";
        }
        com.bytedance.android.live.core.c.a.a(jSONObject, "schema_for_check", str2);
        com.bytedance.android.live.core.c.f.a("ttlive_wgamex_invite_audience_open_game_error", 4, jSONObject);
    }
}
