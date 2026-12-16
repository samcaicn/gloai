package com.bytedance.sdk.component.a.b.a.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.a.l;
import com.bytedance.sdk.component.a.a.r;
import com.bytedance.sdk.component.a.a.s;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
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

/* compiled from: DiskLruCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class d implements Closeable, Flushable {
    static final Pattern a = Pattern.compile("[a-z0-9_-]{1,120}");
    static final /* synthetic */ boolean m = true;
    final com.bytedance.sdk.component.a.b.a.f.a b;
    final File c;
    final int d;
    com.bytedance.sdk.component.a.a.d e;
    final LinkedHashMap<String, b> f;
    int g;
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
            } catch (IOException e) {
                com.bytedance.sdk.component.a.b.a.g.e.b().a(5, "DiskLruCache " + this.c + " is corrupt: " + e.getMessage() + ", removing", e);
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
        com.bytedance.sdk.component.a.a.e a2 = l.a(this.b.a(this.n));
        try {
            String o = a2.o();
            String o2 = a2.o();
            String o3 = a2.o();
            String o4 = a2.o();
            String o5 = a2.o();
            if (!"libcore.io.DiskLruCache".equals(o) || !"1".equals(o2) || !Integer.toString(this.q).equals(o3) || !Integer.toString(this.d).equals(o4) || !"".equals(o5)) {
                throw new IOException("unexpected journal header: [" + o + ", " + o2 + ", " + o4 + ", " + o5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    a(a2.o());
                    i++;
                } catch (EOFException unused) {
                    this.g = i - this.f.size();
                    if (!a2.e()) {
                        b();
                    } else {
                        this.e = g();
                    }
                    com.bytedance.sdk.component.a.b.a.c.a(a2);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.a.b.a.c.a(a2);
            throw th;
        }
    }

    private com.bytedance.sdk.component.a.a.d g() throws FileNotFoundException {
        return l.a(new e(this, this.b.c(this.n)) { // from class: com.bytedance.sdk.component.a.b.a.a.d.1
            static final /* synthetic */ boolean a = true;
            final /* synthetic */ d b;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.bytedance.sdk.component.a.a.r> r0 = com.bytedance.sdk.component.a.a.r.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.bytedance.sdk.component.a.a.r r4 = (com.bytedance.sdk.component.a.a.r) r4
                    r2.b = r3
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.a.b.a.a.d.AnonymousClass1.<init>(com.bytedance.sdk.component.a.b.a.a.d, com.bytedance.sdk.component.a.a.r):void");
            }

            @Override // com.bytedance.sdk.component.a.b.a.a.e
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
                this.f.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf2);
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.f.get(substring), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar == null) {
            bVar = new b(substring);
            this.f.put(substring, bVar);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(" ");
            bVar.e = true;
            bVar.f = null;
            bVar.a(split);
            return;
        }
        if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
            bVar.f = new a(bVar);
            return;
        }
        if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private void h() throws IOException {
        this.b.delete(this.o);
        Iterator<b> it = this.f.values().iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int i = 0;
            if (bVar.f == null) {
                while (i < this.d) {
                    this.s += bVar.b[i];
                    i++;
                }
            } else {
                bVar.f = null;
                while (i < this.d) {
                    this.b.delete(bVar.c[i]);
                    this.b.delete(bVar.d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    synchronized void b() throws IOException {
        com.bytedance.sdk.component.a.a.d dVar = this.e;
        if (dVar != null) {
            dVar.close();
        }
        com.bytedance.sdk.component.a.a.d a2 = l.a(this.b.b(this.o));
        try {
            a2.b("libcore.io.DiskLruCache").i(10);
            a2.b("1").i(10);
            a2.l(this.q).i(10);
            a2.l(this.d).i(10);
            a2.i(10);
            Iterator<b> it = this.f.values().iterator();
            while (it.hasNext()) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (bVar.f != null) {
                    a2.b("DIRTY").i(32);
                    a2.b(bVar.a);
                    a2.i(10);
                } else {
                    a2.b("CLEAN").i(32);
                    a2.b(bVar.a);
                    bVar.a(a2);
                    a2.i(10);
                }
            }
            a2.close();
            if (this.b.d(this.n)) {
                this.b.a(this.n, this.p);
            }
            this.b.a(this.o, this.n);
            this.b.delete(this.p);
            this.e = g();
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
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.f.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (j != -1 && (bVar == null || bVar.g != j)) {
            return null;
        }
        if (bVar != null && bVar.f != null) {
            return null;
        }
        if (!this.k && !this.l) {
            this.e.b("DIRTY").i(32).b(str).i(10);
            this.e.flush();
            if (this.h) {
                return null;
            }
            if (bVar == null) {
                bVar = new b(str);
                this.f.put(str, bVar);
            }
            a aVar = new a(bVar);
            bVar.f = aVar;
            return aVar;
        }
        this.u.execute(this.v);
        return null;
    }

    synchronized void a(a aVar, boolean z) throws IOException {
        b bVar = aVar.a;
        if (bVar.f != aVar) {
            throw new IllegalStateException();
        }
        if (z && !bVar.e) {
            for (int i = 0; i < this.d; i++) {
                if (!aVar.b[i]) {
                    aVar.c();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!this.b.d(bVar.d[i])) {
                    aVar.c();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.d; i2++) {
            File file = bVar.d[i2];
            if (z) {
                if (this.b.d(file)) {
                    File file2 = bVar.c[i2];
                    this.b.a(file, file2);
                    long j = bVar.b[i2];
                    long e = this.b.e(file2);
                    bVar.b[i2] = e;
                    this.s = (this.s - j) + e;
                }
            } else {
                this.b.delete(file);
            }
        }
        this.g++;
        bVar.f = null;
        if (bVar.e | z) {
            bVar.e = true;
            this.e.b("CLEAN").i(32);
            this.e.b(bVar.a);
            bVar.a(this.e);
            this.e.i(10);
            if (z) {
                long j2 = this.t;
                this.t = 1 + j2;
                bVar.g = j2;
            }
        } else {
            this.f.remove(bVar.a);
            this.e.b("REMOVE").i(32);
            this.e.b(bVar.a);
            this.e.i(10);
        }
        this.e.flush();
        if (this.s > this.r || c()) {
            this.u.execute(this.v);
        }
    }

    boolean c() {
        int i = this.g;
        return i >= 2000 && i >= this.f.size();
    }

    boolean a(b bVar) throws IOException {
        if (bVar.f != null) {
            bVar.f.a();
        }
        for (int i = 0; i < this.d; i++) {
            this.b.delete(bVar.c[i]);
            this.s -= bVar.b[i];
            bVar.b[i] = 0;
        }
        this.g++;
        this.e.b("REMOVE").i(32).b(bVar.a).i(10);
        this.f.remove(bVar.a);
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
            this.e.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.i && !this.j) {
            for (b bVar : (b[]) this.f.values().toArray(new b[this.f.size()])) {
                if (bVar.f != null) {
                    bVar.f.c();
                }
            }
            e();
            this.e.close();
            this.e = null;
            this.j = true;
            return;
        }
        this.j = true;
    }

    void e() throws IOException {
        while (this.s > this.r) {
            a((b) ZeusTransformUtils.preCheckCast(this.f.values().iterator().next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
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
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class c implements Closeable {
        final /* synthetic */ d a;
        private final String b;
        private final long c;
        private final s[] d;

        public a a() throws IOException {
            return this.a.a(this.b, this.c);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (s sVar : this.d) {
                com.bytedance.sdk.component.a.b.a.c.a(sVar);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class a {
        final b a;
        final boolean[] b;
        private boolean d;

        a(b bVar) {
            this.a = bVar;
            this.b = bVar.e ? null : new boolean[d.this.d];
        }

        void a() {
            if (this.a.f == this) {
                for (int i = 0; i < d.this.d; i++) {
                    try {
                        d.this.b.delete(this.a.d[i]);
                    } catch (IOException unused) {
                    }
                }
                this.a.f = null;
            }
        }

        public r a(int i) {
            synchronized (d.this) {
                if (this.d) {
                    throw new IllegalStateException();
                }
                if (this.a.f != this) {
                    return l.a();
                }
                if (!this.a.e) {
                    this.b[i] = true;
                }
                try {
                    return new e(this, d.this.b.b(this.a.d[i])) { // from class: com.bytedance.sdk.component.a.b.a.a.d.a.1
                        final /* synthetic */ a a;

                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            /*
                                r2 = this;
                                java.lang.Class<com.bytedance.sdk.component.a.a.r> r0 = com.bytedance.sdk.component.a.a.r.class
                                java.lang.String r1 = "com.byted.broadcast.lite"
                                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                                com.bytedance.sdk.component.a.a.r r4 = (com.bytedance.sdk.component.a.a.r) r4
                                r2.a = r3
                                r2.<init>(r4)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.a.b.a.a.d.a.AnonymousClass1.<init>(com.bytedance.sdk.component.a.b.a.a.d$a, com.bytedance.sdk.component.a.a.r):void");
                        }

                        @Override // com.bytedance.sdk.component.a.b.a.a.e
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
                if (this.d) {
                    throw new IllegalStateException();
                }
                if (this.a.f == this) {
                    d.this.a(this, true);
                }
                this.d = true;
            }
        }

        public void c() throws IOException {
            synchronized (d.this) {
                if (this.d) {
                    throw new IllegalStateException();
                }
                if (this.a.f == this) {
                    d.this.a(this, false);
                }
                this.d = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class b {
        final String a;
        final long[] b;
        final File[] c;
        final File[] d;
        boolean e;
        a f;
        long g;

        b(String str) {
            this.a = str;
            this.b = new long[d.this.d];
            this.c = new File[d.this.d];
            this.d = new File[d.this.d];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < d.this.d; i++) {
                sb.append(i);
                this.c[i] = new File(d.this.c, sb.toString());
                sb.append(DefaultDiskStorage.FileType.TEMP);
                this.d[i] = new File(d.this.c, sb.toString());
                sb.setLength(length);
            }
        }

        void a(String[] strArr) throws IOException {
            if (strArr.length != d.this.d) {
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

        void a(com.bytedance.sdk.component.a.a.d dVar) throws IOException {
            com.bytedance.sdk.component.a.a.d dVar2 = (com.bytedance.sdk.component.a.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.sdk.component.a.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (long j : this.b) {
                dVar2.i(32).l(j);
            }
        }

        private IOException b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }
    }
}
