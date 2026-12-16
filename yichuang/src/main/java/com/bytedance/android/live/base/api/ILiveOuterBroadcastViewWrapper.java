package com.bytedance.android.live.base.api;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILiveOuterBroadcastViewWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.ILiveOuterBroadcastView";

    View getView();

    void onCreate();

    void onDestroy();

    void onResume();

    void onStarted();

    void onStop();
}
