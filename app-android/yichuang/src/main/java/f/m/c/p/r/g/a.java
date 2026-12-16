package f.m.c.p.r.g;

import java.util.List;

/* compiled from: BitArrayBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a {
    public static f.m.c.k.a a(List<b> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).d() == null) {
            size--;
        }
        f.m.c.k.a aVar = new f.m.c.k.a(size * 12);
        int i = 0;
        int b = list.get(0).d().b();
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & b) != 0) {
                aVar.q(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            b bVar = list.get(i3);
            int b2 = bVar.c().b();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & b2) != 0) {
                    aVar.q(i);
                }
                i++;
            }
            if (bVar.d() != null) {
                int b3 = bVar.d().b();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & b3) != 0) {
                        aVar.q(i);
                    }
                    i++;
                }
            }
        }
        return aVar;
    }
}
