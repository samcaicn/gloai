package f.d.b.w.a;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import f.d.b.n;
import f.d.b.w.r;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {
    public volatile int a;
    public volatile long b = -1;

    public d(Context context) {
    }

    public int a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.b < 60000) {
            return this.a;
        }
        this.a = b(currentTimeMillis);
        return this.a;
    }

    public final int b(long j) {
        Context x = n.x();
        if (x == null) {
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            BatteryManager batteryManager = (BatteryManager) x.getSystemService("batterymanager");
            this.b = j;
            return batteryManager.getIntProperty(4);
        }
        Intent registerReceiver = x.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), null, r.b().a());
        if (registerReceiver != null) {
            int intExtra = registerReceiver.getIntExtra("level", 0);
            int intExtra2 = registerReceiver.getIntExtra("scale", 100);
            this.b = j;
            return (int) ((intExtra * 100.0f) / intExtra2);
        }
        return 0;
    }
}
