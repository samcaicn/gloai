package java.util.zip;

import dalvik.annotation.optimization.CriticalNative;
import java.lang.ref.Reference;
import java.nio.ByteBuffer;
import java.util.Objects;
import sun.nio.ch.DirectBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class CRC32 implements Checksum {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int crc;

    @CriticalNative
    private static native int update(int i, int i2);

    private static native int updateByteBuffer0(int i, long j, int i2, int i3);

    private static native int updateBytes0(int i, byte[] bArr, int i2, int i3);

    @Override // java.util.zip.Checksum
    public void update(int b) {
        this.crc = update(this.crc, b);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] b, int off, int len) {
        if (b == null) {
            throw new NullPointerException();
        }
        if (off < 0 || len < 0 || off > b.length - len) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.crc = updateBytes(this.crc, b, off, len);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] b) {
        this.crc = updateBytes(this.crc, b, 0, b.length);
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
                this.crc = updateByteBuffer(this.crc, ((DirectBuffer) byteBuffer).address(), pos, rem);
            } finally {
                Reference.reachabilityFence(byteBuffer);
            }
        } else if (byteBuffer.hasArray()) {
            this.crc = updateBytes(this.crc, byteBuffer.array(), byteBuffer.arrayOffset() + pos, rem);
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
        this.crc = 0;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        return this.crc & 4294967295L;
    }

    private static int updateBytes(int crc, byte[] b, int off, int len) {
        updateBytesCheck(b, off, len);
        return updateBytes0(crc, b, off, len);
    }

    private static void updateBytesCheck(byte[] b, int off, int len) {
        if (len <= 0) {
            return;
        }
        Objects.requireNonNull(b);
        if (off < 0 || off >= b.length) {
            throw new ArrayIndexOutOfBoundsException(off);
        }
        int endIndex = (off + len) - 1;
        if (endIndex < 0 || endIndex >= b.length) {
            throw new ArrayIndexOutOfBoundsException(endIndex);
        }
    }

    private static int updateByteBuffer(int alder, long addr, int off, int len) {
        updateByteBufferCheck(addr);
        return updateByteBuffer0(alder, addr, off, len);
    }

    private static void updateByteBufferCheck(long addr) {
        if (addr == 0) {
            throw new NullPointerException();
        }
    }
}
