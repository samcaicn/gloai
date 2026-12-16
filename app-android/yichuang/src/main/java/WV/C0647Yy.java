package WV;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0647Yy extends AbstractC2197xh implements InterfaceC1240ij {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(C0647Yy.class, "runningWorkers$volatile");
    public final int b;
    public final C1206iA c;
    public final Object d;
    private volatile /* synthetic */ int runningWorkers$volatile;

    public C0647Yy(int i) {
        InterfaceC1240ij interfaceC1240ij;
        InterfaceC0915dh interfaceC0915dh = PW.b;
        this.b = i;
        if (interfaceC0915dh instanceof InterfaceC1240ij) {
            interfaceC1240ij = (InterfaceC1240ij) interfaceC0915dh;
        } else {
            interfaceC1240ij = null;
        }
        if (interfaceC1240ij == null) {
            int i2 = AbstractC0371Oi.a;
        }
        this.c = new C1206iA();
        this.d = new Object();
    }

    @Override // WV.AbstractC2197xh
    public final void c(InterfaceC2005uh interfaceC2005uh, Runnable runnable) {
        this.c.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e;
        if (atomicIntegerFieldUpdater.get(this) < this.b) {
            synchronized (this.d) {
                if (atomicIntegerFieldUpdater.get(this) >= this.b) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable m = m();
                if (m != null) {
                    PW.b.c(this, new RunnableC0621Xy(this, m));
                }
            }
        }
    }

    public final Runnable m() {
        while (true) {
            Runnable runnable = (Runnable) this.c.d();
            if (runnable == null) {
                synchronized (this.d) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e;
                    atomicIntegerFieldUpdater.decrementAndGet(this);
                    if (this.c.c() == 0) {
                        return null;
                    }
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                }
            } else {
                return runnable;
            }
        }
    }
}
