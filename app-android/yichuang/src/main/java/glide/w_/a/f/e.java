package glide.w_.a.f;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import s.s;
import s.x.a.g;

/* compiled from: RetrofitCollection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {
    public s a;

    /* compiled from: RetrofitCollection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final e a = new e();
    }

    public e() {
        Gson create = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").serializeNulls().create();
        glide.t_.a.f.b("HOST:" + glide.w_.a.f.a_.a());
        s.b bVar = new s.b();
        bVar.g(glide.w_.a.f.b_.b());
        bVar.b(s.y.a.a.f(create));
        bVar.a(g.d());
        bVar.c(glide.w_.a.f.a_.a());
        this.a = bVar.e();
    }

    public static e a() {
        return b.a;
    }

    public <S> S b(Class<S> cls) {
        return (S) this.a.b(cls);
    }
}
