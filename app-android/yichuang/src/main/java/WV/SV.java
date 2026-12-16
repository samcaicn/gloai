package WV;

import android.os.MessageQueue;
import android.os.SystemClock;
import java.util.ArrayList;
import org.chromium.base.ApplicationStatus;
import org.chromium.base.EarlyTraceEvent;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SV implements MessageQueue.IdleHandler {
    public static SV b;
    public long a;

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.a;
        if (j == 0 || elapsedRealtime - j > 1000) {
            this.a = elapsedRealtime;
            if (TraceEvent.b && J.N.Z(5)) {
                TraceEvent.a("instantAndroidViewHierarchy", null);
                synchronized (ApplicationStatus.a) {
                }
                final ArrayList arrayList = new ArrayList();
                if (arrayList.isEmpty()) {
                    TraceEvent.b("instantAndroidViewHierarchy");
                    return true;
                }
                final long hashCode = arrayList.hashCode();
                PostTask.c(0, new Runnable() { // from class: WV.NV
                    @Override // java.lang.Runnable
                    public final void run() {
                        J.N.VJO(36, hashCode, arrayList);
                    }
                });
                EarlyTraceEvent.d("instantAndroidViewHierarchy", false);
                if (TraceEvent.b) {
                    J.N.VJO(35, hashCode, null);
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
