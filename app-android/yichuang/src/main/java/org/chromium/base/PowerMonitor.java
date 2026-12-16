package org.chromium.base;

import WV.AbstractC0657Zi;
import WV.AbstractC0721ah;
import WV.C0000Aa;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.PowerManager;
import org.chromium.base.PowerMonitor;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PowerMonitor {
    public static boolean a;
    public static int b;

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.lang.Runnable] */
    public static void a() {
        if (a) {
            return;
        }
        a = true;
        if (C0000Aa.b.b("PostPowerMonitorBroadcastReceiverInitToBackground")) {
            PostTask.c(1, new Object());
        } else {
            b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.os.PowerManager$OnThermalStatusChangedListener, java.lang.Object] */
    public static void b() {
        Context context = AbstractC0721ah.a;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        AbstractC0721ah.c(context, new BroadcastReceiver(), intentFilter);
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager != 0) {
            powerManager.addThermalStatusListener(new Object());
        }
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), null, null, 0);
        if (registerReceiver != null) {
            final int intExtra = registerReceiver.getIntExtra("plugged", 0);
            PostTask.c(7, new Runnable() { // from class: WV.EI
                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    if (PowerMonitor.b == 0) {
                        if (intExtra == 0) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        PowerMonitor.b = i;
                        J.N.V(11);
                    }
                }
            });
        }
    }

    public static int getBatteryPowerStatus() {
        if (!a) {
            a();
        }
        int i = b;
        if (i != 0) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            throw new IllegalStateException(AbstractC0657Zi.a(b, "Unexpected value: "));
        }
        return 0;
    }

    public static int getCurrentThermalStatus() {
        if (!a) {
            a();
        }
        PowerManager powerManager = (PowerManager) AbstractC0721ah.a.getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        return powerManager.getCurrentThermalStatus();
    }

    public static int getRemainingBatteryCapacity() {
        if (!a) {
            a();
        }
        return ((BatteryManager) AbstractC0721ah.a.getSystemService("batterymanager")).getIntProperty(1);
    }
}
