package p;

import java.nio.channels.WritableByteChannel;
import okio.ByteString;

/* compiled from: BufferedSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface d extends q, WritableByteChannel {
    d B(ByteString byteString);

    d G(long j2);

    c buffer();

    @Override // p.q, java.io.Flushable
    void flush();

    d i();

    d j(long j2);

    d l(int i2);

    d o();

    d r(String str);

    d u(String str, int i2, int i3);

    long v(r rVar);

    d w(long j2);

    d write(byte[] bArr);

    d write(byte[] bArr, int i2, int i3);

    d writeByte(int i2);

    d writeInt(int i2);

    d writeShort(int i2);
}
