package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WT extends AbstractC1823rr implements SC {
    public static final WT h;
    public static volatile C1440lr i;
    public int e;
    public String f;
    public String g;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.q, WV.WT, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.f = "";
        obj.g = "";
        Object[] objArr = C2173xJ.d;
        h = obj;
        AbstractC1823rr.m(WT.class, obj);
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, WV.q, WV.WT, WV.rr] */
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
                                C1440lr c1440lr2 = i;
                                if (c1440lr2 == null) {
                                    synchronized (WT.class) {
                                        try {
                                            c1440lr = i;
                                            if (c1440lr == null) {
                                                c1440lr = new C1440lr(h);
                                                i = c1440lr;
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
                        return h;
                    }
                    return new C1376kr(h);
                }
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                obj3.f = "";
                obj3.g = "";
                Object[] objArr = C2173xJ.d;
                return obj3;
            }
            return new C1216iK(h, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001", new Object[]{"e", "f", "g"});
        }
        return (byte) 1;
    }
}
