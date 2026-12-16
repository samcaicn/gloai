package org.chromium.device.vibration;

import WV.AbstractC0721ah;
import android.content.Context;
import android.media.AudioManager;
import android.os.Vibrator;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class VibrationManagerAndroid {
    public final AudioManager a;
    public final Vibrator b;
    public final boolean c;

    public VibrationManagerAndroid() {
        boolean z;
        Context context = AbstractC0721ah.a;
        this.a = (AudioManager) context.getSystemService("audio");
        this.b = (Vibrator) context.getSystemService("vibrator");
        if (context.checkCallingOrSelfPermission("android.permission.VIBRATE") == 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (!z) {
            Log.w("cr_VibrationManager", "Failed to use vibrate API, requires VIBRATE permission.");
        }
    }

    public static VibrationManagerAndroid getInstance() {
        return new VibrationManagerAndroid();
    }

    public final void cancel() {
        if (this.c) {
            this.b.cancel();
        }
    }

    public final void vibrate(long j) {
        long max = Math.max(1L, Math.min(j, 10000L));
        if (this.a.getRingerMode() != 0 && this.c) {
            this.b.vibrate(max);
        }
    }
}
