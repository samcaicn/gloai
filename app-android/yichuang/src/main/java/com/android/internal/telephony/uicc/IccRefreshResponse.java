package com.android.internal.telephony.uicc;

import android.compat.annotation.UnsupportedAppUsage;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class IccRefreshResponse {
    public static final int REFRESH_RESULT_FILE_UPDATE = 0;
    public static final int REFRESH_RESULT_INIT = 1;
    public static final int REFRESH_RESULT_RESET = 2;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public String aid;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public int efId;

    @UnsupportedAppUsage
    public int refreshResult;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public IccRefreshResponse() {
    }

    public String toString() {
        return "{" + this.refreshResult + ", " + this.aid + ", " + this.efId + "}";
    }
}
