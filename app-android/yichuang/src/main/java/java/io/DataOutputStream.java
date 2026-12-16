package java.io;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class DataOutputStream extends FilterOutputStream implements DataOutput {
    private byte[] bytearr;
    private byte[] writeBuffer;
    protected int written;

    public DataOutputStream(OutputStream out) {
        super(out);
        this.bytearr = null;
        this.writeBuffer = new byte[8];
    }

    private void incCount(int value) {
        int temp = this.written + value;
        if (temp < 0) {
            temp = Integer.MAX_VALUE;
        }
        this.written = temp;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(int b) throws IOException {
        this.out.write(b);
        incCount(1);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] b, int off, int len) throws IOException {
        this.out.write(b, off, len);
        incCount(len);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // java.io.DataOutput
    public final void writeBoolean(boolean z) throws IOException {
        this.out.write(z ? 1 : 0);
        incCount(1);
    }

    @Override // java.io.DataOutput
    public final void writeByte(int v) throws IOException {
        this.out.write(v);
        incCount(1);
    }

    @Override // java.io.DataOutput
    public final void writeShort(int v) throws IOException {
        this.out.write((v >>> 8) & 255);
        this.out.write((v >>> 0) & 255);
        incCount(2);
    }

    @Override // java.io.DataOutput
    public final void writeChar(int v) throws IOException {
        this.out.write((v >>> 8) & 255);
        this.out.write((v >>> 0) & 255);
        incCount(2);
    }

    @Override // java.io.DataOutput
    public final void writeInt(int v) throws IOException {
        this.out.write((v >>> 24) & 255);
        this.out.write((v >>> 16) & 255);
        this.out.write((v >>> 8) & 255);
        this.out.write((v >>> 0) & 255);
        incCount(4);
    }

    @Override // java.io.DataOutput
    public final void writeLong(long v) throws IOException {
        this.writeBuffer[0] = (byte) (v >>> 56);
        this.writeBuffer[1] = (byte) (v >>> 48);
        this.writeBuffer[2] = (byte) (v >>> 40);
        this.writeBuffer[3] = (byte) (v >>> 32);
        this.writeBuffer[4] = (byte) (v >>> 24);
        this.writeBuffer[5] = (byte) (v >>> 16);
        this.writeBuffer[6] = (byte) (v >>> 8);
        this.writeBuffer[7] = (byte) (v >>> 0);
        this.out.write(this.writeBuffer, 0, 8);
        incCount(8);
    }

    @Override // java.io.DataOutput
    public final void writeFloat(float v) throws IOException {
        writeInt(Float.floatToIntBits(v));
    }

    @Override // java.io.DataOutput
    public final void writeDouble(double v) throws IOException {
        writeLong(Double.doubleToLongBits(v));
    }

    @Override // java.io.DataOutput
    public final void writeBytes(String s) throws IOException {
        int len = s.length();
        for (int i = 0; i < len; i++) {
            this.out.write((byte) s.charAt(i));
        }
        incCount(len);
    }

    @Override // java.io.DataOutput
    public final void writeChars(String s) throws IOException {
        int len = s.length();
        for (int i = 0; i < len; i++) {
            int v = s.charAt(i);
            this.out.write((v >>> 8) & 255);
            this.out.write((v >>> 0) & 255);
        }
        int i2 = len * 2;
        incCount(i2);
    }

    @Override // java.io.DataOutput
    public final void writeUTF(String str) throws IOException {
        writeUTF(str, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int writeUTF(String str, DataOutput out) throws IOException {
        byte[] bytearr;
        int strlen = str.length();
        int utflen = 0;
        for (int i = 0; i < strlen; i++) {
            int c = str.charAt(i);
            if (c >= 1 && c <= 127) {
                utflen++;
            } else if (c > 2047) {
                utflen += 3;
            } else {
                utflen += 2;
            }
        }
        if (utflen > 65535) {
            throw new UTFDataFormatException("encoded string too long: " + utflen + " bytes");
        }
        if (out instanceof DataOutputStream) {
            DataOutputStream dos = (DataOutputStream) out;
            if (dos.bytearr == null || dos.bytearr.length < utflen + 2) {
                dos.bytearr = new byte[(utflen * 2) + 2];
            }
            bytearr = dos.bytearr;
        } else {
            bytearr = new byte[utflen + 2];
        }
        int count = 0 + 1;
        bytearr[0] = (byte) ((utflen >>> 8) & 255);
        int count2 = count + 1;
        bytearr[count] = (byte) ((utflen >>> 0) & 255);
        int i2 = 0;
        while (i2 < strlen) {
            int c2 = str.charAt(i2);
            if (c2 < 1 || c2 > 127) {
                break;
            }
            bytearr[count2] = (byte) c2;
            i2++;
            count2++;
        }
        while (i2 < strlen) {
            int c3 = str.charAt(i2);
            if (c3 >= 1 && c3 <= 127) {
                bytearr[count2] = (byte) c3;
                count2++;
            } else if (c3 > 2047) {
                int count3 = count2 + 1;
                bytearr[count2] = (byte) (((c3 >> 12) & 15) | 224);
                int count4 = count3 + 1;
                bytearr[count3] = (byte) (((c3 >> 6) & 63) | 128);
                bytearr[count4] = (byte) (((c3 >> 0) & 63) | 128);
                count2 = count4 + 1;
            } else {
                int count5 = count2 + 1;
                bytearr[count2] = (byte) (((c3 >> 6) & 31) | 192);
                count2 = count5 + 1;
                bytearr[count5] = (byte) (((c3 >> 0) & 63) | 128);
            }
            i2++;
        }
        out.write(bytearr, 0, utflen + 2);
        return utflen + 2;
    }

    public final int size() {
        return this.written;
    }
}
