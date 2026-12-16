package WV;

import android.content.Context;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class x10 {
    public static final x10 b;
    public C1340kH a;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.x10, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static C1340kH a(Context context) {
        C1340kH c1340kH;
        x10 x10Var = b;
        synchronized (x10Var) {
            try {
                if (x10Var.a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    x10Var.a = new C1340kH(context);
                }
                c1340kH = x10Var.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1340kH;
    }
}
