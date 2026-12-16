package WV;

import java.util.List;
import java.util.Map;
import org.chromium.android_webview.AwNoVarySearchData;
import org.chromium.android_webview.AwPrefetchParameters;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JI {
    public final Map a;
    public final OF b;
    public final boolean c;

    public JI(Map map, OF of, boolean z) {
        this.a = map;
        this.b = of;
        this.c = z;
    }

    public final AwPrefetchParameters a() {
        String[] strArr;
        AwNoVarySearchData awNoVarySearchData = null;
        String[] strArr2 = null;
        OF of = this.b;
        if (of != null) {
            List list = of.c;
            if (list == null) {
                strArr = null;
            } else {
                strArr = (String[]) list.toArray(new String[0]);
            }
            List list2 = of.d;
            if (list2 != null) {
                strArr2 = (String[]) list2.toArray(new String[0]);
            }
            awNoVarySearchData = new AwNoVarySearchData(of.a, of.b, strArr, strArr2);
        }
        return new AwPrefetchParameters(this.a, awNoVarySearchData, this.c);
    }
}
