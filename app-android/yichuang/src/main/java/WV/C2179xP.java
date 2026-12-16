package WV;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2179xP extends AbstractC0804c {
    public static final Set b;
    public static final C1209iD c;
    public static final C2051vP d;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, WV.iD] */
    static {
        Set<C1336kD> unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(AbstractC1461mA.a, I1.a, FA.a)));
        b = unmodifiableSet;
        C1272jD c1272jD = new C1272jD();
        c1272jD.d = AbstractC1464mD.b;
        for (C1336kD c1336kD : unmodifiableSet) {
            AbstractC0443Rc.a(c1336kD, "key");
            HashMap hashMap = c1272jD.b;
            HashMap hashMap2 = c1272jD.a;
            boolean z = c1336kD.c;
            if (z) {
                C1209iD c1209iD = C1272jD.f;
                if (z) {
                    hashMap2.remove(c1336kD);
                    hashMap.put(c1336kD, c1209iD);
                } else {
                    throw new IllegalArgumentException("key must be repeating");
                }
            } else {
                C1209iD c1209iD2 = C1272jD.e;
                hashMap.remove(c1336kD);
                hashMap2.put(c1336kD, c1209iD2);
            }
        }
        ?? obj = new Object();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        hashMap3.putAll(c1272jD.a);
        hashMap4.putAll(c1272jD.b);
        c = obj;
        d = new C2051vP(Level.ALL, unmodifiableSet, obj);
    }

    public C2179xP(String str, Level level, Set set, C1209iD c1209iD) {
        super(str);
        if (str.length() > 23) {
            int length = str.length() - 1;
            while (true) {
                if (length >= 0) {
                    char charAt = str.charAt(length);
                    if (charAt == '.' || charAt == '$') {
                        break;
                    } else {
                        length--;
                    }
                } else {
                    length = -1;
                    break;
                }
            }
            str = str.substring(length + 1);
        }
        String a = AbstractC0247Jn.a("", str);
        a.substring(0, Math.min(a.length(), 23));
    }
}
