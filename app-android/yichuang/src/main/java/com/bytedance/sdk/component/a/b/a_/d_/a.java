package com.bytedance.sdk.component.a.b.a_.d_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.sdk.component.a.a.l;
import com.bytedance.sdk.component.a.a.s;
import com.bytedance.sdk.component.a.a.t;
import com.bytedance.sdk.component.a.b.a_.b_.g;
import com.bytedance.sdk.component.a.b.a_.c_.h;
import com.bytedance.sdk.component.a.b.a_.c_.i;
import com.bytedance.sdk.component.a.b.a_.c_.k;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.ab;
import com.bytedance.sdk.component.a.b.v;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import com.bytedance.sdk.component.a.a.r;
import com.bytedance.sdk.component.a.b.r;

/* compiled from: Http1Codec.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a implements com.bytedance.sdk.component.a.b.a_.c_.c {
    final v a;
    final g b;
    final com.bytedance.sdk.component.a.a.e c;
    final com.bytedance.sdk.component.a.a.d d;
    int e;
    private long f;

    public a(v vVar, g gVar, com.bytedance.sdk.component.a.a.e eVar, com.bytedance.sdk.component.a.a.d dVar) {
        com.bytedance.sdk.component.a.a.e eVar2 = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.sdk.component.a.a.d dVar2 = (com.bytedance.sdk.component.a.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.sdk.component.a.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = 0;
        this.f = 262144L;
        this.a = vVar;
        this.b = gVar;
        this.c = eVar2;
        this.d = dVar2;
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public r a(y yVar, long j) {
        if ("chunked".equalsIgnoreCase(yVar.a("Transfer-Encoding"))) {
            return d();
        }
        if (j != -1) {
            return a(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public void a(y yVar) throws IOException {
        a(yVar.c(), i.a(yVar, this.b.b().a().b().type()));
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public ab a(aa aaVar) throws IOException {
        this.b.c.f(this.b.b);
        String a = aaVar.a(UrlUtils.CONTENT_TYPE);
        if (!com.bytedance.sdk.component.a.b.a_.c_.e.c(aaVar)) {
            return new h(a, 0L, l.a(b(0L)));
        }
        if ("chunked".equalsIgnoreCase(aaVar.a("Transfer-Encoding"))) {
            return new h(a, -1L, l.a(a(aaVar.a().a())));
        }
        long a2 = com.bytedance.sdk.component.a.b.a_.c_.e.a(aaVar);
        if (a2 != -1) {
            return new h(a, a2, l.a(b(a2)));
        }
        return new h(a, -1L, l.a(e()));
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public void a() throws IOException {
        this.d.flush();
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public void b() throws IOException {
        this.d.flush();
    }

    public void a(com.bytedance.sdk.component.a.b.r rVar, String str) throws IOException {
        if (this.e != 0) {
            throw new IllegalStateException("state: " + this.e);
        }
        this.d.b(str).b("\r\n");
        int a = rVar.a();
        for (int i = 0; i < a; i++) {
            this.d.b(rVar.a(i)).b(": ").b(rVar.b(i)).b("\r\n");
        }
        this.d.b("\r\n");
        this.e = 1;
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public aa.a a(boolean z) throws IOException {
        int i = this.e;
        if (i != 1 && i != 3) {
            throw new IllegalStateException("state: " + this.e);
        }
        try {
            k a = k.a(f());
            aa.a a2 = new aa.a().a(a.a).a(a.b).a(a.c).a(c());
            if (z && a.b == 100) {
                return null;
            }
            this.e = 4;
            return a2;
        } catch (EOFException e2) {
            IOException iOException = new IOException("unexpected end of stream on " + this.b);
            iOException.initCause(e2);
            throw iOException;
        }
    }

    private String f() throws IOException {
        String e2 = this.c.e(this.f);
        this.f -= e2.length();
        return e2;
    }

    public com.bytedance.sdk.component.a.b.r c() throws IOException {
        r.a aVar = new r.a();
        while (true) {
            String f2 = f();
            if (f2.length() != 0) {
                com.bytedance.sdk.component.a.b.a_.a_.a.a(aVar, f2);
            } else {
                return aVar.a();
            }
        }
    }

    public com.bytedance.sdk.component.a.a.r d() {
        if (this.e != 1) {
            throw new IllegalStateException("state: " + this.e);
        }
        this.e = 2;
        return new b();
    }

    public com.bytedance.sdk.component.a.a.r a(long j) {
        if (this.e != 1) {
            throw new IllegalStateException("state: " + this.e);
        }
        this.e = 2;
        return new d(j);
    }

    public s b(long j) throws IOException {
        if (this.e != 4) {
            throw new IllegalStateException("state: " + this.e);
        }
        this.e = 5;
        return new e(j);
    }

    public s a(com.bytedance.sdk.component.a.b.s sVar) throws IOException {
        if (this.e != 4) {
            throw new IllegalStateException("state: " + this.e);
        }
        this.e = 5;
        return new c(sVar);
    }

    public s e() throws IOException {
        if (this.e != 4) {
            throw new IllegalStateException("state: " + this.e);
        }
        g gVar = this.b;
        if (gVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.e = 5;
        gVar.d();
        return new f();
    }

    void a(com.bytedance.sdk.component.a.a.i iVar) {
        t a = iVar.a();
        iVar.a(t.c);
        a.f();
        a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class d implements com.bytedance.sdk.component.a.a.r {
        private final com.bytedance.sdk.component.a.a.i b;
        private boolean c;
        private long d;

        d(long j) {
            this.b = new com.bytedance.sdk.component.a.a.i(a.this.d.a());
            this.d = j;
        }

        @Override // com.bytedance.sdk.component.a.a.r
        public t a() {
            return this.b;
        }

        @Override // com.bytedance.sdk.component.a.a.r
        public void a_(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            com.bytedance.sdk.component.a.b.a_.c_.a(cVar.b(), 0L, j);
            if (j > this.d) {
                throw new ProtocolException("expected " + this.d + " bytes but received " + j);
            }
            a.this.d.a_(cVar, j);
            this.d -= j;
        }

        @Override // com.bytedance.sdk.component.a.a.r, java.io.Flushable
        public void flush() throws IOException {
            if (this.c) {
                return;
            }
            a.this.d.flush();
        }

        @Override // com.bytedance.sdk.component.a.a.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.c) {
                return;
            }
            this.c = true;
            if (this.d > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            a.this.a(this.b);
            a.this.e = 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class b implements com.bytedance.sdk.component.a.a.r {
        private final com.bytedance.sdk.component.a.a.i b;
        private boolean c;

        b() {
            this.b = new com.bytedance.sdk.component.a.a.i(a.this.d.a());
        }

        @Override // com.bytedance.sdk.component.a.a.r
        public t a() {
            return this.b;
        }

        @Override // com.bytedance.sdk.component.a.a.r
        public void a_(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            a.this.d.k(j);
            a.this.d.b("\r\n");
            a.this.d.a_(cVar, j);
            a.this.d.b("\r\n");
        }

        @Override // com.bytedance.sdk.component.a.a.r, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.c) {
                return;
            }
            a.this.d.flush();
        }

        @Override // com.bytedance.sdk.component.a.a.r, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.c) {
                return;
            }
            this.c = true;
            a.this.d.b("0\r\n\r\n");
            a.this.a(this.b);
            a.this.e = 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: com.bytedance.sdk.component.a.b.a_.d_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public abstract class AbstractC0086a implements s {
        protected final com.bytedance.sdk.component.a.a.i a;
        protected boolean b;
        protected long c;

        private AbstractC0086a() {
            this.a = new com.bytedance.sdk.component.a.a.i(a.this.c.a());
            this.c = 0L;
        }

        @Override // com.bytedance.sdk.component.a.a.s
        public t a() {
            return this.a;
        }

        @Override // com.bytedance.sdk.component.a.a.s
        public long a(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            try {
                long a = a.this.c.a(cVar, j);
                if (a > 0) {
                    this.c += a;
                }
                return a;
            } catch (IOException e) {
                a(false, e);
                throw e;
            }
        }

        public final void a(boolean z, IOException iOException) throws IOException {
            if (a.this.e == 6) {
                return;
            }
            if (a.this.e != 5) {
                throw new IllegalStateException("state: " + a.this.e);
            }
            a.this.a(this.a);
            a.this.e = 6;
            if (a.this.b != null) {
                a.this.b.a(!z, a.this, this.c, iOException);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class e extends AbstractC0086a {
        private long f;

        e(long j) throws IOException {
            super();
            this.f = j;
            if (j == 0) {
                a(true, (IOException) null);
            }
        }

        @Override // com.bytedance.sdk.component.a.b.a_.d_.a.AbstractC0086a, com.bytedance.sdk.component.a.a.s
        public long a(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.f;
            if (j2 == 0) {
                return -1L;
            }
            long a = super.a(cVar, Math.min(j2, j));
            if (a == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, (IOException) protocolException);
                throw protocolException;
            }
            long j3 = this.f - a;
            this.f = j3;
            if (j3 == 0) {
                a(true, (IOException) null);
            }
            return a;
        }

        @Override // com.bytedance.sdk.component.a.a.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b) {
                return;
            }
            if (this.f != 0 && !com.bytedance.sdk.component.a.b.a_.c_.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, (IOException) null);
            }
            this.b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class c extends AbstractC0086a {
        private final com.bytedance.sdk.component.a.b.s f;
        private long g;
        private boolean h;

        c(com.bytedance.sdk.component.a.b.s sVar) {
            super();
            this.g = -1L;
            this.h = true;
            this.f = sVar;
        }

        @Override // com.bytedance.sdk.component.a.b.a_.d_.a.AbstractC0086a, com.bytedance.sdk.component.a.a.s
        public long a(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (!this.h) {
                return -1L;
            }
            long j2 = this.g;
            if (j2 == 0 || j2 == -1) {
                b();
                if (!this.h) {
                    return -1L;
                }
            }
            long a = super.a(cVar, Math.min(j, this.g));
            if (a == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, (IOException) protocolException);
                throw protocolException;
            }
            this.g -= a;
            return a;
        }

        private void b() throws IOException {
            if (this.g != -1) {
                a.this.c.o();
            }
            try {
                this.g = a.this.c.l();
                String trim = a.this.c.o().trim();
                if (this.g < 0 || !(trim.isEmpty() || trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.g + trim + "\"");
                }
                if (this.g == 0) {
                    this.h = false;
                    com.bytedance.sdk.component.a.b.a_.c_.e.a(a.this.a.f(), this.f, a.this.c());
                    a(true, (IOException) null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // com.bytedance.sdk.component.a.a.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b) {
                return;
            }
            if (this.h && !com.bytedance.sdk.component.a.b.a_.c_.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, (IOException) null);
            }
            this.b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class f extends AbstractC0086a {
        private boolean f;

        f() {
            super();
        }

        @Override // com.bytedance.sdk.component.a.b.a_.d_.a.AbstractC0086a, com.bytedance.sdk.component.a.a.s
        public long a(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (this.f) {
                return -1L;
            }
            long a = super.a(cVar, j);
            if (a != -1) {
                return a;
            }
            this.f = true;
            a(true, (IOException) null);
            return -1L;
        }

        @Override // com.bytedance.sdk.component.a.a.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b) {
                return;
            }
            if (!this.f) {
                a(false, (IOException) null);
            }
            this.b = true;
        }
    }
}
