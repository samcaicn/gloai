package com.android.internal.telephony.uicc;

import android.compat.annotation.UnsupportedAppUsage;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IsimRecords {
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    String getIsimDomain();

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    String getIsimImpi();

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    String[] getIsimImpu();

    String getIsimIst();

    String[] getIsimPcscf();
}
