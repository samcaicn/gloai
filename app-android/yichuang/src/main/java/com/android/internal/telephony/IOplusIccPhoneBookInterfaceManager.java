package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.internal.telephony.uicc.AdnRecord;
import com.android.internal.telephony.uicc.SimPhonebookRecordCache;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusIccPhoneBookInterfaceManager extends IOplusCommonFeature {
    public static final IOplusIccPhoneBookInterfaceManager DEFAULT = new IOplusIccPhoneBookInterfaceManager() { // from class: com.android.internal.telephony.IOplusIccPhoneBookInterfaceManager.1
    };
    public static final String TAG = "IOplusIccPhoneBookInterfaceManager";

    default void broadcastIccPhoneBookReadyIntent(String str, String str2) {
    }

    default int getAdnEmailLen() {
        return -1;
    }

    default int getRecordIndex(SimPhonebookRecordCache simPhonebookRecordCache, AdnRecord adnRecord) {
        return -1;
    }

    default List<AdnRecord> getRecords() {
        return null;
    }

    default int getRecordsSize() {
        return 0;
    }

    default int getSimPhonebookAllSpace() {
        return -1;
    }

    default int getSimPhonebookNameLength() {
        return -1;
    }

    default int getSimPhonebookUsedSpace() {
        return -1;
    }

    default boolean isEmptyRecords(int i) {
        return true;
    }

    default void setRecords(List<AdnRecord> list) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusIccPhoneBookInterfaceManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusIccPhoneBookInterfaceManager getDefault() {
        return DEFAULT;
    }
}
