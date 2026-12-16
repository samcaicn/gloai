package f.a0.a.z.c.a;

import f.a0.a.z.c.c.d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b {
    public static void a(d dVar, ByteArrayOutputStream byteArrayOutputStream) {
        List<f.a0.a.z.c.c.c> list;
        f.a0.a.z.c.c.a aVar = dVar.a;
        if (aVar == null || (list = aVar.a) == null || list.size() <= 0) {
            return;
        }
        for (f.a0.a.z.c.c.c cVar : dVar.a.a) {
            c cVar2 = dVar.c;
            if (cVar != null) {
                byte[] bArr = {0, 0};
                cVar2.d(byteArrayOutputStream, 33639248);
                cVar2.c(byteArrayOutputStream, 0);
                cVar2.c(byteArrayOutputStream, 0);
                cVar2.c(byteArrayOutputStream, 0);
                cVar2.c(byteArrayOutputStream, cVar.a);
                cVar2.c(byteArrayOutputStream, 2081);
                cVar2.c(byteArrayOutputStream, 545);
                cVar2.d(byteArrayOutputStream, (int) cVar.b);
                cVar2.d(byteArrayOutputStream, (int) cVar.c);
                cVar2.d(byteArrayOutputStream, (int) cVar.d);
                byte[] bArr2 = new byte[0];
                String str = cVar.f70h;
                if (str != null && str.trim().length() > 0) {
                    bArr2 = cVar.f70h.getBytes(Charset.forName("UTF-8"));
                }
                cVar2.c(byteArrayOutputStream, bArr2.length);
                int i2 = cVar.f68f;
                cVar2.c(byteArrayOutputStream, i2);
                cVar2.c(byteArrayOutputStream, 0);
                byteArrayOutputStream.write(bArr);
                byteArrayOutputStream.write(bArr);
                byteArrayOutputStream.write(bArr);
                byteArrayOutputStream.write(bArr);
                cVar2.d(byteArrayOutputStream, (int) cVar.f71i);
                if (bArr2.length > 0) {
                    byteArrayOutputStream.write(bArr2);
                }
                if (i2 > 0) {
                    byteArrayOutputStream.write(new byte[i2]);
                }
            } else {
                throw new IOException("input parameters is null, cannot write local file header");
            }
        }
    }
}
