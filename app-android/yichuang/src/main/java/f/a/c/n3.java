package f.a.c;

import android.content.Context;
import com.LanSongSDK.box.LSOCopyNodeType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n3 extends m1 {
    public m1 k0;
    public LSOCopyNodeType l0;

    public n3(Context context, m1 m1Var, LSOCopyNodeType lSOCopyNodeType, int i, int i2, int i3, int i4) {
        super(context, i, i2, i3, i4);
        this.k0 = null;
        this.k0 = m1Var;
        this.m = true;
        this.l0 = lSOCopyNodeType;
        super.e(m1Var.N(), m1Var.C());
        this.o = new g(this.k, this.l, this.h, this.i);
        this.f496f.c(this.f494d, this.f495e);
        D0(m1Var.S(), m1Var.R());
    }

    @Override // f.a.c.m1
    public final void d() {
        if (this.Z) {
            return;
        }
        if (this.k0.d0()) {
            s.d("copy layer draw error. host Layer is released...");
            return;
        }
        this.Z = true;
        m1 m1Var = this.k0;
        if (m1Var != null) {
            m1Var.d();
            LSOCopyNodeType lSOCopyNodeType = this.l0;
            this.n = lSOCopyNodeType == LSOCopyNodeType.OriginalNode ? this.k0.u() : lSOCopyNodeType == LSOCopyNodeType.AIMattingNode ? this.k0.O : lSOCopyNodeType == LSOCopyNodeType.GreenMattingNode ? this.k0.P : lSOCopyNodeType == LSOCopyNodeType.externRenderNode ? this.k0.Q : this.k0.R;
        }
        super.d();
    }

    @Override // f.a.c.m1
    public final void o() {
        m1 m1Var = this.k0;
        if (m1Var == null || m1Var.d0()) {
            s.d("master surfaceLayer not available....copy layer not drawOnGPU too.");
        } else {
            super.o();
        }
    }

    @Override // f.a.c.m1
    public final void r() {
        super.r();
        this.k0 = null;
    }
}
