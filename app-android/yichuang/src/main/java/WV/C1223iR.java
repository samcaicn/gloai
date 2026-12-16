package WV;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iR, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1223iR extends D implements InterfaceC1210iE {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(C1223iR.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int a;

    public C1223iR(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(Object obj) {
        int i;
        if (obj == null) {
            obj = AbstractC0888dG.a;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            if (AbstractC1190hx.a(atomicReferenceFieldUpdater.get(this), obj)) {
                return;
            }
            atomicReferenceFieldUpdater.set(this, obj);
            int i2 = this.a;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.a = i3;
                while (true) {
                    synchronized (this) {
                        i = this.a;
                        if (i == i3) {
                            this.a = i3 + 1;
                            return;
                        }
                    }
                    i3 = i;
                }
            } else {
                this.a = i2 + 2;
            }
        }
    }
}
