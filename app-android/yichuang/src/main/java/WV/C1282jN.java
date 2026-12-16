package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C1282jN extends AbstractC1193i implements InterfaceC0189Hh {
    public final BB d;

    public C1282jN(InterfaceC2005uh interfaceC2005uh, BB bb) {
        super(interfaceC2005uh, true);
        this.d = bb;
    }

    @Override // WV.InterfaceC0189Hh
    public final InterfaceC0189Hh c() {
        BB bb = this.d;
        if (bb != null) {
            return bb;
        }
        return null;
    }

    @Override // WV.C0672Zx
    public final void j(Object obj) {
        InterfaceC0786bh a = AbstractC1253ix.a(this.d);
        if (obj instanceof C0239Jf) {
            obj = new C2303zL(((C0239Jf) obj).a);
        }
        AbstractC0724ak.a(a, obj);
    }

    @Override // WV.C0672Zx
    public final void l(Object obj) {
        if (obj instanceof C0239Jf) {
            obj = new C2303zL(((C0239Jf) obj).a);
        }
        this.d.f(obj);
    }
}
