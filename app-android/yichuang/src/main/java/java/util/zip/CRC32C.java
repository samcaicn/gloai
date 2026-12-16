package java.util.zip;

import java.lang.ref.Reference;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import jdk.internal.misc.Unsafe;
import sun.nio.ch.DirectBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class CRC32C implements Checksum {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int[] byteTable;
    private int crc = -1;
    private static final int CRC32C_POLY = 517762881;
    private static final int REVERSED_CRC32C_POLY = Integer.reverse(CRC32C_POLY);
    private static final Unsafe UNSAFE = Unsafe.getUnsafe();
    private static final int[][] byteTables = (int[][]) Array.newInstance(Integer.TYPE, 8, 256);
    private static final int[] byteTable0 = byteTables[0];
    private static final int[] byteTable1 = byteTables[1];
    private static final int[] byteTable2 = byteTables[2];
    private static final int[] byteTable3 = byteTables[3];
    private static final int[] byteTable4 = byteTables[4];
    private static final int[] byteTable5 = byteTables[5];
    private static final int[] byteTable6 = byteTables[6];
    private static final int[] byteTable7 = byteTables[7];

    static {
        for (int index = 0; index < byteTables[0].length; index++) {
            int r = index;
            for (int i = 0; i < 8; i++) {
                if ((r & 1) != 0) {
                    r = (r >>> 1) ^ REVERSED_CRC32C_POLY;
                } else {
                    r >>>= 1;
                }
            }
            byteTables[0][index] = r;
        }
        for (int index2 = 0; index2 < byteTables[0].length; index2++) {
            int r2 = byteTables[0][index2];
            for (int k = 1; k < byteTables.length; k++) {
                r2 = byteTables[0][r2 & 255] ^ (r2 >>> 8);
                byteTables[k][index2] = r2;
            }
        }
        if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            byteTable = byteTables[0];
            return;
        }
        byteTable = new int[byteTable0.length];
        System.arraycopy((Object) byteTable0, 0, (Object) byteTable, 0, byteTable0.length);
        for (int[] table : byteTables) {
            for (int index3 = 0; index3 < table.length; index3++) {
                table[index3] = Integer.reverseBytes(table[index3]);
            }
        }
    }

    @Override // java.util.zip.Checksum
    public void update(int b) {
        this.crc = (this.crc >>> 8) ^ byteTable[(this.crc ^ (b & 255)) & 255];
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] b, int off, int len) {
        if (b == null) {
            throw new NullPointerException();
        }
        if (off < 0 || len < 0 || off > b.length - len) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.crc = updateBytes(this.crc, b, off, off + len);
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
                this.crc = updateDirectByteBuffer(this.crc, ((DirectBuffer) byteBuffer).address(), pos, limit);
            } finally {
                Reference.reachabilityFence(byteBuffer);
            }
        } else if (byteBuffer.hasArray()) {
            this.crc = updateBytes(this.crc, byteBuffer.array(), byteBuffer.arrayOffset() + pos, byteBuffer.arrayOffset() + limit);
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
        this.crc = -1;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        return (~this.crc) & 4294967295L;
    }

    private static int updateBytes(int crc, byte[] b, int off, int end) {
        int firstHalf;
        int secondHalf;
        int i;
        int i2;
        if (end - off >= 8 && Unsafe.ARRAY_BYTE_INDEX_SCALE == 1) {
            int alignLength = (8 - ((Unsafe.ARRAY_BYTE_BASE_OFFSET + off) & 7)) & 7;
            int alignEnd = off + alignLength;
            while (off < alignEnd) {
                crc = (crc >>> 8) ^ byteTable[(b[off] ^ crc) & 255];
                off++;
            }
            if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                crc = Integer.reverseBytes(crc);
            }
            while (off < end - 8) {
                if (Unsafe.ADDRESS_SIZE == 4) {
                    firstHalf = UNSAFE.getInt(b, Unsafe.ARRAY_BYTE_BASE_OFFSET + off);
                    secondHalf = UNSAFE.getInt(b, Unsafe.ARRAY_BYTE_BASE_OFFSET + off + 4);
                } else {
                    long value = UNSAFE.getLong(b, Unsafe.ARRAY_BYTE_BASE_OFFSET + off);
                    if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                        int firstHalf2 = (int) value;
                        int i3 = (int) (value >>> 32);
                        firstHalf = firstHalf2;
                        secondHalf = i3;
                    } else {
                        int firstHalf3 = (int) (value >>> 32);
                        int i4 = (int) value;
                        firstHalf = firstHalf3;
                        secondHalf = i4;
                    }
                }
                int crc2 = crc ^ firstHalf;
                if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                    i = (((((byteTable7[crc2 & 255] ^ byteTable6[(crc2 >>> 8) & 255]) ^ byteTable5[(crc2 >>> 16) & 255]) ^ byteTable4[crc2 >>> 24]) ^ byteTable3[secondHalf & 255]) ^ byteTable2[(secondHalf >>> 8) & 255]) ^ byteTable1[(secondHalf >>> 16) & 255];
                    i2 = byteTable0[secondHalf >>> 24];
                } else {
                    i = (((((byteTable0[secondHalf & 255] ^ byteTable1[(secondHalf >>> 8) & 255]) ^ byteTable2[(secondHalf >>> 16) & 255]) ^ byteTable3[secondHalf >>> 24]) ^ byteTable4[crc2 & 255]) ^ byteTable5[(crc2 >>> 8) & 255]) ^ byteTable6[(crc2 >>> 16) & 255];
                    i2 = byteTable7[crc2 >>> 24];
                }
                crc = i ^ i2;
                off += 8;
            }
            if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                crc = Integer.reverseBytes(crc);
            }
        }
        while (off < end) {
            crc = (crc >>> 8) ^ byteTable[(b[off] ^ crc) & 255];
            off++;
        }
        return crc;
    }

    private static int updateDirectByteBuffer(int crc, long address, int off, int end) {
        int i;
        int i2;
        if (end - off >= 8) {
            int alignLength = (8 - ((int) ((off + address) & 7))) & 7;
            int alignEnd = off + alignLength;
            while (off < alignEnd) {
                crc = (crc >>> 8) ^ byteTable[(UNSAFE.getByte(off + address) ^ crc) & 255];
                off++;
            }
            if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                crc = Integer.reverseBytes(crc);
            }
            while (off <= end - 8) {
                int firstHalf = UNSAFE.getInt(off + address);
                int secondHalf = UNSAFE.getInt(off + address + 4);
                int crc2 = crc ^ firstHalf;
                if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                    i = (((((byteTable7[crc2 & 255] ^ byteTable6[(crc2 >>> 8) & 255]) ^ byteTable5[(crc2 >>> 16) & 255]) ^ byteTable4[crc2 >>> 24]) ^ byteTable3[secondHalf & 255]) ^ byteTable2[(secondHalf >>> 8) & 255]) ^ byteTable1[(secondHalf >>> 16) & 255];
                    i2 = byteTable0[secondHalf >>> 24];
                } else {
                    i = (((((byteTable0[secondHalf & 255] ^ byteTable1[(secondHalf >>> 8) & 255]) ^ byteTable2[(secondHalf >>> 16) & 255]) ^ byteTable3[secondHalf >>> 24]) ^ byteTable4[crc2 & 255]) ^ byteTable5[(crc2 >>> 8) & 255]) ^ byteTable6[(crc2 >>> 16) & 255];
                    i2 = byteTable7[crc2 >>> 24];
                }
                crc = i ^ i2;
                off += 8;
            }
            if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                crc = Integer.reverseBytes(crc);
            }
        }
        while (off < end) {
            crc = (crc >>> 8) ^ byteTable[(UNSAFE.getByte(off + address) ^ crc) & 255];
            off++;
        }
        return crc;
    }
}
