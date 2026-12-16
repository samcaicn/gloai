package com.bytedance.sdk.component.log.impl.a.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DBHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static final Object c = new Object();
    private C0092b a;
    private Context b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context) {
        try {
            this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (this.a == null) {
                this.a = new C0092b();
            }
        } catch (Throwable unused) {
        }
    }

    private Context getContext() {
        return this.b;
    }

    /* compiled from: DBHelper.java */
    /* renamed from: com.bytedance.sdk.component.log.impl.a.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class C0092b {
        private volatile SQLiteDatabase b = null;

        public C0092b() {
        }

        private synchronized void a() {
            try {
                synchronized (b.c) {
                    if (this.b == null || !this.b.isOpen()) {
                        this.b = i.d().b().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        this.b.setLockingEnabled(false);
                        com.bytedance.sdk.component.log.impl.b.c.a("---------------DB CREATE  SUCCESS------------");
                    }
                }
            } finally {
            }
        }

        public synchronized void a(String str) throws SQLException {
            try {
                a();
                this.b.execSQL(str);
            } catch (Throwable th) {
                if (b()) {
                    throw th;
                }
            }
        }

        public synchronized Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursor;
            try {
                a();
                cursor = this.b.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                th.printStackTrace();
                a aVar = new a();
                if (b()) {
                    throw th;
                }
                cursor = aVar;
            }
            return cursor;
        }

        public synchronized int update(String str, ContentValues contentValues, String str2, String[] strArr) {
            int i;
            try {
                a();
                i = this.b.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                e.printStackTrace();
                if (b()) {
                    throw e;
                }
                i = 0;
            }
            return i;
        }

        public synchronized long insert(String str, String str2, ContentValues contentValues) {
            long j;
            try {
                a();
                j = this.b.insert(str, str2, contentValues);
            } catch (Exception e) {
                e.printStackTrace();
                if (b()) {
                    throw e;
                }
                j = -1;
            }
            return j;
        }

        public synchronized int delete(String str, String str2, String[] strArr) {
            int i;
            try {
                a();
                i = this.b.delete(str, str2, strArr);
            } catch (Exception e) {
                e.printStackTrace();
                if (b()) {
                    throw e;
                }
                i = 0;
            }
            return i;
        }

        private synchronized boolean b() {
            boolean z;
            SQLiteDatabase sQLiteDatabase = this.b;
            if (sQLiteDatabase != null) {
                z = sQLiteDatabase.inTransaction();
            }
            return z;
        }
    }

    public C0092b a() {
        return this.a;
    }

    /* compiled from: DBHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a extends AbstractCursor {
        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }

        private a() {
        }
    }
}
