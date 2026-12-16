package com.oplus.wrapper.ims;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ImsManager {
    private final com.android.ims.ImsManager mImsManager;

    private ImsManager(com.android.ims.ImsManager imsManager) {
        this.mImsManager = imsManager;
    }

    public static ImsManager getInstance(Context context, int phoneId) {
        return new ImsManager(com.android.ims.ImsManager.getInstance(context, phoneId));
    }

    public boolean isWfcEnabledByUser() {
        return this.mImsManager.isWfcEnabledByUser();
    }

    public boolean isWfcEnabledByPlatform() {
        return this.mImsManager.isWfcEnabledByPlatform();
    }

    public boolean isVtEnabledByPlatform() {
        return this.mImsManager.isVtEnabledByPlatform();
    }

    public boolean isVolteEnabledByPlatform() {
        return this.mImsManager.isVolteEnabledByPlatform();
    }

    public boolean isEnhanced4gLteModeSettingEnabledByUser() {
        return this.mImsManager.isEnhanced4gLteModeSettingEnabledByUser();
    }

    public boolean isVtEnabledByUser() {
        return this.mImsManager.isVtEnabledByUser();
    }
}
