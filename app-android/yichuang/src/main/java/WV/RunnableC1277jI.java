package WV;

import android.content.Context;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import org.chromium.base.Callback;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jI, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1277jI implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Callback b;

    public /* synthetic */ RunnableC1277jI(C1469mI c1469mI, Q8 q8) {
        this.b = q8;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [WV.z2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [WV.L2, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Callback callback = this.b;
        switch (i) {
            case 0:
                AbstractC1410lN.a("PlatformServiceBridgeImpl.queryUsageReporting");
                try {
                    AbstractC0406Pr abstractC0406Pr = new AbstractC0406Pr(AbstractC0721ah.a, AbstractC1356kX.a, new Object(), C0380Or.c);
                    C1927tT b = C1927tT.b();
                    b.d = new Object();
                    b.c = 4501;
                    boolean z = false;
                    try {
                        if (((YG) ((XG) MT.a(abstractC0406Pr.b(0, b.a()))).a).a.a == 1) {
                            z = true;
                        }
                    } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                        Log.e("cr_PlatformSer-Internal", "UsageReporting query failed");
                    }
                    ThreadUtils.e(callback.b(Boolean.valueOf(z)));
                    return;
                } finally {
                    try {
                        Trace.endSection();
                    } catch (Throwable unused2) {
                    }
                }
            default:
                Q8 q8 = (Q8) callback;
                Context context = AbstractC0721ah.a;
                AbstractC1410lN.a("PlatformServiceBridgeImpl.querySafeBrowsingUserConsent");
                try {
                    AbstractC0406Pr abstractC0406Pr2 = new AbstractC0406Pr(context, AM.a, InterfaceC2284z2.a, new C0380Or(new Object(), Looper.getMainLooper()));
                    C1927tT b2 = C1927tT.b();
                    b2.c = 4201;
                    b2.d = new Object();
                    ET b3 = abstractC0406Pr2.b(0, b2.a());
                    C1341kI c1341kI = new C1341kI(q8);
                    b3.getClass();
                    b3.a(CT.a, c1341kI);
                    return;
                } finally {
                    try {
                        Trace.endSection();
                    } catch (Throwable unused3) {
                    }
                }
        }
    }

    public /* synthetic */ RunnableC1277jI(Callback callback) {
        this.b = callback;
    }
}
