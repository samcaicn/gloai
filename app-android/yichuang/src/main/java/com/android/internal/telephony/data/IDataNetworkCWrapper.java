package com.android.internal.telephony.data;

import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.data.DataEvaluation;
import com.android.internal.telephony.data.DataNetworkController;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IDataNetworkCWrapper {
    default void cleanConnectingState(int i) {
    }

    default DataNetworkController.NetworkRequestList getAllNetworkRequestList() {
        return null;
    }

    default int getDataNetworkType(int i) {
        return 0;
    }

    default DataSettingsManager getDataSettingsManager() {
        return null;
    }

    default DataServiceManager getWwanDataServiceManager() {
        return null;
    }

    default boolean isAnyDataNetworkConnected() {
        return false;
    }

    default void notifyActiveDefaultDataNetwork() {
    }

    default void notifyVoiceCallEnd() {
    }

    default void onReevaluateExistingDataNetworks(DataEvaluation.DataEvaluationReason dataEvaluationReason) {
    }

    default void onReevaluateUnsatisfiedNetworkRequests(DataEvaluation.DataEvaluationReason dataEvaluationReason) {
    }

    default boolean onlyHasImsCap() {
        return false;
    }

    default void requestDataStallReestablishInternet() {
    }

    default void syncCapabilityReleaseRequest(int i) {
    }

    default String getInterfaceName() {
        return PhoneConfigurationManager.SSSS;
    }

    default List<DataNetwork> getDataNetworkList() {
        return new ArrayList();
    }
}
