package WV;

import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class B7 {
    public final Object a = new Object();
    public final long b = J.N.JO(0, this);

    public final String[] a(List list) {
        String[] strArr;
        synchronized (this.a) {
            try {
                long j = this.b;
                if (j != 0) {
                    strArr = (String[]) J.N.OJO(3, j, (String[]) list.toArray(new String[0]));
                } else {
                    throw new IllegalStateException("AwContentsOriginMatcher did not have access to native implementation. Ensure you don't call this method after cleanup.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strArr;
    }
}
