package com.oplus.wrapper.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkRegistrationInfo {
    private final android.telephony.NetworkRegistrationInfo mNetworkRegistrationInfo;

    public NetworkRegistrationInfo(android.telephony.NetworkRegistrationInfo networkRegistrationInfo) {
        this.mNetworkRegistrationInfo = networkRegistrationInfo;
    }

    public int getNrState() {
        return this.mNetworkRegistrationInfo.getNrState();
    }
}
