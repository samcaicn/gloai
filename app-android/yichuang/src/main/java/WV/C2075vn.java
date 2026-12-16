package WV;

import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C2075vn implements HG, EG {
    public final /* synthetic */ InterfaceC1957tx a;

    @Override // WV.HG
    public void b(Object obj) {
        this.a.a(((Boolean) obj).booleanValue());
    }

    @Override // WV.EG
    public void d(Exception exc) {
        Log.e("cr_Fido2Request", "FIDO2 API call failed", exc);
        this.a.a(false);
    }
}
