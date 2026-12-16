package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wK, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2110wK implements Comparable {
    public int a = 0;
    public int b = 0;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C2110wK c2110wK = (C2110wK) obj;
        int i = this.a;
        int i2 = c2110wK.a;
        if (i == i2) {
            int i3 = this.b;
            int i4 = c2110wK.b;
            if (i3 == i4) {
                return 0;
            }
            if (i3 != 0 || i4 != 1) {
                return 1;
            }
            return -1;
        }
        return i - i2;
    }
}
