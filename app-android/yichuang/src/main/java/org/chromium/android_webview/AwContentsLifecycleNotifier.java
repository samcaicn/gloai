package org.chromium.android_webview;

import WV.A7;
import WV.AbstractC1033fW;
import WV.AbstractC2289z7;
import WV.C1339kG;
import WV.C1403lG;
import WV.Q6;
import WV.RunnableC0775bW;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Supplier;
import org.chromium.android_webview.AwContentsLifecycleNotifier;
import org.chromium.components.crash.browser.ProcessExitReasonFromSystem;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwContentsLifecycleNotifier {
    public volatile int a = 3;
    public final C1403lG b = new C1403lG();

    public static AwContentsLifecycleNotifier getInstance() {
        return AbstractC2289z7.a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.y7] */
    public static void initialize() {
        if (Build.VERSION.SDK_INT >= 30) {
            final AwContentsLifecycleNotifier awContentsLifecycleNotifier = AbstractC2289z7.a;
            Objects.requireNonNull(awContentsLifecycleNotifier);
            final ?? r1 = new Supplier() { // from class: WV.y7
                @Override // java.util.function.Supplier
                public final Object get() {
                    return Integer.valueOf(AwContentsLifecycleNotifier.this.a);
                }
            };
            AbstractC1033fW.b.execute(new Runnable() { // from class: WV.cW
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1033fW.c = C2225y7.this;
                    ArrayList a = AbstractC1033fW.a();
                    int size = a.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = a.get(i);
                        i++;
                        C0968eW c0968eW = (C0968eW) obj;
                        if (c0968eW.a != Process.myPid()) {
                            int b = ProcessExitReasonFromSystem.b(c0968eW.a);
                            if (ProcessExitReasonFromSystem.a(b) != null) {
                                long j = c0968eW.b;
                                if (j > 0) {
                                    AbstractC1663pK.g("Android.WebView.HistoricalApplicationExitInfo.Delta2", System.currentTimeMillis() - j, 1L, 3600000L, 100);
                                }
                                Integer a2 = ProcessExitReasonFromSystem.a(b);
                                if (a2 != null) {
                                    AbstractC1663pK.h(a2.intValue(), 18, "Android.WebView.HistoricalApplicationExitInfo.Counts2");
                                }
                                String a3 = AbstractC0247Jn.a("Android.WebView.HistoricalApplicationExitInfo.Counts2.", (String) AbstractC1033fW.a.get(Integer.valueOf(c0968eW.c)));
                                Integer a4 = ProcessExitReasonFromSystem.a(b);
                                if (a4 != null) {
                                    AbstractC1663pK.h(a4.intValue(), 18, a3);
                                }
                            }
                        }
                    }
                    AbstractC1033fW.c(((Integer) AbstractC1033fW.c.get()).intValue());
                }
            });
        }
    }

    public final void onAppStateChanged(int i) {
        this.a = i;
        if (Build.VERSION.SDK_INT >= 30) {
            AbstractC1033fW.b.execute(new RunnableC0775bW(0));
        }
    }

    public final void onFirstWebViewCreated() {
        C1403lG c1403lG = this.b;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((A7) a.next()).b();
        }
    }

    public final void onLastWebViewDestroyed() {
        C1403lG c1403lG = this.b;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((A7) a.next()).a();
        }
    }
}
