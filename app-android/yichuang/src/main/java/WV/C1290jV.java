package WV;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import org.chromium.device.time_zone_monitor.TimeZoneMonitor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jV, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1290jV extends BroadcastReceiver {
    public final /* synthetic */ TimeZoneMonitor a;

    public C1290jV(TimeZoneMonitor timeZoneMonitor) {
        this.a = timeZoneMonitor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!"android.intent.action.TIMEZONE_CHANGED".equals(intent.getAction())) {
            Log.e("cr_TimeZoneMonitor", "unexpected intent");
        } else {
            TimeZoneMonitor timeZoneMonitor = this.a;
            J.N.VJO(118, timeZoneMonitor.b, timeZoneMonitor);
        }
    }
}
