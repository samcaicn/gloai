package com.bytedance.android.livesdkapi;

import android.content.Intent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveActivityResultListener {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface OnLiveActivityResultListener {
        void onActivityResult(int i, int i2, Intent intent);
    }

    void setOnLiveActivityResultListener(OnLiveActivityResultListener onLiveActivityResultListener);
}
