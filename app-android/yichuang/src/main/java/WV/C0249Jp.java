package WV;

import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Jp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0249Jp implements InterfaceC0223Ip {
    public final int a;
    public final /* synthetic */ C0301Lp b;

    public C0249Jp(C0301Lp c0301Lp, int i) {
        this.b = c0301Lp;
        this.a = i;
    }

    @Override // WV.InterfaceC0223Ip
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        C0301Lp c0301Lp = this.b;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0301Lp.z;
        int i = this.a;
        if (abstractComponentCallbacksC1117gp != null && i < 0 && abstractComponentCallbacksC1117gp.g().M()) {
            return false;
        }
        return c0301Lp.N(arrayList, arrayList2, i, 1);
    }
}
