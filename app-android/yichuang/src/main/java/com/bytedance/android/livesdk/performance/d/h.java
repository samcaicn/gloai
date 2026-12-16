package com.bytedance.android.livesdk.performance.d;

import android.os.Build;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.performance.LiveRoomNumberCounter;
import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.live.datacontext.DataContexts;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ParamsComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map<String, String> a;
        String str;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null || (a = a(performanceCacheData)) == null) {
            return;
        }
        map2.put("anchor_id", a.containsKey("anchor_id") ? (String) ZeusTransformUtils.preCheckCast(a.get("anchor_id"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "");
        map2.put(IPerformanceManager.Params.room_id, a.containsKey(IPerformanceManager.Params.room_id) ? (String) ZeusTransformUtils.preCheckCast(a.get(IPerformanceManager.Params.room_id), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "");
        map2.put("enter_method", a.containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a.get("enter_method"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "");
        map2.put("enter_from_merge", a.containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a.get("enter_from_merge"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "");
        map2.put(IPerformanceManager.Params.room_type, performanceCacheData.getD());
        map2.put(IPerformanceManager.Params.is_anchor, performanceCacheData.getB() ? "1" : Room.USER_FROM_TIMELINE);
        map2.put(IPerformanceManager.Params.room_audience_count, String.valueOf(performanceCacheData.getG()));
        map2.put(IPerformanceManager.Params.monitor_trigger, performanceCacheData.getE());
        map2.put(IPerformanceManager.Params.live_sdk_version, String.valueOf(2114));
        map2.put(IPerformanceManager.Params.is_live, performanceCacheData.getC() ? "1" : Room.USER_FROM_TIMELINE);
        map2.put(IPerformanceManager.Params.draw_room_count, String.valueOf(LiveRoomNumberCounter.b()));
        if (a.containsKey(IPerformanceManager.Params.live_os_version)) {
            str = (String) ZeusTransformUtils.preCheckCast(a.get(IPerformanceManager.Params.live_os_version), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            str = "" + Build.VERSION.SDK_INT;
        }
        map2.put(IPerformanceManager.Params.live_os_version, str);
        map2.put("action_type", a.containsKey("action_type") ? (String) ZeusTransformUtils.preCheckCast(a.get("action_type"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "");
        com.bytedance.android.livesdk.chatroom.i iVar = (com.bytedance.android.livesdk.chatroom.i) ZeusTransformUtils.preCheckCast(DataContexts.a(com.bytedance.android.livesdk.chatroom.i.class), com.bytedance.android.livesdk.chatroom.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!performanceCacheData.getB() && iVar != null) {
            map2.put(IPerformanceManager.Params.is_portrait, ((Boolean) ZeusTransformUtils.preCheckCast(iVar.c().a(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? "1" : Room.USER_FROM_TIMELINE);
        }
        map2.put(IPerformanceManager.Params.room_stay_duration, String.valueOf(Math.ceil(performanceCacheData.getH() / 1000.0d)));
    }

    private Map<String, String> a(PerformanceCacheData performanceCacheData) {
        Room currentRoom;
        if (performanceCacheData == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (a != null) {
            a.a((Map<String, String>) hashMap);
        }
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (a2 != null) {
            a2.a((Map<String, String>) hashMap);
        }
        if (performanceCacheData.getB() && !hashMap.containsKey(IPerformanceManager.Params.room_id) && (currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom()) != null) {
            hashMap.put(IPerformanceManager.Params.room_id, String.valueOf(currentRoom.getId()));
        }
        if (performanceCacheData.getB() && !hashMap.containsKey("anchor_id")) {
            com.bytedance.android.live.base.model.user.h a3 = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a();
            if (ZeusTransformUtils.instanceOf(a3, User.class)) {
                hashMap.put("anchor_id", ((User) ZeusTransformUtils.preCheckCast(a3, User.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getIdStr());
            }
        }
        return hashMap;
    }
}
