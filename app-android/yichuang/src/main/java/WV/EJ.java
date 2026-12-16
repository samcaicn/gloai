package WV;

import android.net.ProxyInfo;
import android.net.Uri;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EJ {
    public static final EJ e = new EJ("", 0, "", new String[0]);
    public final String a;
    public final int b;
    public final String c;
    public final String[] d;

    public EJ(String str, int i, String str2, String[] strArr) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = strArr;
    }

    public static EJ a(ProxyInfo proxyInfo) {
        String str = null;
        if (proxyInfo == null) {
            return null;
        }
        String host = proxyInfo.getHost();
        Uri pacFileUrl = proxyInfo.getPacFileUrl();
        if (host == null) {
            host = "";
        }
        int port = proxyInfo.getPort();
        if (!Uri.EMPTY.equals(pacFileUrl)) {
            str = pacFileUrl.toString();
        }
        return new EJ(host, port, str, proxyInfo.getExclusionList());
    }

    public final String toString() {
        String str;
        String str2 = this.a;
        if (!str2.equals("localhost") && !str2.isEmpty()) {
            str2 = "<redacted>";
        }
        if (this.c == null) {
            str = "null";
        } else {
            str = "\"<redacted>\"";
        }
        return "ProxyConfig [mHost=\"" + str2 + "\", mPort=" + this.b + ", mPacUrl=" + str + "]";
    }
}
