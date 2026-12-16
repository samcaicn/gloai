package WV;

import android.content.Context;
import org.chromium.base.process_launcher.FileDescriptorInfo;
import org.chromium.content.app.ContentChildProcessServiceDelegate;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Pd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0392Pd {
    public static boolean p;
    public final ContentChildProcessServiceDelegate a;
    public final AbstractServiceC0343Ng b;
    public final Context c;
    public boolean f;
    public int g;
    public String h;
    public Thread i;
    public String[] j;
    public FileDescriptorInfo[] k;
    public boolean l;
    public boolean m;
    public InterfaceC0254Ju n;
    public final Object d = new Object();
    public final Object e = new Object();
    public final BinderC0366Od o = new BinderC0366Od(this);

    public C0392Pd(ContentChildProcessServiceDelegate contentChildProcessServiceDelegate, AbstractServiceC0343Ng abstractServiceC0343Ng, Context context) {
        this.a = contentChildProcessServiceDelegate;
        this.b = abstractServiceC0343Ng;
        this.c = context;
    }
}
