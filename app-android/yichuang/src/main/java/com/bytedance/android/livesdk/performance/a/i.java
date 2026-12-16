package com.bytedance.android.livesdk.performance.a;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.performance.LiveRoomNumberCounter;
import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.live.datacontext.DataContexts;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: ParamsComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Room currentRoom;
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(s.class);
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (a != null) {
            a.a(map2);
        }
        if (a2 != null) {
            a2.a(map2);
        }
        if (performanceCacheData.getB() && !map2.containsKey(IPerformanceManager.Params.room_id) && (currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom()) != null) {
            map2.put(IPerformanceManager.Params.room_id, String.valueOf(currentRoom.getId()));
        }
        if (performanceCacheData.getB() && !map2.containsKey("anchor_id")) {
            com.bytedance.android.live.base.model.user.h a3 = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a();
            if (ZeusTransformUtils.instanceOf(a3, User.class)) {
                map2.put("anchor_id", ((User) ZeusTransformUtils.preCheckCast(a3, User.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getIdStr());
            }
        }
        map2.put("scene", performanceCacheData.getE());
        map2.put(IPerformanceManager.Params.room_type, performanceCacheData.getD());
        map2.put(IPerformanceManager.Params.is_anchor, performanceCacheData.getB() ? "1" : Room.USER_FROM_TIMELINE);
        map2.put(IPerformanceManager.Params.is_live, performanceCacheData.getC() ? "1" : Room.USER_FROM_TIMELINE);
        map2.put(IPerformanceManager.Params.draw_room_count, String.valueOf(LiveRoomNumberCounter.b()));
        com.bytedance.android.livesdk.chatroom.i iVar = (com.bytedance.android.livesdk.chatroom.i) ZeusTransformUtils.preCheckCast(DataContexts.a(com.bytedance.android.livesdk.chatroom.i.class), com.bytedance.android.livesdk.chatroom.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (performanceCacheData.getB() || iVar == null) {
            return;
        }
        map2.put(IPerformanceManager.Params.is_portrait, ((Boolean) ZeusTransformUtils.preCheckCast(iVar.c().a(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? "1" : Room.USER_FROM_TIMELINE);
    }
}
