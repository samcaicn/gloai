package WV;

import java.util.HashMap;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class A1 extends AbstractC1925tR {
    public static final C0008Ai c = new C0008Ai[]{new C0008Ai(16, 0)}[0];
    public HashMap b;

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(c);
        if (this.b == null) {
            r.o(8, false);
            return;
        }
        r.d(8, r.b.d - (r.a + 8));
        C0167Gl r2 = r.r(AbstractC1999ub.a);
        int size = this.b.size();
        String[] strArr = new String[size];
        C1343kK[] c1343kKArr = new C1343kK[size];
        int i = 0;
        for (Map.Entry entry : this.b.entrySet()) {
            strArr[i] = (String) entry.getKey();
            c1343kKArr[i] = (C1343kK) entry.getValue();
            i++;
        }
        C0167Gl p = r2.p(8, size, 8, -1);
        for (int i2 = 0; i2 < size; i2++) {
            p.k(strArr[i2], (i2 * 8) + 8, false);
        }
        C0167Gl p2 = r2.p(8, size, 16, -1);
        for (int i3 = 0; i3 < size; i3++) {
            p2.i(c1343kKArr[i3], (i3 * 8) + 8, false);
        }
    }
}
