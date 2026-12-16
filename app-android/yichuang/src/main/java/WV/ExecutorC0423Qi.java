package WV;

import java.util.concurrent.Executor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ExecutorC0423Qi extends AbstractC0634Yl implements Executor {
    public static final ExecutorC0423Qi b = new AbstractC2197xh();
    public static final AbstractC2197xh c;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.Qi, WV.xh] */
    static {
        AbstractC2197xh abstractC2197xh = PW.b;
        int i = AbstractC1160hT.a;
        if (64 >= i) {
            i = 64;
        }
        int b2 = AbstractC1095gT.b(i, 12, "kotlinx.coroutines.io.parallelism");
        if (b2 >= 1) {
            if (b2 < NT.d) {
                if (b2 >= 1) {
                    abstractC2197xh = new C0647Yy(b2);
                } else {
                    throw new IllegalArgumentException(AbstractC0657Zi.a(b2, "Expected positive parallelism level, but got ").toString());
                }
            }
            c = abstractC2197xh;
            return;
        }
        throw new IllegalArgumentException(AbstractC0657Zi.a(b2, "Expected positive parallelism level, but got ").toString());
    }

    @Override // WV.AbstractC2197xh
    public final void c(InterfaceC2005uh interfaceC2005uh, Runnable runnable) {
        c.c(interfaceC2005uh, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(C2265yl.a, runnable);
    }

    @Override // WV.AbstractC2197xh
    public final String toString() {
        return "Dispatchers.IO";
    }
}
