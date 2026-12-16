package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2106wG implements InterfaceC1991uT {
    public final AT a;
    public final Object b = new Object();
    public final InterfaceC2170xG c;

    public C2106wG(AT at, InterfaceC2170xG interfaceC2170xG) {
        this.a = at;
        this.c = interfaceC2170xG;
    }

    @Override // WV.InterfaceC1991uT
    public final void a(ET et) {
        if (et.d) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.getClass();
                    synchronized (this.b) {
                        try {
                            InterfaceC2170xG interfaceC2170xG = this.c;
                            if (interfaceC2170xG != null) {
                                interfaceC2170xG.c();
                            }
                        } finally {
                        }
                    }
                } finally {
                }
            }
        }
    }
}
