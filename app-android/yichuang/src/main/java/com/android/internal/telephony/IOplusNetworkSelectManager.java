package com.android.internal.telephony;

import android.os.Message;
import android.telephony.CellInfo;
import android.telephony.ServiceState;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusNetworkSelectManager extends IOplusCommonFeature {
    public static final IOplusNetworkSelectManager DEFAULT = new IOplusNetworkSelectManager() { // from class: com.android.internal.telephony.IOplusNetworkSelectManager.1
    };
    public static final String LOG_TAG = "IOplusNetworkSelectManager";

    default NetworkScanResult filterNetworkScanResult(NetworkScanResult networkScanResult) {
        return networkScanResult;
    }

    default boolean isNeedRestoreNetworkSelection() {
        return false;
    }

    default void selectNetworkManually(String str, int i, Message message) {
    }

    default void setAutoNetworkSelectWhenOOS(ServiceState serviceState) {
    }

    default void storeNetworkScanResult(List<CellInfo> list) {
    }

    default void updateNetworkSelectionRule(boolean z) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusNetworkSelectManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
