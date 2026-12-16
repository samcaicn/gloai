package com.bytedance.android.live.base.api.outer;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILiveViewWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.outer.ILiveView";

    View getView();

    void onDislike();

    void openLive();

    void release();

    void reportShow();

    void setLiveStatusListener(ILiveStatusListenerWrapper iLiveStatusListenerWrapper);

    void setMute(boolean z);

    void show();

    void stream();
}
