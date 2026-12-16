package com.aiunit.aon.AON;

import android.os.Bundle;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface AONEventCallback {
    void onAONEvent(int i, int i2);

    default void onAONEvent(int eventType, Bundle aonEventInfo) {
        Log.d("AONEventCallback", "default : not process");
    }
}
