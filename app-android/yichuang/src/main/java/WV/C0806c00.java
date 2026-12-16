package WV;

import android.net.Uri;
import android.webkit.ValueCallback;
import java.io.File;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.base.PathUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.c00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0806c00 implements ValueCallback {
    public boolean a;
    public final /* synthetic */ J9 b;
    public final /* synthetic */ C1323k00 c;

    public C0806c00(C1323k00 c1323k00, J9 j9) {
        this.b = j9;
        this.c = c1323k00;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        boolean z;
        Path realPath;
        Uri[] uriArr = (Uri[]) obj;
        if (!this.a) {
            this.a = true;
            String[] strArr = null;
            if (uriArr != null) {
                String[] strArr2 = new String[uriArr.length];
                for (int i = 0; i < uriArr.length; i++) {
                    strArr2[i] = uriArr[i].toString();
                    if ("file".equals(uriArr[i].getScheme()) && !C1323k00.r.matcher(strArr2[i]).matches()) {
                        String schemeSpecificPart = uriArr[i].getSchemeSpecificPart();
                        C1299je c1299je = this.c.g;
                        AtomicBoolean atomicBoolean = PathUtils.a;
                        File file = new File(schemeSpecificPart);
                        File dataDir = c1299je.getDataDir();
                        File externalFilesDir = AbstractC0721ah.a.getExternalFilesDir(null);
                        try {
                            realPath = file.toPath().toRealPath(new LinkOption[0]);
                        } catch (Exception unused) {
                        }
                        if (realPath.startsWith(dataDir.toPath().toRealPath(new LinkOption[0])) || (externalFilesDir != null && realPath.startsWith(externalFilesDir.toPath().toRealPath(new LinkOption[0])))) {
                            z = true;
                            AbstractC1663pK.c("Android.WebView.FileChooserResultOutsideAppDataDir", z);
                        }
                        z = false;
                        AbstractC1663pK.c("Android.WebView.FileChooserResultOutsideAppDataDir", z);
                    }
                }
                strArr = strArr2;
            }
            this.b.a(strArr);
            return;
        }
        throw new IllegalStateException("showFileChooser result was already called");
    }
}
