package WV;

import com.google.apps.tiktok.tracing.ErrorTrace$MissingTraceException;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ND extends AbstractC1371km implements InterfaceC0219Il {
    public final Exception f;
    public final boolean g;
    public final boolean h;

    public ND(String str, InterfaceC0219Il interfaceC0219Il, AbstractC1477mQ abstractC1477mQ, boolean z, GU gu) {
        super(AbstractC0247Jn.a("<missing root>:", str), interfaceC0219Il, AbstractC1477mQ.b(abstractC1477mQ, C1413lQ.f), gu);
        this.f = interfaceC0219Il.v();
        this.h = interfaceC0219Il.j();
        this.g = z;
    }

    @Override // WV.LV
    public final AbstractC1477mQ f() {
        return C1413lQ.e;
    }

    @Override // WV.InterfaceC0219Il
    public final boolean j() {
        return this.h;
    }

    @Override // WV.InterfaceC0219Il
    public final ND r(String str, AbstractC1477mQ abstractC1477mQ, boolean z, GU gu) {
        boolean z2;
        boolean z3 = this.g;
        if (z && !z3) {
            AtomicReference atomicReference = AbstractC1375kq.a;
        }
        if ((z && !z3) || z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new ND(str, this, abstractC1477mQ, z2, gu);
    }

    @Override // WV.LV
    public final LV u(String str, AbstractC1477mQ abstractC1477mQ, GU gu) {
        return r(str, abstractC1477mQ, true, gu);
    }

    @Override // WV.InterfaceC0219Il
    public final Exception v() {
        return this.f;
    }

    public ND(UUID uuid, String str, AbstractC1477mQ abstractC1477mQ, ErrorTrace$MissingTraceException errorTrace$MissingTraceException, boolean z, GU gu) {
        super(AbstractC0247Jn.a("<missing root>:", str), uuid, AbstractC1477mQ.b(abstractC1477mQ, C1413lQ.f), gu);
        this.h = false;
        this.f = errorTrace$MissingTraceException;
        this.g = z;
    }
}
