package com.bytedance.android.live.base.api.outer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILiveStatusListenerWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.outer.ILiveStatusListener";

    void onError(String str);

    void onFirstFrame();

    void onLiveStatusChange(boolean z);

    void onPrepare();

    void onRoomInvalid();

    void onVideoSizeChanged(int i, int i2);
}
