package WV;

import java.io.Serializable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class YS implements Serializable {
    public AbstractC2214xy a;
    public volatile Object b = C2314zW.a;
    public final Object c = this;

    /* JADX WARN: Multi-variable type inference failed */
    public YS(InterfaceC1759qq interfaceC1759qq) {
        this.a = (AbstractC2214xy) interfaceC1759qq;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.xy, WV.qq] */
    public final Object a() {
        Object obj;
        Object obj2 = this.b;
        C2314zW c2314zW = C2314zW.a;
        if (obj2 != c2314zW) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == c2314zW) {
                obj = this.a.a();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.b != C2314zW.a) {
            return String.valueOf(a());
        }
        return "Lazy value not initialized yet.";
    }
}
