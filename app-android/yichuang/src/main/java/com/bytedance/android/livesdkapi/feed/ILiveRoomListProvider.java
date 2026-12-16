package com.bytedance.android.livesdkapi.feed;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomList;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class ILiveRoomListProvider implements ILiveRoomList {
    private final Set<ILiveRoomList.Listener> mListeners = new HashSet();

    public void addPreloadRooms(List<Room> list) {
    }

    public void alterSpecificItem(int i, FeedItem feedItem) {
    }

    public abstract List<Room> getRoomList();

    public abstract void loadMore(int i);

    public abstract void removeRoom(long j);

    @Override // com.bytedance.android.livesdkapi.feed.ILiveRoomList
    public void addListener(ILiveRoomList.Listener listener) {
        this.mListeners.add((ILiveRoomList.Listener) ZeusTransformUtils.wrapperContextForParams(listener, ILiveRoomList.Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveRoomList
    public void removeListener(ILiveRoomList.Listener listener) {
        this.mListeners.remove((ILiveRoomList.Listener) ZeusTransformUtils.wrapperContextForParams(listener, ILiveRoomList.Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void release() {
        this.mListeners.clear();
    }

    public void dispatchChange() {
        Iterator<ILiveRoomList.Listener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            ((ILiveRoomList.Listener) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomList.Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onChange();
        }
    }

    public List<Room> getPreloadRooms() {
        return new ArrayList();
    }
}
