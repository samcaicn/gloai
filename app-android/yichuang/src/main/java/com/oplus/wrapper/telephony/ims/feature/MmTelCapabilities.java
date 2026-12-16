package com.oplus.wrapper.telephony.ims.feature;

import android.telephony.ims.feature.MmTelFeature;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MmTelCapabilities {
    public static final int CAPABILITY_TYPE_NONE = 0;
    public static final int CAPABILITY_TYPE_UT = 4;
    public static final int CAPABILITY_TYPE_VIDEO = 2;
    public static final int CAPABILITY_TYPE_VOICE = 1;
    private MmTelFeature.MmTelCapabilities mCapabilities = new MmTelFeature.MmTelCapabilities();

    public MmTelFeature.MmTelCapabilities getOriginal() {
        return this.mCapabilities;
    }

    public void addCapabilities(int capabilities) {
        this.mCapabilities.addCapabilities(capabilities);
    }

    public boolean isCapable(int capabilities) {
        return this.mCapabilities.isCapable(capabilities);
    }
}
