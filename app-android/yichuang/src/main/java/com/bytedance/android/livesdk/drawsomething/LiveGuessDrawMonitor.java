package com.bytedance.android.livesdk.drawsomething;

import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveGuessDrawMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/drawsomething/LiveGuessDrawMonitor;", "", "()V", "ERROR_MISS_DATA", "", "ERROR_PARSE_FAIL", "ERROR_PLAY_ANIMATION_FAIL", "KEY_ANCHOR_ID", "", "KEY_ERROR", "KEY_ROOM_ID", "KEY_STATE", "SERVICE_NAME", "onMissingData", "", "state", "error", "", "onParseDataFail", "onPlayAnimationFail", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.drawsomething.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGuessDrawMonitor {
    public static final LiveGuessDrawMonitor a = new LiveGuessDrawMonitor();

    private LiveGuessDrawMonitor() {
    }

    public final void a(Throwable th) {
        String str;
        Room currentRoom;
        Room currentRoom2;
        l.d(th, "error");
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        m mVar = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite");
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf((mVar == null || (currentRoom2 = mVar.getCurrentRoom()) == null) ? null : Long.valueOf(currentRoom2.getId())));
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        m mVar2 = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite");
        if (mVar2 == null || (currentRoom = mVar2.getCurrentRoom()) == null || (str = currentRoom.getOwnerUserId()) == null) {
            str = "";
        }
        map2.put("anchor_id", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error", th);
        com.bytedance.android.live.core.monitor.f.a("ttlive_draw_something_error", 14, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        j.b().c("ttvlive_gameplay", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    public final void a(int i, Throwable th) {
        String str;
        Room currentRoom;
        Room currentRoom2;
        l.d(th, "error");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("state", Integer.valueOf(i));
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        m mVar = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite");
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf((mVar == null || (currentRoom2 = mVar.getCurrentRoom()) == null) ? null : Long.valueOf(currentRoom2.getId())));
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        m mVar2 = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite");
        if (mVar2 == null || (currentRoom = mVar2.getCurrentRoom()) == null || (str = currentRoom.getOwnerUserId()) == null) {
            str = "";
        }
        map2.put("anchor_id", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("error", th);
        com.bytedance.android.live.core.monitor.f.a("ttlive_draw_something_error", 15, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        j.b().c("ttvlive_gameplay", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }

    public final void b(Throwable th) {
        String str;
        Room currentRoom;
        Room currentRoom2;
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        m mVar = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite");
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf((mVar == null || (currentRoom2 = mVar.getCurrentRoom()) == null) ? null : Long.valueOf(currentRoom2.getId())));
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        m mVar2 = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite");
        if (mVar2 == null || (currentRoom = mVar2.getCurrentRoom()) == null || (str = currentRoom.getOwnerUserId()) == null) {
            str = "";
        }
        map2.put("anchor_id", str);
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Object obj = th;
        if (th == null) {
            obj = "";
        }
        map3.put("error", obj);
        com.bytedance.android.live.core.monitor.f.a("ttlive_draw_something_error", 16, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        j.b().c("ttvlive_gameplay", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }
}
