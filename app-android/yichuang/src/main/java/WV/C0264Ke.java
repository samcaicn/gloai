package WV;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ke, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0264Ke {
    public final Set a;
    public final Set b;
    public final String c;
    public final String d;
    public final C1859sP e;
    public Integer f;

    public C0264Ke(Set set, String str, String str2) {
        Set unmodifiableSet;
        C1859sP c1859sP = C1859sP.b;
        if (set == null) {
            unmodifiableSet = Collections.EMPTY_SET;
        } else {
            unmodifiableSet = Collections.unmodifiableSet(set);
        }
        this.a = unmodifiableSet;
        this.c = str;
        this.d = str2;
        this.e = c1859sP;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = Collections.EMPTY_MAP.values().iterator();
        if (!it.hasNext()) {
            this.b = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            throw new ClassCastException();
        }
    }
}
