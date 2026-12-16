package f.w.a.f;

import com.mob.tools.utils.DH;
import com.six.common.app.CommonApp;
import f.w.a.f.i.b;
import java.io.File;
import java.io.IOException;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.Proxy;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import o.a0;
import o.b0;
import o.e0;
import o.h;
import o.i0;

/* compiled from: ConfigOkHttpClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public e0 a;

    /* compiled from: ConfigOkHttpClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements a0 {
        public a() {
        }

        public i0 a(a0.a aVar) {
            if (!b.this.c()) {
                return aVar.c(aVar.S());
            }
            throw new IOException("Network request blocked due to system proxy settings");
        }
    }

    /* compiled from: ConfigOkHttpClient.java */
    /* renamed from: f.w.a.f.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0234b {
        public static final b a = new b(null);
    }

    public /* synthetic */ b(a aVar) {
        this();
    }

    public static e0 b() {
        return C0234b.a.a;
    }

    public final boolean c() {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("https.proxyHost");
        if (property != null || property2 != null) {
            return true;
        }
        try {
            Properties properties = System.getProperties();
            if (!properties.containsKey("http.proxyHost")) {
                if (!properties.containsKey("https.proxyHost")) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public b() {
        e0.b bVar = new e0.b();
        h hVar = new h(new File(CommonApp.e().getCacheDir(), "http_cache"), 104857600L);
        bVar.b(new f.w.a.f.i.a());
        bVar.d(hVar);
        bVar.a(new b.C0235b().a());
        CookieManager cookieManager = new CookieManager();
        cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ALL);
        bVar.f(new b0(cookieManager));
        long j = DH.GPI_STRATEGY_VALIDITY_3_MINUTE;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bVar.e(j, timeUnit);
        bVar.l(j, timeUnit);
        bVar.n(j, timeUnit);
        bVar.a(new a());
        bVar.m(true);
        bVar.k(Proxy.NO_PROXY);
        this.a = bVar.c();
    }
}
