package WV;

import android.os.SystemClock;
import org.chromium.ui.accessibility.AccessibilityState;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class N {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public boolean l;

    public final void a() {
        this.k = (SystemClock.elapsedRealtime() - this.j) + this.k;
    }

    public final void b() {
        String str;
        String str2;
        if (!AccessibilityState.k) {
            AccessibilityState.e();
        }
        boolean z = AccessibilityState.j.a;
        boolean c = AccessibilityState.c();
        int i = this.a;
        if (i > 0) {
            int i2 = (int) (((this.b * 1.0d) / i) * 100.0d);
            int i3 = 100 - i2;
            AbstractC1663pK.h(i3, 101, "Accessibility.Android.OnDemand.PercentageDropped");
            if (z) {
                str = "Accessibility.Android.OnDemand.PercentageDropped.Complete";
            } else if (c) {
                str = "Accessibility.Android.OnDemand.PercentageDropped.FormControls";
            } else {
                str = "Accessibility.Android.OnDemand.PercentageDropped.Basic";
            }
            AbstractC1663pK.h(i3, 101, str);
            AbstractC1663pK.f(this.a - this.b, "Accessibility.Android.OnDemand.EventsDropped", 10000, 100);
            if (i2 == 0) {
                AbstractC1663pK.f(this.a - this.b, "Accessibility.Android.OnDemand.OneHundredPercentEventsDropped", 10000, 100);
                if (z) {
                    str2 = "Accessibility.Android.OnDemand.OneHundredPercentEventsDropped.Complete";
                } else if (c) {
                    str2 = "Accessibility.Android.OnDemand.OneHundredPercentEventsDropped.FormControls";
                } else {
                    str2 = "Accessibility.Android.OnDemand.OneHundredPercentEventsDropped.Basic";
                }
                AbstractC1663pK.f(this.a - this.b, str2, 10000, 100);
            }
        }
        this.a = 0;
        this.b = 0;
        AbstractC1663pK.f(this.c, "Accessibility.Android.Cache.MaxNodesInCache", 3000, 100);
        AbstractC1663pK.h((int) (((this.d * 1.0d) / (this.e + r1)) * 100.0d), 101, "Accessibility.Android.Cache.PercentageRetrievedFromCache");
        this.c = 0;
        this.d = 0;
        this.e = 0;
        long j = this.k;
        if (((float) j) < 0.001f) {
            return;
        }
        AbstractC1663pK.g("Accessibility.Android.Performance.CreateAccessibilityNodeInfo.TotalTime", j, 1L, 60000L, 80);
    }

    public final void c() {
        if (this.f < 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f;
        if (elapsedRealtime - j < 250) {
            this.f = -1L;
            return;
        }
        AbstractC1663pK.i(elapsedRealtime - j, "Accessibility.Android.Usage.Foreground");
        long j2 = this.g;
        if (j2 < 0) {
            this.f = -1L;
            return;
        }
        AbstractC1663pK.i(elapsedRealtime - j2, "Accessibility.Android.Usage.NativeInit");
        long abs = Math.abs(this.g - this.f);
        if (abs < 500 || abs / (elapsedRealtime - this.f) < 0.03d) {
            AbstractC1663pK.i(elapsedRealtime - this.g, "Accessibility.Android.Usage.A11yAlwaysOn");
        }
        this.f = -1L;
    }

    public final void d() {
        if (this.l || !((Boolean) AccessibilityState.b().first).booleanValue()) {
            return;
        }
        AbstractC1663pK.g("Accessibility.Android.Performance.TimeUntilFirstAccessibilityFocus", SystemClock.elapsedRealtime() - this.g, 1L, 5000L, 80);
        this.l = true;
    }
}
