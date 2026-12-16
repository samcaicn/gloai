package WV;

import android.widget.Toast$Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yV, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2249yV extends Toast$Callback {
    public final /* synthetic */ RunnableC1993uV a;

    public C2249yV(RunnableC1993uV runnableC1993uV) {
        this.a = runnableC1993uV;
    }

    public final void onToastHidden() {
        this.a.run();
    }
}
