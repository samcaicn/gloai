package f.a.e;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.a.e.d;
import g.s;
import g.t;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Http2Reader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class h implements Closeable {
    static final Logger a = Logger.getLogger(e.class.getName());
    final d.a b;
    private final g.e c;

    /* renamed from: d, reason: collision with root package name */
    private final a f1483d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f1484e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface b {
        void a();

        void a(int i, int i2, int i3, boolean z);

        void a(int i, int i2, List<c> list) throws IOException;

        void a(int i, long j);

        void a(int i, f.a.e.b bVar);

        void a(int i, f.a.e.b bVar, g.f fVar);

        void a(boolean z, int i, int i2);

        void a(boolean z, int i, int i2, List<c> list);

        void a(boolean z, int i, g.e eVar, int i2) throws IOException;

        void a(boolean z, m mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(g.e eVar, boolean z) {
        g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
        this.c = eVar2;
        this.f1484e = z;
        a aVar = new a(eVar2);
        this.f1483d = aVar;
        this.b = new d.a(4096, aVar);
    }

    public void a(b bVar) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (this.f1484e) {
            if (!a(true, bVar2)) {
                throw e.b("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        g.f c = this.c.c(e.a.g());
        Logger logger = a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(f.a.c.a("<< CONNECTION %s", c.e()));
        }
        if (!e.a.equals(c)) {
            throw e.b("Expected a connection header but was %s", c.a());
        }
    }

    public boolean a(boolean z, b bVar) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        try {
            this.c.a(9L);
            int a2 = a(this.c);
            if (a2 < 0 || a2 > 16384) {
                throw e.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(a2));
            }
            byte j = (byte) (this.c.j() & 255);
            if (z && j != 4) {
                throw e.b("Expected a SETTINGS frame but was %s", Byte.valueOf(j));
            }
            byte j2 = (byte) (this.c.j() & 255);
            int l = this.c.l() & Integer.MAX_VALUE;
            Logger logger = a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.a(true, l, a2, j, j2));
            }
            switch (j) {
                case 0:
                    b(bVar2, a2, j2, l);
                    return true;
                case 1:
                    a(bVar2, a2, j2, l);
                    return true;
                case 2:
                    c(bVar2, a2, j2, l);
                    return true;
                case 3:
                    d(bVar2, a2, j2, l);
                    return true;
                case 4:
                    e(bVar2, a2, j2, l);
                    return true;
                case 5:
                    f(bVar2, a2, j2, l);
                    return true;
                case 6:
                    g(bVar2, a2, j2, l);
                    return true;
                case 7:
                    h(bVar2, a2, j2, l);
                    return true;
                case 8:
                    i(bVar2, a2, j2, l);
                    return true;
                default:
                    this.c.h(a2);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    private void a(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (i2 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        short j = (b2 & 8) != 0 ? (short) (this.c.j() & 255) : (short) 0;
        if ((b2 & 32) != 0) {
            a(bVar2, i2);
            i -= 5;
        }
        bVar2.a(z, i2, -1, a(a(i, b2, j), j, b2, i2));
    }

    private List<c> a(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.f1483d;
        aVar.f1485d = i;
        aVar.a = i;
        this.f1483d.f1486e = s;
        this.f1483d.b = b2;
        this.f1483d.c = i2;
        this.b.a();
        return this.b.b();
    }

    private void b(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (i2 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) != 0) {
            throw e.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short j = (b2 & 8) != 0 ? (short) (this.c.j() & 255) : (short) 0;
        bVar2.a(z, i2, this.c, a(i, b2, j));
        this.c.h(j);
    }

    private void c(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (i != 5) {
            throw e.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw e.b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        a(bVar2, i2);
    }

    private void a(b bVar, int i) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        int l = this.c.l();
        bVar2.a(i, l & Integer.MAX_VALUE, (this.c.j() & 255) + 1, (Integer.MIN_VALUE & l) != 0);
    }

    private void d(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (i != 4) {
            throw e.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw e.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int l = this.c.l();
        f.a.e.b a2 = f.a.e.b.a(l);
        if (a2 == null) {
            throw e.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(l));
        }
        bVar2.a(i2, a2);
    }

    private void e(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (i2 != 0) {
            throw e.b("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b2 & 1) != 0) {
            if (i != 0) {
                throw e.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            bVar2.a();
            return;
        }
        if (i % 6 != 0) {
            throw e.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        m mVar = new m();
        for (int i3 = 0; i3 < i; i3 += 6) {
            int k = this.c.k() & 65535;
            int l = this.c.l();
            if (k != 2) {
                if (k == 3) {
                    k = 4;
                } else if (k == 4) {
                    k = 7;
                    if (l < 0) {
                        throw e.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                    }
                } else if (k == 5 && (l < 16384 || l > 16777215)) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(l));
                }
            } else if (l != 0 && l != 1) {
                throw e.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
            }
            mVar.a(k, l);
        }
        bVar2.a(false, mVar);
    }

    private void f(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (i2 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short j = (b2 & 8) != 0 ? (short) (this.c.j() & 255) : (short) 0;
        bVar2.a(i2, this.c.l() & Integer.MAX_VALUE, a(a(i - 4, b2, j), j, b2, i2));
    }

    private void g(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (i != 8) {
            throw e.b("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw e.b("TYPE_PING streamId != 0", new Object[0]);
        }
        bVar2.a((b2 & 1) != 0, this.c.l(), this.c.l());
    }

    private void h(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (i < 8) {
            throw e.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw e.b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int l = this.c.l();
        int l2 = this.c.l();
        int i3 = i - 8;
        f.a.e.b a2 = f.a.e.b.a(l2);
        if (a2 == null) {
            throw e.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(l2));
        }
        g.f fVar = g.f.b;
        if (i3 > 0) {
            fVar = this.c.c(i3);
        }
        bVar2.a(l, a2, fVar);
    }

    private void i(b bVar, int i, byte b2, int i2) throws IOException {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (i != 4) {
            throw e.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long l = this.c.l() & 2147483647L;
        if (l == 0) {
            throw e.b("windowSizeIncrement was 0", Long.valueOf(l));
        }
        bVar2.a(i2, l);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a implements s {
        int a;
        byte b;
        int c;

        /* renamed from: d, reason: collision with root package name */
        int f1485d;

        /* renamed from: e, reason: collision with root package name */
        short f1486e;

        /* renamed from: f, reason: collision with root package name */
        private final g.e f1487f;

        @Override // g.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        a(g.e eVar) {
            this.f1487f = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
        }

        @Override // g.s
        public long a(g.c cVar, long j) throws IOException {
            while (true) {
                int i = this.f1485d;
                if (i == 0) {
                    this.f1487f.h(this.f1486e);
                    this.f1486e = (short) 0;
                    if ((this.b & 4) != 0) {
                        return -1L;
                    }
                    b();
                } else {
                    long a = this.f1487f.a(cVar, Math.min(j, i));
                    if (a == -1) {
                        return -1L;
                    }
                    this.f1485d = (int) (this.f1485d - a);
                    return a;
                }
            }
        }

        @Override // g.s
        public t a() {
            return this.f1487f.a();
        }

        private void b() throws IOException {
            int i = this.c;
            int a = h.a(this.f1487f);
            this.f1485d = a;
            this.a = a;
            byte j = (byte) (this.f1487f.j() & 255);
            this.b = (byte) (this.f1487f.j() & 255);
            if (h.a.isLoggable(Level.FINE)) {
                h.a.fine(e.a(true, this.c, this.a, j, this.b));
            }
            int l = this.f1487f.l() & Integer.MAX_VALUE;
            this.c = l;
            if (j != 9) {
                throw e.b("%s != TYPE_CONTINUATION", Byte.valueOf(j));
            }
            if (l != i) {
                throw e.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    static int a(g.e eVar) throws IOException {
        g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
        return (eVar2.j() & 255) | ((eVar2.j() & 255) << 16) | ((eVar2.j() & 255) << 8);
    }

    static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw e.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
