package com.android.internal.telephony;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.internal.telephony.uicc.AdnRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusIccProvider extends IOplusCommonFeature {
    public static final IOplusIccProvider DEFAULT = new IOplusIccProvider() { // from class: com.android.internal.telephony.IOplusIccProvider.1
    };
    public static final String TAG = "IOplusIccProvider";

    default int delete(Uri uri, String str, String[] strArr, Context context) {
        return -1;
    }

    default ContentValues deleteValuesFromRecord(ContentValues contentValues, int i, int i2, int i3, String str, AdnRecord adnRecord) {
        return contentValues;
    }

    default Uri insert(Uri uri, ContentValues contentValues, Context context) {
        return null;
    }

    default boolean isRecordNotValid(int i, int i2, int i3) {
        return false;
    }

    default boolean loadRecord(AdnRecord adnRecord, MatrixCursor matrixCursor, int i) {
        return false;
    }

    default Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, Context context) {
        return null;
    }

    default int update(Uri uri, ContentValues contentValues, String str, String[] strArr, Context context) {
        return -1;
    }

    default void updatePhbStorageInfo(int i, int i2, int i3) {
    }

    default ContentValues updateValuesFromRecord(ContentValues contentValues, int i, int i2) {
        return contentValues;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusIccProvider;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusIccProvider getDefault() {
        return DEFAULT;
    }
}
