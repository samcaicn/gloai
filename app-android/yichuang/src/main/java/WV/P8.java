package WV;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class P8 {
    public UL a;
    public C0515Tw b;
    public HandlerThread c;
    public Handler d;
    public ExecutorC0571Wa e;

    public final void a(final long j, final String str, final int[] iArr, final int i) {
        if (this.c == null) {
            HandlerThread handlerThread = new HandlerThread("SAFE_BROWSING_API_HANDLER_THREAD");
            this.c = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(this.c.getLooper());
            this.d = handler;
            this.e = new ExecutorC0571Wa(handler);
        }
        this.d.post(new Runnable() { // from class: WV.Ta
            /* JADX WARN: Type inference failed for: r3v5, types: [WV.z2, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v0, types: [WV.Pr, WV.Tw] */
            @Override // java.lang.Runnable
            public final void run() {
                final P8 p8 = P8.this;
                p8.getClass();
                final O8 o8 = new O8(j);
                List list = (List) Arrays.stream(iArr).boxed().collect(Collectors.toList());
                if (p8.b == null) {
                    p8.b = new AbstractC0406Pr(AbstractC0721ah.a, C0515Tw.l, new Object(), C0380Or.c);
                }
                ET d = p8.b.d(str, list, i);
                d.e(p8.e, new C0519Ua(p8, o8));
                d.c(p8.e, new C0519Ua(p8, o8));
                p8.d.postDelayed(new Runnable() { // from class: WV.Va
                    @Override // java.lang.Runnable
                    public final void run() {
                        o8.a(P8.this.a, 2, 0, new int[0], 5);
                    }
                }, 3000L);
            }
        });
    }
}
