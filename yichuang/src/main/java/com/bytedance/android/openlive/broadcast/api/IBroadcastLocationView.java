package com.bytedance.android.openlive.broadcast.api;

import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;

@MainThread
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IBroadcastLocationView {
    @Nullable
    View getView();

    void release();
}
