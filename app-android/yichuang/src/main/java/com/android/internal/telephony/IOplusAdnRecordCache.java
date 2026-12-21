package com.android.internal.telephony;

import android.os.Message;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.internal.telephony.uicc.AdnCapacity;
import com.android.internal.telephony.uicc.AdnRecord;
import com.android.internal.telephony.uicc.IccFileHandler;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusAdnRecordCache extends IOplusCommonFeature {
    public static final IOplusAdnRecordCache DEFAULT = new IOplusAdnRecordCache() { // from class: com.android.internal.telephony.IOplusAdnRecordCache.1
    };
    public static final String TAG = "IOplusAdnRecordCache";

    default boolean checkAdnInfoError(int i, AdnRecord adnRecord, int i2, String str, Message message, AdnRecord adnRecord2) {
        return false;
    }

    default ArrayList<AdnRecord> getAdnList() {
        return null;
    }

    default AdnRecord getAdnRecordByIndex(int i, int i2) {
        return null;
    }

    default AdnCapacity getAdnRecordsCapacity() {
        return null;
    }

    default int[] getAdnRecordsCapacityExt() {
        return null;
    }

    default int getIndexFromEFAdn1(IccFileHandler iccFileHandler, int i, int i2) {
        return -1;
    }

    default boolean handleUpdateAdnDone(Message message) {
        return false;
    }

    default boolean isUsimPhbEfAndNeedReset(int i) {
        return false;
    }

    default void loadAdnDone(ArrayList<AdnRecord> arrayList) {
    }

    default void requestLoadAllAdnLike(int i, int i2, Message message) {
    }

    default boolean requestLoadAllAdnLike(IccFileHandler iccFileHandler, int i, int i2, Message message) {
        return false;
    }

    default void reset() {
    }

    default void updateAdnByIndex(int i, AdnRecord adnRecord, int i2, String str, Message message) {
    }

    default void updateAdnByIndexExt(int i, int i2, AdnRecord adnRecord, int i3, String str, Message message) {
    }

    default int updateAdnBySearch(int i, AdnRecord adnRecord, AdnRecord adnRecord2, String str, Message message, Object obj) {
        return -1;
    }

    default boolean updateAdnBySearch(IccFileHandler iccFileHandler, int i, AdnRecord adnRecord, AdnRecord adnRecord2, String str, Message message) {
        return false;
    }

    default int updateAdnBySearchExt(int i, AdnRecord adnRecord, AdnRecord adnRecord2, String str, Message message) {
        return -1;
    }

    default void updateAnrAndEmailsIfNeeded(int i, AdnRecord adnRecord, int i2, AdnRecord adnRecord2, Message message) {
    }

    default void updateRecordsExt(int i, int i2, AdnRecord adnRecord) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusAdnRecordCache;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusAdnRecordCache getDefault() {
        return DEFAULT;
    }
}
