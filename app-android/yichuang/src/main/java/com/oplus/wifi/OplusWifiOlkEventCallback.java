package com.oplus.wifi;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface OplusWifiOlkEventCallback {
    public static final String EXTRA_ORIGIN_BSSID = "origin_bssid";
    public static final String EXTRA_ORIGIN_CHAN = "origin_chan";
    public static final String EXTRA_ROAMED_BSSID = "roamed_bssid";
    public static final String EXTRA_ROAMED_CHAN = "roamed_chan";
    public static final String EXTRA_ROAM_TIME = "roam_time";
    public static final int ROAM_FAIL_NONE = 1;
    public static final int ROAM_SUCCESS = 0;

    void onRoamingEvent(int i, Bundle bundle);
}
