package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1617oc extends C {
    public final /* synthetic */ C1681pc g;

    public C1617oc(C1681pc c1681pc) {
        this.g = c1681pc;
    }

    @Override // WV.C
    public final String f() {
        C1553nc c1553nc = (C1553nc) this.g.a.get();
        if (c1553nc == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + c1553nc.a + "]";
    }
}
