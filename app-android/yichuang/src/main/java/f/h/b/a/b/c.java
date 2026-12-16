package f.h.b.a.b;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import cn.sharesdk.onekeyshare.BuildConfig;
import f.h.b.a.b.j.f;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: LogStoreManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {

    /* renamed from: f, reason: collision with root package name */
    public static boolean f1310f = false;
    public static boolean g = false;
    public static long h = 5000;
    public static final String[] i = {"_id", "data"};
    public static c j = null;
    public static String k = "SELECT count(*) FROM monitor_log WHERE aid = ?";
    public static String l = "SELECT count(*) FROM monitor_log";

    /* renamed from: c, reason: collision with root package name */
    public Context f1311c;

    /* renamed from: d, reason: collision with root package name */
    public SQLiteDatabase f1312d;
    public Map<String, Integer> a = new HashMap(2);
    public int b = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f1313e = "INSERT INTO monitor_log(aid,type,type2,time,data) VALUES ( ?, ?, ?, ?, ?)";

    public c(Context context) {
        this.f1311c = context;
        this.f1312d = a.a(context).getWritableDatabase();
    }

    public static c d(Context context) {
        if (j == null) {
            synchronized (a.class) {
                if (j == null) {
                    j = new c(context);
                }
            }
        }
        return j;
    }

    public static void g(Cursor cursor) {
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

    public final synchronized int a() {
        SQLiteDatabase sQLiteDatabase = this.f1312d;
        int i2 = -1;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return -1;
        }
        Cursor cursor = null;
        try {
            cursor = this.f1312d.rawQuery(l, null);
            if (cursor.moveToNext()) {
                i2 = cursor.getInt(0);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            g(cursor);
            throw th;
        }
        g(cursor);
        return i2;
    }

    public synchronized int b(String str) {
        int i2;
        if (this.b <= 10 && this.a.containsKey(str)) {
            i2 = this.a.get(str).intValue();
            this.b++;
        }
        int j2 = j(str);
        this.a.put(str, Integer.valueOf(j2));
        this.b = 0;
        i2 = j2;
        return i2;
    }

    public synchronized int c(String str, long j2) {
        if (this.f1312d != null && j2 >= 0) {
            int delete = this.f1312d.delete("monitor_log", "aid = ? AND _id<= ? ", new String[]{str, String.valueOf(j2)});
            h(str, delete * (-1));
            return delete;
        }
        return -1;
    }

    public List<f.h.b.a.b.g.a> e(int i2, int i3) {
        Cursor cursor = null;
        try {
            Cursor query = this.f1312d.query("monitor_log", i, "aid= ?", new String[]{String.valueOf(i2)}, null, null, "_id ASC ", i3 + BuildConfig.FLAVOR);
            try {
                if (query.getCount() == 0) {
                    g(query);
                    return null;
                }
                LinkedList linkedList = new LinkedList();
                while (query.moveToNext()) {
                    linkedList.add(new f.h.b.a.b.g.a(query.getLong(query.getColumnIndex("_id")), query.getString(query.getColumnIndex("data"))));
                }
                g(query);
                return linkedList;
            } catch (Throwable unused) {
                cursor = query;
                g(cursor);
                return Collections.emptyList();
            }
        } catch (Throwable unused2) {
        }
    }

    public synchronized void f(long j2) {
        if (this.f1312d == null || j2 <= 0) {
            return;
        }
        try {
            this.f1312d.execSQL(" DELETE FROM monitor_log WHERE _id IN (SELECT _id FROM monitor_log ORDER BY _id ASC LIMIT " + j2 + ")");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void h(String str, int i2) {
        if (!this.a.containsKey(str) && i2 > 0) {
            this.a.put(str, Integer.valueOf(i2));
        } else {
            this.a.put(str, Integer.valueOf(Math.max(0, i2 + this.a.get(str).intValue())));
        }
    }

    public synchronized void i(String str, List<f.h.b.a.b.g.a> list) {
        SQLiteDatabase sQLiteDatabase;
        if (this.f1312d != null && !f.b(list)) {
            k();
            this.f1312d.beginTransaction();
            try {
                try {
                    SQLiteStatement compileStatement = this.f1312d.compileStatement(this.f1313e);
                    for (f.h.b.a.b.g.a aVar : list) {
                        compileStatement.bindString(1, String.valueOf(aVar.b));
                        String str2 = aVar.f1317c;
                        if (str2 == null) {
                            str2 = BuildConfig.FLAVOR;
                        }
                        compileStatement.bindString(2, str2);
                        String str3 = aVar.f1318d;
                        if (str3 == null) {
                            str3 = BuildConfig.FLAVOR;
                        }
                        compileStatement.bindString(3, str3);
                        compileStatement.bindLong(4, aVar.f1320f);
                        String str4 = aVar.f1319e;
                        if (str4 == null) {
                            str4 = BuildConfig.FLAVOR;
                        }
                        compileStatement.bindString(5, str4);
                        compileStatement.executeInsert();
                    }
                    this.f1312d.setTransactionSuccessful();
                    h(str, list.size());
                    sQLiteDatabase = this.f1312d;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    sQLiteDatabase = this.f1312d;
                }
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                this.f1312d.endTransaction();
                throw th;
            }
        }
    }

    public final synchronized int j(String str) {
        SQLiteDatabase sQLiteDatabase = this.f1312d;
        int i2 = -1;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return -1;
        }
        Cursor cursor = null;
        try {
            cursor = this.f1312d.rawQuery(k, new String[]{str});
            if (cursor.moveToNext()) {
                i2 = cursor.getInt(0);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            g(cursor);
            throw th;
        }
        g(cursor);
        return i2;
    }

    public final synchronized void k() {
        if (!g) {
            g = true;
            if (a() >= h) {
                f(500L);
            }
        }
        if (!f1310f) {
            f1310f = true;
            l();
        }
    }

    public final void l() {
        m("psdkmon");
    }

    public final void m(String str) {
        try {
            File databasePath = this.f1311c.getDatabasePath(str + ".db");
            if (databasePath.exists()) {
                databasePath.delete();
            }
        } catch (Exception unused) {
        }
    }
}
