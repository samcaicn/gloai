package WV;

import android.content.Context;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ZQ implements InterfaceC0194Hm {
    public final C0994ew a;
    public final InterfaceC2237yJ b;
    public final C0828cL c;

    public ZQ(C0994ew c0994ew, InterfaceC2237yJ interfaceC2237yJ, C0828cL c0828cL) {
        this.a = c0994ew;
        this.b = interfaceC2237yJ;
        this.c = c0828cL;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, WV.Vb] */
    @Override // WV.InterfaceC2237yJ
    public final Object get() {
        Context context = (Context) this.a.a;
        GA ga = (GA) this.b.get();
        this.c.get();
        return new XQ(context, ga, new Object());
    }
}
