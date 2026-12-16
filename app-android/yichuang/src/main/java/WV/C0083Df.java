package WV;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Df, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0083Df extends AbstractRunnableC1125gx {
    public final Executor c;
    public final /* synthetic */ com.google.common.util.concurrent.o d;
    public final /* synthetic */ int e;
    public final /* synthetic */ com.google.common.util.concurrent.o f;
    public final Object g;

    public C0083Df(com.google.common.util.concurrent.o oVar, Executor executor) {
        this.d = oVar;
        this.c = executor;
    }

    @Override // WV.AbstractRunnableC1125gx
    public final void a(Throwable th) {
        com.google.common.util.concurrent.o oVar = this.d;
        oVar.i = null;
        if (th instanceof ExecutionException) {
            oVar.v(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            oVar.cancel(false);
        } else {
            oVar.v(th);
        }
    }

    @Override // WV.AbstractRunnableC1125gx
    public final void b(Object obj) {
        this.d.i = null;
        switch (this.e) {
            case 0:
                this.f.w((InterfaceFutureC1704pz) obj);
                return;
            default:
                this.f.u(obj);
                return;
        }
    }

    @Override // WV.AbstractRunnableC1125gx
    public final boolean d() {
        return this.d.isDone();
    }

    @Override // WV.AbstractRunnableC1125gx
    public final Object e() {
        switch (this.e) {
            case 0:
                return ((TV) this.g).call();
            default:
                return ((Callable) this.g).call();
        }
    }

    @Override // WV.AbstractRunnableC1125gx
    public final String f() {
        switch (this.e) {
            case 0:
                return ((TV) this.g).toString();
            default:
                return ((Callable) this.g).toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0083Df(com.google.common.util.concurrent.o oVar, TV tv, ExecutorService executorService) {
        this(oVar, executorService);
        this.e = 0;
        this.f = oVar;
        this.g = tv;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0083Df(com.google.common.util.concurrent.o r2, java.util.concurrent.Callable r3) {
        /*
            r1 = this;
            r0 = 1
            r1.e = r0
            WV.Lj r0 = WV.EnumC0295Lj.a
            r1.f = r2
            r1.<init>(r2, r0)
            r1.g = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0083Df.<init>(com.google.common.util.concurrent.o, java.util.concurrent.Callable):void");
    }
}
