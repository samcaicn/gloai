package WV;

import android.content.Context;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Zn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0662Zn {
    public final EnumC2157x3 a;
    public final Context b;
    public final A3 c;
    public AbstractC0125Ev d;
    public final LK e;
    public final QK f;
    public final C0610Xn g;

    public C0662Zn(C0636Yn c0636Yn) {
        int i;
        this.a = c0636Yn.a;
        this.b = c0636Yn.b;
        this.c = c0636Yn.c;
        this.d = c0636Yn.d;
        this.e = c0636Yn.e;
        Set entrySet = c0636Yn.f.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        C0177Gv c0177Gv = new C0177Gv(i);
        c0177Gv.c(entrySet);
        this.f = c0177Gv.a();
        this.g = c0636Yn.g;
    }

    public final C0506Tn a(EnumC0454Rn enumC0454Rn) {
        C0506Tn c0506Tn = (C0506Tn) this.f.get(enumC0454Rn);
        if (c0506Tn == null) {
            return new C0506Tn(enumC0454Rn, 1);
        }
        return c0506Tn;
    }

    public final AbstractC0125Ev b() {
        if (this.d == null) {
            try {
                AbstractC0125Ev l = AbstractC0125Ev.l((List) new C1245io(this.b).a().get());
                this.d = l;
                if (l == null) {
                    return LK.e;
                }
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalArgumentException("Retrieval of recent fix data failed", e);
            }
        }
        return this.d;
    }

    public final String toString() {
        ZD zd = new ZD(C0662Zn.class.getSimpleName());
        zd.a(this.a, "entry_point");
        zd.a(this.b, "context");
        zd.a(this.c, "appDoctorLogger");
        zd.a(this.d, "recentFixes");
        zd.a(this.e, "fixesExecutedThisIteration");
        zd.a(this.f, "fixStatusesExecutedThisIteration");
        zd.a(this.g, "currentFixer");
        String valueOf = String.valueOf(false);
        ZD zd2 = new ZD();
        ((ZD) zd.d).c = zd2;
        zd.d = zd2;
        zd2.d = valueOf;
        zd2.b = "processRestartNeeded";
        String valueOf2 = String.valueOf(false);
        ZD zd3 = new ZD();
        ((ZD) zd.d).c = zd3;
        zd.d = zd3;
        zd3.d = valueOf2;
        zd3.b = "appRestartNeeded";
        return zd.toString();
    }
}
