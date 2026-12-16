package WV;

import org.chromium.base.EarlyTraceEvent;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Cx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0075Cx implements Runnable {
    public final /* synthetic */ RunnableC0101Dx a;

    public RunnableC0075Cx(RunnableC0101Dx runnableC0101Dx) {
        this.a = runnableC0101Dx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TraceEvent traceEvent;
        C0049Bx e;
        RunnableC0101Dx runnableC0101Dx = this.a;
        int i = runnableC0101Dx.b.a;
        if (!EarlyTraceEvent.c() && !TraceEvent.b) {
            traceEvent = null;
        } else {
            traceEvent = new TraceEvent(i, "ReportingCUJScenarioData");
        }
        try {
            C0023Ax c0023Ax = runnableC0101Dx.e;
            if (c0023Ax == null) {
                e = runnableC0101Dx.a.e(runnableC0101Dx.b, -1L);
            } else {
                e = runnableC0101Dx.a.e(runnableC0101Dx.b, c0023Ax.a);
            }
            long[] jArr = e.a;
            if (jArr.length == 0) {
                TraceEvent.e("no metrics");
                if (traceEvent != null) {
                    traceEvent.close();
                    return;
                }
                return;
            }
            long j = jArr[0] / 1000000;
            long j2 = jArr[jArr.length - 1] / 1000000;
            long[] jArr2 = e.b;
            J.N.VIJJOO(0, runnableC0101Dx.b.a, j, (j2 - j) + (jArr2[jArr2.length - 1] / 1000000), jArr2, e.c);
            if (traceEvent != null) {
                traceEvent.close();
            }
        } finally {
        }
    }
}
