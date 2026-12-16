package WV;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import java.util.ArrayDeque;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Zc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0651Zc {
    public final RunnableC0081Dd a;
    public final Handler c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final ArrayDeque b = new ArrayDeque();
    public final C0573Wc k = new Object();

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, WV.Wc] */
    public AbstractC0651Zc(Handler handler, RunnableC0081Dd runnableC0081Dd, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.c = handler;
        this.a = runnableC0081Dd;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = z4;
    }

    public static void a(Context context, String str, String str2) {
        if (!str.equals(context.getPackageName())) {
            AbstractC1468mH.d();
        }
        context.getPackageManager().getServiceInfo(new ComponentName(str, str2 + "0"), 0);
    }

    public abstract C1809rd b(Context context, Bundle bundle, C0521Uc c0521Uc);

    public abstract void c(C1809rd c1809rd);
}
