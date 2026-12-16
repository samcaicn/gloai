package WV;

import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pQ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1669pQ implements InterfaceC1746qd {
    public final /* synthetic */ C1796rQ a;

    public C1669pQ(C1796rQ c1796rQ) {
        this.a = c1796rQ;
    }

    @Override // WV.InterfaceC1746qd
    public final void a(C1809rd c1809rd) {
        Log.w("cr_SpareChildConn", "Failed to warm up the spare sandbox service");
        C1796rQ c1796rQ = this.a;
        C2321zd c2321zd = c1796rQ.d;
        if (c2321zd != null) {
            c2321zd.a(c1809rd);
        }
        c1796rQ.b = null;
        c1796rQ.c = false;
    }

    @Override // WV.InterfaceC1746qd
    public final void b(C1809rd c1809rd) {
        C1796rQ c1796rQ = this.a;
        C2321zd c2321zd = c1796rQ.d;
        if (c2321zd != null) {
            c2321zd.b(c1809rd);
        }
        if (c1796rQ.b != null) {
            c1796rQ.b = null;
            c1796rQ.c = false;
        }
    }

    @Override // WV.InterfaceC1746qd
    public final void c() {
        C1796rQ c1796rQ = this.a;
        c1796rQ.c = true;
        if (c1796rQ.d != null) {
            c1796rQ.b = null;
            c1796rQ.c = false;
        }
    }
}
