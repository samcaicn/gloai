package o.l0.k;

import java.util.Arrays;
import jxl.biff.BaseCompoundFile;

/* compiled from: Settings.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class k {
    public int a;
    public final int[] b = new int[10];

    public void a() {
        this.a = 0;
        Arrays.fill(this.b, 0);
    }

    public int b(int i2) {
        return this.b[i2];
    }

    public int c() {
        if ((this.a & 2) != 0) {
            return this.b[1];
        }
        return -1;
    }

    public int d() {
        if ((this.a & BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE) != 0) {
            return this.b[7];
        }
        return 65535;
    }

    public int e(int i2) {
        return (this.a & 16) != 0 ? this.b[4] : i2;
    }

    public int f(int i2) {
        return (this.a & 32) != 0 ? this.b[5] : i2;
    }

    public boolean g(int i2) {
        return ((1 << i2) & this.a) != 0;
    }

    public void h(k kVar) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (kVar.g(i2)) {
                i(i2, kVar.b(i2));
            }
        }
    }

    public k i(int i2, int i3) {
        if (i2 >= 0) {
            int[] iArr = this.b;
            if (i2 < iArr.length) {
                this.a = (1 << i2) | this.a;
                iArr[i2] = i3;
            }
        }
        return this;
    }

    public int j() {
        return Integer.bitCount(this.a);
    }
}
