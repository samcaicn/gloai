package o.l0.g;

import io.netty.handler.codec.http.multipart.DiskFileUpload;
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
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import p.k;
import p.q;
import p.r;

/* compiled from: DiskLruCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class d implements Closeable, Flushable {
    public static final Pattern u = Pattern.compile("[a-z0-9_-]{1,120}");
    public final o.l0.l.a a;
    public final File b;
    public final File c;
    public final File d;
    public final File e;

    /* renamed from: f, reason: collision with root package name */
    public final int f303f;

    /* renamed from: g, reason: collision with root package name */
    public long f304g;

    /* renamed from: h, reason: collision with root package name */
    public final int f305h;

    /* renamed from: j, reason: collision with root package name */
    public p.d f307j;

    /* renamed from: l, reason: collision with root package name */
    public int f309l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f310m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f311n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f312o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f313p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f314q;

    /* renamed from: s, reason: collision with root package name */
    public final Executor f316s;

    /* renamed from: i, reason: collision with root package name */
    public long f306i = 0;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashMap<String, C0036d> f308k = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: r, reason: collision with root package name */
    public long f315r = 0;

    /* renamed from: t, reason: collision with root package name */
    public final Runnable f317t = new a();

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (d.this) {
                d dVar = d.this;
                if ((!dVar.f311n) || dVar.f312o) {
                    return;
                }
                try {
                    dVar.Y();
                } catch (IOException unused) {
                    d.this.f313p = true;
                }
                try {
                    if (d.this.Q()) {
                        d.this.V();
                        d.this.f309l = 0;
                    }
                } catch (IOException unused2) {
                    d dVar2 = d.this;
                    dVar2.f314q = true;
                    dVar2.f307j = k.c(k.b());
                }
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b extends o.l0.g.e {
        public b(q qVar) {
            super(qVar);
        }

        @Override // o.l0.g.e
        public void a(IOException iOException) {
            d.this.f310m = true;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class c {
        public final C0036d a;
        public final boolean[] b;
        public boolean c;

        /* compiled from: DiskLruCache.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class a extends o.l0.g.e {
            public a(q qVar) {
                super(qVar);
            }

            @Override // o.l0.g.e
            public void a(IOException iOException) {
                synchronized (d.this) {
                    c.this.c();
                }
            }
        }

        public c(C0036d c0036d) {
            this.a = c0036d;
            this.b = c0036d.e ? null : new boolean[d.this.f305h];
        }

        public void a() {
            synchronized (d.this) {
                if (!this.c) {
                    if (this.a.f318f == this) {
                        d.this.d(this, false);
                    }
                    this.c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        public void b() {
            synchronized (d.this) {
                if (!this.c) {
                    if (this.a.f318f == this) {
                        d.this.d(this, true);
                    }
                    this.c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        public void c() {
            if (this.a.f318f != this) {
                return;
            }
            int i2 = 0;
            while (true) {
                d dVar = d.this;
                if (i2 < dVar.f305h) {
                    try {
                        dVar.a.f(this.a.d[i2]);
                    } catch (IOException unused) {
                    }
                    i2++;
                } else {
                    this.a.f318f = null;
                    return;
                }
            }
        }

        public q d(int i2) {
            synchronized (d.this) {
                if (!this.c) {
                    C0036d c0036d = this.a;
                    if (c0036d.f318f != this) {
                        return k.b();
                    }
                    if (!c0036d.e) {
                        this.b[i2] = true;
                    }
                    try {
                        return new a(d.this.a.b(c0036d.d[i2]));
                    } catch (FileNotFoundException unused) {
                        return k.b();
                    }
                }
                throw new IllegalStateException();
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: o.l0.g.d$d, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class C0036d {
        public final String a;
        public final long[] b;
        public final File[] c;
        public final File[] d;
        public boolean e;

        /* renamed from: f, reason: collision with root package name */
        public c f318f;

        /* renamed from: g, reason: collision with root package name */
        public long f319g;

        public C0036d(String str) {
            this.a = str;
            int i2 = d.this.f305h;
            this.b = new long[i2];
            this.c = new File[i2];
            this.d = new File[i2];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i3 = 0; i3 < d.this.f305h; i3++) {
                sb.append(i3);
                this.c[i3] = new File(d.this.b, sb.toString());
                sb.append(DiskFileUpload.postfix);
                this.d[i3] = new File(d.this.b, sb.toString());
                sb.setLength(length);
            }
        }

        public final IOException a(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public void b(String[] strArr) {
            if (strArr.length == d.this.f305h) {
                for (int i2 = 0; i2 < strArr.length; i2++) {
                    try {
                        this.b[i2] = Long.parseLong(strArr[i2]);
                    } catch (NumberFormatException unused) {
                        a(strArr);
                        throw null;
                    }
                }
                return;
            }
            a(strArr);
            throw null;
        }

        public e c() {
            if (Thread.holdsLock(d.this)) {
                r[] rVarArr = new r[d.this.f305h];
                long[] jArr = (long[]) this.b.clone();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    try {
                        d dVar = d.this;
                        if (i3 < dVar.f305h) {
                            rVarArr[i3] = dVar.a.a(this.c[i3]);
                            i3++;
                        } else {
                            return new e(this.a, this.f319g, rVarArr, jArr);
                        }
                    } catch (FileNotFoundException unused) {
                        while (true) {
                            d dVar2 = d.this;
                            if (i2 < dVar2.f305h && rVarArr[i2] != null) {
                                o.l0.e.f(rVarArr[i2]);
                                i2++;
                            } else {
                                try {
                                    dVar2.X(this);
                                    return null;
                                } catch (IOException unused2) {
                                    return null;
                                }
                            }
                        }
                    }
                }
            } else {
                throw new AssertionError();
            }
        }

        public void d(p.d dVar) {
            for (long j2 : this.b) {
                dVar.writeByte(32).G(j2);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class e implements Closeable {
        public final String a;
        public final long b;
        public final r[] c;

        public e(String str, long j2, r[] rVarArr, long[] jArr) {
            this.a = str;
            this.b = j2;
            this.c = rVarArr;
        }

        @Nullable
        public c a() {
            return d.this.N(this.a, this.b);
        }

        public r c(int i2) {
            return this.c[i2];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (r rVar : this.c) {
                o.l0.e.f(rVar);
            }
        }
    }

    public d(o.l0.l.a aVar, File file, int i2, int i3, long j2, Executor executor) {
        this.a = aVar;
        this.b = file;
        this.f303f = i2;
        this.c = new File(file, "journal");
        this.d = new File(file, "journal.tmp");
        this.e = new File(file, "journal.bkp");
        this.f305h = i3;
        this.f304g = j2;
        this.f316s = executor;
    }

    public static d K(o.l0.l.a aVar, File file, int i2, int i3, long j2) {
        if (j2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i3 > 0) {
            return new d(aVar, file, i2, i3, j2, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), o.l0.e.H("OkHttp DiskLruCache", true)));
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    public static /* synthetic */ void a(Throwable th, AutoCloseable autoCloseable) {
        if (th == null) {
            autoCloseable.close();
            return;
        }
        try {
            autoCloseable.close();
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    public void L() {
        close();
        this.a.c(this.b);
    }

    @Nullable
    public c M(String str) {
        return N(str, -1L);
    }

    public synchronized c N(String str, long j2) {
        P();
        c();
        Z(str);
        C0036d c0036d = this.f308k.get(str);
        if (j2 != -1 && (c0036d == null || c0036d.f319g != j2)) {
            return null;
        }
        if (c0036d != null && c0036d.f318f != null) {
            return null;
        }
        if (!this.f313p && !this.f314q) {
            this.f307j.r("DIRTY").writeByte(32).r(str).writeByte(10);
            this.f307j.flush();
            if (this.f310m) {
                return null;
            }
            if (c0036d == null) {
                c0036d = new C0036d(str);
                this.f308k.put(str, c0036d);
            }
            c cVar = new c(c0036d);
            c0036d.f318f = cVar;
            return cVar;
        }
        this.f316s.execute(this.f317t);
        return null;
    }

    public synchronized e O(String str) {
        P();
        c();
        Z(str);
        C0036d c0036d = this.f308k.get(str);
        if (c0036d != null && c0036d.e) {
            e c2 = c0036d.c();
            if (c2 == null) {
                return null;
            }
            this.f309l++;
            this.f307j.r("READ").writeByte(32).r(str).writeByte(10);
            if (Q()) {
                this.f316s.execute(this.f317t);
            }
            return c2;
        }
        return null;
    }

    public synchronized void P() {
        if (this.f311n) {
            return;
        }
        if (this.a.d(this.e)) {
            if (this.a.d(this.c)) {
                this.a.f(this.e);
            } else {
                this.a.e(this.e, this.c);
            }
        }
        if (this.a.d(this.c)) {
            try {
                T();
                S();
                this.f311n = true;
                return;
            } catch (IOException e2) {
                o.l0.m.f.l().t(5, "DiskLruCache " + this.b + " is corrupt: " + e2.getMessage() + ", removing", e2);
                try {
                    L();
                    this.f312o = false;
                } catch (Throwable th) {
                    this.f312o = false;
                    throw th;
                }
            }
        }
        V();
        this.f311n = true;
    }

    public boolean Q() {
        int i2 = this.f309l;
        return i2 >= 2000 && i2 >= this.f308k.size();
    }

    public final p.d R() {
        return k.c(new b(this.a.g(this.c)));
    }

    public final void S() {
        this.a.f(this.d);
        Iterator<C0036d> it = this.f308k.values().iterator();
        while (it.hasNext()) {
            C0036d next = it.next();
            int i2 = 0;
            if (next.f318f == null) {
                while (i2 < this.f305h) {
                    this.f306i += next.b[i2];
                    i2++;
                }
            } else {
                next.f318f = null;
                while (i2 < this.f305h) {
                    this.a.f(next.c[i2]);
                    this.a.f(next.d[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }

    public final void T() {
        p.e d = k.d(this.a.a(this.c));
        try {
            String y = d.y();
            String y2 = d.y();
            String y3 = d.y();
            String y4 = d.y();
            String y5 = d.y();
            if (!"libcore.io.DiskLruCache".equals(y) || !"1".equals(y2) || !Integer.toString(this.f303f).equals(y3) || !Integer.toString(this.f305h).equals(y4) || !"".equals(y5)) {
                throw new IOException("unexpected journal header: [" + y + ", " + y2 + ", " + y4 + ", " + y5 + "]");
            }
            int i2 = 0;
            while (true) {
                try {
                    U(d.y());
                    i2++;
                } catch (EOFException unused) {
                    this.f309l = i2 - this.f308k.size();
                    if (!d.m()) {
                        V();
                    } else {
                        this.f307j = R();
                    }
                    if (d != null) {
                        a(null, d);
                        return;
                    }
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (d != null) {
                    a(th, d);
                }
                throw th2;
            }
        }
    }

    public final void U(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i2 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i2);
            if (indexOf2 == -1) {
                substring = str.substring(i2);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f308k.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i2, indexOf2);
            }
            C0036d c0036d = this.f308k.get(substring);
            if (c0036d == null) {
                c0036d = new C0036d(substring);
                this.f308k.put(substring, c0036d);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                c0036d.e = true;
                c0036d.f318f = null;
                c0036d.b(split);
                return;
            }
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                c0036d.f318f = new c(c0036d);
                return;
            }
            if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public synchronized void V() {
        p.d dVar = this.f307j;
        if (dVar != null) {
            dVar.close();
        }
        p.d c2 = k.c(this.a.b(this.d));
        try {
            c2.r("libcore.io.DiskLruCache").writeByte(10);
            c2.r("1").writeByte(10);
            c2.G(this.f303f).writeByte(10);
            c2.G(this.f305h).writeByte(10);
            c2.writeByte(10);
            for (C0036d c0036d : this.f308k.values()) {
                if (c0036d.f318f != null) {
                    c2.r("DIRTY").writeByte(32);
                    c2.r(c0036d.a);
                    c2.writeByte(10);
                } else {
                    c2.r("CLEAN").writeByte(32);
                    c2.r(c0036d.a);
                    c0036d.d(c2);
                    c2.writeByte(10);
                }
            }
            if (c2 != null) {
                a(null, c2);
            }
            if (this.a.d(this.c)) {
                this.a.e(this.c, this.e);
            }
            this.a.e(this.d, this.c);
            this.a.f(this.e);
            this.f307j = R();
            this.f310m = false;
            this.f314q = false;
        } finally {
        }
    }

    public synchronized boolean W(String str) {
        P();
        c();
        Z(str);
        C0036d c0036d = this.f308k.get(str);
        if (c0036d == null) {
            return false;
        }
        boolean X = X(c0036d);
        if (X && this.f306i <= this.f304g) {
            this.f313p = false;
        }
        return X;
    }

    public boolean X(C0036d c0036d) {
        c cVar = c0036d.f318f;
        if (cVar != null) {
            cVar.c();
        }
        for (int i2 = 0; i2 < this.f305h; i2++) {
            this.a.f(c0036d.c[i2]);
            long j2 = this.f306i;
            long[] jArr = c0036d.b;
            this.f306i = j2 - jArr[i2];
            jArr[i2] = 0;
        }
        this.f309l++;
        this.f307j.r("REMOVE").writeByte(32).r(c0036d.a).writeByte(10);
        this.f308k.remove(c0036d.a);
        if (Q()) {
            this.f316s.execute(this.f317t);
        }
        return true;
    }

    public void Y() {
        while (this.f306i > this.f304g) {
            X(this.f308k.values().iterator().next());
        }
        this.f313p = false;
    }

    public final void Z(String str) {
        if (u.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public final synchronized void c() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f311n && !this.f312o) {
            for (C0036d c0036d : (C0036d[]) this.f308k.values().toArray(new C0036d[this.f308k.size()])) {
                c cVar = c0036d.f318f;
                if (cVar != null) {
                    cVar.a();
                }
            }
            Y();
            this.f307j.close();
            this.f307j = null;
            this.f312o = true;
            return;
        }
        this.f312o = true;
    }

    public synchronized void d(c cVar, boolean z) {
        C0036d c0036d = cVar.a;
        if (c0036d.f318f == cVar) {
            if (z && !c0036d.e) {
                for (int i2 = 0; i2 < this.f305h; i2++) {
                    if (cVar.b[i2]) {
                        if (!this.a.d(c0036d.d[i2])) {
                            cVar.a();
                            return;
                        }
                    } else {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    }
                }
            }
            for (int i3 = 0; i3 < this.f305h; i3++) {
                File file = c0036d.d[i3];
                if (z) {
                    if (this.a.d(file)) {
                        File file2 = c0036d.c[i3];
                        this.a.e(file, file2);
                        long j2 = c0036d.b[i3];
                        long h2 = this.a.h(file2);
                        c0036d.b[i3] = h2;
                        this.f306i = (this.f306i - j2) + h2;
                    }
                } else {
                    this.a.f(file);
                }
            }
            this.f309l++;
            c0036d.f318f = null;
            if (c0036d.e | z) {
                c0036d.e = true;
                this.f307j.r("CLEAN").writeByte(32);
                this.f307j.r(c0036d.a);
                c0036d.d(this.f307j);
                this.f307j.writeByte(10);
                if (z) {
                    long j3 = this.f315r;
                    this.f315r = 1 + j3;
                    c0036d.f319g = j3;
                }
            } else {
                this.f308k.remove(c0036d.a);
                this.f307j.r("REMOVE").writeByte(32);
                this.f307j.r(c0036d.a);
                this.f307j.writeByte(10);
            }
            this.f307j.flush();
            if (this.f306i > this.f304g || Q()) {
                this.f316s.execute(this.f317t);
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.f311n) {
            c();
            Y();
            this.f307j.flush();
        }
    }

    public synchronized boolean isClosed() {
        return this.f312o;
    }
}
