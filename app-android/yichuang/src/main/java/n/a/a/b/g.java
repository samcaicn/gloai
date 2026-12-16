package n.a.a.b;

import java.util.Objects;
import java.util.Random;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: StandardEncrypter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class g implements d {
    public n.a.a.b.h.b a;
    public byte[] b;

    public g(char[] cArr, int i2) {
        if (cArr != null && cArr.length > 0) {
            this.a = new n.a.a.b.h.b();
            this.b = new byte[12];
            f(cArr, i2);
            return;
        }
        throw new ZipException("input password is null or empty in standard encrpyter constructor");
    }

    @Override // n.a.a.b.d
    public int a(byte[] bArr, int i2, int i3) {
        if (i3 < 0) {
            throw new ZipException("invalid length specified to decrpyt data");
        }
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            try {
                bArr[i4] = b(bArr[i4]);
            } catch (Exception e) {
                throw new ZipException(e);
            }
        }
        return i3;
    }

    public byte b(byte b) {
        byte b2 = (byte) ((this.a.b() & 255) ^ b);
        this.a.d(b);
        return b2;
    }

    public int c(byte[] bArr) {
        Objects.requireNonNull(bArr);
        int length = bArr.length;
        a(bArr, 0, length);
        return length;
    }

    public byte[] d(int i2) {
        if (i2 > 0) {
            byte[] bArr = new byte[i2];
            Random random = new Random();
            for (int i3 = 0; i3 < i2; i3++) {
                bArr[i3] = b((byte) random.nextInt(256));
            }
            return bArr;
        }
        throw new ZipException("size is either 0 or less than 0, cannot generate header for standard encryptor");
    }

    public byte[] e() {
        return this.b;
    }

    public final void f(char[] cArr, int i2) {
        if (cArr != null && cArr.length > 0) {
            this.a.c(cArr);
            this.b = d(12);
            this.a.c(cArr);
            byte[] bArr = this.b;
            bArr[11] = (byte) (i2 >>> 24);
            bArr[10] = (byte) (i2 >>> 16);
            if (bArr.length >= 12) {
                c(bArr);
                return;
            }
            throw new ZipException("invalid header bytes generated, cannot perform standard encryption");
        }
        throw new ZipException("input password is null or empty, cannot initialize standard encrypter");
    }
}
