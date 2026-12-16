package WV;

import android.os.Handler;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1793rN {
    public final Handler a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final RunnableC1666pN e = new RunnableC1666pN(this);

    public C1793rN(View view) {
        this.a = new Handler(new C1730qN(this, view));
    }
}
