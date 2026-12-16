package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NM implements InterfaceC0465Ry, AutoCloseable {
    public final String a;
    public final LM b;
    public boolean c;

    public NM(String str, LM lm) {
        this.a = str;
        this.b = lm;
    }

    @Override // WV.InterfaceC0465Ry
    public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
        if (enumC0413Py == EnumC0413Py.ON_DESTROY) {
            this.c = false;
            interfaceC0517Ty.d().f(this);
        }
    }

    public final void b(C0569Vy c0569Vy, XM xm) {
        if (!this.c) {
            this.c = true;
            c0569Vy.a(this);
            xm.c(this.a, this.b.a.e);
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
