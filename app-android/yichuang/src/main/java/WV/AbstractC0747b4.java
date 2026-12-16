package WV;

import java.util.ConcurrentModificationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.b4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0747b4 {
    public static final int a(C0682a4 c0682a4, Object obj, int i) {
        int i2 = c0682a4.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = AbstractC0240Jg.a(i2, i, c0682a4.a);
            if (a < 0 || AbstractC1190hx.a(obj, c0682a4.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && c0682a4.a[i3] == i) {
                if (AbstractC1190hx.a(obj, c0682a4.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && c0682a4.a[i4] == i; i4--) {
                if (AbstractC1190hx.a(obj, c0682a4.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
