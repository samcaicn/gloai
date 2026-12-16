package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vK, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2046vK implements Comparable {
    public int a;
    public int b;
    public int c;
    public int d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C2046vK c2046vK = (C2046vK) obj;
        int i = this.a;
        int i2 = c2046vK.a;
        if (i == i2) {
            int i3 = this.d;
            int i4 = c2046vK.d;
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
