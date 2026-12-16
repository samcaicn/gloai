package WV;

import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Lm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0298Lm extends C1153hM {
    public final HashMap e = new HashMap();

    @Override // WV.C1153hM
    public final C0958eM b(Object obj) {
        return (C0958eM) this.e.get(obj);
    }

    @Override // WV.C1153hM
    public final Object c(Object obj) {
        Object c = super.c(obj);
        this.e.remove(obj);
        return c;
    }
}
