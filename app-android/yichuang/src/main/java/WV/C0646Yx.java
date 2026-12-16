package WV;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0646Yx extends AbstractC1583o4 {
    public final AbstractC0568Vx b;
    public PF c;
    public final /* synthetic */ C0672Zx d;
    public final /* synthetic */ InterfaceC0332Mv e;

    public C0646Yx(AbstractC0568Vx abstractC0568Vx, C0672Zx c0672Zx, InterfaceC0332Mv interfaceC0332Mv) {
        this.d = c0672Zx;
        this.e = interfaceC0332Mv;
        this.b = abstractC0568Vx;
    }

    @Override // WV.AbstractC1583o4
    public final void b(Object obj, Object obj2) {
        boolean z;
        InterfaceC0332Mv interfaceC0332Mv;
        C1141hA c1141hA = (C1141hA) obj;
        if (obj2 == null) {
            z = true;
        } else {
            z = false;
        }
        AbstractC0568Vx abstractC0568Vx = this.b;
        if (z) {
            interfaceC0332Mv = abstractC0568Vx;
        } else {
            interfaceC0332Mv = this.c;
        }
        if (interfaceC0332Mv != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1141hA.a;
            while (!atomicReferenceFieldUpdater.compareAndSet(c1141hA, this, interfaceC0332Mv)) {
                if (atomicReferenceFieldUpdater.get(c1141hA) != this) {
                    return;
                }
            }
            if (z) {
                abstractC0568Vx.g(this.c);
            }
        }
    }

    @Override // WV.AbstractC1583o4
    public final VS c(Object obj) {
        if (this.d.v() == this.e) {
            return null;
        }
        return AbstractC1011fA.a;
    }
}
