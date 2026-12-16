package WV;

import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2211xv {
    public Object[] a;
    public int b;
    public boolean c;

    public AbstractC2211xv(int i) {
        AbstractC0627Ye.a(i, "initialCapacity");
        this.a = new Object[i];
        this.b = 0;
    }

    public static int d(int i, int i2) {
        if (i2 >= 0) {
            if (i2 <= i) {
                return i;
            }
            int i3 = i + (i >> 1) + 1;
            if (i3 < i2) {
                i3 = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (i3 < 0) {
                return Integer.MAX_VALUE;
            }
            return i3;
        }
        throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
    }

    public final void a(Object obj) {
        c(1);
        Object[] objArr = this.a;
        int i = this.b;
        this.b = i + 1;
        objArr[i] = obj;
    }

    public abstract AbstractC2211xv b(Object obj);

    public final void c(int i) {
        Object[] objArr = this.a;
        int d = d(objArr.length, this.b + i);
        if (d <= objArr.length && !this.c) {
            return;
        }
        this.a = Arrays.copyOf(this.a, d);
        this.c = false;
    }
}
