package WV;

import android.app.Activity;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iF, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1211iF implements Callback {
    public final /* synthetic */ C1466mF a;

    public C1211iF(C1466mF c1466mF) {
        this.a = c1466mF;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        C1466mF c1466mF = this.a;
        c1466mF.i();
        c1466mF.f = (Activity) obj;
        c1466mF.m();
    }
}
