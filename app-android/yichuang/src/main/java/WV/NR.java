package WV;

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NR {
    public final int[] a;
    public final KR b;
    public KR c;
    public int d;
    public int e;
    public int f;

    public NR(int[] iArr) {
        this.a = iArr;
        KR kr = new KR(-1, -1);
        this.b = kr;
        this.c = kr;
    }

    public final void a() {
        KR kr = this.c.c;
        if (kr != null) {
            this.c = kr;
        } else {
            this.c = this.b;
            int i = this.e;
            if (i > 0) {
                this.e = i - 1;
            }
            if (this.f > 0) {
                this.d++;
            }
        }
        d();
    }

    public final void b(KR kr, StringBuilder sb) {
        for (KR kr2 : kr.d.values()) {
            sb.append("  ");
            sb.append(kr);
            sb.append(" -> ");
            sb.append(kr2);
            sb.append(" [label=\"");
            int i = kr2.a;
            int[] iArr = this.a;
            sb.append(Arrays.toString(Arrays.copyOfRange(iArr, i, Math.min(iArr.length, kr2.b + 1))));
            sb.append("\"]\n");
            b(kr2, sb);
        }
    }

    public final boolean c(int i, int i2, int i3, int i4) {
        if (i < 0 || i3 < 0) {
            return false;
        }
        int[] iArr = this.a;
        int min = Math.min(iArr.length, i2);
        if (min - i != Math.min(iArr.length, i4) - i3) {
            return false;
        }
        for (int i5 = i; i5 <= min; i5++) {
            if (iArr[i5] != iArr[(i3 + i5) - i]) {
                return false;
            }
        }
        return true;
    }

    public final void d() {
        if (this.e != 0) {
            HashMap hashMap = this.c.d;
            int i = this.d;
            int[] iArr = this.a;
            KR kr = (KR) hashMap.get(Integer.valueOf(iArr[i]));
            while (true) {
                int i2 = (kr.b - kr.a) + 1;
                int i3 = this.e;
                if (i2 <= i3) {
                    int i4 = this.d + i2;
                    this.d = i4;
                    this.c = kr;
                    int i5 = i3 - i2;
                    this.e = i5;
                    if (i5 > 0) {
                        kr = (KR) kr.d.get(Integer.valueOf(iArr[i4]));
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("digraph {\n");
        b(this.b, sb);
        sb.append("}");
        return sb.toString();
    }
}
