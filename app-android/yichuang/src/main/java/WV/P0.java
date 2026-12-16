package WV;

import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class P0 implements Callback {
    public final /* synthetic */ Q0 a;

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        boolean z;
        int intValue = ((Integer) obj).intValue();
        Q0 q0 = this.a;
        q0.getClass();
        if (intValue > 0) {
            z = true;
        } else {
            z = false;
        }
        if (q0.e != z) {
            q0.e = z;
            C1403lG c1403lG = q0.a;
            C1339kG a = Q6.a(c1403lG, c1403lG);
            if (!a.hasNext()) {
                return;
            }
            a.next().getClass();
            throw new ClassCastException();
        }
    }
}
