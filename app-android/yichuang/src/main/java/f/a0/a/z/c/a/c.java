package f.a0.a.z.c.a;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c {
    public final byte[] a = new byte[2];
    public final byte[] b = new byte[4];

    public static int b(byte[] bArr) {
        return ((bArr[1] & 255) << 8) | (bArr[0] & 255);
    }

    public static void e(byte[] bArr, int i2) {
        bArr[1] = (byte) (i2 >>> 8);
        bArr[0] = (byte) (i2 & 255);
    }

    public static int g(byte[] bArr) {
        return ((((bArr[3] & 255) << 8) | (bArr[2] & 255)) << 16) | (bArr[0] & 255) | ((bArr[1] & 255) << 8);
    }

    public static void h(byte[] bArr, int i2) {
        bArr[3] = (byte) (i2 >>> 24);
        bArr[2] = (byte) (i2 >>> 16);
        bArr[1] = (byte) (i2 >>> 8);
        bArr[0] = (byte) (i2 & 255);
    }

    public final int a(RandomAccessFile randomAccessFile) {
        randomAccessFile.readFully(this.b);
        return g(this.b);
    }

    public final void c(ByteArrayOutputStream byteArrayOutputStream, int i2) {
        e(this.a, i2);
        byteArrayOutputStream.write(this.a);
    }

    public final void d(OutputStream outputStream, int i2) {
        h(this.b, i2);
        outputStream.write(this.b);
    }

    public final int f(RandomAccessFile randomAccessFile) {
        randomAccessFile.readFully(this.a);
        return b(this.a);
    }
}
