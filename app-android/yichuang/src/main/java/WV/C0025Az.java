package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Az, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0025Az {
    public final C0009Aj a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ C1145hE d;

    public C0025Az(C1145hE c1145hE, C0009Aj c0009Aj) {
        this.d = c1145hE;
        this.a = c0009Aj;
    }

    public final void a(boolean z) {
        int i;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            C1145hE c1145hE = this.d;
            int i2 = c1145hE.c;
            c1145hE.c = i + i2;
            if (!c1145hE.d) {
                c1145hE.d = true;
                while (true) {
                    try {
                        int i3 = c1145hE.c;
                        if (i2 == i3) {
                            break;
                        } else {
                            i2 = i3;
                        }
                    } finally {
                        c1145hE.d = false;
                    }
                }
            }
            if (this.b) {
                c1145hE.c(this);
            }
        }
    }
}
