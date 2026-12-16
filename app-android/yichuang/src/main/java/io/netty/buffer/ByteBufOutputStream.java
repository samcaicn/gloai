package io.netty.buffer;

import io.netty.util.CharsetUtil;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class ByteBufOutputStream extends OutputStream implements DataOutput {
    private final ByteBuf buffer;
    private final int startIndex;
    private final DataOutputStream utf8out = new DataOutputStream(this);

    public ByteBufOutputStream(ByteBuf byteBuf) {
        Objects.requireNonNull(byteBuf, "buffer");
        this.buffer = byteBuf;
        this.startIndex = byteBuf.writerIndex();
    }

    public ByteBuf buffer() {
        return this.buffer;
    }

    @Override // java.io.OutputStream
    public void write(int i2) {
        this.buffer.writeByte(i2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.buffer.writeBytes(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return;
        }
        this.buffer.writeBytes(bArr, i2, i3);
    }

    @Override // java.io.DataOutput
    public void writeBoolean(boolean z) {
        this.buffer.writeBoolean(z);
    }

    @Override // java.io.DataOutput
    public void writeByte(int i2) {
        this.buffer.writeByte(i2);
    }

    @Override // java.io.DataOutput
    public void writeBytes(String str) {
        this.buffer.writeCharSequence(str, CharsetUtil.US_ASCII);
    }

    @Override // java.io.DataOutput
    public void writeChar(int i2) {
        this.buffer.writeChar(i2);
    }

    @Override // java.io.DataOutput
    public void writeChars(String str) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            this.buffer.writeChar(str.charAt(i2));
        }
    }

    @Override // java.io.DataOutput
    public void writeDouble(double d2) {
        this.buffer.writeDouble(d2);
    }

    @Override // java.io.DataOutput
    public void writeFloat(float f2) {
        this.buffer.writeFloat(f2);
    }

    @Override // java.io.DataOutput
    public void writeInt(int i2) {
        this.buffer.writeInt(i2);
    }

    @Override // java.io.DataOutput
    public void writeLong(long j2) {
        this.buffer.writeLong(j2);
    }

    @Override // java.io.DataOutput
    public void writeShort(int i2) {
        this.buffer.writeShort((short) i2);
    }

    @Override // java.io.DataOutput
    public void writeUTF(String str) {
        this.utf8out.writeUTF(str);
    }

    public int writtenBytes() {
        return this.buffer.writerIndex() - this.startIndex;
    }
}
