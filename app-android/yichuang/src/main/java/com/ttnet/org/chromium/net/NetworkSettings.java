package com.ttnet.org.chromium.net;

import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class NetworkSettings {
    private static final String TAG = "NetworkSettings";
    private static final String TTNET_INIT_CLASS = "com.bytedance.ttnet.TTNetInit";
    private static volatile boolean sPrivateApiAccessEnabled;

    NetworkSettings() {
    }

    static boolean isPrivateApiAccessEnabled() {
        if (sPrivateApiAccessEnabled) {
            return true;
        }
        try {
            sPrivateApiAccessEnabled = ((Boolean) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName(TTNET_INIT_CLASS, "com.byted.broadcast.lite").getMethod("isPrivateApiAccessEnabled", new Class[0]).invoke(null, new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            Log.i(TAG, "Private Api access enabled: " + sPrivateApiAccessEnabled);
            return sPrivateApiAccessEnabled;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }
}
