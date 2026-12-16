package f.g.a.h;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: DiskLruCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a implements Closeable {
    public final File a;
    public final File b;

    /* renamed from: c, reason: collision with root package name */
    public final File f1051c;

    /* renamed from: d, reason: collision with root package name */
    public final File f1052d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1053e;

    /* renamed from: f, reason: collision with root package name */
    public long f1054f;
    public final int g;
    public Writer i;
    public int k;
    public long h = 0;
    public final LinkedHashMap<String, d> j = new LinkedHashMap<>(0, 0.75f, true);
    public long l = 0;
    public final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    public final Callable<Void> n = new CallableC0043a();

    /* compiled from: DiskLruCache.java */
    /* renamed from: f.g.a.h.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class CallableC0043a implements Callable<Void> {
        public CallableC0043a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (a.this) {
                if (a.this.i == null) {
                    return null;
                }
                a.this.g0();
                if (a.this.Y()) {
                    a.this.d0();
                    a.this.k = 0;
                }
                return null;
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class b implements ThreadFactory {
        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ b(CallableC0043a callableC0043a) {
            this();
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public final class c {
        public final d a;
        public final boolean[] b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f1055c;

        public /* synthetic */ c(a aVar, d dVar, CallableC0043a callableC0043a) {
            this(dVar);
        }

        public void a() {
            a.this.R(this, false);
        }

        public void b() {
            if (this.f1055c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() {
            a.this.R(this, true);
            this.f1055c = true;
        }

        public File f(int i) {
            File k;
            synchronized (a.this) {
                if (this.a.f1060f == this) {
                    if (!this.a.f1059e) {
                        this.b[i] = true;
                    }
                    k = this.a.k(i);
                    if (!a.this.a.exists()) {
                        a.this.a.mkdirs();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            return k;
        }

        public c(d dVar) {
            this.a = dVar;
            this.b = dVar.f1059e ? null : new boolean[a.this.g];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public final class d {
        public final String a;
        public final long[] b;

        /* renamed from: c, reason: collision with root package name */
        public File[] f1057c;

        /* renamed from: d, reason: collision with root package name */
        public File[] f1058d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f1059e;

        /* renamed from: f, reason: collision with root package name */
        public c f1060f;
        public long g;

        public /* synthetic */ d(a aVar, String str, CallableC0043a callableC0043a) {
            this(str);
        }

        public File j(int i) {
            return this.f1057c[i];
        }

        public File k(int i) {
            return this.f1058d[i];
        }

        public String l() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public final IOException m(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public final void n(String[] strArr) {
            if (strArr.length == a.this.g) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        m(strArr);
                        throw null;
                    }
                }
                return;
            }
            m(strArr);
            throw null;
        }

        public d(String str) {
            this.a = str;
            this.b = new long[a.this.g];
            this.f1057c = new File[a.this.g];
            this.f1058d = new File[a.this.g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < a.this.g; i++) {
                sb.append(i);
                this.f1057c[i] = new File(a.this.a, sb.toString());
                sb.append(".tmp");
                this.f1058d[i] = new File(a.this.a, sb.toString());
                sb.setLength(length);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public final class e {
        public final File[] a;

        public /* synthetic */ e(a aVar, String str, long j, File[] fileArr, long[] jArr, CallableC0043a callableC0043a) {
            this(aVar, str, j, fileArr, jArr);
        }

        public File a(int i) {
            return this.a[i];
        }

        public e(a aVar, String str, long j, File[] fileArr, long[] jArr) {
            this.a = fileArr;
        }
    }

    public a(File file, int i, int i2, long j) {
        this.a = file;
        this.f1053e = i;
        this.b = new File(file, "journal");
        this.f1051c = new File(file, "journal.tmp");
        this.f1052d = new File(file, "journal.bkp");
        this.g = i2;
        this.f1054f = j;
    }

    @TargetApi(26)
    public static void Q(Writer writer) {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void T(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    public static void W(Writer writer) {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static a Z(File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    f0(file2, file3, false);
                }
            }
            a aVar = new a(file, i, i2, j);
            if (aVar.b.exists()) {
                try {
                    aVar.b0();
                    aVar.a0();
                    return aVar;
                } catch (IOException e2) {
                    System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                    aVar.S();
                }
            }
            file.mkdirs();
            a aVar2 = new a(file, i, i2, j);
            aVar2.d0();
            return aVar2;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    public static void f0(File file, File file2, boolean z) {
        if (z) {
            T(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public final void P() {
        if (this.i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void R(c cVar, boolean z) {
        d dVar = cVar.a;
        if (dVar.f1060f == cVar) {
            if (z && !dVar.f1059e) {
                for (int i = 0; i < this.g; i++) {
                    if (cVar.b[i]) {
                        if (!dVar.k(i).exists()) {
                            cVar.a();
                            return;
                        }
                    } else {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                }
            }
            for (int i2 = 0; i2 < this.g; i2++) {
                File k = dVar.k(i2);
                if (z) {
                    if (k.exists()) {
                        File j = dVar.j(i2);
                        k.renameTo(j);
                        long j2 = dVar.b[i2];
                        long length = j.length();
                        dVar.b[i2] = length;
                        this.h = (this.h - j2) + length;
                    }
                } else {
                    T(k);
                }
            }
            this.k++;
            dVar.f1060f = null;
            if (dVar.f1059e | z) {
                dVar.f1059e = true;
                this.i.append((CharSequence) "CLEAN");
                this.i.append(' ');
                this.i.append((CharSequence) dVar.a);
                this.i.append((CharSequence) dVar.l());
                this.i.append('\n');
                if (z) {
                    long j3 = this.l;
                    this.l = 1 + j3;
                    dVar.g = j3;
                }
            } else {
                this.j.remove(dVar.a);
                this.i.append((CharSequence) "REMOVE");
                this.i.append(' ');
                this.i.append((CharSequence) dVar.a);
                this.i.append('\n');
            }
            W(this.i);
            if (this.h > this.f1054f || Y()) {
                this.m.submit(this.n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public void S() {
        close();
        f.g.a.h.c.b(this.a);
    }

    public c U(String str) {
        return V(str, -1L);
    }

    public final synchronized c V(String str, long j) {
        P();
        d dVar = this.j.get(str);
        CallableC0043a callableC0043a = null;
        if (j != -1 && (dVar == null || dVar.g != j)) {
            return null;
        }
        if (dVar != null) {
            if (dVar.f1060f != null) {
                return null;
            }
        } else {
            dVar = new d(this, str, callableC0043a);
            this.j.put(str, dVar);
        }
        c cVar = new c(this, dVar, callableC0043a);
        dVar.f1060f = cVar;
        this.i.append((CharSequence) "DIRTY");
        this.i.append(' ');
        this.i.append((CharSequence) str);
        this.i.append('\n');
        W(this.i);
        return cVar;
    }

    public synchronized e X(String str) {
        P();
        d dVar = this.j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f1059e) {
            return null;
        }
        for (File file : dVar.f1057c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.k++;
        this.i.append((CharSequence) "READ");
        this.i.append(' ');
        this.i.append((CharSequence) str);
        this.i.append('\n');
        if (Y()) {
            this.m.submit(this.n);
        }
        return new e(this, str, dVar.g, dVar.f1057c, dVar.b, null);
    }

    public final boolean Y() {
        int i = this.k;
        return i >= 2000 && i >= this.j.size();
    }

    public final void a0() {
        T(this.f1051c);
        Iterator<d> it = this.j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i = 0;
            if (next.f1060f != null) {
                next.f1060f = null;
                while (i < this.g) {
                    T(next.j(i));
                    T(next.k(i));
                    i++;
                }
                it.remove();
            } else {
                while (i < this.g) {
                    this.h += next.b[i];
                    i++;
                }
            }
        }
    }

    public final void b0() {
        f.g.a.h.b bVar = new f.g.a.h.b(new FileInputStream(this.b), f.g.a.h.c.a);
        try {
            String K = bVar.K();
            String K2 = bVar.K();
            String K3 = bVar.K();
            String K4 = bVar.K();
            String K5 = bVar.K();
            if (!"libcore.io.DiskLruCache".equals(K) || !"1".equals(K2) || !Integer.toString(this.f1053e).equals(K3) || !Integer.toString(this.g).equals(K4) || !BuildConfig.FLAVOR.equals(K5)) {
                throw new IOException("unexpected journal header: [" + K + ", " + K2 + ", " + K4 + ", " + K5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    c0(bVar.K());
                    i++;
                } catch (EOFException unused) {
                    this.k = i - this.j.size();
                    if (bVar.d()) {
                        d0();
                    } else {
                        this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), f.g.a.h.c.a));
                    }
                    f.g.a.h.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            f.g.a.h.c.a(bVar);
            throw th;
        }
    }

    public final void c0(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                substring = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.j.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i, indexOf2);
            }
            d dVar = this.j.get(substring);
            CallableC0043a callableC0043a = null;
            if (dVar == null) {
                dVar = new d(this, substring, callableC0043a);
                this.j.put(substring, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.f1059e = true;
                dVar.f1060f = null;
                dVar.n(split);
                return;
            }
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f1060f = new c(this, dVar, callableC0043a);
                return;
            }
            if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
        throw new IOException("unexpected journal line: " + str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.i == null) {
            return;
        }
        Iterator it = new ArrayList(this.j.values()).iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.f1060f != null) {
                dVar.f1060f.a();
            }
        }
        g0();
        Q(this.i);
        this.i = null;
    }

    public final synchronized void d0() {
        Writer writer = this.i;
        if (writer != null) {
            Q(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f1051c), f.g.a.h.c.a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f1053e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.j.values()) {
                if (dVar.f1060f != null) {
                    bufferedWriter.write("DIRTY " + dVar.a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + dVar.a + dVar.l() + '\n');
                }
            }
            Q(bufferedWriter);
            if (this.b.exists()) {
                f0(this.b, this.f1052d, true);
            }
            f0(this.f1051c, this.b, false);
            this.f1052d.delete();
            this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), f.g.a.h.c.a));
        } catch (Throwable th) {
            Q(bufferedWriter);
            throw th;
        }
    }

    public synchronized boolean e0(String str) {
        P();
        d dVar = this.j.get(str);
        if (dVar != null && dVar.f1060f == null) {
            for (int i = 0; i < this.g; i++) {
                File j = dVar.j(i);
                if (j.exists() && !j.delete()) {
                    throw new IOException("failed to delete " + j);
                }
                this.h -= dVar.b[i];
                dVar.b[i] = 0;
            }
            this.k++;
            this.i.append((CharSequence) "REMOVE");
            this.i.append(' ');
            this.i.append((CharSequence) str);
            this.i.append('\n');
            this.j.remove(str);
            if (Y()) {
                this.m.submit(this.n);
            }
            return true;
        }
        return false;
    }

    public final void g0() {
        while (this.h > this.f1054f) {
            e0(this.j.entrySet().iterator().next().getKey());
        }
    }
}
