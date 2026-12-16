package com.ss.android.common.applog;

import android.content.Context;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AppLog {
    @Deprecated
    public static void onActivityCreate(Context context) {
    }

    @Deprecated
    public static void setReleaseBuild(String str) {
    }

    @Deprecated
    public static String getServerDeviceId() {
        return BDLiveSdk.appLog().getDid();
    }

    @Deprecated
    public static String getInstallId() {
        return BDLiveSdk.appLog().getInstallId();
    }
}
