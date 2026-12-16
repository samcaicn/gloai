package WV;

import com.google.android.gms.location.internal.FusedLocationProviderResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Kz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC0285Kz extends AbstractBinderC0279Kt {
    public final /* synthetic */ C2183xT b;

    public BinderC0285Kz(C2183xT c2183xT) {
        this.b = c2183xT;
    }

    @Override // WV.InterfaceC0304Lt
    public final void C(FusedLocationProviderResult fusedLocationProviderResult) {
        IT.a(fusedLocationProviderResult.a, Boolean.TRUE, this.b);
    }

    @Override // WV.InterfaceC0304Lt
    public final void m() {
    }
}
