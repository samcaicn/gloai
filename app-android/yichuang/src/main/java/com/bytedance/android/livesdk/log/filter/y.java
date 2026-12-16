package com.bytedance.android.livesdk.log.filter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RoomFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class y extends a<Room> {
    private Map<String, String> a = new HashMap();
    private Map<String, String> b = new HashMap();
    private Map<Long, Room> c = new HashMap();
    private String d;
    private String e;

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Object obj) {
        a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Room) ZeusTransformUtils.preCheckCast(obj, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(String str) {
        this.e = str;
    }

    public String b() {
        return this.e;
    }

    public void a(Room room) {
        if (room == null) {
            return;
        }
        this.d = String.valueOf(room.getId());
        Map<String, String> a = a();
        if (room.getId() != 0) {
            a.put(IPerformanceManager.Params.room_id, String.valueOf(room.getId()));
        }
        if (!TextUtils.isEmpty(room.getRequestId())) {
            a.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, room.getRequestId());
        }
        if (!TextUtils.isEmpty(room.getLog_pb())) {
            a.put(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB, room.getLog_pb());
        } else {
            a.remove(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB);
        }
        if (room.getOwner() != null) {
            a.put("anchor_id", room.getOwner().getId());
        } else {
            a.put("anchor_id", room.getOwnerUserId());
        }
        if (room.extra != null && room.extra.xiguaUid != 0) {
            a.put(ILiveRoomPlayFragment.EXTRA_XIGUA_UID, String.valueOf(room.extra.xiguaUid));
        } else if (a.containsKey(ILiveRoomPlayFragment.EXTRA_XIGUA_UID)) {
            a.remove(ILiveRoomPlayFragment.EXTRA_XIGUA_UID);
        }
        if (room.appId != 0) {
            a.put(ILiveRoomPlayFragment.EXTRA_APP_ID, String.valueOf(room.appId));
        } else if (a.containsKey(ILiveRoomPlayFragment.EXTRA_APP_ID)) {
            a.remove(ILiveRoomPlayFragment.EXTRA_APP_ID);
        }
        if (room.getStreamType() == LiveMode.MEDIA) {
            a.put(ILiveRoomPlayFragment.EXTRA_IS_MEDIA, "1");
        } else {
            a.remove(ILiveRoomPlayFragment.EXTRA_IS_MEDIA);
        }
        if (!TextUtils.isEmpty(room.getSourceType())) {
            a.put("moment_room_source", room.getSourceType());
        }
        a.put("room_layout", room.isMediaRoom() ? "media" : "normal");
        a.put("live_type", LiveTypeUtils.a.a(room.getStreamType()));
        a.remove("trending_topic");
        this.c.put(Long.valueOf(room.getId()), room);
    }

    public void a(Map<String, String> map, Room room) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (room == null) {
            return;
        }
        if (room.getId() != 0) {
            map2.put(IPerformanceManager.Params.room_id, String.valueOf(room.getId()));
        }
        if (!TextUtils.isEmpty(room.getRequestId())) {
            map2.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, room.getRequestId());
        }
        if (!TextUtils.isEmpty(room.getLog_pb())) {
            map2.put(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB, room.getLog_pb());
        }
        if (room.getOwner() != null) {
            map2.put("anchor_id", room.getOwner().getId());
        } else {
            map2.put("anchor_id", room.getOwnerUserId());
        }
        if (!TextUtils.isEmpty(room.getSourceType())) {
            map2.put("moment_room_source", room.getSourceType());
        }
        map2.put("live_type", LiveTypeUtils.a.a(room.getStreamType()));
    }

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public void a(Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2);
        if (this.b.get(this.d) != null) {
            map2.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, this.b.get(this.d));
        }
        map2.put(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB, this.a.get(this.d));
        if (a() == null || !a().containsKey(IPerformanceManager.Params.room_type)) {
            return;
        }
        map2.put(IPerformanceManager.Params.room_type, a().get(IPerformanceManager.Params.room_type));
    }

    public void a(String str, String str2, String str3) {
        this.a.put(str, str2);
        this.b.put(str, str3);
    }

    public String d(String str) {
        return this.a.containsKey(str) ? (String) ZeusTransformUtils.preCheckCast(this.a.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
    }

    public String e(String str) {
        return this.b.containsKey(str) ? (String) ZeusTransformUtils.preCheckCast(this.b.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
    }

    public Room a(long j) {
        if (this.c.containsKey(Long.valueOf(j))) {
            return (Room) ZeusTransformUtils.preCheckCast(this.c.get(Long.valueOf(j)), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }
}
