package WV;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import java.util.Objects;
import org.chromium.android_webview.AwBrowserContext;
import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwSettings;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.content_public.browser.WebContents;
import org.chromium.mojo.system.MojoException;
import org.chromium.url.GURL;
import org.chromium.url.Origin;
import org.chromium.url.Parsed;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.n8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1523n8 implements InterfaceC1637ow {
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public final RenderFrameHost a;
    public final WebContents b;

    public C1523n8(RenderFrameHost renderFrameHost) {
        this.a = renderFrameHost;
        this.b = AbstractC1742qZ.a(renderFrameHost);
    }

    public static int b(int i) {
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
            if (i == 4) {
                return 3;
            }
            if (i == 5) {
                return 4;
            }
            throw new IllegalArgumentException(AbstractC0657Zi.a(i, "Unknown MediaIntegrityException.ErrorCode "));
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [WV.wi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.chromium.url.GURL, java.lang.Object] */
    public final void c(C0022Aw c0022Aw, long j, C2282z00 c2282z00) {
        String str;
        String str2;
        String substring;
        int a;
        int i;
        C2198xi c2198xi;
        if (j >= 0 && j <= 9007199254740991L) {
            if (this.b == null) {
                c2282z00.a(0);
                return;
            }
            RenderFrameHost b = this.a.b();
            if (b == null) {
                c2282z00.a(0);
                return;
            }
            Origin h = this.a.h();
            Origin h2 = b.h();
            if (h != null && h2 != null) {
                AwSettings awSettings = (AwSettings) J.N.OO(2, this.b);
                if (awSettings == null) {
                    c2282z00.a(0);
                    return;
                }
                GURL g = this.a.g();
                if (g == null) {
                    c2282z00.a(0);
                    return;
                }
                ?? obj = new Object();
                J.N.VOO(10, g, obj);
                if (obj.b) {
                    str = obj.a;
                } else {
                    str = "";
                }
                if (!h.d) {
                    str2 = h.a;
                } else {
                    str2 = "";
                }
                Parsed parsed = obj.c;
                int i2 = parsed.a;
                int i3 = parsed.b;
                if (i3 <= 0) {
                    substring = "";
                } else {
                    substring = obj.a.substring(i2, i3 + i2);
                }
                if (Objects.equals(str2, substring) && !"".equals(str)) {
                    Uri parse = Uri.parse(str);
                    synchronized (awSettings.j) {
                        a = awSettings.v0.a(parse);
                    }
                    AbstractC1663pK.h(a, 3, "Android.WebView.MediaIntegrity.ApiStatusV2");
                    if (a == 0) {
                        c2282z00.a(2);
                        return;
                    }
                    int i4 = c + 1;
                    c = i4;
                    AbstractC1663pK.e(i4, "Android.WebView.MediaIntegrity.GetTokenProviderCumulativeV2");
                    WebContents webContents = this.b;
                    String str3 = AwContents.C0;
                    AwContents awContents = (AwContents) J.N.OO(1, webContents);
                    if (awContents == null) {
                        c2282z00.a(0);
                        return;
                    }
                    AwBrowserContext awBrowserContext = awContents.c;
                    C0942e6 c0942e6 = new C0942e6(h, h2, a, j);
                    C1655pC c1655pC = (C1655pC) awBrowserContext.a.get(c0942e6);
                    if (c1655pC != null) {
                        int i5 = d + 1;
                        d = i5;
                        AbstractC1663pK.e(i5, "Android.WebView.MediaIntegrity.TokenProviderCacheHitsCumulativeV2");
                        AbstractC1962u00.a.b(new C1459m8(c1655pC, c0942e6, awBrowserContext), c0022Aw);
                        c2282z00.a(null);
                        return;
                    }
                    int i6 = e + 1;
                    e = i6;
                    AbstractC1663pK.e(i6, "Android.WebView.MediaIntegrity.TokenProviderCacheMissesCumulativeV2");
                    C1469mI a2 = C1469mI.a();
                    C1331k8 c1331k8 = new C1331k8(c0942e6, awBrowserContext, c0022Aw, c2282z00);
                    a2.getClass();
                    C1354kV c1354kV = new C1354kV("Android.WebView.MediaIntegrity.GetTokenProviderResponseTime");
                    c1354kV.b = SystemClock.uptimeMillis();
                    if (a != 1) {
                        if (a == 2) {
                            i = 1;
                        } else {
                            return;
                        }
                    } else {
                        i = 2;
                    }
                    Context context = AbstractC0721ah.a;
                    C1719qC c1719qC = new C1719qC(c1354kV, c1331k8);
                    synchronized (LQ.class) {
                        try {
                            if (LQ.a == null) {
                                ?? obj2 = new Object();
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                obj2.a = context;
                                LQ.a = obj2.a();
                            }
                            c2198xi = LQ.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    NQ nq = (NQ) c2198xi.c.get();
                    byte b2 = (byte) (((byte) (((byte) 2) | 2)) | 1);
                    if (b2 != 3) {
                        StringBuilder sb = new StringBuilder();
                        if ((b2 & 1) == 0) {
                            sb.append(" cloudProjectNumber");
                        }
                        if ((b2 & 2) == 0) {
                            sb.append(" webViewRequestMode");
                        }
                        throw new IllegalStateException("Missing required properties:".concat(String.valueOf(sb)));
                    }
                    C2287z5 c2287z5 = new C2287z5(i, j);
                    nq.getClass();
                    Object[] objArr = {Long.valueOf(j)};
                    XQ xq = nq.a;
                    xq.a.b("warmUpIntegrityToken(%s)", objArr);
                    C2183xT c2183xT = new C2183xT();
                    TQ tq = new TQ(xq, c2183xT, i, j, c2183xT);
                    AO ao = xq.e;
                    ao.getClass();
                    ao.c(new C2114wO(ao, c2183xT, c2183xT, tq));
                    MQ mq = new MQ(nq, c2287z5);
                    ET et = c2183xT.a;
                    et.getClass();
                    BT bt = CT.a;
                    ET et2 = new ET();
                    et.b.a(new JG(bt, mq, et2));
                    et.g();
                    et2.e(bt, c1719qC);
                    et2.b(c1719qC);
                    return;
                }
                c2282z00.a(1);
                return;
            }
            c2282z00.a(0);
        }
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
    }
}
