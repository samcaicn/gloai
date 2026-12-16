package WV;

import com.google.android.gms.common.ConnectionResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ia, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0208Ia implements InterfaceC0130Fa {
    public final /* synthetic */ com.google.android.gms.common.internal.a a;

    public C0208Ia(com.google.android.gms.common.internal.a aVar) {
        this.a = aVar;
    }

    @Override // WV.InterfaceC0130Fa
    public final void a(ConnectionResult connectionResult) {
        boolean z;
        if (connectionResult.b == 0) {
            z = true;
        } else {
            z = false;
        }
        com.google.android.gms.common.internal.a aVar = this.a;
        if (z) {
            aVar.k(null, aVar.x);
            return;
        }
        C0147Fr c0147Fr = aVar.o;
        if (c0147Fr != null) {
            ((InterfaceC0562Vr) c0147Fr.a).n(connectionResult);
        }
    }
}
