package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MM implements InterfaceC0465Ry {
    public final TM a;

    public MM(TM tm) {
        this.a = tm;
    }

    @Override // WV.InterfaceC0465Ry
    public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
        if (enumC0413Py == EnumC0413Py.ON_CREATE) {
            interfaceC0517Ty.d().f(this);
            this.a.b();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0413Py).toString());
        }
    }
}
