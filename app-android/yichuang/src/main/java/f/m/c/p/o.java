package f.m.c.p;

import com.google.zxing.ReaderException;

/* compiled from: UPCEANExtensionSupport.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class o {
    public static final int[] c = {1, 1, 2};
    public final m a = new m();
    public final n b = new n();

    public f.m.c.f a(int i, f.m.c.k.a aVar, int i2) {
        int[] m = p.m(aVar, i2, false, c);
        try {
            return this.b.b(i, aVar, m);
        } catch (ReaderException unused) {
            return this.a.b(i, aVar, m);
        }
    }
}
