package com.apm.insight.runtime.a;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import com.apm.insight.runtime.q;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class d {

    /* renamed from: a, reason: collision with root package name */
    private volatile int f823a;

    /* renamed from: b, reason: collision with root package name */
    private volatile long f824b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context) {
        this.f824b = -1L;
    }

    private int a(long j) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            BatteryManager batteryManager = (BatteryManager) ZeusTransformUtils.preCheckCast(context.getSystemService("batterymanager"), BatteryManager.class, "com.byted.broadcast.lite");
            this.f824b = j;
            return batteryManager.getIntProperty(4);
        }
        Intent registerReceiver = ZeusTransformUtils.registerReceiver(context, (PluginBroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), (String) null, q.b().a(), "com.byted.broadcast.lite");
        if (registerReceiver != null) {
            int intExtra = registerReceiver.getIntExtra("level", 0);
            int intExtra2 = registerReceiver.getIntExtra("scale", 100);
            this.f824b = j;
            return (int) ((intExtra * 100.0f) / intExtra2);
        }
        return 0;
    }

    public int a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f824b < 60000) {
            return this.f823a;
        }
        this.f823a = a(currentTimeMillis);
        return this.f823a;
    }
}
