package n.a.a.c;

import java.io.OutputStream;
import n.a.a.d.l;

/* compiled from: ZipOutputStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class i extends d {
    public i(OutputStream outputStream, l lVar) {
        super(outputStream, lVar);
    }

    @Override // java.io.OutputStream
    public void write(int i2) {
        write(new byte[]{(byte) i2}, 0, 1);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // n.a.a.c.d, n.a.a.c.c, java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) {
        this.f143i.update(bArr, i2, i3);
        T(i3);
        super.write(bArr, i2, i3);
    }
}
