package f.a0.a.w.a;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class i extends FilterInputStream implements DataInput {
    public i(e eVar) {
        super(eVar);
    }

    public static int a(byte b, byte b2, byte b3, byte b4) {
        return (b << BinaryMemcacheOpcodes.FLUSHQ) | ((b2 & 255) << 16) | ((b3 & 255) << 8) | (b4 & 255);
    }

    public final e c() {
        return (e) ((FilterInputStream) this).in;
    }

    public final byte d() {
        int read = ((FilterInputStream) this).in.read();
        if (-1 != read) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        return readUnsignedByte() != 0;
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        return (byte) readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        return (char) readUnsignedShort();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i2, int i3) {
        d.b(this, bArr, i2, i3);
    }

    @Override // java.io.DataInput
    public final int readInt() {
        byte d = d();
        byte d2 = d();
        return a(d(), d(), d2, d);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        throw new UnsupportedOperationException("readLine is not supported");
    }

    @Override // java.io.DataInput
    public final long readLong() {
        byte d = d();
        byte d2 = d();
        byte d3 = d();
        byte d4 = d();
        byte d5 = d();
        return ((d() & 255) << 56) | ((d() & 255) << 48) | ((d() & 255) << 40) | ((d5 & 255) << 32) | ((d4 & 255) << 24) | ((d3 & 255) << 16) | ((d2 & 255) << 8) | (d & 255);
    }

    @Override // java.io.DataInput
    public final short readShort() {
        return (short) readUnsignedShort();
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        return new DataInputStream(((FilterInputStream) this).in).readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        int read = ((FilterInputStream) this).in.read();
        if (read >= 0) {
            return read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        return a((byte) 0, (byte) 0, d(), d());
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i2) {
        return (int) ((FilterInputStream) this).in.skip(i2);
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) {
        d.b(this, bArr, 0, bArr.length);
    }
}
