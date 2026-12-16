package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusKeyLogManager extends IOplusCommonFeature {
    public static final IOplusKeyLogManager DEFAULT = new IOplusKeyLogManager() { // from class: com.android.internal.telephony.IOplusKeyLogManager.1
    };
    public static final String TAG = "IOplusKeyLogManager";

    default void checkIfNeedToProcessSolOemKeyLog(RILRequest rILRequest, int i) {
    }

    default void sendPendingSolOemKeyLogRequeset(RILRequest rILRequest, long j, int i) {
    }

    default void sendProcessUnsolOemKeyLogErrMsg(Object obj, int i) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusKeyLogManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
