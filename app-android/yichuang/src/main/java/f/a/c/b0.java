package f.a.c;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b0 extends o {
    public o h0;
    public boolean i0;

    public b0(Context context, o oVar, boolean z) {
        super(12, context);
        this.h0 = null;
        this.i0 = false;
        this.h0 = oVar;
        this.i0 = z;
        super.e("copyLayer", oVar.u(), oVar.n(), Long.MAX_VALUE);
    }

    @Override // f.a.c.o
    public final int a() {
        super.a();
        W(this.h0.w(), this.h0.v());
        return 0;
    }

    @Override // f.a.c.o
    public final void l() {
        super.l();
    }

    @Override // f.a.c.o
    public final void m() {
        if (this.H) {
            return;
        }
        this.H = true;
        o oVar = this.h0;
        if (oVar != null) {
            oVar.m();
            b(this.i0 ? this.h0.Y : this.h0.G);
        }
        super.m();
    }

    @Override // f.a.c.o
    public final void y() {
        super.y();
    }

    @Override // f.a.c.o
    public final void z() {
        o oVar = this.h0;
        if (oVar == null || !oVar.A()) {
            s.d("master surfaceLayer not available....copy layer not drawOnGPU too.");
        } else {
            super.z();
        }
    }
}
