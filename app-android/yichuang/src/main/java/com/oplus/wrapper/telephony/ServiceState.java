package com.oplus.wrapper.telephony;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ServiceState {
    private final android.telephony.ServiceState mServiceState;

    public ServiceState(android.telephony.ServiceState serviceState) {
        this.mServiceState = serviceState;
    }

    public int getNrState() {
        return this.mServiceState.getNrState();
    }

    public static android.telephony.ServiceState newFromBundle(Bundle m) {
        return android.telephony.ServiceState.newFromBundle(m);
    }

    public int getDataRegState() {
        return this.mServiceState.getDataRegState();
    }
}
