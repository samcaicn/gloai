package WV;

import com.google.android.gms.common.ConnectionResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1668pP implements Runnable {
    public final /* synthetic */ BinderC1795rP a;

    public RunnableC1668pP(BinderC1795rP binderC1795rP) {
        this.a = binderC1795rP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.g.b(new ConnectionResult(4));
    }
}
