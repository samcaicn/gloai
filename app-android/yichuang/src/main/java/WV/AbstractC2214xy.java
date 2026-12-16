package WV;

import java.io.Serializable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2214xy implements InterfaceC0405Pq, Serializable {
    public final int a;

    public AbstractC2214xy(int i) {
        this.a = i;
    }

    @Override // WV.InterfaceC0405Pq
    public final int b() {
        return this.a;
    }

    public final String toString() {
        CK.a.getClass();
        String obj = getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
