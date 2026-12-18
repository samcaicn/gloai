package glide.w_.a.f.h_;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import o.a0;
import o.e0;
import o.g0;
import o.i0;

/* compiled from: ResumeDownloadUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class m {
    public static volatile m d;
    public final e0 a;
    public File b;
    public o.j c;

    /* compiled from: ResumeDownloadUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements a0 {
        public a() {
        }

        public i0 a(a0.a aVar) {
            if (m.this.l()) {
                throw new IOException("Network request blocked due to system proxy settings");
            }
            return aVar.c(aVar.S());
        }
    }

    /* compiled from: ResumeDownloadUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements k.a.i<e> {
        public e a;

        public b(e eVar) {
            this.a = eVar;
        }

        public void a(k.a.h<e> hVar) {
            FileOutputStream fileOutputStream;
            String d = this.a.d();
            long b = this.a.b();
            long c = this.a.c();
            hVar.onNext(this.a);
            g0.a aVar = new g0.a();
            aVar.a("RANGE", "bytes=" + b + "-" + c);
            aVar.k(d);
            g0 b2 = aVar.b();
            m mVar = m.this;
            mVar.c = mVar.a.b(b2);
            InputStream inputStream = null;
            try {
                InputStream c2 = m.this.c.execute().a().c();
                try {
                    fileOutputStream = new FileOutputStream(m.this.b, true);
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int read = c2.read(bArr);
                            if (read == -1) {
                                fileOutputStream.flush();
                                hVar.onComplete();
                                m.g(c2, fileOutputStream);
                                return;
                            } else {
                                fileOutputStream.write(bArr, 0, read);
                                b += read;
                                this.a.f(b);
                                hVar.onNext(this.a);
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        inputStream = c2;
                        try {
                            hVar.onError(e);
                            m.g(inputStream, fileOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            m.g(inputStream, fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = c2;
                        m.g(inputStream, fileOutputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } catch (Exception e3) {
                e = e3;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        }
    }

    public m() {
        e0.b bVar = new e0.b();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bVar.e(30000, timeUnit);
        long j = 60000;
        bVar.l(j, timeUnit);
        bVar.n(j, timeUnit);
        bVar.a(new a());
        bVar.m(true);
        bVar.k(Proxy.NO_PROXY);
        this.a = bVar.c();
    }

    public static void g(Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static m j() {
        if (d == null) {
            synchronized (m.class) {
                if (d == null) {
                    d = new m();
                }
            }
        }
        return d;
    }

    public static /* synthetic */ e m(m mVar, e eVar) {
        mVar.k(eVar);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ k.a.j o(String str) {
        return k.a.g.s(h(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ k.a.j q(e eVar) {
        return k.a.g.g(new b(eVar));
    }

    public void f() {
        o.j jVar = this.c;
        if (jVar != null) {
            jVar.cancel();
        }
    }

    public e h(String str) {
        e eVar = new e(str);
        eVar.g(i(str));
        eVar.e(this.b.getAbsolutePath());
        return eVar;
    }

    public final long i(String str) {
        g0.a aVar = new g0.a();
        aVar.k(str);
        try {
            i0 execute = this.a.b(aVar.b()).execute();
            if (execute != null && execute.O()) {
                long L = execute.a().L();
                execute.close();
                if (L == 0) {
                    return -1L;
                }
                return L;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return -1L;
    }

    public final e k(e eVar) {
        eVar.a();
        eVar.c();
        eVar.f(this.b.exists() ? this.b.length() : 0L);
        eVar.e(this.b.getName());
        return eVar;
    }

    public final boolean l() {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("https.proxyHost");
        if (property != null || property2 != null) {
            return true;
        }
        try {
            Properties properties = System.getProperties();
            if (!properties.containsKey("http.proxyHost")) {
                if (!properties.containsKey("https.proxyHost")) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void r(String str, l lVar) {
        glide.w_.a.m.a.c("resumeDownload");
        k.a.g.s(str).n(new k.a.s.e() { // from class: glide.w_.a.f.h_.a
            public final Object apply(Object obj) {
                return m.this.o((String) obj);
            }
        }).t(new k.a.s.e() { // from class: glide.w_.a.f.h_.c
            public final Object apply(Object obj) {
                e eVar = (e) obj;
                m.m(m.this, eVar);
                return eVar;
            }
        }).n(new k.a.s.e() { // from class: glide.w_.a.f.h_.b
            public final Object apply(Object obj) {
                return m.this.q((e) obj);
            }
        }).u(k.a.p.b.a.a()).E(k.a.w.a.b()).a(lVar);
    }

    public void s(File file) {
        this.b = file;
    }
}
