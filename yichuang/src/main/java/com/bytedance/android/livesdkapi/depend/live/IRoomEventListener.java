package com.bytedance.android.livesdkapi.depend.live;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IRoomEventListener {
    void onDislikeItem(long j);

    void onEnterRoom();

    void onFirsFrame();

    void onInteractionViewsAdapt(boolean z, View view, View view2, View view3, View view4);

    void onLiveEnd(View view, View view2);
}
