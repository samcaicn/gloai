package f.h.b.a.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

/* compiled from: LogQueueManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e {
    public static final String[] b = {"_id", "value", "type", "timestamp", "retry_count", "retry_time"};

    /* renamed from: c, reason: collision with root package name */
    public static e f1350c;
    public SQLiteDatabase a;

    public e(Context context) {
        if (context == null) {
            return;
        }
        try {
            this.a = f.h.b.a.b.a.a(context).getWritableDatabase();
        } catch (Throwable unused) {
        }
    }

    public static e d(Context context) {
        if (f1350c == null) {
            synchronized (e.class) {
                if (f1350c == null) {
                    f1350c = new e(context);
                }
            }
        }
        return f1350c;
    }

    public static void e(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.isClosed()) {
                    return;
                }
                cursor.close();
            } catch (Exception unused) {
            }
        }
    }

    public synchronized long a(String str) {
        long j = 0;
        if (!g()) {
            return 0L;
        }
        Cursor cursor = null;
        try {
            String str2 = "select count(*) from queue";
            if (!TextUtils.isEmpty(str)) {
                str2 = "select count(*) from queue " + str;
            }
            cursor = this.a.rawQuery(str2, null);
            if (cursor.moveToNext()) {
                j = cursor.getLong(0);
            }
        } catch (Throwable unused) {
        }
        e(cursor);
        return j;
    }

    public synchronized long b(String str, byte[] bArr) {
        if (g() && bArr != null && bArr.length > 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", bArr);
            contentValues.put("type", str);
            contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("retry_count", (Integer) 0);
            contentValues.put("retry_time", (Long) 0L);
            return this.a.insert("queue", null, contentValues);
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3, types: [f.h.b.a.c.b] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public synchronized b c(long j) {
        b bVar;
        ?? r1 = 0;
        b bVar2 = null;
        Cursor cursor = null;
        try {
            if (!g()) {
                return null;
            }
            try {
                Cursor query = this.a.query("queue", b, "_id > ?", new String[]{String.valueOf(j)}, null, null, "_id ASC", "1");
                try {
                    try {
                        if (query.moveToNext()) {
                            bVar = new b();
                            try {
                                bVar.a = query.getLong(0);
                                bVar.b = query.getBlob(1);
                                bVar.f1345e = query.getString(2);
                                query.getLong(3);
                                bVar.f1343c = query.getInt(4);
                                bVar.f1344d = query.getLong(5);
                                bVar2 = bVar;
                            } catch (Exception e2) {
                                e = e2;
                                cursor = query;
                                d.c("getLog exception " + e);
                                e(cursor);
                                r1 = bVar;
                                return r1;
                            }
                        }
                        e(query);
                        r1 = bVar2;
                    } catch (Throwable th) {
                        th = th;
                        r1 = query;
                        e(r1);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    bVar = null;
                }
            } catch (Exception e4) {
                e = e4;
                bVar = null;
            }
            return r1;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public synchronized void f(String str, int i, long j) {
        String str2;
        String[] strArr;
        if (g()) {
            long currentTimeMillis = System.currentTimeMillis() - j;
            if (TextUtils.isEmpty(str)) {
                str2 = "timestamp <= ? ";
                strArr = new String[]{String.valueOf(currentTimeMillis)};
            } else {
                String str3 = "(timestamp <= ? OR retry_count > " + i + ") and type = ?";
                String[] strArr2 = {String.valueOf(currentTimeMillis), str};
                str2 = str3;
                strArr = strArr2;
            }
            try {
                this.a.delete("queue", str2, strArr);
            } catch (Exception e2) {
                d.c("delete expire log error:" + e2);
            }
        }
    }

    public synchronized boolean g() {
        SQLiteDatabase sQLiteDatabase = this.a;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            return true;
        }
        d.c("db not establish and open");
        return false;
    }

    public synchronized boolean h(long j, boolean z, long j2, int i) {
        if (g() && j > 0) {
            boolean z2 = true;
            String[] strArr = {String.valueOf(j)};
            if (!z) {
                Cursor cursor = null;
                try {
                    try {
                        cursor = this.a.query("queue", new String[]{"timestamp", "retry_count"}, "_id = ?", strArr, null, null, null);
                        if (!cursor.moveToNext()) {
                            return false;
                        }
                        long j3 = cursor.getLong(0);
                        int i2 = cursor.getInt(1);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - j3 < j2 && i2 < i) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("retry_count", Integer.valueOf(i2 + 1));
                            contentValues.put("retry_time", Long.valueOf(currentTimeMillis));
                            this.a.update("queue", contentValues, "_id = ?", strArr);
                            return true;
                        }
                    } finally {
                        e(cursor);
                    }
                } catch (Exception e2) {
                    d.c("onLogSent exception: " + e2);
                    e(cursor);
                    z2 = false;
                }
            }
            if (!z2) {
                return false;
            }
            try {
                this.a.delete("queue", "_id = ?", strArr);
            } catch (Throwable unused) {
            }
            d.c("delete app_log: " + j);
            return false;
        }
        return false;
    }

    public synchronized void i() {
        if (g()) {
            try {
                this.a.execSQL("DROP TABLE IF EXISTS queue");
                this.a.execSQL("CREATE TABLE queue ( _id INTEGER PRIMARY KEY AUTOINCREMENT, value BLOB, type TEXT, timestamp INTEGER, retry_count INTEGER, retry_time INTEGER )");
            } catch (Exception e2) {
                d.c("recreateTableQueue db exception " + e2);
            }
        }
    }
}
