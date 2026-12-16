package android.hardware;

import android.content.ContentValues;
import android.content.Context;
import android.util.Slog;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RedLoggerExtImpl implements IRedLoggerExt {
    private static final int MAX_LOG_COUNT = 1000;
    public static final String OPERATION_AUTH = "auth";
    public static final String OPERATION_ENROLL = "enroll";
    public static final String OPERATION_REMOVE = "remove";
    private static final String PATTERN_TIME = "yyyy-MM-dd HH:mm:ss";
    public static final int SAVE_FAILED = 0;
    public static final int SAVE_SUCCESS = 1;
    private static final String TAG = "RedLoggerExtImpl";
    public static final String TYPE_FACE = "FACE";
    public static final String TYPE_FINGERPRINT = "FINGERPRINT";
    public static final String TYPE_PASSWORD = "PASSWORD";
    private static volatile RedLoggerExtImpl sInstance;
    private RedDatabaseHelper mDbHelper;
    private final Object mDbLock = new Object();

    private RedLoggerExtImpl() {
    }

    public static RedLoggerExtImpl getInstance(Object base) {
        if (sInstance == null) {
            synchronized (RedLoggerExtImpl.class) {
                if (sInstance == null) {
                    sInstance = new RedLoggerExtImpl();
                }
            }
        }
        return sInstance;
    }

    public void init(Context context) {
        if (this.mDbHelper == null) {
            Slog.d(TAG, "RedLoggerExt is inited");
            this.mDbHelper = new RedDatabaseHelper(context);
        }
    }

    public void saveREDLog(String type, int userid, String operation, int status) {
        synchronized (this.mDbLock) {
            ContentValues values = new ContentValues();
            values.put("type", type);
            values.put(RedDatabaseHelper.COLUMN_USERID, Integer.valueOf(userid));
            values.put(RedDatabaseHelper.COLUMN_OPERATION, operation);
            values.put("status", Integer.valueOf(status));
            values.put("date", getCurrentDate());
            saveREDLogInternal(values);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        if (0 == 0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void saveREDLogInternal(android.content.ContentValues r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.mDbLock
            monitor-enter(r0)
            r6.deleteOldLogsInternal()     // Catch: java.lang.Throwable -> L55
            r1 = 0
            android.hardware.RedDatabaseHelper r2 = r6.mDbHelper     // Catch: java.lang.Throwable -> L3d android.database.sqlite.SQLiteException -> L3f
            android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()     // Catch: java.lang.Throwable -> L3d android.database.sqlite.SQLiteException -> L3f
            r1 = r2
            if (r1 != 0) goto L1e
            java.lang.String r2 = "RedLoggerExtImpl"
            java.lang.String r3 = "Failed to get writable database."
            android.util.Slog.e(r2, r3)     // Catch: java.lang.Throwable -> L3d android.database.sqlite.SQLiteException -> L3f
            if (r1 == 0) goto L1c
            r1.close()     // Catch: java.lang.Throwable -> L55
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            return
        L1e:
            java.lang.String r2 = "RED_logs"
            r3 = 0
            long r2 = r1.insert(r2, r3, r7)     // Catch: java.lang.Throwable -> L3d android.database.sqlite.SQLiteException -> L3f
            r4 = -1
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L33
            java.lang.String r4 = "RedLoggerExtImpl"
            java.lang.String r5 = "Failed to insert new row."
            android.util.Slog.e(r4, r5)     // Catch: java.lang.Throwable -> L3d android.database.sqlite.SQLiteException -> L3f
            goto L3a
        L33:
            java.lang.String r4 = "RedLoggerExtImpl"
            java.lang.String r5 = "New row inserted successfully."
            android.util.Slog.d(r4, r5)     // Catch: java.lang.Throwable -> L3d android.database.sqlite.SQLiteException -> L3f
        L3a:
            if (r1 == 0) goto L4c
            goto L49
        L3d:
            r2 = move-exception
            goto L4e
        L3f:
            r2 = move-exception
            java.lang.String r3 = "RedLoggerExtImpl"
            java.lang.String r4 = "Database operation failed"
            android.util.Slog.e(r3, r4, r2)     // Catch: java.lang.Throwable -> L3d
            if (r1 == 0) goto L4c
        L49:
            r1.close()     // Catch: java.lang.Throwable -> L55
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            return
        L4e:
            if (r1 == 0) goto L53
            r1.close()     // Catch: java.lang.Throwable -> L55
        L53:
            throw r2     // Catch: java.lang.Throwable -> L55
        L55:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.hardware.RedLoggerExtImpl.saveREDLogInternal(android.content.ContentValues):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x009d, code lost:
    
        if (r1 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b0, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ac, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00aa, code lost:
    
        if (0 == 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void deleteOldLogsInternal() {
        /*
            r11 = this;
            java.lang.Object r0 = r11.mDbLock
            monitor-enter(r0)
            r1 = 0
            android.hardware.RedDatabaseHelper r2 = r11.mDbHelper     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            r1 = r2
            if (r1 != 0) goto L1b
            java.lang.String r2 = "RedLoggerExtImpl"
            java.lang.String r3 = "Failed to get writable database."
            android.util.Slog.e(r2, r3)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            if (r1 == 0) goto L19
            r1.close()     // Catch: java.lang.Throwable -> Lb8
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb8
            return
        L1b:
            java.lang.String r2 = "SELECT COUNT(*) FROM RED_logs"
            r3 = 0
            android.database.Cursor r3 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            r3.moveToFirst()     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            r4 = 0
            int r4 = r3.getInt(r4)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            r3.close()     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            int r5 = r4 + (-1000)
            int r5 = r5 + 1
            r6 = 1000(0x3e8, float:1.401E-42)
            if (r4 < r6) goto L6f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            r6.<init>()     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r7 = "DELETE FROM RED_logs WHERE count IN (SELECT count FROM RED_logs ORDER BY date ASC LIMIT "
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.StringBuilder r6 = r6.append(r5)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r7 = ");"
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            r1.execSQL(r6)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r7 = "RedLoggerExtImpl"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            r8.<init>()     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r9 = "Deleted "
            java.lang.StringBuilder r8 = r8.append(r9)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.StringBuilder r8 = r8.append(r5)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r9 = " old logs to maintain 1000 records."
            java.lang.StringBuilder r8 = r8.append(r9)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            android.util.Slog.d(r7, r8)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
        L6f:
            java.lang.String r6 = getSevenDaysAgoDate()     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r7 = "RED_logs"
            java.lang.String r8 = "date < ?"
            java.lang.String[] r9 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            int r7 = r1.delete(r7, r8, r9)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r8 = "RedLoggerExtImpl"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            r9.<init>()     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r10 = "Deleted "
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.StringBuilder r9 = r9.append(r7)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r10 = " old logs."
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            android.util.Slog.d(r8, r9)     // Catch: java.lang.Throwable -> La0 android.database.SQLException -> La2
            if (r1 == 0) goto Laf
            goto Lac
        La0:
            r2 = move-exception
            goto Lb1
        La2:
            r2 = move-exception
            java.lang.String r3 = "RedLoggerExtImpl"
            java.lang.String r4 = "Error deleting old logs."
            android.util.Slog.e(r3, r4, r2)     // Catch: java.lang.Throwable -> La0
            if (r1 == 0) goto Laf
        Lac:
            r1.close()     // Catch: java.lang.Throwable -> Lb8
        Laf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb8
            return
        Lb1:
            if (r1 == 0) goto Lb6
            r1.close()     // Catch: java.lang.Throwable -> Lb8
        Lb6:
            throw r2     // Catch: java.lang.Throwable -> Lb8
        Lb8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb8
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.hardware.RedLoggerExtImpl.deleteOldLogsInternal():void");
    }

    private static String getCurrentDate() {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern(PATTERN_TIME, Locale.getDefault());
        return LocalDateTime.now().format(dateFormat);
    }

    private static String getSevenDaysAgoDate() {
        LocalDateTime sevenDaysAgo = LocalDateTime.now().minus(7L, (TemporalUnit) ChronoUnit.DAYS);
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern(PATTERN_TIME, Locale.getDefault());
        Slog.d(TAG, sevenDaysAgo.format(dateFormat));
        return sevenDaysAgo.format(dateFormat);
    }
}
