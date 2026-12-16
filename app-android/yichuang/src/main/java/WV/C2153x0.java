package WV;

import android.content.Context;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.x0, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2153x0 extends HC {
    public final /* synthetic */ int l = 1;
    public final /* synthetic */ C0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2153x0(C0 c0, Context context, CC cc, View view) {
        super(SJ.f, cc, context, view, true);
        this.m = c0;
        this.f = 8388613;
        C2217y0 c2217y0 = c0.t;
        this.h = c2217y0;
        FC fc = this.i;
        if (fc != null) {
            fc.k(c2217y0);
        }
    }

    @Override // WV.HC
    public final void c() {
        switch (this.l) {
            case 0:
                C0 c0 = this.m;
                c0.q = null;
                c0.getClass();
                super.c();
                return;
            default:
                C0 c02 = this.m;
                CC cc = c02.c;
                if (cc != null) {
                    cc.c(true);
                }
                c02.p = null;
                super.c();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2153x0(C0 c0, Context context, IR ir, View view) {
        super(SJ.f, ir, context, view, false);
        this.m = c0;
        if ((ir.w.x & 32) != 32) {
            View view2 = c0.h;
            this.e = view2 == null ? c0.g : view2;
        }
        C2217y0 c2217y0 = c0.t;
        this.h = c2217y0;
        FC fc = this.i;
        if (fc != null) {
            fc.k(c2217y0);
        }
    }
}
