package com.bytedance.android.livesdkapi.feed;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveRoomListDataSource implements ILiveRoomListDataSource {
    private static LiveRoomListDataSource instance = new LiveRoomListDataSource();
    private ILiveRoomListProvider mCurrentLiveRoomListProvider = null;

    public static LiveRoomListDataSource instance() {
        return instance;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource
    public void setCurrentRoomList(ILiveRoomListProvider iLiveRoomListProvider) {
        this.mCurrentLiveRoomListProvider = iLiveRoomListProvider;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource
    public ILiveRoomListProvider getLiveRoomListProvider() {
        return this.mCurrentLiveRoomListProvider;
    }
}
