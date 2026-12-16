package WV;

import com.google.android.gms.location.internal.FusedLocationProviderResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Iz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC0233Iz extends AbstractBinderC0279Kt {
    public final /* synthetic */ C2183xT b;
    public final /* synthetic */ BinderC0362Nz c;

    public BinderC0233Iz(C2183xT c2183xT, BinderC0362Nz binderC0362Nz) {
        this.b = c2183xT;
        this.c = binderC0362Nz;
    }

    @Override // WV.InterfaceC0304Lt
    public final void C(FusedLocationProviderResult fusedLocationProviderResult) {
        IT.a(fusedLocationProviderResult.a, null, this.b);
    }

    @Override // WV.InterfaceC0304Lt
    public final void m() {
        this.c.L();
    }
}
