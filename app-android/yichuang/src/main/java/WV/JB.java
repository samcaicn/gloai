package WV;

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JB extends US implements InterfaceC0172Gq {
    public /* synthetic */ Object e;
    public final /* synthetic */ C1157hQ f;
    public final /* synthetic */ KB g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JB(C1157hQ c1157hQ, KB kb, InterfaceC0786bh interfaceC0786bh) {
        super(interfaceC0786bh);
        this.f = c1157hQ;
        this.g = kb;
    }

    @Override // WV.InterfaceC0172Gq
    public final Object e(Object obj, Object obj2) {
        JB jb = (JB) h((InterfaceC0786bh) obj2, (InterfaceC0111Eh) obj);
        MW mw = MW.a;
        jb.i(mw);
        return mw;
    }

    @Override // WV.US
    public final InterfaceC0786bh h(InterfaceC0786bh interfaceC0786bh, Object obj) {
        JB jb = new JB(this.f, this.g, interfaceC0786bh);
        jb.e = obj;
        return jb;
    }

    @Override // WV.US
    public final Object i(Object obj) {
        CL.a(obj);
        InterfaceC0111Eh interfaceC0111Eh = (InterfaceC0111Eh) this.e;
        C1157hQ c1157hQ = this.f;
        ArrayList arrayList = c1157hQ.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            IB ib = new IB(this.g, (Uri) obj2, c1157hQ, null);
            AbstractC1193i abstractC1193i = new AbstractC1193i(AbstractC2133wh.a(interfaceC0111Eh, C2265yl.a), true);
            abstractC1193i.I(1, abstractC1193i, ib);
        }
        return MW.a;
    }
}
