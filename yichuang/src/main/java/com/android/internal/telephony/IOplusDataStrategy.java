package com.android.internal.telephony;

import android.net.NetworkRequest;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusDataStrategy extends IOplusCommonFeature {
    public static final IOplusDataStrategy DEFAULT = new IOplusDataStrategy() { // from class: com.android.internal.telephony.IOplusDataStrategy.1
    };

    default boolean evaluateBanNetworkRequest(NetworkRequest networkRequest) {
        return false;
    }

    default boolean isDataAllowedForConcurrent(int i) {
        return true;
    }

    default boolean isDisableDataWhenWifiConnected(NetworkRequest networkRequest) {
        return false;
    }

    default void releaseNetworkRequest(NetworkRequest networkRequest) {
    }

    default boolean shouldIgnoreCapabilityCheck(NetworkRequest networkRequest, int i) {
        return false;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusDataStrategy;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
