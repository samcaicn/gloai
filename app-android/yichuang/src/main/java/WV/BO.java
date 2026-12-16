package WV;

import android.content.Context;
import android.content.Intent;
import android.content.ReceiverCallNotAllowedException;
import android.content.ServiceConnection;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class BO {
    public static boolean a(Context context, Intent intent, ServiceConnection serviceConnection) {
        try {
            boolean bindService = context.bindService(intent, serviceConnection, 1);
            if (!bindService) {
                context.unbindService(serviceConnection);
            }
            return bindService;
        } catch (ReceiverCallNotAllowedException unused) {
            context.unbindService(serviceConnection);
            return false;
        }
    }
}
