package WV;

import android.net.Network;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class QE implements Runnable {
    public final /* synthetic */ Network a;
    public final /* synthetic */ SE b;

    public QE(SE se, Network network) {
        this.a = network;
        this.b = se;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.d.d(this.a.getNetworkHandle());
    }
}
