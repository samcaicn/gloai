package f.g.a.j.k.y;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import f.g.a.p.k.a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: SafeKeyGenerator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j {
    public final f.g.a.p.f<f.g.a.j.c, String> a = new f.g.a.p.f<>(1000);
    public final Pools.Pool<b> b = f.g.a.p.k.a.d(10, new a(this));

    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements a.d<b> {
        public a(j jVar) {
        }

        @Override // f.g.a.p.k.a.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class b implements a.f {
        public final MessageDigest a;
        public final f.g.a.p.k.c b = f.g.a.p.k.c.a();

        public b(MessageDigest messageDigest) {
            this.a = messageDigest;
        }

        @Override // f.g.a.p.k.a.f
        @NonNull
        public f.g.a.p.k.c b() {
            return this.b;
        }
    }

    public final String a(f.g.a.j.c cVar) {
        Object acquire = this.b.acquire();
        f.g.a.p.i.d(acquire);
        b bVar = (b) acquire;
        try {
            cVar.a(bVar.a);
            return f.g.a.p.j.t(bVar.a.digest());
        } finally {
            this.b.release(bVar);
        }
    }

    public String b(f.g.a.j.c cVar) {
        String g;
        synchronized (this.a) {
            g = this.a.g(cVar);
        }
        if (g == null) {
            g = a(cVar);
        }
        synchronized (this.a) {
            this.a.k(cVar, g);
        }
        return g;
    }
}
