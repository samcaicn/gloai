package com.oplus.wrapper.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SignalStrength {
    private android.telephony.SignalStrength mSignalStrength;

    public SignalStrength(android.telephony.SignalStrength signalStrength) {
        this.mSignalStrength = signalStrength;
    }

    public int[] getSignalStrengthLevel() {
        return this.mSignalStrength.getSignalStrengthLevel();
    }
}
