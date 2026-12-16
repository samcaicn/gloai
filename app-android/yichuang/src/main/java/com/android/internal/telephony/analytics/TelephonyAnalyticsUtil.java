package com.android.internal.telephony.analytics;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.android.internal.annotations.VisibleForTesting;
import com.android.telephony.Rlog;
import java.util.Calendar;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class TelephonyAnalyticsUtil extends SQLiteOpenHelper {
    private static final String TAG = TelephonyAnalyticsUtil.class.getSimpleName();
    private static TelephonyAnalyticsUtil sTelephonyAnalyticsUtil;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    private TelephonyAnalyticsUtil(Context context) {
        super(context, "telephony_analytics.db", (SQLiteDatabase.CursorFactory) null, 10);
    }

    public static synchronized TelephonyAnalyticsUtil getInstance(Context context) {
        TelephonyAnalyticsUtil telephonyAnalyticsUtil;
        synchronized (TelephonyAnalyticsUtil.class) {
            try {
                if (sTelephonyAnalyticsUtil == null) {
                    sTelephonyAnalyticsUtil = new TelephonyAnalyticsUtil(context);
                }
                telephonyAnalyticsUtil = sTelephonyAnalyticsUtil;
            } catch (Throwable th) {
                throw th;
            }
        }
        return telephonyAnalyticsUtil;
    }

    @VisibleForTesting
    public synchronized void createTable(String str) {
        try {
            getWritableDatabase().execSQL(str);
        } catch (Exception e) {
            Rlog.e(TAG, "Error during table creation : " + e);
        }
    }

    @VisibleForTesting
    public synchronized void insert(String str, ContentValues contentValues) {
        try {
            getWritableDatabase().insert(str, null, contentValues);
        } catch (SQLException unused) {
            Rlog.e(TAG, "error occurred during insertion");
        }
    }

    @VisibleForTesting
    public synchronized int update(String str, ContentValues contentValues, String str2, String[] strArr) {
        int i;
        try {
            i = getWritableDatabase().update(str, contentValues, str2, strArr);
        } catch (SQLException unused) {
            Rlog.e(TAG, "Error during update.");
            i = -1;
        }
        return i;
    }

    @VisibleForTesting
    public synchronized Cursor getCursor(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        Cursor cursor;
        try {
            cursor = getReadableDatabase().query(str, strArr, str2, strArr2, str3, str4, str5, str6);
        } catch (SQLException e) {
            Rlog.e(TAG, "Error during querying for getCursor()" + e);
            cursor = null;
        }
        return cursor;
    }

    @VisibleForTesting
    public synchronized long getCountFromCursor(Cursor cursor) {
        long j;
        if (cursor != null) {
            j = cursor.moveToFirst() ? cursor.getInt(0) : 0L;
        }
        return j;
    }

    @VisibleForTesting
    public void deleteOverflowAndOldData(String str, String str2, String str3) {
        deleteOverFlowData(str, str2);
        deleteOldData(str, str3);
    }

    protected void deleteOverFlowData(String str, String str2) {
        delete(str, str2, new String[]{Integer.toString(1000)});
    }

    protected void deleteOldData(String str, String str2) {
        delete(str, str2, new String[]{getCutoffDate()});
    }

    @VisibleForTesting
    public synchronized void delete(String str, String str2, String[] strArr) {
        try {
            getWritableDatabase().delete(str, str2, strArr);
        } catch (SQLException e) {
            Rlog.e(TAG, "Sqlite Operation Error during deletion of Overflow data " + e);
        }
    }

    private String getCutoffDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -2);
        return TelephonyAnalyticsDatabase.DATE_FORMAT.format(calendar.toInstant());
    }
}
