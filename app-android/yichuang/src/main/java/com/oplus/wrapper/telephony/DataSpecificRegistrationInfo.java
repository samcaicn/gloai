package com.oplus.wrapper.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DataSpecificRegistrationInfo {
    private android.telephony.DataSpecificRegistrationInfo mDsrInfo;

    public DataSpecificRegistrationInfo(android.telephony.NetworkRegistrationInfo nrInfo) {
        if (nrInfo != null) {
            this.mDsrInfo = nrInfo.getDataSpecificInfo();
        }
    }

    public VopsSupportInfo getVopsSupportInfo() {
        if (this.mDsrInfo == null) {
            return null;
        }
        return new VopsSupportInfo(this.mDsrInfo.getVopsSupportInfo());
    }
}
