package WV;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class KM {
    /* JADX WARN: Type inference failed for: r3v4, types: [WV.LM, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [WV.LM, java.lang.Object] */
    public static LM a(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            ?? obj = new Object();
            new LinkedHashMap();
            obj.a = new PM(C0063Cl.a);
            return obj;
        }
        bundle.setClassLoader(LM.class.getClassLoader());
        C1334kB c1334kB = new C1334kB(bundle.size());
        for (String str : bundle.keySet()) {
            c1334kB.put(str, bundle.get(str));
        }
        c1334kB.b();
        c1334kB.m = true;
        if (c1334kB.i <= 0) {
            c1334kB = C1334kB.n;
        }
        ?? obj2 = new Object();
        new LinkedHashMap();
        obj2.a = new PM(c1334kB);
        return obj2;
    }
}
