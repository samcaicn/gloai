package WV;

import java.util.HashSet;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0844cb implements InterfaceC1765qw {
    public final C1680pb a;
    public final HashSet b = new HashSet();
    public boolean c;
    public C1360kb d;

    public C0844cb() {
        C0780bb c0780bb = new C0780bb(this);
        this.c = false;
        this.a = new C1680pb(c0780bb);
    }

    @Override // WV.InterfaceC1765qw
    public final InterfaceC1637ow a() {
        if (this.b.isEmpty()) {
            C1680pb c1680pb = this.a;
            if (!c1680pb.e) {
                if (C1943tj.b.b("BatteryStatusManagerBroadcastReceiverInBackground")) {
                    C1680pb.f.execute(new RunnableC1424lb(c1680pb, 1));
                } else if (AbstractC0721ah.c(AbstractC0721ah.a, c1680pb.c, c1680pb.b) != null) {
                    c1680pb.e = true;
                }
            }
        }
        C0909db c0909db = new C0909db(this);
        if (this.c) {
            C1360kb c1360kb = this.d;
            c0909db.c = c1360kb;
            c0909db.d = true;
            C1168hb c1168hb = c0909db.b;
            if (c1168hb != null) {
                c1168hb.a(c1360kb);
                c0909db.b = null;
                c0909db.d = false;
            }
        }
        this.b.add(c0909db);
        return c0909db;
    }
}
