package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ho, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1181ho implements InterfaceC0379Oq {
    public final /* synthetic */ C0793bo a;

    public /* synthetic */ C1181ho(C0793bo c0793bo) {
        this.a = c0793bo;
    }

    @Override // WV.InterfaceC0379Oq
    public final Object apply(Object obj) {
        C1051fo c1051fo = (C1051fo) obj;
        c1051fo.getClass();
        C1376kr c1376kr = new C1376kr(C1051fo.f);
        c1376kr.g(c1051fo);
        int i = 0;
        while (true) {
            int size = ((C1051fo) c1376kr.b).e.size();
            C0793bo c0793bo = this.a;
            if (i < size) {
                if (((C0793bo) ((C1051fo) c1376kr.b).e.get(i)).g.equals(c0793bo.g)) {
                    if (!c1376kr.b.k()) {
                        c1376kr.f();
                    }
                    C1051fo c1051fo2 = (C1051fo) c1376kr.b;
                    c1051fo2.getClass();
                    InterfaceC0126Ew interfaceC0126Ew = c1051fo2.e;
                    if (!((AbstractC1896t) interfaceC0126Ew).a) {
                        c1051fo2.e = interfaceC0126Ew.a(interfaceC0126Ew.size() * 2);
                    }
                    c1051fo2.e.set(i, c0793bo);
                    return (C1051fo) c1376kr.c();
                }
                i++;
            } else {
                if (!c1376kr.b.k()) {
                    c1376kr.f();
                }
                C1051fo c1051fo3 = (C1051fo) c1376kr.b;
                c1051fo3.getClass();
                InterfaceC0126Ew interfaceC0126Ew2 = c1051fo3.e;
                if (!((AbstractC1896t) interfaceC0126Ew2).a) {
                    c1051fo3.e = interfaceC0126Ew2.a(interfaceC0126Ew2.size() * 2);
                }
                c1051fo3.e.add(c0793bo);
                return (C1051fo) c1376kr.c();
            }
        }
    }
}
