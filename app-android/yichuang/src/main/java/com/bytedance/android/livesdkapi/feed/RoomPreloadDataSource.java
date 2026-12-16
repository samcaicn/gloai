package com.bytedance.android.livesdkapi.feed;

import android.util.LongSparseArray;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RoomPreloadDataSource {
    private LongSparseArray<Room> mRoomMap;

    private RoomPreloadDataSource() {
        this.mRoomMap = new LongSparseArray<>();
    }

    public void addRoom(Room room) {
        this.mRoomMap.clear();
        if (room != null) {
            this.mRoomMap.put(room.getId(), room);
        }
    }

    public void addRoomList(List<Room> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mRoomMap.clear();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Room room = (Room) ZeusTransformUtils.preCheckCast(it.next(), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.mRoomMap.put(room.getId(), room);
            }
        }
    }

    public Room getRoom(long j) {
        return (Room) ZeusTransformUtils.preCheckCast(this.mRoomMap.get(j), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void reset() {
        this.mRoomMap.clear();
    }

    public static RoomPreloadDataSource getInstance() {
        return Holder.sInstance;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class Holder {
        public static RoomPreloadDataSource sInstance = new RoomPreloadDataSource();

        private Holder() {
        }
    }
}
