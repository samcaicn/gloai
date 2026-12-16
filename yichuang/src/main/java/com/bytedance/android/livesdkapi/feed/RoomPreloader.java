package com.bytedance.android.livesdkapi.feed;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RoomPreloader {
    private RoomPreloader() {
    }

    public static RoomPreloader getInstance() {
        return RoomPreloaderHolder.sInstance;
    }

    public Room getRoom(long j) {
        if (LiveRoomListDataSource.instance().getLiveRoomListProvider() == null || LiveRoomListDataSource.instance().getLiveRoomListProvider().getRoomList() == null) {
            return null;
        }
        Room traversalRooms = traversalRooms(LiveRoomListDataSource.instance().getLiveRoomListProvider().getRoomList(), j);
        return traversalRooms == null ? traversalRooms(LiveRoomListDataSource.instance().getLiveRoomListProvider().getPreloadRooms(), j) : traversalRooms;
    }

    private Room traversalRooms(List<Room> list, long j) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Lists.isEmpty(list2)) {
            return null;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(it.next(), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (room.getId() == j) {
                return room;
            }
        }
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class RoomPreloaderHolder {
        public static RoomPreloader sInstance = new RoomPreloader();

        private RoomPreloaderHolder() {
        }
    }
}
