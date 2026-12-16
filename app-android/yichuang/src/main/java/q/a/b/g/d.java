package q.a.b.g;

import android.database.Cursor;
import net.sqlcipher.database.SQLiteDatabase;

/* compiled from: EncryptedDatabase.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class d implements a {
    public final SQLiteDatabase a;

    public d(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    @Override // q.a.b.g.a
    public void a() {
        this.a.beginTransaction();
    }

    @Override // q.a.b.g.a
    public void b(String str) {
        this.a.execSQL(str);
    }

    @Override // q.a.b.g.a
    public c c(String str) {
        return new e(this.a.compileStatement(str));
    }

    @Override // q.a.b.g.a
    public Object d() {
        return this.a;
    }

    @Override // q.a.b.g.a
    public void e() {
        this.a.setTransactionSuccessful();
    }

    @Override // q.a.b.g.a
    public Cursor f(String str, String[] strArr) {
        return this.a.rawQuery(str, strArr);
    }

    @Override // q.a.b.g.a
    public boolean g() {
        return this.a.isDbLockedByCurrentThread();
    }

    @Override // q.a.b.g.a
    public void h() {
        this.a.endTransaction();
    }
}
