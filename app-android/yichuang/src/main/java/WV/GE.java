package WV;

import android.net.NetworkCapabilities;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GE {
    public final NetworkCapabilities a;

    public GE(NetworkCapabilities networkCapabilities) {
        this.a = networkCapabilities;
    }

    public final boolean a(int i) {
        NetworkCapabilities networkCapabilities = this.a;
        if (networkCapabilities != null) {
            return networkCapabilities.hasCapability(i);
        }
        if (i >= 0 && i < 64 && (1 << i) != 0) {
            return true;
        }
        return false;
    }

    public final boolean b(int i) {
        NetworkCapabilities networkCapabilities = this.a;
        if (networkCapabilities != null) {
            return networkCapabilities.hasTransport(i);
        }
        if (i >= 0 && i < 64 && (1 << i) != 0) {
            return true;
        }
        return false;
    }
}
