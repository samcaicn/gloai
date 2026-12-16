package f.k.a.s;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import cn.sharesdk.framework.InnerShareParams;
import f.k.a.k;
import f.k.a.o;

/* compiled from: DatabaseSourceInfoStorage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a extends SQLiteOpenHelper implements c {
    public static final String[] a = {"_id", InnerShareParams.URL, "length", "mime"};

    public a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        k.d(context);
    }

    @Override // f.k.a.s.c
    public void a(String str, o oVar) {
        k.a(str, oVar);
        boolean z = get(str) != null;
        ContentValues c2 = c(oVar);
        if (z) {
            getWritableDatabase().update("SourceInfo", c2, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, c2);
        }
    }

    public final ContentValues c(o oVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(InnerShareParams.URL, oVar.a);
        contentValues.put("length", Long.valueOf(oVar.b));
        contentValues.put("mime", oVar.f1417c);
        return contentValues;
    }

    public final o d(Cursor cursor) {
        return new o(cursor.getString(cursor.getColumnIndexOrThrow(InnerShareParams.URL)), cursor.getLong(cursor.getColumnIndexOrThrow("length")), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    @Override // f.k.a.s.c
    public o get(String str) {
        Throwable th;
        Cursor cursor;
        k.d(str);
        o oVar = null;
        try {
            cursor = getReadableDatabase().query("SourceInfo", a, "url=?", new String[]{str}, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        oVar = d(cursor);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return oVar;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        k.d(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }
}
