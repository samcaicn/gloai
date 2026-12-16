package WV;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1189hw {
    public int b;
    public final O0 c;
    public final SparseArray a = new SparseArray();
    public final HashMap d = new HashMap();

    public C1189hw(O0 o0) {
        this.c = o0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(PendingIntent pendingIntent, M00 m00) {
        int i = this.b;
        int i2 = i + 1000;
        this.b = (i + 1) % 100;
        IntentSender intentSender = pendingIntent.getIntentSender();
        Activity activity = (Activity) this.c.a.get();
        if (activity != null) {
            try {
                activity.startIntentSenderForResult(intentSender, i2, new Intent(), 0, 0, 0);
                this.a.put(i2, m00);
                this.d.put(Integer.valueOf(i2), null);
                return i2;
            } catch (IntentSender.SendIntentException unused) {
                return -1;
            }
        }
        return -1;
    }
}
