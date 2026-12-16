package WV;

import android.net.Uri;
import org.chromium.base.ContentUriUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class K9 extends AbstractC1455m4 {
    public final int g;
    public final int h;
    public final int i;
    public final String[] j;
    public final C1299je k;

    public K9(C1299je c1299je, int i, int i2, int i3, String[] strArr) {
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = strArr;
        this.k = c1299je;
    }

    @Override // WV.AbstractC1455m4
    public final Object b() {
        String c;
        String[] strArr = this.j;
        String[] strArr2 = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (str == null) {
                c = "";
            } else {
                c = ContentUriUtils.c(this.k, Uri.parse(str));
            }
            strArr2[i] = c;
        }
        return strArr2;
    }

    @Override // WV.AbstractC1455m4
    public final void g(Object obj) {
        int i = this.i;
        String[] strArr = this.j;
        J.N.VIIIOO(0, this.g, this.h, i, strArr, (String[]) obj);
    }
}
