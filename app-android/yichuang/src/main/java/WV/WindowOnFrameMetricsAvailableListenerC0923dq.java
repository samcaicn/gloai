package WV;

import android.hardware.display.DisplayManager;
import android.view.FrameMetrics;
import android.view.Window;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WindowOnFrameMetricsAvailableListenerC0923dq implements Window.OnFrameMetricsAvailableListener {
    public final C0988eq a;
    public final AtomicBoolean b;
    public long c;

    public WindowOnFrameMetricsAvailableListenerC0923dq(C0988eq c0988eq) {
        C0859cq c0859cq = new C0859cq(this);
        this.b = new AtomicBoolean(false);
        this.a = c0988eq;
        ((DisplayManager) AbstractC0721ah.a.getSystemService("display")).registerDisplayListener(c0859cq, null);
        a();
    }

    public final void a() {
        if (((DisplayManager) AbstractC0721ah.a.getSystemService("display")).getDisplay(0) == null) {
            return;
        }
        long refreshRate = 1000000 / r0.getRefreshRate();
        this.c = refreshRate;
        TraceEvent.h("FrameMetricsListener.maybeUpdateRefreshRate", Long.toString(refreshRate));
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        int i2;
        if (this.b.get()) {
            long metric = frameMetrics.getMetric(8);
            long metric2 = frameMetrics.getMetric(11);
            TraceEvent i3 = TraceEvent.i("onFrameMetricsAvailable", Long.toString(metric));
            try {
                long metric3 = frameMetrics.getMetric(13);
                if (metric >= metric3) {
                    long j = this.c;
                    i2 = (int) ((((metric - metric3) / 1000) + j) / j);
                } else {
                    i2 = 0;
                }
                C0988eq c0988eq = this.a;
                c0988eq.c.add(Long.valueOf(metric));
                c0988eq.d.add(Integer.valueOf(i2));
                c0988eq.b.add(Long.valueOf(metric2));
                c0988eq.a = metric2;
                if (i3 != null) {
                    i3.close();
                }
            } catch (Throwable th) {
                if (i3 != null) {
                    try {
                        i3.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        }
    }
}
