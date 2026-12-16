package com.android.internal.telephony;

import android.content.ContentValues;
import android.database.MatrixCursor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IIccProviderWrapper {
    default MatrixCursor loadFromEf(int i, int i2) {
        return null;
    }

    default boolean updateIccRecordInEf(int i, ContentValues contentValues, String str, int i2) {
        return false;
    }
}
