package com.bytedance.android.livesdk.gift.platform.airdropgift;

import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: AirdropMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0012J/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J8\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J(\u0010\u001a\u001a\u00020\u000b2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/AirdropMonitor;", "", "()V", "KEY_HTTP_STATUS_CODE", "", "SERVICE_AIRDROP_GIFT_AUTHORIZE_ALL", "SERVICE_AIRDROP_GIFT_AUTHORIZE_ERROR", "SERVICE_AIRDROP_GIFT_FETCH_CONFIG_ERROR", "SERVICE_AIRDROP_GIFT_SYNC_LIST_ALL", "SERVICE_AIRDROP_GIFT_SYNC_LIST_ERROR", "monitorAuthorizeAll", "", "success", "", "gameId", "", "roomId", "playKind", "(ZJJLjava/lang/Long;)V", "monitorAuthorizeFail", "throwable", "", "(JJLjava/lang/Long;Ljava/lang/Throwable;)V", "monitorFetchConfigError", "switchId", "roundID", "monitorGiftSync", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/gift/platform/core/model/GiftListResult;", "airdropGiftConfig", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/AirdropGiftConfig;", "monitorGiftSyncFail", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AirdropMonitor {
    public static final AirdropMonitor a = new AirdropMonitor();

    private AirdropMonitor() {
    }

    public final void a(boolean z, long j, long j2, Long l) {
        int i = !z ? 1 : 0;
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "game_id", j);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "play_kind", l != null ? l.longValue() : 0L);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, DefaultLivePlayerActivity.ROOM_ID, j2);
        glide.a("ttlive_wgamex_airdrop_gift_authorize_all", i, jSONObject);
    }

    public final void a(long j, long j2, Long l, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "game_id", j);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "play_kind", l != null ? l.longValue() : 0L);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, DefaultLivePlayerActivity.ROOM_ID, j2);
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class)) {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_code", ((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b());
        } else if (ZeusTransformUtils.instanceOf(th, com.ss.android.a.a.a_.b.class)) {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "http_status_code", ((com.ss.android.a.a.a_.b) ZeusTransformUtils.preCheckCast(th, com.ss.android.a.a.a_.b.class, "com.byted.broadcast.lite")).a());
        } else {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_code", 0);
        }
        if (th != null) {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_msg", th.getMessage());
        }
        glide.a("ttlive_wgamex_airdrop_gift_authorize_error", 1, jSONObject);
    }

    public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.gift.platform.core.model.c> dVar, a aVar, Throwable th) {
        w<Room> a2;
        l.d(aVar, "airdropGiftConfig");
        Room room = null;
        int i = 1;
        if ((dVar != null ? (com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite") : null) != null) {
            i = (af.a(((com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite")).c) || (((com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite")).c.size() == 1 && af.a(((GiftPage) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.gift.platform.core.model.c) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.platform.core.model.c.class, "com.byted.broadcast.lite")).c.get(0), GiftPage.class, "com.byted.broadcast.lite")).gifts))) ? 4 : 0;
        }
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "game_id", aVar.a);
        g a3 = j.a(RoomContext.class);
        if (!ZeusTransformUtils.instanceOf(a3, RoomContext.class)) {
            a3 = null;
        }
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a3, RoomContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null && (a2 = roomContext.a()) != null) {
            room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        }
        com.bytedance.android.live.core.monitor.a.a(jSONObject, DefaultLivePlayerActivity.ROOM_ID, room != null ? room.getId() : 0L);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "play_kind", aVar.c);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "switch_id", aVar.e);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "round_id", aVar.b);
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class)) {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_code", ((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b());
        } else if (ZeusTransformUtils.instanceOf(th, com.ss.android.a.a.a_.b.class)) {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "http_status_code", ((com.ss.android.a.a.a_.b) ZeusTransformUtils.preCheckCast(th, com.ss.android.a.a.a_.b.class, "com.byted.broadcast.lite")).a());
        } else {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_code", 0);
        }
        if (th != null) {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_msg", th.getMessage());
        }
        glide.a("ttlive_wgamex_airdrop_gift_sync_list_all", i, jSONObject);
    }

    public final void a(a aVar, Throwable th) {
        w<Room> a2;
        l.d(aVar, "airdropGiftConfig");
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "game_id", aVar.a);
        g a3 = j.a(RoomContext.class);
        Room room = null;
        if (!ZeusTransformUtils.instanceOf(a3, RoomContext.class)) {
            a3 = null;
        }
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a3, RoomContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null && (a2 = roomContext.a()) != null) {
            room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        }
        com.bytedance.android.live.core.monitor.a.a(jSONObject, DefaultLivePlayerActivity.ROOM_ID, room != null ? room.getId() : 0L);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "play_kind", aVar.c);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "switch_id", aVar.e);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "round_id", aVar.b);
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class)) {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_code", ((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b());
        } else if (ZeusTransformUtils.instanceOf(th, com.ss.android.a.a.a_.b.class)) {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "http_status_code", ((com.ss.android.a.a.a_.b) ZeusTransformUtils.preCheckCast(th, com.ss.android.a.a.a_.b.class, "com.byted.broadcast.lite")).a());
        } else {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_code", 0);
        }
        if (th != null) {
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_msg", th.getMessage());
        }
        glide.a("ttlive_wgamex_airdrop_gift_sync_list_error", 1, jSONObject);
    }
}
