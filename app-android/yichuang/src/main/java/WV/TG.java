package WV;

import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TG {
    public static int e;
    public final int a;
    public final Executor b;
    public final IntConsumer c;
    public final long d;

    public TG(ER er, Executor executor, IntConsumer intConsumer) {
        int i = e + 1;
        e = i;
        this.a = i;
        this.b = executor;
        this.c = intConsumer;
        this.d = System.currentTimeMillis();
    }
}
