package WV;

import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.b5, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0748b5 implements L4, M4, N4 {
    public final /* synthetic */ int a;
    public final CoreImpl b;
    public final InterfaceC0820cD c;
    public final long d;

    public /* synthetic */ C0748b5(CoreImpl coreImpl, InterfaceC0820cD interfaceC0820cD, long j, int i) {
        this.a = i;
        this.b = coreImpl;
        this.c = interfaceC0820cD;
        this.d = j;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [WV.j5, WV.tR] */
    @Override // WV.N4
    public void a(int i, C0754bB c0754bB, AbstractC0713aZ abstractC0713aZ) {
        ?? abstractC1925tR = new AbstractC1925tR(32);
        abstractC1925tR.b = i;
        abstractC1925tR.c = c0754bB;
        this.c.R(abstractC1925tR.c(this.b, new PC(0, 2, this.d)));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.tR, WV.f5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.h5] */
    @Override // WV.M4
    public void b(boolean z) {
        switch (this.a) {
            case 2:
                ?? abstractC1925tR = new AbstractC1925tR(16);
                abstractC1925tR.b = z;
                this.c.R(abstractC1925tR.c(this.b, new PC(3, 2, this.d)));
                return;
            default:
                ?? abstractC1925tR2 = new AbstractC1925tR(16);
                abstractC1925tR2.b = z;
                this.c.R(abstractC1925tR2.c(this.b, new PC(2, 2, this.d)));
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [WV.a5, WV.tR] */
    @Override // WV.L4
    public void c(int i, C0017Ar c0017Ar, AbstractC0713aZ abstractC0713aZ) {
        ?? abstractC1925tR = new AbstractC1925tR(32);
        abstractC1925tR.b = i;
        abstractC1925tR.c = c0017Ar;
        this.c.R(abstractC1925tR.c(this.b, new PC(1, 2, this.d)));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.d5, WV.tR] */
    public void d(ZY[] zyArr) {
        ?? abstractC1925tR = new AbstractC1925tR(16);
        abstractC1925tR.b = zyArr;
        this.c.R(abstractC1925tR.c(this.b, new PC(5, 2, this.d)));
    }
}
