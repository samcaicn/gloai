package f.r.a.h;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import f.t.a.f;
import s.s;
import s.x.a.g;

/* compiled from: LiveBoxRetrofitCollection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public s a;

    /* compiled from: LiveBoxRetrofitCollection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a();
    }

    public static a a() {
        return b.a;
    }

    public <S> S b(Class<S> cls) {
        return (S) this.a.b(cls);
    }

    public a() {
        Gson create = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").serializeNulls().create();
        f.b("HOST:" + f.w.a.f.a.b());
        s.b bVar = new s.b();
        bVar.g(f.w.a.f.b.b());
        bVar.b(s.y.a.a.f(create));
        bVar.a(g.d());
        bVar.c(f.w.a.f.a.b());
        this.a = bVar.e();
    }
}
