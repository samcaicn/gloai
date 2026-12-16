package com.bytedance.android.livesdkapi.feed;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveRoomList {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Listener {
        void onChange();
    }

    void addListener(Listener listener);

    Bundle getRoomArgs(int i);

    int indexOf(Bundle bundle);

    void removeListener(Listener listener);

    int size();
}
