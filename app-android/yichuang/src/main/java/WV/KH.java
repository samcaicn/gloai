package WV;

import android.net.Uri;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class KH {
    public static final Y3 a = new C2243yP(0);

    public static synchronized Uri a(String str) {
        Uri uri;
        synchronized (KH.class) {
            Y3 y3 = a;
            uri = (Uri) y3.get(str);
            if (uri == null) {
                uri = Uri.parse("content://com.google.android.gms.phenotype/" + Uri.encode(str));
                y3.put(str, uri);
            }
        }
        return uri;
    }
}
