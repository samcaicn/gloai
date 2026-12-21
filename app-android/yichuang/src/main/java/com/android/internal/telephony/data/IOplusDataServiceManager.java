package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import android.os.Handler;
import android.os.Message;
import android.telephony.data.DataCallResponse;
import android.telephony.data.DataProfile;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusDataServiceManager extends IOplusCommonFeature {
    public static final IOplusDataServiceManager DEFAULT = new IOplusDataServiceManager() { // from class: com.android.internal.telephony.data.IOplusDataServiceManager.1
    };
    public static final String TAG = "IOplusDataServiceManager";

    default DataCallResponse appendQosParamsToDataCallResponseIfNeeded(int i, DataProfile dataProfile, DataCallResponse dataCallResponse) {
        return dataCallResponse;
    }

    default void onDataNetworkDisconnected(int i) {
    }

    default boolean onSetupDataCallCompleteStub(int i, int i2, @NonNull Message message) {
        return false;
    }

    default void registerForQosParametersChanged(Handler handler, int i) {
    }

    default void setupDataCallStub(@NonNull DataProfile dataProfile, Message message) {
    }

    default void unregisterForQosParametersChanged(Handler handler) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusDataServiceManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
