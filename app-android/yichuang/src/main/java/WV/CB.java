package WV;

import android.net.Uri;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CB extends US implements InterfaceC0172Gq {
    public int e;
    public final /* synthetic */ FB f;
    public final /* synthetic */ Uri g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CB(FB fb, Uri uri, InterfaceC0786bh interfaceC0786bh) {
        super(interfaceC0786bh);
        this.f = fb;
        this.g = uri;
    }

    @Override // WV.InterfaceC0172Gq
    public final Object e(Object obj, Object obj2) {
        return ((CB) h((InterfaceC0786bh) obj2, (InterfaceC0111Eh) obj)).i(MW.a);
    }

    @Override // WV.US
    public final InterfaceC0786bh h(InterfaceC0786bh interfaceC0786bh, Object obj) {
        return new CB(this.f, this.g, interfaceC0786bh);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [WV.HB, java.lang.Object] */
    @Override // WV.US
    public final Object i(Object obj) {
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
        C2320zc c2320zc = new C2320zc(AbstractC1253ix.a(this));
        c2320zc.m();
        kb.a.registerTrigger(this.g, new Object(), new C0979eh(c2320zc));
        Object l = c2320zc.l();
        if (l != enumC0163Gh) {
            l = mw;
        }
        if (l == enumC0163Gh) {
            return enumC0163Gh;
        }
        return mw;
    }
}
