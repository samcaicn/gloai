package WV;

import android.net.Uri;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class IB extends US implements InterfaceC0172Gq {
    public int e;
    public final /* synthetic */ KB f;
    public final /* synthetic */ Uri g;
    public final /* synthetic */ C1157hQ h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IB(KB kb, Uri uri, C1157hQ c1157hQ, InterfaceC0786bh interfaceC0786bh) {
        super(interfaceC0786bh);
        this.f = kb;
        this.g = uri;
        this.h = c1157hQ;
    }

    @Override // WV.InterfaceC0172Gq
    public final Object e(Object obj, Object obj2) {
        return ((IB) h((InterfaceC0786bh) obj2, (InterfaceC0111Eh) obj)).i(MW.a);
    }

    @Override // WV.US
    public final InterfaceC0786bh h(InterfaceC0786bh interfaceC0786bh, Object obj) {
        return new IB(this.f, this.g, this.h, interfaceC0786bh);
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [WV.HB, java.lang.Object] */
    @Override // WV.US
    public final Object i(Object obj) {
        EnumC0163Gh enumC0163Gh = EnumC0163Gh.a;
        int i = this.e;
        if (i != 0) {
            if (i == 1) {
                CL.a(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            CL.a(obj);
            KB kb = this.f;
            Uri uri = this.g;
            C1157hQ c1157hQ = this.h;
            this.e = 1;
            C2320zc c2320zc = new C2320zc(AbstractC1253ix.a(this));
            c2320zc.m();
            kb.a.registerSource(uri, c1157hQ.b, new Object(), new C0979eh(c2320zc));
            if (c2320zc.l() == enumC0163Gh) {
                return enumC0163Gh;
            }
        }
        return MW.a;
    }
}
