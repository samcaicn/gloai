package WV;

import com.google.apps.tiktok.tracing.ErrorTrace$TraceCauseCheckingDisabled;
import java.util.UUID;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.My, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0335My {
    public final RunnableC1285jQ a(String str) {
        boolean z;
        LV u;
        AbstractC1477mQ abstractC1477mQ = C1413lQ.e;
        GU a = AbstractC1375kq.a();
        LV lv = a.b;
        if (lv == JP.f) {
            lv = null;
            AbstractC1375kq.b(a, null);
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        if (lv == null) {
            UUID b = C0865cw.c.b();
            ErrorTrace$TraceCauseCheckingDisabled errorTrace$TraceCauseCheckingDisabled = LD.f;
            AbstractC0229Iv abstractC0229Iv = (AbstractC0229Iv) AbstractC1375kq.a.get();
            if (!abstractC0229Iv.isEmpty()) {
                abstractC0229Iv.forEach(new Object());
            }
            u = new ND(b, str, abstractC1477mQ, errorTrace$TraceCauseCheckingDisabled, false, a);
        } else if (lv instanceof InterfaceC0219Il) {
            u = ((InterfaceC0219Il) lv).r(str, abstractC1477mQ, false, a);
        } else {
            u = lv.u(str, abstractC1477mQ, a);
        }
        AbstractC1375kq.b(a, u);
        return new RunnableC1285jQ(u, z2);
    }

    public final void b() {
    }
}
