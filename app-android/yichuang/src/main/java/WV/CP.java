package WV;

import android.net.Uri;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class CP implements InterfaceC0940e4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ GP b;

    public /* synthetic */ CP(GP gp, int i) {
        this.a = i;
        this.b = gp;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [WV.pz, java.lang.Object, com.google.common.util.concurrent.m] */
    @Override // WV.InterfaceC0940e4
    public final InterfaceFutureC1704pz apply(Object obj) {
        InterfaceFutureC1704pz interfaceFutureC1704pz;
        switch (this.a) {
            case 0:
                Uri uri = (Uri) obj;
                C0772bT c0772bT = this.b.e;
                Uri build = uri.buildUpon().path(uri.getPath() + ".bak").build();
                try {
                    WG a = c0772bT.a(build);
                    if (a.a.a(a.d)) {
                        WG a2 = c0772bT.a(build);
                        WG a3 = c0772bT.a(uri);
                        Y9 y9 = a3.a;
                        Y9 y92 = a2.a;
                        if (y92 == y9) {
                            y92.d(a2.d, a3.d);
                        } else {
                            throw new IOException("Cannot rename file across backends");
                        }
                    }
                    return C2147wv.b;
                } catch (IOException e) {
                    ?? obj2 = new Object();
                    obj2.v(e);
                    return obj2;
                }
            default:
                GP gp = this.b;
                synchronized (gp.h) {
                    interfaceFutureC1704pz = gp.j;
                }
                return interfaceFutureC1704pz;
        }
    }
}
