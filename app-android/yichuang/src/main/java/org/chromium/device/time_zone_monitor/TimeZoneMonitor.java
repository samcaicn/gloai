package org.chromium.device.time_zone_monitor;

import WV.AbstractC0721ah;
import WV.C1290jV;
import android.content.IntentFilter;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TimeZoneMonitor {
    public final C1290jV a;
    public long b;

    public TimeZoneMonitor(long j) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.TIMEZONE_CHANGED");
        C1290jV c1290jV = new C1290jV(this);
        this.a = c1290jV;
        this.b = j;
        AbstractC0721ah.c(AbstractC0721ah.a, c1290jV, intentFilter);
    }

    public static TimeZoneMonitor getInstance(long j) {
        return new TimeZoneMonitor(j);
    }

    public final void stop() {
        AbstractC0721ah.a.unregisterReceiver(this.a);
        this.b = 0L;
    }
}
