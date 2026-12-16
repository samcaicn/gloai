package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusOperatorUtils extends IOplusCommonFeature {
    public static final IOplusOperatorUtils DEFAULT = new IOplusOperatorUtils() { // from class: com.android.internal.telephony.IOplusOperatorUtils.1
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public enum OPID {
        OP01,
        OP02,
        OP03,
        OP05,
        OP06,
        OP07,
        OP08,
        OP09,
        OP11,
        OP15,
        OP16,
        OP18,
        OP19,
        OP50,
        OP100,
        OP101,
        OP102,
        OP103,
        OP106,
        OP107,
        OP108,
        OP109,
        OP110,
        OP117,
        OP118,
        OP124,
        OP125,
        OP128,
        OP131,
        OP132,
        OP134,
        OP137,
        OP143,
        OP147,
        OP148,
        OP150,
        OP152,
        OP154,
        OP156,
        OP161,
        OP175,
        OP176
    }

    default boolean isOperator(String str, OPID opid) {
        return false;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusOperatorUtils;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusOperatorUtils getDefault() {
        return DEFAULT;
    }
}
