package e.b.a.l;

import android.os.Handler;
import android.text.TextUtils;
import e.b.a.m.t;

/* compiled from: CacheHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class c {
    public c a;
    public Handler b;

    /* compiled from: CacheHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface d<L> {
        L a();

        boolean a(L l);

        boolean a(L l, L l2);

        L b(L l, L l2, c cVar);

        void c(L l);
    }

    public final <T> T a(T t, T t2, d<T> dVar) {
        if (dVar != null) {
            c cVar = this.a;
            T a2 = dVar.a();
            boolean a3 = dVar.a(t);
            boolean a4 = dVar.a(a2);
            if (!a3 && a4) {
                t = a2;
            }
            if (cVar != null) {
                T b2 = dVar.b(t, t2, cVar);
                if (!dVar.a(b2, a2)) {
                    dVar.c(b2);
                }
                return b2;
            }
            boolean z = false;
            if (a3 || a4) {
                t2 = t;
            } else {
                z = true;
            }
            if ((z && dVar.a(t2)) || (a3 && !dVar.a(t2, a2))) {
                dVar.c(t2);
            }
            return t2;
        }
        throw new IllegalArgumentException("agent == null");
    }

    public void b(Handler handler) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.b(handler);
        }
        this.b = handler;
    }

    public void c(String str) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.c(str);
        }
    }

    public abstract void d(String str, String str2);

    public abstract String e(String str);

    public String f(String str, String str2) {
        return (String) a(str, str2, new b());
    }

    public String g(String str, String str2) {
        return (String) a(str, str2, new C0009c());
    }

    public String h(String str, String str2) {
        return (String) a(str, str2, new a());
    }

    /* compiled from: CacheHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements d<String> {
        public a() {
        }

        @Override // e.b.a.l.c.d
        public boolean a(String str) {
            return t.h(str);
        }

        @Override // e.b.a.l.c.d
        public String b(String str, String str2, c cVar) {
            String str3 = str;
            return cVar == null ? str3 : cVar.h(str3, str2);
        }

        @Override // e.b.a.l.c.d
        public void c(String str) {
            c.this.d("openudid", str);
        }

        @Override // e.b.a.l.c.d
        public boolean a(String str, String str2) {
            return t.g(str, str2);
        }

        @Override // e.b.a.l.c.d
        public String a() {
            return c.this.e("openudid");
        }
    }

    /* compiled from: CacheHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements d<String> {
        public b() {
        }

        @Override // e.b.a.l.c.d
        public boolean a(String str) {
            return t.h(str);
        }

        @Override // e.b.a.l.c.d
        public String b(String str, String str2, c cVar) {
            String str3 = str;
            return cVar == null ? str3 : cVar.f(str3, str2);
        }

        @Override // e.b.a.l.c.d
        public void c(String str) {
            c.this.d("clientudid", str);
        }

        @Override // e.b.a.l.c.d
        public boolean a(String str, String str2) {
            return t.g(str, str2);
        }

        @Override // e.b.a.l.c.d
        public String a() {
            return c.this.e("clientudid");
        }
    }

    /* compiled from: CacheHelper.java */
    /* renamed from: e.b.a.l.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0009c implements d<String> {
        public C0009c() {
        }

        @Override // e.b.a.l.c.d
        public boolean a(String str) {
            return !TextUtils.isEmpty(str);
        }

        @Override // e.b.a.l.c.d
        public String b(String str, String str2, c cVar) {
            String str3 = str;
            return cVar == null ? str3 : cVar.g(str3, str2);
        }

        @Override // e.b.a.l.c.d
        public void c(String str) {
            c.this.d("device_id", str);
        }

        @Override // e.b.a.l.c.d
        public boolean a(String str, String str2) {
            return t.g(str, str2);
        }

        @Override // e.b.a.l.c.d
        public String a() {
            return c.this.e("device_id");
        }
    }
}
