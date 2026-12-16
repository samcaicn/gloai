package com.bytedance.android.openlive.broadcast.api;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IBroadcastCallback {
    void onCloseClick();

    void onEvent(int i);

    void onGetPushUrl(String str);

    void onHideClick();

    void onMoreClick(Context context);
}
