package glide.d_.b.i;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import glide.d_.b.i.a.a;
import glide.d_.b.n;
import glide.d_.b.u.p;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    public static volatile b f905c;
    public glide.d_.b.i.c.b a;
    public SQLiteDatabase b;

    public static b a() {
        if (f905c == null) {
            synchronized (b.class) {
                if (f905c == null) {
                    f905c = new b();
                }
            }
        }
        return f905c;
    }

    public synchronized void b(Context context) {
        try {
            this.b = new d(context).getWritableDatabase();
        } catch (Throwable th) {
            p.h(th);
        }
        this.a = new glide.d_.b.i.c.b();
    }

    public synchronized void c(a aVar) {
        e();
        glide.d_.b.i.c.b bVar = this.a;
        if (bVar != null) {
            bVar.f(this.b, aVar);
        }
    }

    public synchronized boolean d(String str) {
        e();
        glide.d_.b.i.c.b bVar = this.a;
        if (bVar == null) {
            return false;
        }
        return bVar.g(this.b, str);
    }

    public final void e() {
        if (this.a == null) {
            b(n.x());
        }
    }
}
