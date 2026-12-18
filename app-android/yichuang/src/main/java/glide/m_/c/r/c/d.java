package glide.m_.c.r.c;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Map;

/* compiled from: Decoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d {
    public final glide.m_.c.k.m.c a = new glide.m_.c.k.m.c(glide.m_.c.k.m.a.l);

    public final void a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    public glide.m_.c.k.d b(glide.m_.c.k.b bVar, Map<DecodeHintType, ?> map) {
        ChecksumException e;
        a aVar = new a(bVar);
        Throwable th = null;
        try {
            return c(aVar, map);
        } catch (ChecksumException e2) {
            e = e2;
            try {
                aVar.f();
                aVar.g(true);
                aVar.e();
                aVar.d();
                aVar.b();
                glide.m_.c.k.d c = c(aVar, map);
                c.m(new f(true));
                return c;
            } catch (FormatException | ChecksumException e3) {
                if (th != null) {
                    throw th;
                }
                if (e != null) {
                    throw e;
                }
                throw e3;
            }
        } catch (FormatException e4) {
            e = null;
            th = e4;
            aVar.f();
            aVar.g(true);
            aVar.e();
            aVar.d();
            aVar.b();
            glide.m_.c.k.d c2 = c(aVar, map);
            c2.m(new f(true));
            return c2;
        }
    }

    public final glide.m_.c.k.d c(a aVar, Map<DecodeHintType, ?> map) {
        g e = aVar.e();
        ErrorCorrectionLevel d = aVar.d().d();
        b[] b = b.b(aVar.c(), e, d);
        int i = 0;
        for (b bVar : b) {
            i += bVar.c();
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (b bVar2 : b) {
            byte[] a = bVar2.a();
            int c = bVar2.c();
            a(a, c);
            int i3 = 0;
            while (i3 < c) {
                bArr[i2] = a[i3];
                i3++;
                i2++;
            }
        }
        return c.a(bArr, e, d, map);
    }
}
