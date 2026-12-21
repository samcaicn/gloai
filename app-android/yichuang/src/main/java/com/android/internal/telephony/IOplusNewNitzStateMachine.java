package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusNewNitzStateMachine extends IOplusCommonFeature {
    public static final IOplusNewNitzStateMachine DEFAULT = new IOplusNewNitzStateMachine() { // from class: com.android.internal.telephony.IOplusNewNitzStateMachine.1
    };
    public static final String TAG = "IOplusNewNitzStateMachine";

    default boolean isTimeZonesNotToClear(String str) {
        return false;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusNewNitzStateMachine;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
