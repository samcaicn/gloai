package com.android.internal.telephony.imsphone;

import android.telephony.ServiceState;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IImsPhoneWrapper {
    default boolean isInCall() {
        return false;
    }

    default ServiceState getCurrentServiceState() {
        return new ServiceState();
    }
}
