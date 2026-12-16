package q.a.b;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import gov.nist.core.Separators;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.greendao.DaoException;

/* compiled from: AbstractDao.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class a<T, K> {

    /* renamed from: a, reason: collision with root package name */
    public final q.a.b.i.a f85588a;

    /* renamed from: b, reason: collision with root package name */
    public final q.a.b.g.a f85589b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f85590c;

    /* renamed from: d, reason: collision with root package name */
    public final q.a.b.h.a<K, T> f85591d;

    /* renamed from: e, reason: collision with root package name */
    public final q.a.b.h.b<T> f85592e;

    /* renamed from: f, reason: collision with root package name */
    public final q.a.b.i.e f85593f;

    /* renamed from: g, reason: collision with root package name */
    public final int f85594g;

    public a(q.a.b.i.a aVar, c cVar) {
        this.f85588a = aVar;
        q.a.b.g.a aVar2 = aVar.f85613a;
        this.f85589b = aVar2;
        this.f85590c = aVar2.d() instanceof SQLiteDatabase;
        q.a.b.h.b<T> bVar = (q.a.b.h.a<K, T>) aVar.c();
        this.f85591d = bVar;
        if (bVar instanceof q.a.b.h.b) {
            this.f85592e = bVar;
        } else {
            this.f85592e = null;
        }
        this.f85593f = aVar.f85621i;
        f fVar = aVar.f85619g;
        this.f85594g = fVar != null ? fVar.f85600a : -1;
    }

    public T A(K k2) {
        T t2;
        a();
        if (k2 == null) {
            return null;
        }
        q.a.b.h.a<K, T> aVar = this.f85591d;
        return (aVar == null || (t2 = aVar.get(k2)) == null) ? G(this.f85589b.f(this.f85593f.e(), new String[]{k2.toString()})) : t2;
    }

    public List<T> B(Cursor cursor) {
        try {
            return C(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<T> C(android.database.Cursor r7) {
        /*
            r6 = this;
            int r0 = r7.getCount()
            if (r0 != 0) goto Lc
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        Lc:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
            boolean r3 = r7 instanceof android.database.CrossProcessCursor
            r4 = 0
            if (r3 == 0) goto L4d
            r2 = r7
            android.database.CrossProcessCursor r2 = (android.database.CrossProcessCursor) r2
            android.database.CursorWindow r2 = r2.getWindow()
            if (r2 == 0) goto L4d
            int r3 = r2.getNumRows()
            if (r3 != r0) goto L2d
            q.a.b.i.b r7 = new q.a.b.i.b
            r7.<init>(r2)
            r3 = 1
            goto L4e
        L2d:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Window vs. result size: "
            r3.append(r5)
            int r5 = r2.getNumRows()
            r3.append(r5)
            java.lang.String r5 = "/"
            r3.append(r5)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            q.a.b.d.a(r3)
        L4d:
            r3 = 0
        L4e:
            boolean r5 = r7.moveToFirst()
            if (r5 == 0) goto L8a
            q.a.b.h.a<K, T> r5 = r6.f85591d
            if (r5 == 0) goto L60
            r5.lock()
            q.a.b.h.a<K, T> r5 = r6.f85591d
            r5.c(r0)
        L60:
            if (r3 != 0) goto L6c
            if (r2 == 0) goto L6c
            q.a.b.h.a<K, T> r0 = r6.f85591d     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L6c
            r6.D(r7, r2, r1)     // Catch: java.lang.Throwable -> L81
            goto L79
        L6c:
            java.lang.Object r0 = r6.E(r7, r4, r4)     // Catch: java.lang.Throwable -> L81
            r1.add(r0)     // Catch: java.lang.Throwable -> L81
            boolean r0 = r7.moveToNext()     // Catch: java.lang.Throwable -> L81
            if (r0 != 0) goto L6c
        L79:
            q.a.b.h.a<K, T> r7 = r6.f85591d
            if (r7 == 0) goto L8a
            r7.unlock()
            goto L8a
        L81:
            r7 = move-exception
            q.a.b.h.a<K, T> r0 = r6.f85591d
            if (r0 == 0) goto L89
            r0.unlock()
        L89:
            throw r7
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q.a.b.a.C(android.database.Cursor):java.util.List");
    }

    public final void D(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i2 = 0;
        while (true) {
            list.add(E(cursor, 0, false));
            int i3 = i2 + 1;
            if (i3 >= startPosition) {
                CursorWindow H = H(cursor);
                if (H == null) {
                    return;
                } else {
                    startPosition = H.getStartPosition() + H.getNumRows();
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i2 = i3 + 1;
        }
    }

    public final T E(Cursor cursor, int i2, boolean z) {
        if (this.f85592e != null) {
            if (i2 != 0 && cursor.isNull(this.f85594g + i2)) {
                return null;
            }
            long j2 = cursor.getLong(this.f85594g + i2);
            q.a.b.h.b<T> bVar = this.f85592e;
            T f2 = z ? bVar.f(j2) : bVar.g(j2);
            if (f2 != null) {
                return f2;
            }
            T J2 = J(cursor, i2);
            b(J2);
            if (z) {
                this.f85592e.j(j2, J2);
            } else {
                this.f85592e.k(j2, J2);
            }
            return J2;
        }
        if (this.f85591d == null) {
            if (i2 != 0 && K(cursor, i2) == null) {
                return null;
            }
            T J3 = J(cursor, i2);
            b(J3);
            return J3;
        }
        K K = K(cursor, i2);
        if (i2 != 0 && K == null) {
            return null;
        }
        q.a.b.h.a<K, T> aVar = this.f85591d;
        T b2 = z ? aVar.get(K) : aVar.b(K);
        if (b2 != null) {
            return b2;
        }
        T J4 = J(cursor, i2);
        c(K, J4, z);
        return J4;
    }

    public T F(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return E(cursor, 0, true);
        }
        throw new DaoException("Expected unique result, but count was " + cursor.getCount());
    }

    public T G(Cursor cursor) {
        try {
            return F(cursor);
        } finally {
            cursor.close();
        }
    }

    public final CursorWindow H(Cursor cursor) {
        this.f85591d.unlock();
        try {
            return cursor.moveToNext() ? ((CrossProcessCursor) cursor).getWindow() : null;
        } finally {
            this.f85591d.lock();
        }
    }

    public q.a.b.j.f<T> I() {
        return q.a.b.j.f.i(this);
    }

    public abstract T J(Cursor cursor, int i2);

    public abstract K K(Cursor cursor, int i2);

    public void L(T t2) {
        a();
        q.a.b.g.c f2 = this.f85593f.f();
        if (this.f85589b.g()) {
            synchronized (f2) {
                if (this.f85590c) {
                    M(t2, (SQLiteStatement) f2.f(), true);
                } else {
                    N(t2, f2, true);
                }
            }
            return;
        }
        this.f85589b.a();
        try {
            synchronized (f2) {
                N(t2, f2, true);
            }
            this.f85589b.e();
        } finally {
            this.f85589b.h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void M(T t2, SQLiteStatement sQLiteStatement, boolean z) {
        d(sQLiteStatement, t2);
        int length = this.f85588a.f85616d.length + 1;
        Object r2 = r(t2);
        if (r2 instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) r2).longValue());
        } else {
            if (r2 == null) {
                throw new DaoException("Cannot update entity without key - was it inserted before?");
            }
            sQLiteStatement.bindString(length, r2.toString());
        }
        sQLiteStatement.execute();
        c(r2, t2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void N(T t2, q.a.b.g.c cVar, boolean z) {
        e(cVar, t2);
        int length = this.f85588a.f85616d.length + 1;
        Object r2 = r(t2);
        if (r2 instanceof Long) {
            cVar.d(length, ((Long) r2).longValue());
        } else {
            if (r2 == null) {
                throw new DaoException("Cannot update entity without key - was it inserted before?");
            }
            cVar.b(length, r2.toString());
        }
        cVar.execute();
        c(r2, t2, z);
    }

    public abstract K O(T t2, long j2);

    public void P(T t2, long j2, boolean z) {
        if (j2 != -1) {
            c(O(t2, j2), t2, z);
        } else {
            d.c("Could not insert row (executeInsert returned -1)");
        }
    }

    public void a() {
        if (this.f85588a.f85617e.length == 1) {
            return;
        }
        throw new DaoException(((Object) this) + " (" + this.f85588a.f85614b + ") does not have a single-column primary key");
    }

    public void b(T t2) {
    }

    public final void c(K k2, T t2, boolean z) {
        b(t2);
        q.a.b.h.a<K, T> aVar = this.f85591d;
        if (aVar == null || k2 == null) {
            return;
        }
        if (z) {
            aVar.put(k2, t2);
        } else {
            aVar.a(k2, t2);
        }
    }

    public abstract void d(SQLiteStatement sQLiteStatement, T t2);

    public abstract void e(q.a.b.g.c cVar, T t2);

    public long f() {
        return this.f85593f.a().a();
    }

    public void g(T t2) {
        a();
        i(s(t2));
    }

    public void h() {
        this.f85589b.b("DELETE FROM '" + this.f85588a.f85614b + Separators.QUOTE);
        q.a.b.h.a<K, T> aVar = this.f85591d;
        if (aVar != null) {
            aVar.clear();
        }
    }

    public void i(K k2) {
        a();
        q.a.b.g.c b2 = this.f85593f.b();
        if (this.f85589b.g()) {
            synchronized (b2) {
                j(k2, b2);
            }
        } else {
            this.f85589b.a();
            try {
                synchronized (b2) {
                    j(k2, b2);
                }
                this.f85589b.e();
            } finally {
                this.f85589b.h();
            }
        }
        q.a.b.h.a<K, T> aVar = this.f85591d;
        if (aVar != null) {
            aVar.remove(k2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(K k2, q.a.b.g.c cVar) {
        if (k2 instanceof Long) {
            cVar.d(1, ((Long) k2).longValue());
        } else {
            if (k2 == 0) {
                throw new DaoException("Cannot delete entity, key is null");
            }
            cVar.b(1, k2.toString());
        }
        cVar.execute();
    }

    public void k(Iterable<T> iterable) {
        l(iterable, null);
    }

    public final void l(Iterable<T> iterable, Iterable<K> iterable2) {
        ArrayList arrayList;
        q.a.b.h.a<K, T> aVar;
        a();
        q.a.b.g.c b2 = this.f85593f.b();
        this.f85589b.a();
        try {
            synchronized (b2) {
                q.a.b.h.a<K, T> aVar2 = this.f85591d;
                if (aVar2 != null) {
                    aVar2.lock();
                    arrayList = new ArrayList();
                } else {
                    arrayList = null;
                }
                if (iterable != null) {
                    try {
                        Iterator<T> iterator2 = iterable.iterator2();
                        while (iterator2.getHasNext()) {
                            K s2 = s(iterator2.next());
                            j(s2, b2);
                            if (arrayList != null) {
                                arrayList.add(s2);
                            }
                        }
                    } catch (Throwable th) {
                        q.a.b.h.a<K, T> aVar3 = this.f85591d;
                        if (aVar3 != null) {
                            aVar3.unlock();
                        }
                        throw th;
                    }
                }
                if (iterable2 != null) {
                    for (K k2 : iterable2) {
                        j(k2, b2);
                        if (arrayList != null) {
                            arrayList.add(k2);
                        }
                    }
                }
                q.a.b.h.a<K, T> aVar4 = this.f85591d;
                if (aVar4 != null) {
                    aVar4.unlock();
                }
            }
            this.f85589b.e();
            if (arrayList != null && (aVar = this.f85591d) != null) {
                aVar.d(arrayList);
            }
        } finally {
            this.f85589b.h();
        }
    }

    public void m() {
        q.a.b.h.a<K, T> aVar = this.f85591d;
        if (aVar != null) {
            aVar.clear();
        }
    }

    public final long n(T t2, q.a.b.g.c cVar, boolean z) {
        long v;
        if (this.f85589b.g()) {
            v = v(t2, cVar);
        } else {
            this.f85589b.a();
            try {
                v = v(t2, cVar);
                this.f85589b.e();
            } finally {
                this.f85589b.h();
            }
        }
        if (z) {
            P(t2, v, true);
        }
        return v;
    }

    public final void o(q.a.b.g.c cVar, Iterable<T> iterable, boolean z) {
        this.f85589b.a();
        try {
            synchronized (cVar) {
                q.a.b.h.a<K, T> aVar = this.f85591d;
                if (aVar != null) {
                    aVar.lock();
                }
                try {
                    if (this.f85590c) {
                        SQLiteStatement sQLiteStatement = (SQLiteStatement) cVar.f();
                        for (T t2 : iterable) {
                            d(sQLiteStatement, t2);
                            if (z) {
                                P(t2, sQLiteStatement.executeInsert(), false);
                            } else {
                                sQLiteStatement.execute();
                            }
                        }
                    } else {
                        for (T t3 : iterable) {
                            e(cVar, t3);
                            if (z) {
                                P(t3, cVar.g(), false);
                            } else {
                                cVar.execute();
                            }
                        }
                    }
                } finally {
                    q.a.b.h.a<K, T> aVar2 = this.f85591d;
                    if (aVar2 != null) {
                        aVar2.unlock();
                    }
                }
            }
            this.f85589b.e();
        } finally {
            this.f85589b.h();
        }
    }

    public String[] p() {
        return this.f85588a.f85616d;
    }

    public q.a.b.g.a q() {
        return this.f85589b;
    }

    public abstract K r(T t2);

    public K s(T t2) {
        K r2 = r(t2);
        if (r2 != null) {
            return r2;
        }
        Objects.requireNonNull(t2, "Entity may not be null");
        throw new DaoException("Entity has no key");
    }

    public f[] t() {
        return this.f85588a.f85615c;
    }

    public String u() {
        return this.f85588a.f85614b;
    }

    public final long v(T t2, q.a.b.g.c cVar) {
        synchronized (cVar) {
            if (!this.f85590c) {
                e(cVar, t2);
                return cVar.g();
            }
            SQLiteStatement sQLiteStatement = (SQLiteStatement) cVar.f();
            d(sQLiteStatement, t2);
            return sQLiteStatement.executeInsert();
        }
    }

    public long w(T t2) {
        return n(t2, this.f85593f.c(), true);
    }

    public void x(Iterable<T> iterable) {
        y(iterable, z());
    }

    public void y(Iterable<T> iterable, boolean z) {
        o(this.f85593f.c(), iterable, z);
    }

    public abstract boolean z();
}
