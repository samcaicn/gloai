package com.oplus.wrapper.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class KeyguardManager {
    public static final String ACTION_CONFIRM_DEVICE_CREDENTIAL = getActionConfirmDeviceCredential();
    private final android.app.KeyguardManager mKeyguardManager;

    public KeyguardManager(android.app.KeyguardManager keyguardManager) {
        this.mKeyguardManager = keyguardManager;
    }

    private static String getActionConfirmDeviceCredential() {
        return "android.app.action.CONFIRM_DEVICE_CREDENTIAL";
    }

    public boolean isDeviceLocked(int userId) {
        return this.mKeyguardManager.isDeviceLocked(userId);
    }
}
