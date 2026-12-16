package com.bytedance.android.openlive.broadcast.api;

import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;

@MainThread
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface ILiveOuterBroadcastView {
    @NonNull
    View getView();

    void onCreate();

    void onDestroy();

    void onResume();

    void onStarted();

    void onStop();
}
