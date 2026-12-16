package WV;

import org.chromium.base.MemoryPressureListener;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2294zC {
    public static final C2294zC g = new C2294zC();
    public Integer b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int a = 0;
    public final RunnableC2102wC f = new RunnableC2102wC(0, this);

    public static Integer a(int i) {
        boolean Z;
        int i2 = 2;
        if (i < 80 && i != 15) {
            if (i >= 40) {
                if (!C0284Ky.i.e()) {
                    Z = false;
                } else {
                    Z = J.N.Z(4);
                }
                if (!Z) {
                    i2 = 1;
                }
                return Integer.valueOf(i2);
            }
            return null;
        }
        return 2;
    }

    public final void b(int i) {
        if (this.c) {
            this.b = Integer.valueOf(i);
            return;
        }
        PostTask.b(7, this.f, 60000);
        this.c = true;
        this.a = i;
        C1403lG c1403lG = MemoryPressureListener.a;
        if (c1403lG != null) {
            C1339kG c1339kG = new C1339kG(c1403lG);
            while (c1339kG.hasNext()) {
                ((InterfaceC1974uC) c1339kG.next()).a(i);
            }
        }
    }
}
