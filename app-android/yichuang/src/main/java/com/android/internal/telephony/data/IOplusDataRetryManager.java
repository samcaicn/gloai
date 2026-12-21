package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import android.telephony.data.DataProfile;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.DataRetryManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusDataRetryManager extends IOplusCommonFeature {
    public static final IOplusDataRetryManager DEFAULT = new IOplusDataRetryManager() { // from class: com.android.internal.telephony.data.IOplusDataRetryManager.1
    };
    public static final String TAG = "IOplusDataRetryManager";

    default void addNoResetReason(int i) {
    }

    default void handlePdpRejectCauseSuccess() {
    }

    default boolean isDataProfileOfTypeDefault(DataProfile dataProfile) {
        return false;
    }

    default boolean isPdpRejectRetryOngoing() {
        return false;
    }

    default long oplusEvaluateDataSetupRetry(@NonNull DataProfile dataProfile, int i, @NonNull DataNetworkController.NetworkRequestList networkRequestList, int i2, long j) {
        return j;
    }

    default boolean shouldSkipReset(@DataRetryManager.RetryResetReason int i) {
        return false;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusDataRetryManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
