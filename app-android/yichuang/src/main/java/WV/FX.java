package WV;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class FX {
    public static final Object b;
    public static FX c;
    public CX a;

    static {
        XE.a("chrome_variations_android");
        b = new Object();
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (C0109Ef.d.c("enable-finch-seed-delta-compression")) {
            arrayList.add("x-bm");
        }
        arrayList.add("gzip");
        return arrayList;
    }

    public static byte[] b(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        inputStream.close();
                        return byteArray;
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    public static HttpURLConnection c(DX dx) {
        String str;
        if (C0109Ef.d.c("variations-server-url")) {
            str = C0109Ef.d.b("variations-server-url");
        } else if (dx.c) {
            str = "https://clientservices.googleapis.com/chrome-variations/fastfinch/seed";
        } else {
            str = "https://clientservices.googleapis.com/chrome-variations/seed";
        }
        String a = AbstractC1960u.a(AbstractC1960u.a(str, "?osname="), "android_webview");
        String str2 = dx.a;
        if (str2 != null && !str2.isEmpty()) {
            a = AbstractC1960u.b(a, "&milestone=", str2);
        }
        String b2 = C0109Ef.d.b("fake-variations-channel");
        if (b2 != null) {
            dx.b = b2;
        }
        if (!dx.b.isEmpty()) {
            a = AbstractC1960u.b(a, "&channel=", dx.b);
        }
        return (HttpURLConnection) new URL(a).openConnection();
    }

    public static void d(int i) {
        AbstractC1663pK.j(i, "Variations.FirstRun.SeedFetchResult");
    }

    public static void e(boolean z, boolean z2) {
        if (z && z2) {
            AbstractC1663pK.h(0, 4, "Variations.FirstRun.DeltaCompression");
            return;
        }
        if (z && !z2) {
            AbstractC1663pK.h(1, 4, "Variations.FirstRun.DeltaCompression");
        } else if (!z && z2) {
            AbstractC1663pK.h(2, 4, "Variations.FirstRun.DeltaCompression");
        } else {
            AbstractC1663pK.h(3, 4, "Variations.FirstRun.DeltaCompression");
        }
    }

    public static void f(long j) {
        Log.i("cr_VariationsSeedFetch", "Fetched first run seed in " + j + " ms");
        AbstractC1663pK.k(j, "Variations.FirstRun.SeedFetchTime");
    }
}
