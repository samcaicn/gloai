package WV;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Sx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0490Sx extends C0672Zx {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0490Sx() {
        super(true);
        C0846cd c0846cd;
        C0846cd c0846cd2;
        boolean z = true;
        y(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0672Zx.b;
        InterfaceC0782bd interfaceC0782bd = (InterfaceC0782bd) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0782bd instanceof C0846cd) {
            c0846cd = (C0846cd) interfaceC0782bd;
        } else {
            c0846cd = null;
        }
        if (c0846cd != null) {
            C0672Zx k = c0846cd.k();
            while (!k.t()) {
                InterfaceC0782bd interfaceC0782bd2 = (InterfaceC0782bd) atomicReferenceFieldUpdater.get(k);
                if (interfaceC0782bd2 instanceof C0846cd) {
                    c0846cd2 = (C0846cd) interfaceC0782bd2;
                } else {
                    c0846cd2 = null;
                }
                if (c0846cd2 != null) {
                    k = c0846cd2.k();
                }
            }
            this.c = z;
        }
        z = false;
        this.c = z;
    }

    @Override // WV.C0672Zx
    public final boolean t() {
        return this.c;
    }
}
