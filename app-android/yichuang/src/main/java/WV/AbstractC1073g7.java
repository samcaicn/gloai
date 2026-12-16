package WV;

import android.os.Looper;
import android.os.Trace;
import java.util.regex.Pattern;
import org.chromium.components.embedder_support.util.WebResourceResponseInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.g7, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1073g7 {
    public static final Pattern d = Pattern.compile("^file:///android_(asset|res)/.*");
    public final C2097w7 a;
    public int b;
    public String c;

    public AbstractC1073g7() {
        Looper myLooper = Looper.myLooper();
        this.b = 0;
        this.c = "";
        AbstractC1410lN.a("AwContentsClient.constructorOneArg");
        try {
            this.a = new C2097w7(myLooper, this);
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public abstract void a(String str);

    public abstract void b(String str);

    public abstract void c(String str);

    public abstract void d(int i);

    public abstract void e(C0943e7 c0943e7, C0879d7 c0879d7);

    public abstract void f(C0943e7 c0943e7, WebResourceResponseInfo webResourceResponseInfo);

    public abstract void g(String str);

    public abstract void h(J9 j9, C1008f7 c1008f7);
}
