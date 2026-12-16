package com.oplus.os;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSyntheticPasswordManager {
    private static final String TAG = "OplusSyntheticPasswordManager";

    private OplusSyntheticPasswordManager() {
    }

    public static void triggerChannelOpen() {
        Log.d(TAG, "triggerChannelOpen");
        try {
            OplusLockPatternUtils.getService().triggerChannelOpen();
        } catch (Exception e) {
            Log.e(TAG, "triggerChannelOpen fail");
        }
    }
}
