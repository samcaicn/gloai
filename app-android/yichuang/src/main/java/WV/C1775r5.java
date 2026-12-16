package WV;

import android.os.SystemClock;
import org.chromium.base.TraceEvent;
import org.chromium.content.browser.accessibility.WebContentsAccessibilityImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.r5, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1775r5 {
    public final C1166hZ a;
    public final RunnableC1712q5 b = new Runnable() { // from class: WV.q5
        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            C1775r5 c1775r5 = C1775r5.this;
            C1166hZ c1166hZ = c1775r5.a;
            TraceEvent.a("WebContentsAccessibilityImpl.AutoDisableAccessibilityHandler.onDisabled", null);
            WebContentsAccessibilityImpl webContentsAccessibilityImpl = c1166hZ.a;
            N n = webContentsAccessibilityImpl.A;
            if (webContentsAccessibilityImpl.K == 0) {
                z = true;
            } else {
                z = false;
            }
            n.getClass();
            TraceEvent.a("AccessibilityHistogramRecorder.onDisabledCalled", null);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (z) {
                AbstractC1663pK.i(elapsedRealtime - n.g, "Accessibility.Android.AutoDisableV2.EnabledTime.Initial");
                AbstractC1663pK.c("Accessibility.Android.AutoDisableV2.DisableCalled.Initial", true);
            } else {
                AbstractC1663pK.i(elapsedRealtime - n.g, "Accessibility.Android.AutoDisableV2.EnabledTime.Successive");
                AbstractC1663pK.c("Accessibility.Android.AutoDisableV2.DisableCalled.Successive", true);
            }
            n.h = elapsedRealtime;
            AbstractC1663pK.i(elapsedRealtime - n.g, "Accessibility.Android.Usage.NativeInit");
            n.g = -1L;
            TraceEvent.b("AccessibilityHistogramRecorder.onDisabledCalled");
            J.N.VJ(50, webContentsAccessibilityImpl.f);
            webContentsAccessibilityImpl.D.a();
            webContentsAccessibilityImpl.C.clear();
            webContentsAccessibilityImpl.f11J = true;
            TraceEvent.b("WebContentsAccessibilityImpl.AutoDisableAccessibilityHandler.onDisabled");
            c1775r5.c = false;
        }
    };
    public boolean c;

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.q5] */
    public C1775r5(C1166hZ c1166hZ) {
        this.a = c1166hZ;
    }

    public final void a() {
        if (!this.c) {
            return;
        }
        this.a.a.k.removeCallbacks(this.b);
        this.c = false;
    }
}
