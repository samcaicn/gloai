package WV;

import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GP {
    public final String a;
    public final InterfaceFutureC1704pz b;
    public final C2223y5 c;
    public final ExecutorC1667pO d;
    public final C0772bT e;
    public final C0740b f;
    public final C0335My g;
    public final Object h;
    public final C0608Xl i;
    public InterfaceFutureC1704pz j;

    public GP(String str, C2147wv c2147wv, C2223y5 c2223y5, ExecutorService executorService, C0772bT c0772bT, C0335My c0335My) {
        C0740b c0740b = C0740b.a;
        this.h = new Object();
        this.i = new C0608Xl();
        this.j = null;
        this.a = str;
        this.b = AbstractC0587Wq.c(c2147wv);
        this.c = c2223y5;
        this.d = new ExecutorC1667pO(executorService);
        this.e = c0772bT;
        this.f = c0740b;
        this.g = c0335My;
    }

    public final InterfaceFutureC1704pz a() {
        InterfaceFutureC1704pz interfaceFutureC1704pz;
        synchronized (this.h) {
            InterfaceFutureC1704pz interfaceFutureC1704pz2 = this.j;
            if (interfaceFutureC1704pz2 != null && interfaceFutureC1704pz2.isDone()) {
                try {
                    AbstractC0587Wq.a(this.j);
                } catch (ExecutionException unused) {
                    this.j = null;
                }
            }
            if (this.j == null) {
                this.j = AbstractC0587Wq.c(this.i.a(VV.a(new BP(this, 1)), this.d));
            }
            interfaceFutureC1704pz = this.j;
        }
        return interfaceFutureC1704pz;
    }

    public final RC b(Uri uri) {
        C2223y5 c2223y5 = this.c;
        String str = this.a;
        C0772bT c0772bT = this.e;
        try {
            try {
                RunnableC1285jQ a = this.g.a("Read " + str);
                try {
                    InputStream a2 = AbstractC1407lK.a(c0772bT.a(uri));
                    try {
                        AbstractC1823rr a3 = c2223y5.a(a2);
                        if (a2 != null) {
                            a2.close();
                        }
                        a.close();
                        return a3;
                    } catch (Throwable th) {
                        if (a2 != null) {
                            try {
                                a2.close();
                            } catch (Throwable unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        a.close();
                    } catch (Throwable unused2) {
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e) {
                WG a4 = c0772bT.a(uri);
                if (!a4.a.a(a4.d)) {
                    return c2223y5.a;
                }
                throw e;
            }
        } catch (IOException e2) {
            throw AbstractC0221In.a(c0772bT, uri, e2, str);
        }
    }
}
