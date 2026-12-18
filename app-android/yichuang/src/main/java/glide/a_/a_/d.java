package glide.a_.a_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.l;
import g.r;
import g.s;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* compiled from: DiskLruCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class d implements Closeable, Flushable {
    static final Pattern a = Pattern.compile("[a-z0-9_-]{1,120}");
    static final /* synthetic */ boolean m = true;
    final glide.a_.f.a b;
    final File c;

    /* renamed from: d, reason: collision with root package name */
    final int f1398d;

    /* renamed from: e, reason: collision with root package name */
    g.d f1399e;

    /* renamed from: f, reason: collision with root package name */
    final LinkedHashMap<String, b> f1400f;

    /* renamed from: g, reason: collision with root package name */
    int f1401g;
    boolean h;
    boolean i;
    boolean j;
    boolean k;
    boolean l;
    private final File n;
    private final File o;
    private final File p;
    private final int q;
    private long r;
    private long s;
    private long t;
    private final Executor u;
    private final Runnable v;

    public synchronized void a() throws IOException {
        if (!m && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (this.i) {
            return;
        }
        if (this.b.d(this.p)) {
            if (this.b.d(this.n)) {
                this.b.delete(this.p);
            } else {
                this.b.a(this.p, this.n);
            }
        }
        if (this.b.d(this.n)) {
            try {
                f();
                h();
                this.i = true;
                return;
            } catch (IOException e2) {
                glide.a_.g.f.c().a(5, "DiskLruCache " + this.c + " is corrupt: " + e2.getMessage() + ", removing", e2);
                try {
                    delete();
                    this.j = false;
                } catch (Throwable th) {
                    this.j = false;
                    throw th;
                }
            }
        }
        b();
        this.i = true;
    }

    private void f() throws IOException {
        g.e a2 = l.a(this.b.a(this.n));
        try {
            String t = a2.t();
            String t2 = a2.t();
            String t3 = a2.t();
            String t4 = a2.t();
            String t5 = a2.t();
            if (!"libcore.io.DiskLruCache".equals(t) || !"1".equals(t2) || !Integer.toString(this.q).equals(t3) || !Integer.toString(this.f1398d).equals(t4) || !"".equals(t5)) {
                throw new IOException("unexpected journal header: [" + t + ", " + t2 + ", " + t4 + ", " + t5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    a(a2.t());
                    i++;
                } catch (EOFException unused) {
                    this.f1401g = i - this.f1400f.size();
                    if (!a2.g()) {
                        b();
                    } else {
                        this.f1399e = g();
                    }
                    glide.a_.c_.a(a2);
                    return;
                }
            }
        } catch (Throwable th) {
            glide.a_.c_.a(a2);
            throw th;
        }
    }

    private g.d g() throws FileNotFoundException {
        return l.a(new e(this, this.b.c(this.n)) { // from class: glide.a_.a_.d.1
            static final /* synthetic */ boolean a = true;
            final /* synthetic */ d b;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<g.r> r0 = g.r.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    g.r r4 = (g.r) r4
                    r2.b = r3
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: glide.a_.a_.d.AnonymousClass1.<init>(glide.a_.a_.d, g.r):void");
            }

            @Override // glide.a_.a_.e
            public void a(IOException iOException) {
                if (!a && !Thread.holdsLock(this.b)) {
                    throw new AssertionError();
                }
                this.b.h = true;
            }
        });
    }

    private void a(String str) throws IOException {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = indexOf + 1;
        int indexOf2 = str.indexOf(32, i);
        if (indexOf2 == -1) {
            substring = str.substring(i);
            if (indexOf == 6 && str.startsWith("REMOVE")) {
                this.f1400f.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf2);
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.f1400f.get(substring), b.class, "com.byted.broadcast.lite");
        if (bVar == null) {
            bVar = new b(substring);
            this.f1400f.put(substring, bVar);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(" ");
            bVar.f1404e = true;
            bVar.f1405f = null;
            bVar.a(split);
            return;
        }
        if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
            bVar.f1405f = new a(bVar);
            return;
        }
        if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private void h() throws IOException {
        this.b.delete(this.o);
        Iterator<b> it = this.f1400f.values().iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
            int i = 0;
            if (bVar.f1405f == null) {
                while (i < this.f1398d) {
                    this.s += bVar.b[i];
                    i++;
                }
            } else {
                bVar.f1405f = null;
                while (i < this.f1398d) {
                    this.b.delete(bVar.c[i]);
                    this.b.delete(bVar.f1403d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    synchronized void b() throws IOException {
        g.d dVar = this.f1399e;
        if (dVar != null) {
            dVar.close();
        }
        g.d a2 = l.a(this.b.b(this.o));
        try {
            a2.b("libcore.io.DiskLruCache").k(10);
            a2.b("1").k(10);
            a2.n(this.q).k(10);
            a2.n(this.f1398d).k(10);
            a2.k(10);
            Iterator<b> it = this.f1400f.values().iterator();
            while (it.hasNext()) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
                if (bVar.f1405f != null) {
                    a2.b("DIRTY").k(32);
                    a2.b(bVar.a);
                    a2.k(10);
                } else {
                    a2.b("CLEAN").k(32);
                    a2.b(bVar.a);
                    bVar.a(a2);
                    a2.k(10);
                }
            }
            a2.close();
            if (this.b.d(this.n)) {
                this.b.a(this.n, this.p);
            }
            this.b.a(this.o, this.n);
            this.b.delete(this.p);
            this.f1399e = g();
            this.h = false;
            this.l = false;
        } catch (Throwable th) {
            a2.close();
            throw th;
        }
    }

    synchronized a a(String str, long j) throws IOException {
        a();
        i();
        b(str);
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.f1400f.get(str), b.class, "com.byted.broadcast.lite");
        if (j != -1 && (bVar == null || bVar.f1406g != j)) {
            return null;
        }
        if (bVar != null && bVar.f1405f != null) {
            return null;
        }
        if (!this.k && !this.l) {
            this.f1399e.b("DIRTY").k(32).b(str).k(10);
            this.f1399e.flush();
            if (this.h) {
                return null;
            }
            if (bVar == null) {
                bVar = new b(str);
                this.f1400f.put(str, bVar);
            }
            a aVar = new a(bVar);
            bVar.f1405f = aVar;
            return aVar;
        }
        this.u.execute(this.v);
        return null;
    }

    synchronized void a(a aVar, boolean z) throws IOException {
        b bVar = aVar.a;
        if (bVar.f1405f != aVar) {
            throw new IllegalStateException();
        }
        if (z && !bVar.f1404e) {
            for (int i = 0; i < this.f1398d; i++) {
                if (!aVar.b[i]) {
                    aVar.c();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!this.b.d(bVar.f1403d[i])) {
                    aVar.c();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.f1398d; i2++) {
            File file = bVar.f1403d[i2];
            if (z) {
                if (this.b.d(file)) {
                    File file2 = bVar.c[i2];
                    this.b.a(file, file2);
                    long j = bVar.b[i2];
                    long e2 = this.b.e(file2);
                    bVar.b[i2] = e2;
                    this.s = (this.s - j) + e2;
                }
            } else {
                this.b.delete(file);
            }
        }
        this.f1401g++;
        bVar.f1405f = null;
        if (bVar.f1404e | z) {
            bVar.f1404e = true;
            this.f1399e.b("CLEAN").k(32);
            this.f1399e.b(bVar.a);
            bVar.a(this.f1399e);
            this.f1399e.k(10);
            if (z) {
                long j2 = this.t;
                this.t = 1 + j2;
                bVar.f1406g = j2;
            }
        } else {
            this.f1400f.remove(bVar.a);
            this.f1399e.b("REMOVE").k(32);
            this.f1399e.b(bVar.a);
            this.f1399e.k(10);
        }
        this.f1399e.flush();
        if (this.s > this.r || c()) {
            this.u.execute(this.v);
        }
    }

    boolean c() {
        int i = this.f1401g;
        return i >= 2000 && i >= this.f1400f.size();
    }

    boolean a(b bVar) throws IOException {
        if (bVar.f1405f != null) {
            bVar.f1405f.a();
        }
        for (int i = 0; i < this.f1398d; i++) {
            this.b.delete(bVar.c[i]);
            this.s -= bVar.b[i];
            bVar.b[i] = 0;
        }
        this.f1401g++;
        this.f1399e.b("REMOVE").k(32).b(bVar.a).k(10);
        this.f1400f.remove(bVar.a);
        if (c()) {
            this.u.execute(this.v);
        }
        return true;
    }

    public synchronized boolean d() {
        return this.j;
    }

    private synchronized void i() {
        if (d()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.i) {
            i();
            e();
            this.f1399e.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.i && !this.j) {
            for (b bVar : (b[]) this.f1400f.values().toArray(new b[this.f1400f.size()])) {
                if (bVar.f1405f != null) {
                    bVar.f1405f.c();
                }
            }
            e();
            this.f1399e.close();
            this.f1399e = null;
            this.j = true;
            return;
        }
        this.j = true;
    }

    void e() throws IOException {
        while (this.s > this.r) {
            a((b) ZeusTransformUtils.preCheckCast(this.f1400f.values().iterator().next(), b.class, "com.byted.broadcast.lite"));
        }
        this.k = false;
    }

    public void delete() throws IOException {
        close();
        this.b.f(this.c);
    }

    private void b(String str) {
        if (a.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class c implements Closeable {
        final /* synthetic */ d a;
        private final String b;
        private final long c;

        /* renamed from: d, reason: collision with root package name */
        private final s[] f1407d;

        @Nullable
        public a a() throws IOException {
            return this.a.a(this.b, this.c);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (s sVar : this.f1407d) {
                glide.a_.c_.a(sVar);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class a {
        final b a;
        final boolean[] b;

        /* renamed from: d, reason: collision with root package name */
        private boolean f1402d;

        a(b bVar) {
            this.a = bVar;
            this.b = bVar.f1404e ? null : new boolean[d.this.f1398d];
        }

        void a() {
            if (this.a.f1405f == this) {
                for (int i = 0; i < d.this.f1398d; i++) {
                    try {
                        d.this.b.delete(this.a.f1403d[i]);
                    } catch (IOException unused) {
                    }
                }
                this.a.f1405f = null;
            }
        }

        public r a(int i) {
            synchronized (d.this) {
                if (this.f1402d) {
                    throw new IllegalStateException();
                }
                if (this.a.f1405f != this) {
                    return l.a();
                }
                if (!this.a.f1404e) {
                    this.b[i] = true;
                }
                try {
                    return new e(this, d.this.b.b(this.a.f1403d[i])) { // from class: glide.a_.a_.d.a_.1
                        final /* synthetic */ a a;

                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            /*
                                r2 = this;
                                java.lang.Class<g.r> r0 = g.r.class
                                java.lang.String r1 = "com.byted.broadcast.lite"
                                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                                g.r r4 = (g.r) r4
                                r2.a = r3
                                r2.<init>(r4)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: glide.a_.a_.d.a_.AnonymousClass1.<init>(glide.a_.a_.d$a, g.r):void");
                        }

                        @Override // glide.a_.a_.e
                        public void a(IOException iOException) {
                            synchronized (d.this) {
                                this.a.a();
                            }
                        }
                    };
                } catch (FileNotFoundException unused) {
                    return l.a();
                }
            }
        }

        public void b() throws IOException {
            synchronized (d.this) {
                if (this.f1402d) {
                    throw new IllegalStateException();
                }
                if (this.a.f1405f == this) {
                    d.this.a(this, true);
                }
                this.f1402d = true;
            }
        }

        public void c() throws IOException {
            synchronized (d.this) {
                if (this.f1402d) {
                    throw new IllegalStateException();
                }
                if (this.a.f1405f == this) {
                    d.this.a(this, false);
                }
                this.f1402d = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class b {
        final String a;
        final long[] b;
        final File[] c;

        /* renamed from: d, reason: collision with root package name */
        final File[] f1403d;

        /* renamed from: e, reason: collision with root package name */
        boolean f1404e;

        /* renamed from: f, reason: collision with root package name */
        a f1405f;

        /* renamed from: g, reason: collision with root package name */
        long f1406g;

        b(String str) {
            this.a = str;
            this.b = new long[d.this.f1398d];
            this.c = new File[d.this.f1398d];
            this.f1403d = new File[d.this.f1398d];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < d.this.f1398d; i++) {
                sb.append(i);
                this.c[i] = new File(d.this.c, sb.toString());
                sb.append(".tmp");
                this.f1403d[i] = new File(d.this.c, sb.toString());
                sb.setLength(length);
            }
        }

        void a(String[] strArr) throws IOException {
            if (strArr.length != d.this.f1398d) {
                throw b(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw b(strArr);
                }
            }
        }

        void a(g.d dVar) throws IOException {
            g.d dVar2 = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
            for (long j : this.b) {
                dVar2.k(32).n(j);
            }
        }

        private IOException b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }
    }
}
