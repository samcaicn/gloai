package org.chromium.android_webview.safe_browsing;

import WV.AbstractC0883dB;
import WV.AbstractC1410lN;
import WV.AbstractC1455m4;
import WV.AbstractC1663pK;
import WV.C0109Ef;
import WV.C1469mI;
import WV.ExecutorC1263j4;
import WV.RunnableC1277jI;
import android.os.Trace;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwSafeBrowsingConfigHelper {
    public static volatile boolean a;
    public static volatile boolean b;
    public static volatile boolean c;
    public static volatile boolean d;

    /* JADX WARN: Type inference failed for: r0v6, types: [WV.Q8, java.lang.Object] */
    public static void a() {
        AbstractC1410lN.a("AwSafeBrowsingConfigHelper.maybeEnableSafeBrowsingFromManifest");
        try {
            AbstractC1410lN.a("AwSafeBrowsingConfigHelper.getAppOptInPreference");
            try {
                Boolean bool = AbstractC0883dB.a().c;
                boolean z = false;
                if (bool == null) {
                    AbstractC1663pK.h(0, 3, "SafeBrowsing.WebView.AppOptIn");
                } else if (bool.booleanValue()) {
                    AbstractC1663pK.h(1, 3, "SafeBrowsing.WebView.AppOptIn");
                } else {
                    AbstractC1663pK.h(2, 3, "SafeBrowsing.WebView.AppOptIn");
                }
                if (bool == null) {
                    AbstractC1410lN.a("AwSafeBrowsingConfigHelper.isDisabledByCommandLine");
                    try {
                        boolean c2 = C0109Ef.d.c("webview-disable-safebrowsing-support");
                        Trace.endSection();
                        if (!c2) {
                            z = true;
                        }
                    } finally {
                    }
                } else {
                    z = bool.booleanValue();
                }
                d = z;
                ?? obj = new Object();
                C1469mI a2 = C1469mI.a();
                if (!a2.a) {
                    obj.a(null);
                } else {
                    ExecutorC1263j4 executorC1263j4 = AbstractC1455m4.e;
                    PostTask.c(1, new RunnableC1277jI(a2, obj));
                }
                Trace.endSection();
            } finally {
                try {
                    Trace.endSection();
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused2) {
            }
            throw th;
        }
    }

    public static boolean canUseGms() {
        return C1469mI.a().a;
    }

    public static boolean getSafeBrowsingEnabledByManifest() {
        return d;
    }

    public static boolean getSafeBrowsingUserOptIn() {
        if (!b) {
            b = true;
            AbstractC1663pK.c("SafeBrowsing.WebView.UserOptInKnown.FirstLoad", a);
        }
        AbstractC1663pK.c("SafeBrowsing.WebView.UserOptInKnown.EveryLoad", a);
        return c;
    }
}
