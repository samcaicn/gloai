package n.a.a.b;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: StandardDecrypter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f implements c {
    public n.a.a.d.f a;
    public byte[] b = new byte[4];
    public n.a.a.b.h.b c;

    public f(n.a.a.d.f fVar, byte[] bArr) {
        if (fVar != null) {
            this.a = fVar;
            this.c = new n.a.a.b.h.b();
            b(bArr);
            return;
        }
        throw new ZipException("one of more of the input parameters were null in StandardDecryptor");
    }

    @Override // n.a.a.b.c
    public int a(byte[] bArr, int i2, int i3) {
        if (i2 < 0 || i3 < 0) {
            throw new ZipException("one of the input parameters were null in standard decrpyt data");
        }
        for (int i4 = 0; i4 < i3; i4++) {
            try {
                byte b = (byte) (((bArr[i4] & 255) ^ this.c.b()) & 255);
                this.c.d(b);
                bArr[i4] = b;
            } catch (Exception e) {
                throw new ZipException(e);
            }
        }
        return i3;
    }

    public void b(byte[] bArr) {
        byte[] e = this.a.e();
        byte[] bArr2 = this.b;
        bArr2[3] = (byte) (e[3] & 255);
        bArr2[2] = (byte) ((e[3] >> 8) & 255);
        bArr2[1] = (byte) ((e[3] >> 16) & 255);
        int i2 = 0;
        bArr2[0] = (byte) ((e[3] >> BinaryMemcacheOpcodes.FLUSHQ) & 255);
        if (bArr2[2] <= 0 && bArr2[1] <= 0 && bArr2[0] <= 0) {
            if (this.a.p() != null && this.a.p().length > 0) {
                this.c.c(this.a.p());
                try {
                    byte b = bArr[0];
                    while (i2 < 12) {
                        n.a.a.b.h.b bVar = this.c;
                        bVar.d((byte) (bVar.b() ^ b));
                        i2++;
                        if (i2 != 12) {
                            b = bArr[i2];
                        }
                    }
                    return;
                } catch (Exception e2) {
                    throw new ZipException(e2);
                }
            }
            throw new ZipException("Wrong password!", 5);
        }
        throw new IllegalStateException("Invalid CRC in File Header");
    }
}
