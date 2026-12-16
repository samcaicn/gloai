package q.a.b.g;

import android.database.sqlite.SQLiteStatement;

/* compiled from: StandardDatabaseStatement.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class g implements c {
    public final SQLiteStatement a;

    public g(SQLiteStatement sQLiteStatement) {
        this.a = sQLiteStatement;
    }

    @Override // q.a.b.g.c
    public long a() {
        return this.a.simpleQueryForLong();
    }

    @Override // q.a.b.g.c
    public void b(int i2, String str) {
        this.a.bindString(i2, str);
    }

    @Override // q.a.b.g.c
    public void c(int i2, double d) {
        this.a.bindDouble(i2, d);
    }

    @Override // q.a.b.g.c
    public void close() {
        this.a.close();
    }

    @Override // q.a.b.g.c
    public void d(int i2, long j2) {
        this.a.bindLong(i2, j2);
    }

    @Override // q.a.b.g.c
    public void e() {
        this.a.clearBindings();
    }

    @Override // q.a.b.g.c
    public void execute() {
        this.a.execute();
    }

    @Override // q.a.b.g.c
    public Object f() {
        return this.a;
    }

    @Override // q.a.b.g.c
    public long g() {
        return this.a.executeInsert();
    }
}
