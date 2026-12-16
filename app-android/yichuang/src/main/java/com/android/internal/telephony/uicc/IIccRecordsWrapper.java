package com.android.internal.telephony.uicc;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IIccRecordsWrapper {
    default int getCarrierNameDisplayCondition() {
        return -1;
    }

    default int getMncLength() {
        return -1;
    }

    default int getPhoneId() {
        return -1;
    }

    default boolean getRecordsRequested() {
        return false;
    }

    default int getRecordsToLoad() {
        return -1;
    }

    default UiccCardApplication getUiccCardApplication() {
        return null;
    }

    default void handleFileUpdate(int i) {
    }

    default void onRecordLoaded() {
    }

    default void resetAdnCache() {
    }

    default void setCarrierNameDisplayCondition(int i) {
    }

    default void setCspPlmnEnabled(boolean z) {
    }

    default void setIccId(String str) {
    }

    default void setMsisdn(String str) {
    }

    default void setRecordsToLoad(int i) {
    }

    default void setServiceProviderName(String str) {
    }

    default void updateOperatorPlmn() {
    }
}
