package glide.a_.j;

import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.c;
import g.e;
import g.f;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* compiled from: WebSocketReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class c {
    final boolean a;
    final e b;
    final a c;

    /* renamed from: d, reason: collision with root package name */
    boolean f1518d;

    /* renamed from: e, reason: collision with root package name */
    int f1519e;

    /* renamed from: f, reason: collision with root package name */
    long f1520f;

    /* renamed from: g, reason: collision with root package name */
    boolean f1521g;
    boolean h;
    private final g.c i;
    private final g.c j;
    private final byte[] k;
    private final c.a l;

    /* compiled from: WebSocketReader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(f fVar) throws IOException;

        void b(int i, String str);

        void b(f fVar);

        void b(String str) throws IOException;

        void c(f fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(boolean z, e eVar, a aVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.i = new g.c();
        this.j = new g.c();
        Objects.requireNonNull(eVar2, "source == null");
        Objects.requireNonNull(aVar2, "frameCallback == null");
        this.a = z;
        this.b = eVar2;
        this.c = aVar2;
        this.k = z ? null : new byte[4];
        this.l = z ? null : new c.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() throws IOException {
        b();
        if (this.h) {
            c();
        } else {
            d();
        }
    }

    /* JADX WARN: Finally extract failed */
    private void b() throws IOException {
        if (this.f1518d) {
            throw new IOException("closed");
        }
        long Z_ = this.b.a().Z_();
        this.b.a().ab_();
        try {
            int j = this.b.j() & 255;
            this.b.a().a(Z_, TimeUnit.NANOSECONDS);
            this.f1519e = j & 15;
            boolean z = (j & MainDexIgnore.IGNORE_METHODS_STATIC) != 0;
            this.f1521g = z;
            boolean z2 = (j & 8) != 0;
            this.h = z2;
            if (z2 && !z) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z3 = (j & 64) != 0;
            boolean z4 = (j & 32) != 0;
            boolean z5 = (j & 16) != 0;
            if (z3 || z4 || z5) {
                throw new ProtocolException("Reserved flags are unsupported.");
            }
            int j2 = this.b.j() & 255;
            boolean z6 = (j2 & MainDexIgnore.IGNORE_METHODS_STATIC) != 0;
            if (z6 == this.a) {
                throw new ProtocolException(this.a ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j3 = j2 & 127;
            this.f1520f = j3;
            if (j3 == 126) {
                this.f1520f = this.b.k() & 65535;
            } else if (j3 == 127) {
                long m = this.b.m();
                this.f1520f = m;
                if (m < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f1520f) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.h && this.f1520f > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z6) {
                this.b.a(this.k);
            }
        } catch (Throwable th) {
            this.b.a().a(Z_, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private void c() throws IOException {
        String str;
        long j = this.f1520f;
        if (j > 0) {
            this.b.b(this.i, j);
            if (!this.a) {
                this.i.a(this.l);
                this.l.a(0L);
                b.a(this.l, this.k);
                this.l.close();
            }
        }
        switch (this.f1519e) {
            case 8:
                short s = 1005;
                long b = this.i.b();
                if (b == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (b != 0) {
                    s = this.i.k();
                    str = this.i.s();
                    String a2 = b.a(s);
                    if (a2 != null) {
                        throw new ProtocolException(a2);
                    }
                } else {
                    str = "";
                }
                this.c.b(s, str);
                this.f1518d = true;
                return;
            case 9:
                this.c.b(this.i.r());
                return;
            case 10:
                this.c.c(this.i.r());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.f1519e));
        }
    }

    private void d() throws IOException {
        int i = this.f1519e;
        if (i != 1 && i != 2) {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
        }
        f();
        if (i == 1) {
            this.c.b(this.j.s());
        } else {
            this.c.a(this.j.r());
        }
    }

    private void e() throws IOException {
        while (!this.f1518d) {
            b();
            if (!this.h) {
                return;
            } else {
                c();
            }
        }
    }

    private void f() throws IOException {
        while (!this.f1518d) {
            long j = this.f1520f;
            if (j > 0) {
                this.b.b(this.j, j);
                if (!this.a) {
                    this.j.a(this.l);
                    this.l.a(this.j.b() - this.f1520f);
                    b.a(this.l, this.k);
                    this.l.close();
                }
            }
            if (this.f1521g) {
                return;
            }
            e();
            if (this.f1519e != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.f1519e));
            }
        }
        throw new IOException("closed");
    }
}
