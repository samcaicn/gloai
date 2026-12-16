package WV;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Kx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0283Kx implements Y9 {
    @Override // WV.Y9
    public final boolean a(Uri uri) {
        if (uri.getScheme().equals("file")) {
            if (TextUtils.isEmpty(uri.getQuery())) {
                if (TextUtils.isEmpty(uri.getAuthority())) {
                    return new File(uri.getPath()).exists();
                }
                throw new IOException("Did not expect uri to have authority");
            }
            throw new IOException("Did not expect uri to have query");
        }
        throw new IOException("Scheme must be 'file'");
    }

    @Override // WV.Y9
    public final void b(Uri uri) {
        if (uri.getScheme().equals("file")) {
            if (TextUtils.isEmpty(uri.getQuery())) {
                if (TextUtils.isEmpty(uri.getAuthority())) {
                    File file = new File(uri.getPath());
                    if (!file.isDirectory()) {
                        if (!file.delete()) {
                            if (!file.exists()) {
                                throw new FileNotFoundException(String.format("%s does not exist", uri));
                            }
                            throw new IOException(String.format("%s could not be deleted", uri));
                        }
                        return;
                    }
                    throw new FileNotFoundException(String.format("%s is a directory", uri));
                }
                throw new IOException("Did not expect uri to have authority");
            }
            throw new IOException("Did not expect uri to have query");
        }
        throw new IOException("Scheme must be 'file'");
    }

    @Override // WV.Y9
    public final OutputStream c(Uri uri) {
        if (uri.getScheme().equals("file")) {
            if (TextUtils.isEmpty(uri.getQuery())) {
                if (TextUtils.isEmpty(uri.getAuthority())) {
                    File file = new File(uri.getPath());
                    AbstractC0376On.a(file);
                    return new C0714aa(new FileOutputStream(file), file);
                }
                throw new IOException("Did not expect uri to have authority");
            }
            throw new IOException("Did not expect uri to have query");
        }
        throw new IOException("Scheme must be 'file'");
    }

    @Override // WV.Y9
    public final void d(Uri uri, Uri uri2) {
        File a = AbstractC0324Mn.a(uri);
        File a2 = AbstractC0324Mn.a(uri2);
        AbstractC0376On.a(a2);
        if (a.renameTo(a2)) {
        } else {
            throw new IOException(String.format("%s could not be renamed to %s", uri, uri2));
        }
    }

    @Override // WV.Y9
    public final String e() {
        return "file";
    }

    @Override // WV.Y9
    public final Z9 f(Uri uri) {
        if (uri.getScheme().equals("file")) {
            if (TextUtils.isEmpty(uri.getQuery())) {
                if (TextUtils.isEmpty(uri.getAuthority())) {
                    File file = new File(uri.getPath());
                    return new Z9(new FileInputStream(file), file);
                }
                throw new IOException("Did not expect uri to have authority");
            }
            throw new IOException("Did not expect uri to have query");
        }
        throw new IOException("Scheme must be 'file'");
    }

    @Override // WV.Y9
    public final File g(Uri uri) {
        if (uri.getScheme().equals("file")) {
            if (TextUtils.isEmpty(uri.getQuery())) {
                if (TextUtils.isEmpty(uri.getAuthority())) {
                    return new File(uri.getPath());
                }
                throw new IOException("Did not expect uri to have authority");
            }
            throw new IOException("Did not expect uri to have query");
        }
        throw new IOException("Scheme must be 'file'");
    }
}
