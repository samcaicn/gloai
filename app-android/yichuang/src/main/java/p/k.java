package p;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* compiled from: Okio.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class k {
    public static final Logger a = Logger.getLogger(k.class.getName());

    /* compiled from: Okio.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements q {
        public final /* synthetic */ s a;
        public final /* synthetic */ OutputStream b;

        public a(s sVar, OutputStream outputStream) {
            this.a = sVar;
            this.b = outputStream;
        }

        @Override // p.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.b.close();
        }

        @Override // p.q
        public s e() {
            return this.a;
        }

        @Override // p.q, java.io.Flushable
        public void flush() {
            this.b.flush();
        }

        @Override // p.q
        public void t(p.c cVar, long j2) {
            t.b(cVar.b, 0L, j2);
            while (j2 > 0) {
                this.a.f();
                o oVar = cVar.a;
                int min = (int) Math.min(j2, oVar.c - oVar.b);
                this.b.write(oVar.a, oVar.b, min);
                int i2 = oVar.b + min;
                oVar.b = i2;
                long j3 = min;
                j2 -= j3;
                cVar.b -= j3;
                if (i2 == oVar.c) {
                    cVar.a = oVar.b();
                    p.a(oVar);
                }
            }
        }

        public String toString() {
            return "sink(" + this.b + ")";
        }
    }

    /* compiled from: Okio.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b implements r {
        public final /* synthetic */ s a;
        public final /* synthetic */ InputStream b;

        public b(s sVar, InputStream inputStream) {
            this.a = sVar;
            this.b = inputStream;
        }

        @Override // p.r
        public long b(p.c cVar, long j2) {
            if (j2 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j2);
            }
            if (j2 == 0) {
                return 0L;
            }
            try {
                this.a.f();
                o h0 = cVar.h0(1);
                int read = this.b.read(h0.a, h0.c, (int) Math.min(j2, 8192 - h0.c));
                if (read == -1) {
                    return -1L;
                }
                h0.c += read;
                long j3 = read;
                cVar.b += j3;
                return j3;
            } catch (AssertionError e) {
                if (k.e(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.b.close();
        }

        @Override // p.r
        public s e() {
            return this.a;
        }

        public String toString() {
            return "source(" + this.b + ")";
        }
    }

    /* compiled from: Okio.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c implements q {
        @Override // p.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // p.q
        public s e() {
            return s.d;
        }

        @Override // p.q, java.io.Flushable
        public void flush() {
        }

        @Override // p.q
        public void t(p.c cVar, long j2) {
            cVar.skip(j2);
        }
    }

    /* compiled from: Okio.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class d extends p.a {

        /* renamed from: k, reason: collision with root package name */
        public final /* synthetic */ Socket f461k;

        public d(Socket socket) {
            this.f461k = socket;
        }

        @Override // p.a
        public IOException o(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(RtspHeaders.Values.TIMEOUT);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // p.a
        public void t() {
            try {
                this.f461k.close();
            } catch (AssertionError e) {
                if (k.e(e)) {
                    k.a.log(Level.WARNING, "Failed to close timed out socket " + this.f461k, (Throwable) e);
                    return;
                }
                throw e;
            } catch (Exception e2) {
                k.a.log(Level.WARNING, "Failed to close timed out socket " + this.f461k, (Throwable) e2);
            }
        }
    }

    public static q a(File file) {
        if (file != null) {
            return g(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static q b() {
        return new c();
    }

    public static p.d c(q qVar) {
        return new m(qVar);
    }

    public static e d(r rVar) {
        return new n(rVar);
    }

    public static boolean e(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static q f(File file) {
        if (file != null) {
            return g(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static q g(OutputStream outputStream) {
        return h(outputStream, new s());
    }

    public static q h(OutputStream outputStream, s sVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (sVar != null) {
            return new a(sVar, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static q i(Socket socket) {
        if (socket != null) {
            if (socket.getOutputStream() != null) {
                p.a n2 = n(socket);
                return n2.r(h(socket.getOutputStream(), n2));
            }
            throw new IOException("socket's output stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static r j(File file) {
        if (file != null) {
            return k(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static r k(InputStream inputStream) {
        return l(inputStream, new s());
    }

    public static r l(InputStream inputStream, s sVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (sVar != null) {
            return new b(sVar, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static r m(Socket socket) {
        if (socket != null) {
            if (socket.getInputStream() != null) {
                p.a n2 = n(socket);
                return n2.s(l(socket.getInputStream(), n2));
            }
            throw new IOException("socket's input stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static p.a n(Socket socket) {
        return new d(socket);
    }
}
