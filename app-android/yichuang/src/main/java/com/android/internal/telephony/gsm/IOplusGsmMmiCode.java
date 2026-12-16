package com.android.internal.telephony.gsm;

import com.android.internal.telephony.CallForwardInfo;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusGsmMmiCode extends IOplusCommonFeature {
    public static final IOplusGsmMmiCode DEFAULT = new IOplusGsmMmiCode() { // from class: com.android.internal.telephony.gsm.IOplusGsmMmiCode.1
    };
    public static final String SC_CNAP = "300";
    public static final String SC_COLP = "76";
    public static final String SC_COLR = "77";
    public static final String TAG = "IOplusGsmMmiCode";

    default void addVideoCFInd(int i, int i2, boolean z) {
    }

    default void handleCNAP(String str) {
    }

    default void handleCOLP() {
    }

    default void handleCOLR() {
    }

    default void onQueryCfComplte(CallForwardInfo[] callForwardInfoArr) {
    }

    default int siToServiceClass(String str) {
        return -1;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusGsmMmiCode;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
