package com.android.internal.telephony.uicc;

import android.os.Message;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusSimPhoneBookAdnRecordCacheExt extends IOplusCommonFeature {
    public static final IOplusSimPhoneBookAdnRecordCacheExt DEFAULT = new IOplusSimPhoneBookAdnRecordCacheExt() { // from class: com.android.internal.telephony.uicc.IOplusSimPhoneBookAdnRecordCacheExt.1
    };
    public static final String TAG = "IOplusSimPhoneBookAdnRecordCacheExt";

    default List<AdnRecord> getAdnRecords() {
        return null;
    }

    default AdnCapacity getAdnRecordsCapacity() {
        return null;
    }

    default boolean isSimPhoneBookEnabled() {
        return false;
    }

    default void requestLoadAllAdnLike(Message message) {
    }

    default void updateSimPbAdnByRecordId(AdnRecord adnRecord, int i, Message message) {
    }

    default void updateSimPbAdnBySearch(AdnRecord adnRecord, AdnRecord adnRecord2, Message message) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusSimPhoneBookAdnRecordCacheExt;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
