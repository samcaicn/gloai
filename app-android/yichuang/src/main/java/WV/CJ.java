package WV;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import org.chromium.net.ProxyChangeListener;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CJ extends BroadcastReceiver {
    public final ProxyChangeListener a;

    public CJ(ProxyChangeListener proxyChangeListener) {
        this.a = proxyChangeListener;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.PROXY_CHANGE".equals(intent.getAction())) {
            ProxyChangeListener proxyChangeListener = this.a;
            proxyChangeListener.getClass();
            DJ dj = new DJ(0, intent, proxyChangeListener);
            if (proxyChangeListener.a == Looper.myLooper()) {
                dj.run();
            } else {
                proxyChangeListener.b.post(dj);
            }
        }
    }
}
