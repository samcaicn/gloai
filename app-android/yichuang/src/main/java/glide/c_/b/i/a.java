package glide.c_.b.i;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import glide.c_.b.j.d;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a extends SQLiteOpenHelper {
    public WeakReference<Context> a;

    public a(Context context) {
        super(context, "msp.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.a = new WeakReference<>(context);
    }

    public final String K(String str, String str2) {
        return str + str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        if (r2.isOpen() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
    
        if (r2.isOpen() != false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "select tid from tb_tid where name=?"
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r4.getReadableDatabase()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L4c
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.lang.String r5 = r4.K(r5, r6)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r6 = 0
            r3[r6] = r5     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            android.database.Cursor r5 = r2.rawQuery(r0, r3)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            if (r0 == 0) goto L1f
            java.lang.String r1 = r5.getString(r6)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
        L1f:
            if (r5 == 0) goto L24
            r5.close()
        L24:
            if (r2 == 0) goto L5c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L5c
        L2c:
            r2.close()
            goto L5c
        L30:
            r6 = move-exception
            r1 = r5
            goto L3b
        L33:
            goto L4e
        L35:
            r6 = move-exception
            goto L3b
        L37:
            r5 = r1
            goto L4e
        L39:
            r6 = move-exception
            r2 = r1
        L3b:
            if (r1 == 0) goto L40
            r1.close()
        L40:
            if (r2 == 0) goto L4b
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L4b
            r2.close()
        L4b:
            throw r6
        L4c:
            r5 = r1
            r2 = r5
        L4e:
            if (r5 == 0) goto L53
            r5.close()
        L53:
            if (r2 == 0) goto L5c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L5c
            goto L2c
        L5c:
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            if (r5 != 0) goto L72
            java.lang.ref.WeakReference<android.content.Context> r5 = r4.a
            java.lang.Object r5 = r5.get()
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r5 = glide.c_.b.j.b.h(r5)
            java.lang.String r1 = glide.c_.b.d.b.c(r1, r5)
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.c_.b.i.a.a(java.lang.String, java.lang.String):java.lang.String");
    }

    public void c() {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = getWritableDatabase();
                sQLiteDatabase.execSQL("drop table if exists tb_tid");
                if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                    return;
                }
            } catch (Exception e2) {
                d.b(e2);
                if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                    return;
                }
            }
            sQLiteDatabase.close();
        } catch (Throwable th) {
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                sQLiteDatabase.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        if (r2.isOpen() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r2.isOpen() != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String d(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "select key_tid from tb_tid where name=?"
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r4.getReadableDatabase()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L4c
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.lang.String r5 = r4.K(r5, r6)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r6 = 0
            r3[r6] = r5     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            android.database.Cursor r5 = r2.rawQuery(r0, r3)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            if (r0 == 0) goto L1f
            java.lang.String r1 = r5.getString(r6)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
        L1f:
            if (r5 == 0) goto L24
            r5.close()
        L24:
            if (r2 == 0) goto L5c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L5c
        L2c:
            r2.close()
            goto L5c
        L30:
            r6 = move-exception
            r1 = r5
            goto L3b
        L33:
            goto L4e
        L35:
            r6 = move-exception
            goto L3b
        L37:
            r5 = r1
            goto L4e
        L39:
            r6 = move-exception
            r2 = r1
        L3b:
            if (r1 == 0) goto L40
            r1.close()
        L40:
            if (r2 == 0) goto L4b
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L4b
            r2.close()
        L4b:
            throw r6
        L4c:
            r5 = r1
            r2 = r5
        L4e:
            if (r5 == 0) goto L53
            r5.close()
        L53:
            if (r2 == 0) goto L5c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L5c
            goto L2c
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.c_.b.i.a.d(java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists tb_tid (name text primary key, tid text, key_tid text, dt datetime);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("drop table if exists tb_tid");
    }
}
