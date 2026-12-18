package o.l0.k;

import java.io.Closeable;
import java.io.EOFException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import o.l0.k.b;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;
import p.r;
import p.s;

/* compiled from: Http2Reader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class f implements Closeable {
    public static final Logger e = Logger.getLogger(c.class.getName());
    public final p.e a;
    public final a b;
    public final boolean c;
    public final b.a d;

    /* compiled from: Http2Reader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a implements r {
        public final p.e a;
        public int b;
        public byte c;
        public int d;
        public int e;

        /* renamed from: f, reason: collision with root package name */
        public short f399f;

        public a(p.e eVar) {
            this.a = eVar;
        }

        public final void a() {
            int i2 = this.d;
            int O = glide.O(this.a);
            this.e = O;
            this.b = O;
            byte readByte = (byte) (this.a.readByte() & 255);
            this.c = (byte) (this.a.readByte() & 255);
            Logger logger = glide.e_;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(c.b(true, this.d, this.b, readByte, this.c));
            }
            int readInt = this.a.readInt() & Integer.MAX_VALUE;
            this.d = readInt;
            if (readByte != 9) {
                c.d("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
                throw null;
            }
            if (readInt == i2) {
                return;
            }
            c.d("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }

        @Override // p.r
        public long b(p.c cVar, long j2) {
            while (true) {
                int i2 = this.e;
                if (i2 == 0) {
                    this.a.skip(this.f399f);
                    this.f399f = (short) 0;
                    if ((this.c & 4) != 0) {
                        return -1L;
                    }
                    a();
                } else {
                    long b = this.a.b(cVar, Math.min(j2, i2));
                    if (b == -1) {
                        return -1L;
                    }
                    this.e = (int) (this.e - b);
                    return b;
                }
            }
        }

        @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // p.r
        public s e() {
            return this.a.e();
        }
    }

    /* compiled from: Http2Reader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface b {
        void a();

        void b(boolean z, k kVar);

        void c(boolean z, int i2, int i3, List<o.l0.k.a> list);

        void d(int i2, long j2);

        void e(boolean z, int i2, p.e eVar, int i3);

        void f(boolean z, int i2, int i3);

        void g(int i2, int i3, int i4, boolean z);

        void h(int i2, ErrorCode errorCode);

        void i(int i2, int i3, List<o.l0.k.a> list);

        void j(int i2, ErrorCode errorCode, ByteString byteString);
    }

    public f(p.e eVar, boolean z) {
        this.a = eVar;
        this.c = z;
        a aVar = new a(eVar);
        this.b = aVar;
        this.d = new b.a(4096, aVar);
    }

    public static int O(p.e eVar) {
        return (eVar.readByte() & 255) | ((eVar.readByte() & 255) << 16) | ((eVar.readByte() & 255) << 8);
    }

    public static int a(int i2, byte b2, short s2) {
        if ((b2 & 8) != 0) {
            i2--;
        }
        if (s2 <= i2) {
            return (short) (i2 - s2);
        }
        c.d("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s2), Integer.valueOf(i2));
        throw null;
    }

    public final void K(b bVar, int i2, byte b2, int i3) {
        if (i3 == 0) {
            c.d("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
            throw null;
        }
        boolean z = (b2 & 1) != 0;
        if (!((b2 & 32) != 0)) {
            short readByte = (b2 & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
            bVar.e(z, i3, this.a, a(i2, b2, readByte));
            this.a.skip(readByte);
            return;
        }
        c.d("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        throw null;
    }

    public final void L(b bVar, int i2, byte b2, int i3) {
        if (i2 < 8) {
            c.d("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i2));
            throw null;
        }
        if (i3 == 0) {
            int readInt = this.a.readInt();
            int readInt2 = this.a.readInt();
            int i4 = i2 - 8;
            ErrorCode fromHttp2 = ErrorCode.fromHttp2(readInt2);
            if (fromHttp2 == null) {
                c.d("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
                throw null;
            }
            ByteString byteString = ByteString.EMPTY;
            if (i4 > 0) {
                byteString = this.a.h(i4);
            }
            bVar.j(readInt, fromHttp2, byteString);
            return;
        }
        c.d("TYPE_GOAWAY streamId != 0", new Object[0]);
        throw null;
    }

    public final List<o.l0.k.a> M(int i2, short s2, byte b2, int i3) {
        a aVar = this.b;
        aVar.e = i2;
        aVar.b = i2;
        aVar.f399f = s2;
        aVar.c = b2;
        aVar.d = i3;
        this.d.k();
        return this.d.e();
    }

    public final void N(b bVar, int i2, byte b2, int i3) {
        if (i3 != 0) {
            boolean z = (b2 & 1) != 0;
            short readByte = (b2 & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
            if ((b2 & 32) != 0) {
                Q(bVar, i3);
                i2 -= 5;
            }
            bVar.c(z, i3, -1, M(a(i2, b2, readByte), readByte, b2, i3));
            return;
        }
        c.d("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        throw null;
    }

    public final void P(b bVar, int i2, byte b2, int i3) {
        if (i2 != 8) {
            c.d("TYPE_PING length != 8: %s", Integer.valueOf(i2));
            throw null;
        }
        if (i3 == 0) {
            bVar.f((b2 & 1) != 0, this.a.readInt(), this.a.readInt());
            return;
        }
        c.d("TYPE_PING streamId != 0", new Object[0]);
        throw null;
    }

    public final void Q(b bVar, int i2) {
        int readInt = this.a.readInt();
        bVar.g(i2, readInt & Integer.MAX_VALUE, (this.a.readByte() & 255) + 1, (Integer.MIN_VALUE & readInt) != 0);
    }

    public final void R(b bVar, int i2, byte b2, int i3) {
        if (i2 != 5) {
            c.d("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i2));
            throw null;
        }
        if (i3 != 0) {
            Q(bVar, i3);
        } else {
            c.d("TYPE_PRIORITY streamId == 0", new Object[0]);
            throw null;
        }
    }

    public final void S(b bVar, int i2, byte b2, int i3) {
        if (i3 != 0) {
            short readByte = (b2 & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
            bVar.i(i3, this.a.readInt() & Integer.MAX_VALUE, M(a(i2 - 4, b2, readByte), readByte, b2, i3));
        } else {
            c.d("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
    }

    public final void T(b bVar, int i2, byte b2, int i3) {
        if (i2 != 4) {
            c.d("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i2));
            throw null;
        }
        if (i3 != 0) {
            int readInt = this.a.readInt();
            ErrorCode fromHttp2 = ErrorCode.fromHttp2(readInt);
            if (fromHttp2 != null) {
                bVar.h(i3, fromHttp2);
                return;
            } else {
                c.d("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt));
                throw null;
            }
        }
        c.d("TYPE_RST_STREAM streamId == 0", new Object[0]);
        throw null;
    }

    public final void U(b bVar, int i2, byte b2, int i3) {
        if (i3 != 0) {
            c.d("TYPE_SETTINGS streamId != 0", new Object[0]);
            throw null;
        }
        if ((b2 & 1) != 0) {
            if (i2 == 0) {
                bVar.a();
                return;
            } else {
                c.d("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                throw null;
            }
        }
        if (i2 % 6 != 0) {
            c.d("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i2));
            throw null;
        }
        k kVar = new k();
        for (int i4 = 0; i4 < i2; i4 += 6) {
            int readShort = this.a.readShort() & 65535;
            int readInt = this.a.readInt();
            if (readShort != 2) {
                if (readShort == 3) {
                    readShort = 4;
                } else if (readShort == 4) {
                    readShort = 7;
                    if (readInt < 0) {
                        c.d("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        throw null;
                    }
                } else if (readShort == 5 && (readInt < 16384 || readInt > 16777215)) {
                    c.d("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt));
                    throw null;
                }
            } else if (readInt != 0 && readInt != 1) {
                c.d("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                throw null;
            }
            kVar.i(readShort, readInt);
        }
        bVar.b(false, kVar);
    }

    public final void V(b bVar, int i2, byte b2, int i3) {
        if (i2 != 4) {
            c.d("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i2));
            throw null;
        }
        long readInt = this.a.readInt() & 2147483647L;
        if (readInt != 0) {
            bVar.d(i3, readInt);
        } else {
            c.d("windowSizeIncrement was 0", Long.valueOf(readInt));
            throw null;
        }
    }

    public boolean c(boolean z, b bVar) {
        try {
            this.a.F(9L);
            int O = O(this.a);
            if (O < 0 || O > 16384) {
                c.d("FRAME_SIZE_ERROR: %s", Integer.valueOf(O));
                throw null;
            }
            byte readByte = (byte) (this.a.readByte() & 255);
            if (z && readByte != 4) {
                c.d("Expected a SETTINGS frame but was %s", Byte.valueOf(readByte));
                throw null;
            }
            byte readByte2 = (byte) (this.a.readByte() & 255);
            int readInt = this.a.readInt() & Integer.MAX_VALUE;
            Logger logger = e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(c.b(true, readInt, O, readByte, readByte2));
            }
            switch (readByte) {
                case 0:
                    K(bVar, O, readByte2, readInt);
                    return true;
                case 1:
                    N(bVar, O, readByte2, readInt);
                    return true;
                case 2:
                    R(bVar, O, readByte2, readInt);
                    return true;
                case 3:
                    T(bVar, O, readByte2, readInt);
                    return true;
                case 4:
                    U(bVar, O, readByte2, readInt);
                    return true;
                case 5:
                    S(bVar, O, readByte2, readInt);
                    return true;
                case 6:
                    P(bVar, O, readByte2, readInt);
                    return true;
                case 7:
                    L(bVar, O, readByte2, readInt);
                    return true;
                case 8:
                    V(bVar, O, readByte2, readInt);
                    return true;
                default:
                    this.a.skip(O);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    public void d(b bVar) {
        if (this.c) {
            if (c(true, bVar)) {
                return;
            }
            c.d("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
        p.e eVar = this.a;
        ByteString byteString = c.a;
        ByteString h2 = eVar.h(byteString.size());
        Logger logger = e;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(o.l0.e.p("<< CONNECTION %s", h2.hex()));
        }
        if (byteString.equals(h2)) {
            return;
        }
        c.d("Expected a connection header but was %s", h2.utf8());
        throw null;
    }
}
