package WV;

import java.util.Comparator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0970eY implements Comparator {
    public final /* synthetic */ int a;

    public C0970eY(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C1035fY c1035fY = (C1035fY) obj;
        C1035fY c1035fY2 = (C1035fY) obj2;
        int i = c1035fY.a;
        if (i >= 8000) {
            i = ((i - 8000) * 4) + 8000;
        }
        int i2 = c1035fY.b;
        int i3 = this.a;
        int abs = Math.abs(i3 - i2);
        if (abs >= 5000) {
            abs = ((abs - 5000) * 3) + 5000;
        }
        int i4 = abs + i;
        int i5 = c1035fY2.a;
        if (i5 >= 8000) {
            i5 = ((i5 - 8000) * 4) + 8000;
        }
        int abs2 = Math.abs(i3 - c1035fY2.b);
        if (abs2 >= 5000) {
            abs2 = ((abs2 - 5000) * 3) + 5000;
        }
        return i4 - (abs2 + i5);
    }
}
