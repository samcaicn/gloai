package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BB extends US implements InterfaceC0172Gq {
    public int e;
    public final /* synthetic */ FB f;
    public final /* synthetic */ C1157hQ g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BB(FB fb, C1157hQ c1157hQ, InterfaceC0786bh interfaceC0786bh) {
        super(interfaceC0786bh);
        this.f = fb;
        this.g = c1157hQ;
    }

    @Override // WV.InterfaceC0172Gq
    public final Object e(Object obj, Object obj2) {
        return ((BB) h((InterfaceC0786bh) obj2, (InterfaceC0111Eh) obj)).i(MW.a);
    }

    @Override // WV.US
    public final InterfaceC0786bh h(InterfaceC0786bh interfaceC0786bh, Object obj) {
        return new BB(this.f, this.g, interfaceC0786bh);
    }

    @Override // WV.US
    public final Object i(Object obj) {
        Object c0239Jf;
        Object A;
        InterfaceC0332Mv interfaceC0332Mv;
        EnumC0163Gh enumC0163Gh = EnumC0163Gh.a;
        int i = this.e;
        MW mw = MW.a;
        if (i != 0) {
            if (i == 1) {
                CL.a(obj);
                return mw;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        CL.a(obj);
        KB kb = this.f.a;
        this.e = 1;
        C0358Nv c0358Nv = null;
        JB jb = new JB(this.g, kb, null);
        C1282jN c1282jN = new C1282jN(this.b, this);
        try {
            AbstractC2058vW.a(jb);
            jb.e(c1282jN, c1282jN);
            c0239Jf = mw;
        } catch (Throwable th) {
            c0239Jf = new C0239Jf(th);
        }
        if (c0239Jf == enumC0163Gh || (A = c1282jN.A(c0239Jf)) == AbstractC0738ay.b) {
            A = enumC0163Gh;
        } else if (!(A instanceof C0239Jf)) {
            if (A instanceof C0358Nv) {
                c0358Nv = (C0358Nv) A;
            }
            if (c0358Nv != null && (interfaceC0332Mv = c0358Nv.a) != null) {
                A = interfaceC0332Mv;
            }
        } else {
            throw ((C0239Jf) A).a;
        }
        if (A != enumC0163Gh) {
            A = mw;
        }
        if (A == enumC0163Gh) {
            return enumC0163Gh;
        }
        return mw;
    }
}
