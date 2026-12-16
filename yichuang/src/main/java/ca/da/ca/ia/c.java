package ca.da.ca.ia;

import android.os.Handler;
import android.text.TextUtils;
import ca.da.ca.ja.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CacheHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public c f361a;

    /* renamed from: b, reason: collision with root package name */
    public Handler f362b;

    /* compiled from: CacheHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface d<L> {
        L a();

        L a(L l, L l2, c cVar);

        boolean a(L l);

        boolean a(L l, L l2);

        void b(L l);
    }

    public void a(String str) {
        c cVar = this.f361a;
        if (cVar != null) {
            cVar.a(str);
        }
    }

    public abstract void a(String str, String str2);

    public abstract String b(String str);

    public String b(String str, String str2) {
        return (String) ZeusTransformUtils.preCheckCast(a(str, str2, new b()), String.class, "com.byted.broadcast.lite");
    }

    public String c(String str, String str2) {
        return (String) ZeusTransformUtils.preCheckCast(a(str, str2, new C0012c()), String.class, "com.byted.broadcast.lite");
    }

    public String d(String str, String str2) {
        return (String) ZeusTransformUtils.preCheckCast(a(str, str2, new a()), String.class, "com.byted.broadcast.lite");
    }

    /* compiled from: CacheHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a implements d<String> {
        public a() {
        }

        @Override // ca.da.ca.ia.c.d
        public boolean a(String str) {
            return t.b((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public void b(String str) {
            c.this.a("openudid", (String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public boolean a(String str, String str2) {
            return t.a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(str2, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public String a(String str, String str2, c cVar) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite");
            return cVar == null ? str3 : cVar.d(str3, (String) ZeusTransformUtils.preCheckCast(str2, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public String a() {
            return c.this.b("openudid");
        }
    }

    /* compiled from: CacheHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class b implements d<String> {
        public b() {
        }

        @Override // ca.da.ca.ia.c.d
        public boolean a(String str) {
            return t.b((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public void b(String str) {
            c.this.a("clientudid", (String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public boolean a(String str, String str2) {
            return t.a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(str2, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public String a(String str, String str2, c cVar) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite");
            return cVar == null ? str3 : cVar.b(str3, (String) ZeusTransformUtils.preCheckCast(str2, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public String a() {
            return c.this.b("clientudid");
        }
    }

    /* compiled from: CacheHelper.java */
    /* renamed from: ca.da.ca.ia.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class C0012c implements d<String> {
        public C0012c() {
        }

        @Override // ca.da.ca.ia.c.d
        public boolean a(String str) {
            return !TextUtils.isEmpty((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public void b(String str) {
            c.this.a("device_id", (String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public boolean a(String str, String str2) {
            return t.a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(str2, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public String a(String str, String str2, c cVar) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite");
            return cVar == null ? str3 : cVar.c(str3, (String) ZeusTransformUtils.preCheckCast(str2, String.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.ca.ia.c.d
        public String a() {
            return c.this.b("device_id");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T a(T t, T t2, d<T> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (dVar2 != null) {
            c cVar = this.f361a;
            Object a2 = dVar2.a();
            boolean a3 = dVar2.a(t);
            boolean a4 = dVar2.a(a2);
            if (!a3 && a4) {
                t = a2;
            }
            if (cVar != null) {
                T t3 = (T) dVar2.a(t, t2, cVar);
                if (!dVar2.a(t3, a2)) {
                    dVar2.b(t3);
                }
                return t3;
            }
            boolean z = false;
            if (a3 || a4) {
                t2 = t;
            } else {
                z = true;
            }
            if ((z && dVar2.a(t2)) || (a3 && !dVar2.a(t2, a2))) {
                dVar2.b(t2);
            }
            return t2;
        }
        throw new IllegalArgumentException("agent == null");
    }

    public void a(Handler handler) {
        c cVar = this.f361a;
        if (cVar != null) {
            cVar.a(handler);
        }
        this.f362b = handler;
    }
}
