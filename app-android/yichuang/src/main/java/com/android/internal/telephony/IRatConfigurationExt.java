package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IRatConfigurationExt extends IOplusCommonFeature {
    public static final IRatConfigurationExt DEFAULT = new IRatConfigurationExt() { // from class: com.android.internal.telephony.IRatConfigurationExt.1
    };

    default boolean isC2kSupported() {
        return false;
    }

    default boolean isLteFddSupported() {
        return false;
    }

    default boolean isLteTddSupported() {
        return false;
    }

    default boolean isNrSupported() {
        return false;
    }

    default boolean isTdscdmaSupported() {
        return false;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IRatConfigurationExt;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IRatConfigurationExt getDefault() {
        return DEFAULT;
    }
}
