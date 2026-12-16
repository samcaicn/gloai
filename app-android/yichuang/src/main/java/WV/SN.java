package WV;

import java.util.TreeSet;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SN implements Comparable {
    public final int a;
    public final int b;
    public final TreeSet c = new TreeSet();

    public SN(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.b - ((SN) obj).b;
    }
}
