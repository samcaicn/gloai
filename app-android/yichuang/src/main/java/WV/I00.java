package WV;

import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class I00 {
    public static I00 b;
    public int a;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, WV.I00] */
    public static I00 b() {
        if (b == null) {
            b = new Object();
        }
        return b;
    }

    public static boolean c(WebContents webContents, int i) {
        int i2 = b().a;
        if (i2 == 0) {
            i2 = J.N.IO(0, webContents);
        }
        if (i2 != i) {
            return false;
        }
        return true;
    }

    public static boolean d(WebContents webContents) {
        int i = b().a;
        if (i == 0) {
            i = J.N.IO(0, webContents);
        }
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final C1050fn a(WebContents webContents) {
        int i = this.a;
        if (i == 0) {
            i = J.N.IO(0, webContents);
        }
        if (i == 1) {
            return C1372kn.m;
        }
        if (i != 2 && i != 3 && i != 4) {
            return null;
        }
        return C1372kn.n;
    }
}
