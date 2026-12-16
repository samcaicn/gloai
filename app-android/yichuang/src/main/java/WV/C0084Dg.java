package WV;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.ResultAnd;
import org.chromium.mojo.system.impl.WatcherImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Dg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0084Dg implements InterfaceC0820cD, InterfaceC0148Fs {
    public final C0058Cg a = new C0058Cg(this);
    public final ZC b;
    public final WatcherImpl c;
    public IL d;
    public InterfaceC1876sg e;

    public C0084Dg(ZC zc, WatcherImpl watcherImpl) {
        this.b = zc;
        this.c = watcherImpl;
    }

    public static ResultAnd a(ZC zc, IL il) {
        WC wc = WC.c;
        ResultAnd G = zc.G();
        int i = G.a;
        if (i != 0) {
            return new ResultAnd(i, Boolean.FALSE);
        }
        XC xc = (XC) G.b;
        if (il != null) {
            return new ResultAnd(G.a, Boolean.valueOf(il.R(new NC(ByteBuffer.wrap(xc.a), xc.c))));
        }
        return new ResultAnd(i, Boolean.FALSE);
    }

    @Override // WV.InterfaceC0148Fs
    public final ZC E() {
        WatcherImpl watcherImpl = this.c;
        long j = watcherImpl.a;
        if (j != 0) {
            watcherImpl.b = null;
            J.N.VJO(132, j, watcherImpl);
        }
        long j2 = watcherImpl.a;
        if (j2 != 0) {
            J.N.VJO(133, j2, watcherImpl);
            watcherImpl.a = 0L;
        }
        ZC q = this.b.q();
        IL il = this.d;
        if (il != null) {
            il.close();
        }
        return q;
    }

    @Override // WV.InterfaceC0820cD
    public final boolean R(NC nc) {
        try {
            ZC zc = this.b;
            ByteBuffer byteBuffer = nc.a;
            ArrayList arrayList = nc.b;
            YC yc = YC.c;
            zc.D(byteBuffer, arrayList);
            return true;
        } catch (MojoException e) {
            close();
            InterfaceC1876sg interfaceC1876sg = this.e;
            if (interfaceC1876sg != null) {
                interfaceC1876sg.a(e);
                return false;
            }
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        WatcherImpl watcherImpl = this.c;
        long j = watcherImpl.a;
        if (j != 0) {
            watcherImpl.b = null;
            J.N.VJO(132, j, watcherImpl);
        }
        long j2 = watcherImpl.a;
        if (j2 != 0) {
            J.N.VJO(133, j2, watcherImpl);
            watcherImpl.a = 0L;
        }
        this.b.close();
        IL il = this.d;
        if (il != null) {
            this.d = null;
            il.close();
        }
    }
}
