package com.bytedance.android.dy.sdk.api.live;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface EELiveFollowListView {
    View getView();

    void refresh();

    void setRoomCountListener(Callback<Integer> callback);
}
