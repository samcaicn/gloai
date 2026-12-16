package WV;

import android.credentials.CreateCredentialRequest;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialRequest;
import android.os.Bundle;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Kb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0261Kb implements InterfaceC1623oi {
    public static C0261Kb a;

    @Override // WV.InterfaceC1623oi
    public final void b(GetCredentialRequest.Builder builder, C1110gi c1110gi) {
        builder.setOrigin(c1110gi.f);
    }

    @Override // WV.InterfaceC1623oi
    public final void g(CreateCredentialRequest.Builder builder, C0980ei c0980ei) {
        builder.setOrigin(c0980ei.c);
    }

    @Override // WV.InterfaceC1623oi
    public final void d(CredentialOption.Builder builder) {
    }

    @Override // WV.InterfaceC1623oi
    public final void a(Bundle bundle, C0980ei c0980ei) {
    }

    @Override // WV.InterfaceC1623oi
    public final void c(Bundle bundle, C1110gi c1110gi) {
    }

    @Override // WV.InterfaceC1623oi
    public final void e(Bundle bundle, C1110gi c1110gi) {
    }

    @Override // WV.InterfaceC1623oi
    public final void f(Bundle bundle, C1110gi c1110gi) {
    }
}
