package WV;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import org.chromium.android_webview.AwPacProcessor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class E8 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ AwPacProcessor a;

    public E8(AwPacProcessor awPacProcessor) {
        this.a = awPacProcessor;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        AwPacProcessor awPacProcessor = this.a;
        if (network.equals(awPacProcessor.b)) {
            awPacProcessor.a(network, linkProperties);
        }
    }
}
