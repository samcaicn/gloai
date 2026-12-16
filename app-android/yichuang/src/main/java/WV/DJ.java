package WV;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.ProxyInfo;
import android.os.Bundle;
import android.util.Log;
import org.chromium.net.ProxyChangeListener;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class DJ implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Intent b;
    public final /* synthetic */ Object c;

    public /* synthetic */ DJ(int i, Intent intent, Object obj) {
        this.a = i;
        this.c = obj;
        this.b = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EJ a;
        EJ ej = null;
        Intent intent = this.b;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                ProxyChangeListener proxyChangeListener = (ProxyChangeListener) obj;
                proxyChangeListener.getClass();
                EJ a2 = EJ.a(((ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity")).getDefaultProxy());
                if (a2 == null) {
                    ej = EJ.e;
                } else if (a2.a.equals("localhost") && a2.b == -1) {
                    Bundle extras = intent.getExtras();
                    if (extras == null) {
                        a = null;
                    } else {
                        a = EJ.a((ProxyInfo) extras.get("android.intent.extra.PROXY_INFO"));
                    }
                    Log.i("cr_ProxyChangeListener", "configFromConnectivityManager = " + a2 + ", configFromIntent = " + a);
                    if (a != null) {
                        ej = new EJ(a.a, a.b, a2.c, a2.d);
                    }
                } else {
                    ej = a2;
                }
                proxyChangeListener.a(ej);
                return;
            default:
                int i = ProxyChangeListener.ProxyReceiver.b;
                ProxyChangeListener.ProxyReceiver proxyReceiver = (ProxyChangeListener.ProxyReceiver) obj;
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    ej = EJ.a((ProxyInfo) extras2.get("android.intent.extra.PROXY_INFO"));
                }
                proxyReceiver.a.a(ej);
                return;
        }
    }
}
