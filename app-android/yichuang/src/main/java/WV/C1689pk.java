package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1689pk implements InterfaceC2237yJ {
    public static final Object c = new Object();
    public volatile InterfaceC0194Hm a;
    public volatile Object b;

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.yJ, java.lang.Object, WV.pk] */
    public static InterfaceC2237yJ a(InterfaceC0194Hm interfaceC0194Hm) {
        if (interfaceC0194Hm instanceof C1689pk) {
            return interfaceC0194Hm;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = interfaceC0194Hm;
        return obj;
    }

    @Override // WV.InterfaceC2237yJ
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.get();
                    Object obj4 = this.b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.b = obj;
                    this.a = null;
                }
            }
            return obj;
        }
        return obj2;
    }
}
