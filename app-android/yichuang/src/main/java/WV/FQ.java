package WV;

import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class FQ implements Iterable {
    public final /* synthetic */ String a;
    public final /* synthetic */ GQ b;

    public FQ(GQ gq, String str) {
        this.a = str;
        this.b = gq;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        GQ gq = this.b;
        return new DQ(gq, this.a, gq.c.a);
    }

    public final String toString() {
        C0867cy c0867cy = new C0867cy(", ");
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        c0867cy.a(sb, iterator());
        sb.append(']');
        return sb.toString();
    }
}
