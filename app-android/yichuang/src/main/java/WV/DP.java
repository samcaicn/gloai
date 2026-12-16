package WV;

import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class DP implements InterfaceC0876d4 {
    public final /* synthetic */ GP a;
    public final /* synthetic */ InterfaceFutureC1704pz b;
    public final /* synthetic */ UV c;
    public final /* synthetic */ Executor d;

    public /* synthetic */ DP(GP gp, InterfaceFutureC1704pz interfaceFutureC1704pz, UV uv, Executor executor) {
        this.a = gp;
        this.b = interfaceFutureC1704pz;
        this.c = uv;
        this.d = executor;
    }

    @Override // WV.InterfaceC0876d4
    public final InterfaceFutureC1704pz call() {
        final GP gp = this.a;
        gp.getClass();
        CP cp = new CP(gp, 1);
        EnumC0295Lj enumC0295Lj = EnumC0295Lj.a;
        final F d = AbstractC0587Wq.d(this.b, cp, enumC0295Lj);
        final F d2 = AbstractC0587Wq.d(d, this.c, this.d);
        return AbstractC0587Wq.d(d2, VV.b(new InterfaceC0940e4() { // from class: WV.EP
            @Override // WV.InterfaceC0940e4
            public final InterfaceFutureC1704pz apply(Object obj) {
                final GP gp2 = GP.this;
                F f = d;
                final F f2 = d2;
                gp2.getClass();
                f.isDone();
                Object a = KW.a(f);
                f2.isDone();
                if (a.equals(KW.a(f2))) {
                    return AbstractC0587Wq.b(obj);
                }
                F d3 = AbstractC0587Wq.d(f2, VV.b(new InterfaceC0940e4() { // from class: WV.AP
                    /* JADX WARN: Type inference failed for: r6v2, types: [WV.cT, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r7v2, types: [WV.y10, java.lang.Object] */
                    @Override // WV.InterfaceC0940e4
                    public final InterfaceFutureC1704pz apply(Object obj2) {
                        GP gp3 = GP.this;
                        F f3 = f2;
                        Uri uri = (Uri) AbstractC0587Wq.a(gp3.b);
                        String str = gp3.a;
                        C0772bT c0772bT = gp3.e;
                        Uri build = uri.buildUpon().path(uri.getPath() + ".tmp").build();
                        try {
                            RunnableC1285jQ a2 = gp3.g.a("Write " + str);
                            try {
                                ?? obj3 = new Object();
                                try {
                                    ?? obj4 = new Object();
                                    obj4.a = new C0836cT[]{obj3};
                                    OutputStream outputStream = (OutputStream) obj4.a(c0772bT.a(build));
                                    try {
                                        gp3.c.getClass();
                                        ((AbstractC1705q) ((RC) obj2)).d(outputStream);
                                        if (obj3.b != null) {
                                            obj3.a.flush();
                                            ((C0714aa) obj3.b).a.getFD().sync();
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            a2.close();
                                            WG a3 = c0772bT.a(build);
                                            WG a4 = c0772bT.a(uri);
                                            Y9 y9 = a4.a;
                                            Y9 y92 = a3.a;
                                            if (y92 == y9) {
                                                y92.d(a3.d, a4.d);
                                                synchronized (gp3.h) {
                                                    gp3.j = f3;
                                                }
                                                return AbstractC0587Wq.b(obj2);
                                            }
                                            throw new IOException("Cannot rename file across backends");
                                        }
                                        throw new IOException("Cannot sync underlying stream");
                                    } catch (Throwable th) {
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Throwable unused) {
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (IOException e) {
                                    throw AbstractC0221In.a(c0772bT, uri, e, str);
                                }
                            } catch (Throwable th2) {
                                try {
                                    a2.close();
                                } catch (Throwable unused2) {
                                }
                                throw th2;
                            }
                        } catch (IOException e2) {
                            WG a5 = c0772bT.a(build);
                            if (a5.a.a(a5.d)) {
                                try {
                                    WG a6 = c0772bT.a(build);
                                    a6.a.b(a6.d);
                                } catch (IOException unused3) {
                                }
                            }
                            throw e2;
                        }
                    }
                }), gp2.d);
                synchronized (gp2.h) {
                }
                return d3;
            }
        }), enumC0295Lj);
    }
}
