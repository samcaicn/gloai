package com.bytedance.android.openlive.broadcast.api;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IBroadcastIntercept {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public interface IInterceptResult {
        @MainThread
        void onInterceptResult(boolean z, @Nullable String str);
    }

    @MainThread
    void onStartBroadcast(@NonNull IInterceptResult iInterceptResult);
}
