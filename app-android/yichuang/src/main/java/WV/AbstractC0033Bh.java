package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Bh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0033Bh {
    public static final void a(InterfaceC2005uh interfaceC2005uh, Throwable th) {
        try {
            if (((C1516n1) interfaceC2005uh.i(C2261yh.a)) != null) {
                return;
            }
            AbstractC0007Ah.a(interfaceC2005uh, th);
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC0374Ol.a(runtimeException, th);
                th = runtimeException;
            }
            AbstractC0007Ah.a(interfaceC2005uh, th);
        }
    }
}
