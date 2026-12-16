package o;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: ResponseBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class j0 implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    public Reader f83516a;

    /* compiled from: ResponseBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends j0 {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c0 f83517b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f83518c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p.e f83519d;

        public a(c0 c0Var, long j2, p.e eVar) {
            this.f83517b = c0Var;
            this.f83518c = j2;
            this.f83519d = eVar;
        }

        @Override // o.j0
        public long L() {
            return this.f83518c;
        }

        @Override // o.j0
        @Nullable
        public c0 M() {
            return this.f83517b;
        }

        @Override // o.j0
        public p.e Q() {
            return this.f83519d;
        }
    }

    /* compiled from: ResponseBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b extends Reader {

        /* renamed from: a, reason: collision with root package name */
        public final p.e f83520a;

        /* renamed from: b, reason: collision with root package name */
        public final Charset f83521b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f83522c;

        /* renamed from: d, reason: collision with root package name */
        @Nullable
        public Reader f83523d;

        public b(p.e eVar, Charset charset) {
            this.f83520a = eVar;
            this.f83521b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f83522c = true;
            Reader reader = this.f83523d;
            if (reader != null) {
                reader.close();
            } else {
                this.f83520a.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i2, int i3) {
            if (this.f83522c) {
                throw new IOException("Stream closed");
            }
            Reader reader = this.f83523d;
            if (reader == null) {
                InputStreamReader inputStreamReader = new InputStreamReader(this.f83520a.f(), o.l0.e.b(this.f83520a, this.f83521b));
                this.f83523d = inputStreamReader;
                reader = inputStreamReader;
            }
            return reader.read(cArr, i2, i3);
        }
    }

    public static j0 N(@Nullable c0 c0Var, long j2, p.e eVar) {
        Objects.requireNonNull(eVar, "source == null");
        return new a(c0Var, j2, eVar);
    }

    public static j0 O(@Nullable c0 c0Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (c0Var != null && (charset = c0Var.a()) == null) {
            charset = StandardCharsets.UTF_8;
            c0Var = c0.d(((Object) c0Var) + "; charset=utf-8");
        }
        p.c cVar = new p.c();
        cVar.u0(str, charset);
        return N(c0Var, cVar.e0(), cVar);
    }

    public static j0 P(@Nullable c0 c0Var, byte[] bArr) {
        p.c cVar = new p.c();
        cVar.j0(bArr);
        return N(c0Var, bArr.length, cVar);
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

    public final Charset K() {
        c0 M = M();
        return M != null ? M.b(StandardCharsets.UTF_8) : StandardCharsets.UTF_8;
    }

    public abstract long L();

    @Nullable
    public abstract c0 M();

    public abstract p.e Q();

    public final String R() {
        p.e Q = Q();
        try {
            String s2 = Q.s(o.l0.e.b(Q, K()));
            if (Q != null) {
                a(null, Q);
            }
            return s2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (Q != null) {
                    a(th, Q);
                }
                throw th2;
            }
        }
    }

    public final InputStream c() {
        return Q().f();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        o.l0.e.f(Q());
    }

    public final Reader d() {
        Reader reader = this.f83516a;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(Q(), K());
        this.f83516a = bVar;
        return bVar;
    }
}
