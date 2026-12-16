package f.m.c.p.r.g.e;

import com.google.zxing.NotFoundException;

/* compiled from: AI013x0x1xDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class e extends i {
    public final String c;
    public final String d;

    public e(f.m.c.k.a aVar, String str, String str2) {
        super(aVar);
        this.c = str2;
        this.d = str;
    }

    @Override // f.m.c.p.r.g.e.j
    public String d() {
        if (c().l() == 84) {
            StringBuilder sb = new StringBuilder();
            f(sb, 8);
            j(sb, 48, 20);
            k(sb, 68);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // f.m.c.p.r.g.e.i
    public void h(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.d);
        sb.append(i / 100000);
        sb.append(')');
    }

    @Override // f.m.c.p.r.g.e.i
    public int i(int i) {
        return i % 100000;
    }

    public final void k(StringBuilder sb, int i) {
        int f2 = b().f(i, 16);
        if (f2 == 38400) {
            return;
        }
        sb.append('(');
        sb.append(this.c);
        sb.append(')');
        int i2 = f2 % 32;
        int i3 = f2 / 32;
        int i4 = (i3 % 12) + 1;
        int i5 = i3 / 12;
        if (i5 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i5);
        if (i4 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i4);
        if (i2 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i2);
    }
}
