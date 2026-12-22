package com.android.ims;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public interface IImsManagerExt {
    default boolean isViwifEnabledByPlatform() {
        return false;
    }

    default boolean isFeatureEnabledByPlatformExt(int featureTypeVoiceOverLte) {
        return true;
    }

    default void updateImsUserAgent() {
    }

    default void setShowConfListWithoutCep(ImsManager imsManager, ImsCall imsCall) {
    }
}
