package WV;

import com.google.android.gms.common.ConnectionResult;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.es, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0990es implements InterfaceC0130Fa {
    public final A2 a;
    public final R2 b;
    public InterfaceC0862ct c = null;
    public Set d = null;
    public boolean e = false;
    public final /* synthetic */ C1055fs f;

    public C0990es(C1055fs c1055fs, A2 a2, R2 r2) {
        this.f = c1055fs;
        this.a = a2;
        this.b = r2;
    }

    @Override // WV.InterfaceC0130Fa
    public final void a(ConnectionResult connectionResult) {
        this.f.m.post(new RunnableC0925ds(this, connectionResult));
    }

    public final void b(ConnectionResult connectionResult) {
        C0797bs c0797bs = (C0797bs) this.f.j.get(this.b);
        if (c0797bs != null) {
            c0797bs.k(connectionResult);
        }
    }
}
