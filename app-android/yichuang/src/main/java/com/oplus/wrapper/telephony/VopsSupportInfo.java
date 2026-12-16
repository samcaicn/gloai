package com.oplus.wrapper.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class VopsSupportInfo {
    private android.telephony.VopsSupportInfo mVopsInfo;

    public VopsSupportInfo(android.telephony.VopsSupportInfo info) {
        this.mVopsInfo = null;
        this.mVopsInfo = info;
    }

    public boolean isVopsSupported() {
        if (this.mVopsInfo != null) {
            return this.mVopsInfo.isVopsSupported();
        }
        return false;
    }
}
