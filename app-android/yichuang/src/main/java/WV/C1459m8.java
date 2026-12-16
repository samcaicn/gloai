package WV;

import android.os.SystemClock;
import com.google.android.play.core.integrity.StandardIntegrityException;
import java.lang.ref.WeakReference;
import org.chromium.android_webview.AwBrowserContext;
import org.chromium.mojo.system.MojoException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.m8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1459m8 implements InterfaceC1637ow {
    public final C1655pC a;
    public final C0942e6 b;
    public final WeakReference c;
    public int d;

    public C1459m8(C1655pC c1655pC, C0942e6 c0942e6, AwBrowserContext awBrowserContext) {
        this.a = c1655pC;
        this.b = c0942e6;
        this.c = new WeakReference(awBrowserContext);
    }

    public final void b(String str, C1898t00 c1898t00) {
        int i;
        int i2 = this.d + 1;
        this.d = i2;
        AbstractC1663pK.d(i2, "Android.WebView.MediaIntegrity.GetTokenCumulativeV2");
        final C1395l8 c1395l8 = new C1395l8(this, c1898t00);
        final C1655pC c1655pC = this.a;
        final C1354kV c1354kV = new C1354kV("Android.WebView.MediaIntegrity.GetTokenTime");
        c1354kV.b = SystemClock.uptimeMillis();
        if (str != null && !str.isEmpty()) {
            i = 32 - Integer.numberOfLeadingZeros(str.length() - 1);
        } else {
            i = 0;
        }
        AbstractC1663pK.h(i, 32, "Android.WebView.MediaIntegrity.ContentBindingSizeLog2");
        int i3 = AbstractC0229Iv.c;
        RK rk = RK.j;
        if (rk != null) {
            A5 a5 = new A5(str, rk);
            C0770bR c0770bR = c1655pC.a;
            long j = c0770bR.c;
            Object[] objArr = {Long.valueOf(j)};
            XQ xq = c0770bR.a.a;
            xq.a.b("requestExpressIntegrityToken(%s)", objArr);
            C2183xT c2183xT = new C2183xT();
            UQ uq = new UQ(xq, c2183xT, c0770bR.d, a5, c0770bR.b, j, c2183xT);
            AO ao = xq.e;
            ao.getClass();
            ao.c(new C2114wO(ao, c2183xT, c2183xT, uq));
            HG hg = new HG(c1655pC, c1395l8, c1354kV) { // from class: WV.nC
                public final /* synthetic */ C1395l8 a;
                public final /* synthetic */ C1354kV b;

                {
                    this.a = c1395l8;
                    this.b = c1354kV;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v1, types: [WV.B00, java.lang.Object, WV.LW] */
                @Override // WV.HG
                public final void b(Object obj) {
                    AbstractC1663pK.h(0, 18, "Android.WebView.MediaIntegrity.GetTokenStatus");
                    String str2 = ((C0705aR) obj).a;
                    C1395l8 c1395l82 = this.a;
                    c1395l82.getClass();
                    ?? obj2 = new Object();
                    obj2.a = 1;
                    obj2.c = str2;
                    c1395l82.a.a(obj2);
                    this.b.close();
                }
            };
            ET et = c2183xT.a;
            et.getClass();
            et.e(CT.a, hg);
            et.b(new EG(c1655pC, c1395l8) { // from class: WV.oC
                public final /* synthetic */ C1395l8 a;

                {
                    this.a = c1395l8;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v4, types: [WV.B00, java.lang.Object, WV.LW] */
                /* JADX WARN: Type inference failed for: r6v1, types: [WV.B00, java.lang.Object, WV.LW] */
                @Override // WV.EG
                public final void d(Exception exc) {
                    boolean z = exc instanceof StandardIntegrityException;
                    C1395l8 c1395l82 = this.a;
                    C1898t00 c1898t002 = c1395l82.a;
                    if (z) {
                        int i4 = ((StandardIntegrityException) exc).a.a;
                        AbstractC1663pK.h(AbstractC1782rC.a(i4), 18, "Android.WebView.MediaIntegrity.GetTokenStatus");
                        int b = AbstractC1782rC.b(i4);
                        if (b == 5) {
                            C1459m8 c1459m8 = c1395l82.b;
                            AwBrowserContext awBrowserContext = (AwBrowserContext) c1459m8.c.get();
                            if (awBrowserContext != null) {
                                C0942e6 c0942e6 = c1459m8.b;
                                C0813c6 c0813c6 = awBrowserContext.a;
                                if (((C1655pC) c0813c6.get(c0942e6)) == c1459m8.a) {
                                    c0813c6.remove(c0942e6);
                                }
                            }
                        }
                        ?? obj = new Object();
                        int b2 = C1523n8.b(b);
                        obj.a = 0;
                        obj.b = b2;
                        c1898t002.a(obj);
                        return;
                    }
                    AbstractC1663pK.h(1, 18, "Android.WebView.MediaIntegrity.GetTokenStatus");
                    ?? obj2 = new Object();
                    int b3 = C1523n8.b(1);
                    obj2.a = 0;
                    obj2.b = b3;
                    c1898t002.a(obj2);
                }
            });
            return;
        }
        throw new NullPointerException("Null verdictOptOut");
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
    }
}
