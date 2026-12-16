package WV;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1382kx extends AbstractC0464Rx {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(C1382kx.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;
    public final InterfaceC0230Iw e;

    public C1382kx(InterfaceC0230Iw interfaceC0230Iw) {
        this.e = interfaceC0230Iw;
    }

    @Override // WV.InterfaceC0230Iw
    public final void d(Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.e.d(th);
        }
    }
}
