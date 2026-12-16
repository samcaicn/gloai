package com.android.internal.net;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Binder;
import android.util.Log;
import com.android.internal.vibrator.persistence.XmlConstants;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ConnectivityBlobStore {
    private static final String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS blob_table (owner INTEGER,name BLOB,blob BLOB,UNIQUE(owner, name));";
    private static final String ROOT_DIR = "/data/misc/connectivityblobdb/";
    private static final String TABLENAME = "blob_table";
    private static final String TAG = ConnectivityBlobStore.class.getSimpleName();
    private final SQLiteDatabase mDb;

    public ConnectivityBlobStore(String dbName) {
        this(new File(ROOT_DIR + dbName));
    }

    public ConnectivityBlobStore(File file) {
        SQLiteDatabase.OpenParams params = new SQLiteDatabase.OpenParams.Builder().addOpenFlags(268435456).addOpenFlags(536870912).build();
        this.mDb = SQLiteDatabase.openDatabase(file, params);
        this.mDb.execSQL(CREATE_TABLE);
    }

    public boolean put(String name, byte[] blob) {
        int ownerUid = Binder.getCallingUid();
        ContentValues values = new ContentValues();
        values.put("owner", Integer.valueOf(ownerUid));
        values.put(XmlConstants.ATTRIBUTE_NAME, name);
        values.put("blob", blob);
        long res = this.mDb.replace(TABLENAME, null, values);
        return res > 0;
    }

    public byte[] get(String name) {
        int ownerUid = Binder.getCallingUid();
        try {
            Cursor cursor = this.mDb.query(TABLENAME, new String[]{"blob"}, "owner=? AND name=?", new String[]{Integer.toString(ownerUid), name}, null, null, null);
            try {
                if (cursor.moveToFirst()) {
                    byte[] blob = cursor.getBlob(0);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return blob;
                }
                if (cursor != null) {
                    cursor.close();
                    return null;
                }
                return null;
            } finally {
            }
        } catch (SQLException e) {
            Log.e(TAG, "Error in getting " + name + ": " + e);
            return null;
        }
    }

    public boolean remove(String name) {
        int ownerUid = Binder.getCallingUid();
        try {
            int res = this.mDb.delete(TABLENAME, "owner=? AND name=?", new String[]{Integer.toString(ownerUid), name});
            return res > 0;
        } catch (SQLException e) {
            Log.e(TAG, "Error in removing " + name + ": " + e);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        if (r2 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005b, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0040, code lost:
    
        if (r2.moveToFirst() != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0042, code lost:
    
        r3 = r2.getString(0);
        r1.add(r3.substring(r11.length()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0057, code lost:
    
        if (r2.moveToNext() != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String[] list(java.lang.String r11) {
        /*
            r10 = this;
            int r0 = android.os.Binder.getCallingUid()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.database.sqlite.SQLiteDatabase r2 = r10.mDb     // Catch: android.database.SQLException -> L6b
            java.lang.String r3 = "blob_table"
            java.lang.String r4 = "name"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: android.database.SQLException -> L6b
            java.lang.String r5 = "owner=? AND name LIKE ? ESCAPE '\\'"
            java.lang.String r6 = java.lang.Integer.toString(r0)     // Catch: android.database.SQLException -> L6b
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: android.database.SQLException -> L6b
            r7.<init>()     // Catch: android.database.SQLException -> L6b
            java.lang.String r8 = android.database.DatabaseUtils.escapeForLike(r11)     // Catch: android.database.SQLException -> L6b
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: android.database.SQLException -> L6b
            java.lang.String r8 = "%"
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: android.database.SQLException -> L6b
            java.lang.String r7 = r7.toString()     // Catch: android.database.SQLException -> L6b
            java.lang.String[] r6 = new java.lang.String[]{r6, r7}     // Catch: android.database.SQLException -> L6b
            java.lang.String r9 = "name ASC"
            r7 = 0
            r8 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: android.database.SQLException -> L6b
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L5f
            if (r3 == 0) goto L59
        L42:
            r3 = 0
            java.lang.String r3 = r2.getString(r3)     // Catch: java.lang.Throwable -> L5f
            int r4 = r11.length()     // Catch: java.lang.Throwable -> L5f
            java.lang.String r4 = r3.substring(r4)     // Catch: java.lang.Throwable -> L5f
            r1.add(r4)     // Catch: java.lang.Throwable -> L5f
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L5f
            if (r3 != 0) goto L42
        L59:
            if (r2 == 0) goto L5e
            r2.close()     // Catch: android.database.SQLException -> L6b
        L5e:
            goto L8e
        L5f:
            r3 = move-exception
            if (r2 == 0) goto L6a
            r2.close()     // Catch: java.lang.Throwable -> L66
            goto L6a
        L66:
            r4 = move-exception
            r3.addSuppressed(r4)     // Catch: android.database.SQLException -> L6b
        L6a:
            throw r3     // Catch: android.database.SQLException -> L6b
        L6b:
            r2 = move-exception
            java.lang.String r3 = com.android.internal.net.ConnectivityBlobStore.TAG
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Error in listing "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r11)
            java.lang.String r5 = ": "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r3, r4)
        L8e:
            int r2 = r1.size()
            java.lang.String[] r2 = new java.lang.String[r2]
            java.lang.Object[] r2 = r1.toArray(r2)
            java.lang.String[] r2 = (java.lang.String[]) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.net.ConnectivityBlobStore.list(java.lang.String):java.lang.String[]");
    }
}
