package g;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* compiled from: BufferedSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface d extends r, WritableByteChannel {
    long a(s sVar) throws IOException;

    d b(f fVar) throws IOException;

    d b(String str) throws IOException;

    c c();

    d c(byte[] bArr) throws IOException;

    d c(byte[] bArr, int i, int i2) throws IOException;

    OutputStream d();

    d f() throws IOException;

    @Override // g.r, java.io.Flushable
    void flush() throws IOException;

    d h(int i) throws IOException;

    d i(int i) throws IOException;

    d j(int i) throws IOException;

    d k(int i) throws IOException;

    d m(long j) throws IOException;

    d n(long j) throws IOException;

    d o(long j) throws IOException;

    d y() throws IOException;
}
