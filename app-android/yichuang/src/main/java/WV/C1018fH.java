package WV;

import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fH, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1018fH {
    public static final C1018fH b;
    public static final C1018fH c;
    public static final C1018fH d;
    public final AbstractC0229Iv a;

    static {
        AbstractC0229Iv abstractC0229Iv;
        EnumSet allOf = EnumSet.allOf(EnumC1083gH.class);
        if (allOf != null) {
            if (allOf.isEmpty()) {
                int i = AbstractC0229Iv.c;
                abstractC0229Iv = RK.j;
            } else {
                abstractC0229Iv = C2339zv.m(EnumSet.copyOf((Collection) allOf));
            }
        } else {
            Iterator it = allOf.iterator();
            if (it.hasNext()) {
                EnumSet of = EnumSet.of((Enum) it.next());
                while (it.hasNext()) {
                    of.add(it.next());
                }
                abstractC0229Iv = C2339zv.m(of);
            } else {
                int i2 = AbstractC0229Iv.c;
                abstractC0229Iv = RK.j;
            }
        }
        b = new C1018fH(abstractC0229Iv);
        int i3 = AbstractC0229Iv.c;
        c = new C1018fH(RK.j);
        d = new C1018fH(C2339zv.m(EnumSet.of(EnumC1083gH.b, new EnumC1083gH[0])));
    }

    public C1018fH(AbstractC0229Iv abstractC0229Iv) {
        this.a = abstractC0229Iv;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1018fH) {
            if (this.a.equals(((C1018fH) obj).a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
