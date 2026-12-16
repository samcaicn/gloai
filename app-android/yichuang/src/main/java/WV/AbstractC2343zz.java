package WV;

import java.util.Iterator;
import java.util.regex.Pattern;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2343zz {
    public static final Pattern a = Pattern.compile("(\\w+).*");

    public static String a(LK lk) {
        if (lk.isEmpty()) {
            return null;
        }
        C0867cy c0867cy = new C0867cy("+");
        Iterator it = lk.iterator();
        StringBuilder sb = new StringBuilder();
        c0867cy.a(sb, it);
        return AbstractC0247Jn.a("transform=", sb.toString());
    }
}
