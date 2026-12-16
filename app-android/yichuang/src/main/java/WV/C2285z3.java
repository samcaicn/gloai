package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.z3, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2285z3 extends AbstractC1823rr implements SC {
    public static final C2285z3 k;
    public static volatile C1440lr l;
    public int e;
    public String f;
    public String g;
    public int h;
    public int i;
    public int j;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.z3, java.lang.Object, WV.q, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.f = "";
        obj.g = "";
        k = obj;
        AbstractC1823rr.m(C2285z3.class, obj);
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [WV.z3, java.lang.Object, WV.q, WV.rr] */
    @Override // WV.AbstractC1823rr
    public final Object h(EnumC1760qr enumC1760qr, Object obj, Object obj2) {
        C1440lr c1440lr;
        int ordinal = enumC1760qr.ordinal();
        if (ordinal != 0) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                C1440lr c1440lr2 = l;
                                if (c1440lr2 == null) {
                                    synchronized (C2285z3.class) {
                                        try {
                                            c1440lr = l;
                                            if (c1440lr == null) {
                                                c1440lr = new C1440lr(k);
                                                l = c1440lr;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    return c1440lr;
                                }
                                return c1440lr2;
                            }
                            throw null;
                        }
                        return k;
                    }
                    return new C1376kr(k);
                }
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                obj3.f = "";
                obj3.g = "";
                return obj3;
            }
            return new C1216iK(k, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ဌ\u0002\u0004ဌ\u0003\u0005ဌ\u0004", new Object[]{"e", "f", "g", "h", "i", "j"});
        }
        return (byte) 1;
    }
}
