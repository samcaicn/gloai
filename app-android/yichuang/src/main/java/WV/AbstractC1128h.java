package WV;

import android.content.Context;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.h, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1128h {
    public static volatile int j = -1;
    public static final D2 k = new D2("ClearcutLogger.API", new Object(), new Object());
    public final InterfaceC0154Fy a;
    public int b;
    public final C0319Mi c;
    public final Context d;
    public final InterfaceC2002ue e;
    public final String f;
    public final String g;
    public final C1018fH h;
    public final C0998f i;

    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, WV.f] */
    public AbstractC1128h(Context context, C1018fH c1018fH, C0004Ae c0004Ae, C1780rA c1780rA, C1810re c1810re) {
        c1018fH.a.contains(EnumC1083gH.d);
        if (!c1018fH.equals(C1018fH.d) && !c1018fH.equals(C1018fH.b) && !c1018fH.equals(C1018fH.c)) {
            throw new IllegalArgumentException("piiLevelSet must be one of ZWIEBACK_ONLY, NO_RESTRICTIONS, or DEIDENTIFIED");
        }
        this.d = context.getApplicationContext();
        this.g = context.getPackageName();
        this.f = "ANDROID_WEBVIEW";
        this.h = c1018fH;
        this.b = 1;
        this.e = c0004Ae;
        this.c = C0319Mi.a;
        this.a = c1780rA;
        this.i = new Object();
    }
}
