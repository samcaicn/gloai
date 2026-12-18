package glide.w_.a.f.h_;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import o.e0;
import o.j0;
import s.s;

/* compiled from: DownloadUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class j {
    public static volatile j d;
    public s a;
    public g b;
    public File c;

    /* compiled from: DownloadUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements k {
        public a() {
        }

        @Override // glide.w_.a.f.h_.k
        public void onProgress(int i) {
            if (j.this.b != null) {
                j.this.b.onProgress(i);
            }
        }
    }

    /* compiled from: DownloadUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements k.a.s.d<InputStream> {
        public b() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(InputStream inputStream) {
            j jVar = j.this;
            jVar.h(inputStream, jVar.c);
        }
    }

    /* compiled from: DownloadUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements k.a.s.e<j0, InputStream> {
        public c(j jVar) {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InputStream apply(j0 j0Var) {
            return j0Var.c();
        }
    }

    /* compiled from: DownloadUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements k.a.s.e<k.a.g<Throwable>, k.a.j<?>> {

        /* compiled from: DownloadUtils.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements k.a.s.e<Throwable, k.a.j<?>> {
            public a(d dVar) {
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public k.a.j<?> apply(Throwable th) {
                return k.a.g.k(new Throwable("retryWhen终止啦"));
            }
        }

        public d(j jVar) {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public k.a.j<?> apply(k.a.g<Throwable> gVar) {
            return gVar.n(new a(this));
        }
    }

    public j() {
        f fVar = new f(new a());
        e0.b bVar = new e0.b();
        bVar.a(fVar);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bVar.e(10000, timeUnit);
        long j = 20000;
        bVar.l(j, timeUnit);
        bVar.n(j, timeUnit);
        bVar.m(true);
        e0 c2 = bVar.c();
        s.b bVar2 = new s.b();
        bVar2.g(c2);
        bVar2.a(s.x.a.g.d());
        bVar2.c(glide.w_.a.f.a_.a());
        this.a = bVar2.e();
    }

    public static j e() {
        if (d == null) {
            synchronized (j.class) {
                if (d == null) {
                    d = new j();
                }
            }
        }
        return d;
    }

    public void d(String str, k.a.l lVar) {
        ((i) this.a.b(i.class)).a(str).E(k.a.w.a.b()).I(k.a.w.a.b()).y(new d(this)).t(new c(this)).u(k.a.w.a.a()).i(new b()).u(k.a.p.b.a.a()).a(lVar);
    }

    public void f(File file) {
        this.c = file;
    }

    public void g(g gVar) {
        this.b = gVar;
    }

    public final void h(InputStream inputStream, File file) {
        if (file.exists()) {
            file.delete();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    inputStream.close();
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e) {
            g gVar = this.b;
            if (gVar != null) {
                gVar.onFail(e.toString());
            }
        }
    }
}
