package f.r.a.h;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import f.t.a.f;
import s.s;
import s.x.a.g;

/* compiled from: LiveBoxRetrofitCollectionUp.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public s a;

    /* compiled from: LiveBoxRetrofitCollectionUp.java */
    /* renamed from: f.r.a.h.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0183b {
        public static final b a = new b();
    }

    public static b a() {
        return C0183b.a;
    }

    public <S> S b(Class<S> cls) {
        return (S) this.a.b(cls);
    }

    public b() {
        Gson create = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").serializeNulls().create();
        f.b("HOST:" + f.w.a.f.a.b());
        s.b bVar = new s.b();
        bVar.g(f.w.a.f.c.b());
        bVar.b(s.y.a.a.f(create));
        bVar.a(g.d());
        bVar.c(f.w.a.f.a.b());
        this.a = bVar.e();
    }
}
