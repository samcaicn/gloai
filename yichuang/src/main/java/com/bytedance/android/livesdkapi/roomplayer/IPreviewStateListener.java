package com.bytedance.android.livesdkapi.roomplayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IPreviewStateListener {
    public static final int PREVIEW_STATE_COMPLETE = 2;
    public static final int PREVIEW_STATE_START = 1;

    void onPlayError(String str);

    void onStateChange(int i);
}
