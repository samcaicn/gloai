package WV;

import android.app.ActivityManager;
import org.chromium.base.MemoryPressureListener;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC2102wC implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC2102wC(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        switch (this.a) {
            case 0:
                C2294zC c2294zC = (C2294zC) this.b;
                c2294zC.c = false;
                Integer num2 = c2294zC.b;
                Integer num3 = null;
                if (num2 != null && c2294zC.a != num2.intValue()) {
                    int intValue = c2294zC.b.intValue();
                    c2294zC.b = null;
                    PostTask.b(7, c2294zC.f, 60000);
                    c2294zC.c = true;
                    c2294zC.a = intValue;
                    C1403lG c1403lG = MemoryPressureListener.a;
                    if (c1403lG != null) {
                        C1339kG c1339kG = new C1339kG(c1403lG);
                        while (c1339kG.hasNext()) {
                            ((InterfaceC1974uC) c1339kG.next()).a(intValue);
                        }
                        return;
                    }
                    return;
                }
                if (c2294zC.d && c2294zC.a == 2) {
                    if (c2294zC.e) {
                        PostTask.c(1, new RunnableC2102wC(1, c2294zC));
                        return;
                    }
                    try {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        num3 = C2294zC.a(runningAppProcessInfo.lastTrimLevel);
                    } catch (Exception unused) {
                    }
                    if (num3 != null) {
                        c2294zC.b(num3.intValue());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                C2294zC c2294zC2 = (C2294zC) this.b;
                c2294zC2.getClass();
                try {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo2);
                    num = C2294zC.a(runningAppProcessInfo2.lastTrimLevel);
                } catch (Exception unused2) {
                    num = null;
                }
                if (num != null) {
                    PostTask.c(7, new RunnableC2166xC(c2294zC2, num, 0));
                    return;
                }
                return;
            default:
                ((ComponentCallbacks2C2230yC) this.b).a.b(2);
                return;
        }
    }
}
