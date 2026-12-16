package WV;

import java.util.concurrent.CancellationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0789bk extends AbstractRunnableC1863sT {
    public int c;

    public AbstractC0789bk(int i) {
        super(0L, NT.g);
        this.c = i;
    }

    public abstract void a(Object obj, CancellationException cancellationException);

    public abstract InterfaceC0786bh b();

    public Throwable e(Object obj) {
        C0239Jf c0239Jf;
        if (obj instanceof C0239Jf) {
            c0239Jf = (C0239Jf) obj;
        } else {
            c0239Jf = null;
        }
        if (c0239Jf == null) {
            return null;
        }
        return c0239Jf.a;
    }

    public final void h(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC0374Ol.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        AbstractC0033Bh.a(b().d(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r5 = (WV.InterfaceC0438Qx) r5.i(WV.C0412Px.a);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r12 = this;
            WV.MW r0 = WV.MW.a
            WV.yT r1 = r12.b
            WV.bh r2 = r12.b()     // Catch: java.lang.Throwable -> L82
            WV.Zj r2 = (WV.C0658Zj) r2     // Catch: java.lang.Throwable -> L82
            WV.US r3 = r2.e     // Catch: java.lang.Throwable -> L82
            java.lang.Object r2 = r2.g     // Catch: java.lang.Throwable -> L82
            WV.uh r4 = r3.b     // Catch: java.lang.Throwable -> L82
            java.lang.Object r2 = WV.CU.b(r4, r2)     // Catch: java.lang.Throwable -> L82
            WV.VS r5 = WV.CU.a     // Catch: java.lang.Throwable -> L82
            if (r2 == r5) goto L1b
            WV.AbstractC2133wh.b(r3, r4)     // Catch: java.lang.Throwable -> L82
        L1b:
            WV.uh r5 = r3.b     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r6 = r12.i()     // Catch: java.lang.Throwable -> L3d
            java.lang.Throwable r7 = r12.e(r6)     // Catch: java.lang.Throwable -> L3d
            r8 = 0
            if (r7 != 0) goto L3f
            int r9 = r12.c     // Catch: java.lang.Throwable -> L3d
            r10 = 1
            if (r9 == r10) goto L32
            r11 = 2
            if (r9 != r11) goto L31
            goto L32
        L31:
            r10 = 0
        L32:
            if (r10 == 0) goto L3f
            WV.Px r9 = WV.C0412Px.a     // Catch: java.lang.Throwable -> L3d
            WV.sh r5 = r5.i(r9)     // Catch: java.lang.Throwable -> L3d
            WV.Qx r5 = (WV.InterfaceC0438Qx) r5     // Catch: java.lang.Throwable -> L3d
            goto L40
        L3d:
            r3 = move-exception
            goto L84
        L3f:
            r5 = r8
        L40:
            if (r5 == 0) goto L5a
            boolean r9 = r5.a()     // Catch: java.lang.Throwable -> L3d
            if (r9 != 0) goto L5a
            WV.Zx r5 = (WV.C0672Zx) r5     // Catch: java.lang.Throwable -> L3d
            java.util.concurrent.CancellationException r5 = r5.s()     // Catch: java.lang.Throwable -> L3d
            r12.a(r6, r5)     // Catch: java.lang.Throwable -> L3d
            WV.zL r6 = new WV.zL     // Catch: java.lang.Throwable -> L3d
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L3d
            r3.f(r6)     // Catch: java.lang.Throwable -> L3d
            goto L6c
        L5a:
            if (r7 == 0) goto L65
            WV.zL r5 = new WV.zL     // Catch: java.lang.Throwable -> L3d
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L3d
            r3.f(r5)     // Catch: java.lang.Throwable -> L3d
            goto L6c
        L65:
            java.lang.Object r5 = r12.g(r6)     // Catch: java.lang.Throwable -> L3d
            r3.f(r5)     // Catch: java.lang.Throwable -> L3d
        L6c:
            WV.CU.a(r4, r2)     // Catch: java.lang.Throwable -> L82
            r1.getClass()     // Catch: java.lang.Throwable -> L73
            goto L7a
        L73:
            r0 = move-exception
            WV.zL r1 = new WV.zL
            r1.<init>(r0)
            r0 = r1
        L7a:
            java.lang.Throwable r0 = WV.AL.a(r0)
            r12.h(r8, r0)
            goto L9a
        L82:
            r2 = move-exception
            goto L88
        L84:
            WV.CU.a(r4, r2)     // Catch: java.lang.Throwable -> L82
            throw r3     // Catch: java.lang.Throwable -> L82
        L88:
            r1.getClass()     // Catch: java.lang.Throwable -> L8c
            goto L93
        L8c:
            r0 = move-exception
            WV.zL r1 = new WV.zL
            r1.<init>(r0)
            r0 = r1
        L93:
            java.lang.Throwable r0 = WV.AL.a(r0)
            r12.h(r2, r0)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC0789bk.run():void");
    }

    public Object g(Object obj) {
        return obj;
    }
}
