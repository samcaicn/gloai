package com.android.internal.telephony.uicc;

import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusAdnRecordLoaderExt extends IOplusCommonFeature {
    public static final IOplusAdnRecordLoaderExt DEFAULT = new IOplusAdnRecordLoaderExt() { // from class: com.android.internal.telephony.uicc.IOplusAdnRecordLoaderExt.1
    };
    public static final String TAG = "IOplusAdnRecordLoaderExt";

    default int getRecordIndex(int i) {
        return i;
    }

    default boolean loadAllFromEFExt(int i) {
        return false;
    }

    default boolean loadFromEFExt(int i, int i2) {
        return false;
    }

    default void logd(String str) {
    }

    default boolean updateEFExt(AdnRecord adnRecord, int i, int i2) {
        return false;
    }

    default boolean updateEFExt(AdnRecord adnRecord, int i, int i2, String str) {
        return false;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusAdnRecordLoaderExt;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
