package WV;

import android.content.Context;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2134wi {
    public Context a;

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.xi, java.lang.Object] */
    public final C2198xi a() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = new C0994ew(context);
            InterfaceC2237yJ a = C1689pk.a(PQ.a);
            C0994ew c0994ew = obj.a;
            InterfaceC2237yJ a2 = C1689pk.a(new ZQ(c0994ew, a, new C0828cL(c0994ew)));
            obj.b = a2;
            obj.c = C1689pk.a(new OQ(obj.b, C1689pk.a(new C0899dR(a2))));
            return obj;
        }
        throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
    }
}
