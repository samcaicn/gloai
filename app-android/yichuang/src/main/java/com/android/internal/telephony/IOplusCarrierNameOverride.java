package com.android.internal.telephony;

import android.content.Context;
import android.telephony.CellIdentity;
import android.telephony.ServiceState;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusCarrierNameOverride extends IOplusCommonFeature {
    public static final IOplusCarrierNameOverride DEFAULT = new IOplusCarrierNameOverride() { // from class: com.android.internal.telephony.IOplusCarrierNameOverride.1
    };
    public static final String LOG_TAG = "IOplusCarrierNameOverride";

    default String getManualSearchName() {
        return null;
    }

    default String getPlmnOverride(String str, Context context, ServiceState serviceState) {
        return null;
    }

    default String getSpnOverride(String str, Context context, String str2) {
        return null;
    }

    default String getSyetemUIName() {
        return null;
    }

    default boolean isSetSpnLater() {
        return false;
    }

    default boolean isShowPlmn() {
        return false;
    }

    default boolean isShowSpn() {
        return false;
    }

    default void overrideManualSearchOperatorName(CellIdentity cellIdentity) {
    }

    default boolean overrideServiceStateOperatorName(ServiceState serviceState, String str, String str2) {
        return false;
    }

    default void setSimSpn(String str) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusCarrierNameOverride;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
