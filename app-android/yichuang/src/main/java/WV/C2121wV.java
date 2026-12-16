package WV;

import android.os.Handler;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wV, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2121wV implements InterfaceC2057vV {
    public final Handler a = new Handler();
    public final RunnableC1993uV b;

    public C2121wV(RunnableC1993uV runnableC1993uV) {
        this.b = runnableC1993uV;
    }

    @Override // WV.InterfaceC2057vV
    public final void a(C1865sV c1865sV) {
        int i;
        if (c1865sV.a.getDuration() == 0) {
            i = 2000;
        } else {
            i = 3500;
        }
        this.a.postDelayed(this.b, i);
    }
}
