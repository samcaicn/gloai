package org.chromium.ui.base;

import WV.AbstractC0721ah;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class IdleDetector extends BroadcastReceiver {
    public boolean a;
    public long b;

    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.ui.base.IdleDetector, android.content.BroadcastReceiver] */
    public static IdleDetector create() {
        ?? broadcastReceiver = new BroadcastReceiver();
        if (broadcastReceiver.isScreenLocked()) {
            broadcastReceiver.a = true;
            broadcastReceiver.b = SystemClock.elapsedRealtime();
        } else {
            broadcastReceiver.a = false;
            broadcastReceiver.b = 0L;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        AbstractC0721ah.c(AbstractC0721ah.a, broadcastReceiver, intentFilter);
        return broadcastReceiver;
    }

    public final long getIdleTime() {
        if (!this.a) {
            return 0L;
        }
        return TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.b);
    }

    public final boolean isScreenLocked() {
        Context context = AbstractC0721ah.a;
        if (((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return true;
        }
        if (((PowerManager) context.getSystemService("power")) == null) {
            return false;
        }
        return !r2.isInteractive();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            this.a = true;
            this.b = SystemClock.elapsedRealtime();
        } else if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            this.a = false;
            this.b = 0L;
        }
    }
}
