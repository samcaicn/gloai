package com.android.internal.telephony.cat;

import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusCatService extends IOplusCommonFeature {
    public static final IOplusCatService DEFAULT = new IOplusCatService() { // from class: com.android.internal.telephony.cat.IOplusCatService.1
    };
    public static final String TAG = "IOplusCatService";

    default int getPhoneType() {
        return 0;
    }

    default boolean handleCmdResponse(CatResponseMessage catResponseMessage) {
        return false;
    }

    default boolean handleCommand(CommandParams commandParams, boolean z) {
        return false;
    }

    default boolean handleRilMsg(RilMessage rilMessage) {
        return false;
    }

    default void updatePhoneType() {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusCatService;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
