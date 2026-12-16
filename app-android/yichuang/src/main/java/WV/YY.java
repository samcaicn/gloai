package WV;

import java.util.regex.Pattern;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class YY {
    public static final Pattern f = Pattern.compile("(?:(http|https|file)\\:\\/\\/)?(?:([^/?#:]+(?::[^/?#]+)?)@)?([a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef%_-][a-zA-Z0-9 -\ud7ff豈-\ufdcfﷰ-\uffef%_\\.-]*|\\[[0-9a-fA-F:\\.]+\\])?(?:\\:([0-9]*))?(\\/?[^#]*)?.*", 2);
    public String a;
    public String b;
    public int c;
    public String d;
    public String e;

    public final String toString() {
        String str;
        String str2 = this.a;
        String str3 = "";
        int i = this.c;
        if ((i == 443 || !str2.equals("https")) && (i == 80 || !str2.equals("http"))) {
            str = "";
        } else {
            str = AbstractC0247Jn.a(":", Integer.toString(i));
        }
        String str4 = this.e;
        if (str4.length() > 0) {
            str3 = AbstractC1960u.a(str4, "@");
        }
        return str2 + "://" + str3 + this.b + str + this.d;
    }
}
