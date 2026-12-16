package java.util.zip;

import java.lang.ref.Reference;
import java.nio.ByteBuffer;
import sun.nio.ch.DirectBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Adler32 implements Checksum {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int adler = 1;

    private static native int update(int i, int i2);

    private static native int updateByteBuffer(int i, long j, int i2, int i3);

    private static native int updateBytes(int i, byte[] bArr, int i2, int i3);

    @Override // java.util.zip.Checksum
    public void update(int b) {
        this.adler = update(this.adler, b);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] b, int off, int len) {
        if (b == null) {
            throw new NullPointerException();
        }
        if (off < 0 || len < 0 || off > b.length - len) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.adler = updateBytes(this.adler, b, off, len);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] b) {
        this.adler = updateBytes(this.adler, b, 0, b.length);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.zip.Checksum
    public void update(ByteBuffer byteBuffer) {
        int pos = byteBuffer.position();
        int limit = byteBuffer.limit();
        int rem = limit - pos;
        if (rem <= 0) {
            return;
        }
        if (byteBuffer.isDirect()) {
            try {
                this.adler = updateByteBuffer(this.adler, ((DirectBuffer) byteBuffer).address(), pos, rem);
            } finally {
                Reference.reachabilityFence(byteBuffer);
            }
        } else if (byteBuffer.hasArray()) {
            this.adler = updateBytes(this.adler, byteBuffer.array(), byteBuffer.arrayOffset() + pos, rem);
        } else {
            byte[] b = new byte[Math.min(byteBuffer.remaining(), 4096)];
            while (byteBuffer.hasRemaining()) {
                int length = Math.min(byteBuffer.remaining(), b.length);
                byteBuffer.get(b, 0, length);
                update(b, 0, length);
            }
        }
        byteBuffer.position(limit);
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        this.adler = 1;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        return this.adler & 4294967295L;
    }
}
