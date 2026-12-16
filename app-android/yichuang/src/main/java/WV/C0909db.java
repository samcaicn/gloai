package WV;

import org.chromium.mojo.system.MojoException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.db, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0909db implements InterfaceC1637ow {
    public final C0844cb a;
    public C1168hb b;
    public C1360kb c;
    public boolean d = false;
    public boolean e = true;

    public C0909db(C0844cb c0844cb) {
        this.a = c0844cb;
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
        b();
    }

    public final void b() {
        if (this.e) {
            C0844cb c0844cb = this.a;
            c0844cb.b.remove(this);
            if (c0844cb.b.isEmpty()) {
                C1680pb c1680pb = c0844cb.a;
                if (c1680pb.e) {
                    if (C1943tj.b.b("BatteryStatusManagerBroadcastReceiverInBackground")) {
                        C1680pb.f.execute(new RunnableC1424lb(c1680pb, 0));
                    } else {
                        AbstractC0721ah.a.unregisterReceiver(c1680pb.c);
                        c1680pb.e = false;
                    }
                }
                c0844cb.c = false;
            }
            this.e = false;
        }
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b();
    }
}
