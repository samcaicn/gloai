package com.oplus.wrapper.telecom;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TelecomManager {
    private final android.telecom.TelecomManager mTelecomManager;

    public TelecomManager(android.telecom.TelecomManager telecomManager) {
        this.mTelecomManager = telecomManager;
    }

    public boolean isRinging() {
        return this.mTelecomManager.isRinging();
    }

    public boolean isInEmergencyCall() {
        return this.mTelecomManager.isInEmergencyCall();
    }
}
