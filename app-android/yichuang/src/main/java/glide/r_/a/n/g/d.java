package glide.r_.a.n.g;

import com.six.common.app.CommonApp;

/* compiled from: DbManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    public static volatile d c;
    public final glide.r_.a.n.f.a a;
    public final c b;

    public d() {
        glide.r_.a.n.f.a aVar = new glide.r_.a.n.f.a(new l(CommonApp.e(), "template.db", null).getWritableDatabase());
        this.a = aVar;
        this.b = new c(aVar.d());
    }

    public static d b() {
        if (c == null) {
            synchronized (d.class) {
                if (c == null) {
                    c = new d();
                }
            }
        }
        return c;
    }

    public glide.r_.a.n.f.b a() {
        return this.b.a();
    }
}
