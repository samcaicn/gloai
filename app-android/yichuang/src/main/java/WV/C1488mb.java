package WV;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1488mb extends BroadcastReceiver {
    public final /* synthetic */ C1680pb a;

    public C1488mb(C1680pb c1680pb) {
        this.a = c1680pb;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z;
        C1680pb c1680pb = this.a;
        c1680pb.getClass();
        if (!"android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
            Log.e("cr_BatteryStatusManager", "Unexpected intent.");
            return;
        }
        boolean z2 = false;
        boolean booleanExtra = intent.getBooleanExtra("present", false);
        int intExtra = intent.getIntExtra("plugged", -1);
        C0780bb c0780bb = c1680pb.a;
        if (booleanExtra && intExtra != -1) {
            double intExtra2 = intent.getIntExtra("level", -1) / intent.getIntExtra("scale", -1);
            double d = 0.0d;
            if (intExtra2 < 0.0d || intExtra2 > 1.0d) {
                intExtra2 = 1.0d;
            }
            if (intExtra != 0) {
                z = true;
            } else {
                z = false;
            }
            if (intent.getIntExtra("status", -1) == 5) {
                z2 = true;
            }
            if (!z || !z2) {
                d = Double.POSITIVE_INFINITY;
            }
            C1360kb c1360kb = new C1360kb();
            c1360kb.b = z;
            c1360kb.c = d;
            c1360kb.d = Double.POSITIVE_INFINITY;
            c1360kb.e = intExtra2;
            if (c1680pb.d != null) {
                new C1552nb(c1680pb, c1360kb).c(AbstractC1455m4.e);
                return;
            } else {
                c0780bb.a(c1360kb);
                return;
            }
        }
        c0780bb.a(new C1360kb());
    }
}
