package com.android.internal.telephony.metrics;

import com.android.internal.telephony.PhoneFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DeviceTelephonyPropertiesStats {
    public static void recordAutoDataSwitchFeatureToggle() {
        PhoneFactory.getMetricsCollector().getAtomsStorage().recordToggledAutoDataSwitch();
    }
}
