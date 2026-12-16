package WV;

import java.util.ArrayDeque;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vT, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2055vT {
    public final Object a = new Object();
    public ArrayDeque b;
    public boolean c;

    public final void a(InterfaceC1991uT interfaceC1991uT) {
        synchronized (this.a) {
            try {
                if (this.b == null) {
                    this.b = new ArrayDeque();
                }
                this.b.add(interfaceC1991uT);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ET et) {
        InterfaceC1991uT interfaceC1991uT;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        try {
                            interfaceC1991uT = (InterfaceC1991uT) this.b.poll();
                            if (interfaceC1991uT == null) {
                                this.c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    interfaceC1991uT.a(et);
                }
            }
        }
    }
}
