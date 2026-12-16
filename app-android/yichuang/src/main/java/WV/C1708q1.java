package WV;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.q1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1708q1 implements Y9 {
    public final Context a;
    public String d;
    public final Object c = new Object();
    public final C0283Kx b = new Object();

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, WV.Kx] */
    public C1708q1(C1644p1 c1644p1) {
        this.a = c1644p1.a;
    }

    @Override // WV.Y9
    public final boolean a(Uri uri) {
        if (!h(uri)) {
            return this.b.a(i(uri));
        }
        throw new IOException("Android backend cannot perform remote operations without a remote backend");
    }

    @Override // WV.Y9
    public final void b(Uri uri) {
        this.b.b(i(uri));
    }

    @Override // WV.Y9
    public final OutputStream c(Uri uri) {
        return this.b.c(i(uri));
    }

    @Override // WV.Y9
    public final void d(Uri uri, Uri uri2) {
        this.b.d(i(uri), i(uri2));
    }

    @Override // WV.Y9
    public final String e() {
        return "android";
    }

    @Override // WV.Y9
    public final Z9 f(Uri uri) {
        if (!h(uri)) {
            return this.b.f(i(uri));
        }
        throw new IOException("Android backend cannot perform remote operations without a remote backend");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // WV.Y9
    public final File g(Uri uri) {
        char c;
        File externalFilesDir;
        boolean z;
        Account account;
        String str;
        if (!h(uri)) {
            Context context = this.a;
            if (uri.getScheme().equals("android")) {
                if (!uri.getPathSegments().isEmpty()) {
                    if (TextUtils.isEmpty(uri.getQuery())) {
                        ArrayList arrayList = new ArrayList(uri.getPathSegments());
                        String str2 = (String) arrayList.get(0);
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -1820761141:
                                if (str2.equals("external")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 94416770:
                                if (str2.equals("cache")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 97434231:
                                if (str2.equals("files")) {
                                    c = 2;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 835260319:
                                if (str2.equals("managed")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 988548496:
                                if (str2.equals("directboot-cache")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 991565957:
                                if (str2.equals("directboot-files")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                                externalFilesDir = context.getExternalFilesDir(null);
                                break;
                            case 1:
                                externalFilesDir = context.getCacheDir();
                                break;
                            case 2:
                                externalFilesDir = AbstractC1771r1.a(context);
                                break;
                            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                File file = new File(AbstractC1771r1.a(context), "managed");
                                if (arrayList.size() >= 3) {
                                    try {
                                        String str3 = (String) arrayList.get(2);
                                        Account account2 = AbstractC1578o0.a;
                                        if ("shared".equals(str3)) {
                                            account = AbstractC1578o0.a;
                                        } else {
                                            int indexOf = str3.indexOf(58);
                                            if (indexOf > -1) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            HI.a(z, "Malformed account", new Object[0]);
                                            account = new Account(str3.substring(indexOf + 1), str3.substring(0, indexOf));
                                        }
                                        if (!AbstractC1578o0.a.equals(account)) {
                                            throw new IOException("AccountManager cannot be null");
                                        }
                                    } catch (IllegalArgumentException e) {
                                        throw new IOException(e);
                                    }
                                }
                                externalFilesDir = file;
                                break;
                            case 4:
                                externalFilesDir = context.createDeviceProtectedStorageContext().getCacheDir();
                                break;
                            case 5:
                                externalFilesDir = context.createDeviceProtectedStorageContext().getFilesDir();
                                break;
                            default:
                                throw new IOException(String.format("Path must start with a valid logical location: %s", uri));
                        }
                        File file2 = new File(externalFilesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                        if (!AbstractC0269Kj.a(this.a)) {
                            synchronized (this.c) {
                                try {
                                    if (this.d == null) {
                                        this.d = AbstractC1771r1.a(this.a.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                                    }
                                    str = this.d;
                                } finally {
                                }
                            }
                            if (!file2.getAbsolutePath().startsWith(str)) {
                                throw new IOException("Cannot access credential-protected data from direct boot");
                            }
                        }
                        return file2;
                    }
                    throw new IOException("Did not expect uri to have query");
                }
                throw new IOException(String.format("Path must start with a valid logical location: %s", uri));
            }
            throw new IOException("Scheme must be 'android'");
        }
        throw new IOException("operation is not permitted in other authorities.");
    }

    public final boolean h(Uri uri) {
        if (!TextUtils.isEmpty(uri.getAuthority()) && !this.a.getPackageName().equals(uri.getAuthority())) {
            return true;
        }
        return false;
    }

    public final Uri i(Uri uri) {
        if (!h(uri)) {
            File g = g(uri);
            Uri.Builder path = new Uri.Builder().scheme("file").authority("").path("/");
            C0021Av j = AbstractC0125Ev.j();
            path.path(g.getAbsolutePath());
            return path.encodedFragment(AbstractC2343zz.a(j.e())).build();
        }
        throw new IOException("Operation across authorities is not allowed.");
    }
}
