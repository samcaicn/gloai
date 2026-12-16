package org.chromium.android_webview;

import WV.AbstractC0247Jn;
import WV.AbstractC1960u;
import WV.C0284Ky;
import WV.S7;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwCookieManager {
    public final long a;

    public AwCookieManager(long j) {
        C0284Ky.i.b();
        this.a = j;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.S7, java.lang.Object] */
    public static S7 a(String str, String str2) {
        if (str.startsWith("http:///.")) {
            String substring = str.substring(8);
            str = AbstractC0247Jn.a("http://", str.substring(9));
            if (!str2.matches("^.*(?i);[\\t ]*Domain[\\t ]*=.*$")) {
                if (str2.matches("^.*;\\s*$")) {
                    str2 = AbstractC1960u.b(str2, " Domain=", substring);
                } else {
                    str2 = AbstractC1960u.b(str2, "; Domain=", substring);
                }
            }
        }
        ?? obj = new Object();
        obj.a = str;
        obj.b = str2;
        return obj;
    }

    public static AwCookieManager create(long j) {
        return new AwCookieManager(j);
    }
}
