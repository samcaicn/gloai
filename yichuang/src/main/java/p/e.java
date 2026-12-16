package p;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;

/* compiled from: BufferedSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface e extends r, ReadableByteChannel {
    byte[] A(long j2);

    short C();

    long D();

    long E(q qVar);

    void F(long j2);

    long H(byte b);

    long I();

    int J(l lVar);

    @Deprecated
    c buffer();

    InputStream f();

    String g(long j2);

    c getBuffer();

    ByteString h(long j2);

    long k(ByteString byteString);

    boolean m();

    long n(ByteString byteString);

    long p();

    String q(long j2);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    short readShort();

    String s(Charset charset);

    void skip(long j2);

    boolean x(long j2);

    String y();

    int z();
}
