package com.android.internal.telephony.uicc;

import android.content.Context;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusRuimRecords extends IOplusCommonFeature {
    public static final IOplusRuimRecords DEFAULT = new IOplusRuimRecords() { // from class: com.android.internal.telephony.uicc.IOplusRuimRecords.1
    };
    public static final String TAG = "IOplusRuimRecords";

    default void dispose() {
    }

    default String getBrandNumericForUnifyDevice(String str) {
        return null;
    }

    default int getCarrierNameDisplayCondition() {
        return 0;
    }

    default void handleRefresh(IccRefreshResponse iccRefreshResponse) {
    }

    default void initRuimRecordsImpl(IccRecords iccRecords, Context context) {
    }

    default boolean isIccFdnAvailable() {
        return false;
    }

    default boolean isInitialized() {
        return false;
    }

    default boolean isPhbReady() {
        return false;
    }

    default void onAllRecordsLoaded() {
    }

    default void onEfCsimImsimRecordLoaded(String str) {
    }

    default void setOemSpnFromConfig(String str) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusRuimRecords;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
