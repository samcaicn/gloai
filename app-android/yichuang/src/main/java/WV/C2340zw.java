package WV;

import java.util.HashMap;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2340zw implements InterfaceC1637ow {
    public final HashMap a = new HashMap();

    public static C2340zw c(C0691aD c0691aD) {
        C2340zw c2340zw = new C2340zw();
        KL kl = new KL(c0691aD);
        CoreImpl coreImpl = c0691aD.b;
        kl.a.e = c2340zw;
        kl.b = new AbstractC1573nw(coreImpl, c2340zw);
        kl.a();
        return c2340zw;
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
        close();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, WV.yw] */
    public final void b(AbstractC1509mw abstractC1509mw, InterfaceC1765qw interfaceC1765qw) {
        HashMap hashMap = this.a;
        String d = abstractC1509mw.d();
        ?? obj = new Object();
        obj.a = abstractC1509mw;
        obj.b = interfaceC1765qw;
        hashMap.put(d, obj);
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.clear();
    }
}
