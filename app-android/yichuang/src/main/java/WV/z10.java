package WV;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class z10 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.security.action.TRUST_STORE_CHANGED".equals(intent.getAction())) {
            try {
                A10.a();
                return;
            } catch (KeyStoreException e) {
                Log.e("cr_X509Util", "Unable to reload the default TrustManager", e);
                return;
            } catch (NoSuchAlgorithmException e2) {
                Log.e("cr_X509Util", "Unable to reload the default TrustManager", e2);
                return;
            } catch (CertificateException e3) {
                Log.e("cr_X509Util", "Unable to reload the default TrustManager", e3);
                return;
            }
        }
        if ("android.security.action.KEYCHAIN_CHANGED".equals(intent.getAction())) {
            J.N.V(23);
        } else if ("android.security.action.KEY_ACCESS_CHANGED".equals(intent.getAction()) && !intent.getBooleanExtra("android.security.extra.KEY_ACCESSIBLE", false)) {
            J.N.V(23);
        }
    }
}
