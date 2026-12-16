package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class YT extends AbstractC1823rr implements SC {
    public static final YT g;
    public static volatile C1440lr h;
    public int e;
    public Object f;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.q, WV.YT, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.e = 0;
        g = obj;
        AbstractC1823rr.m(YT.class, obj);
    }

    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object, WV.q, WV.YT, WV.rr] */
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
                                C1440lr c1440lr2 = h;
                                if (c1440lr2 == null) {
                                    synchronized (YT.class) {
                                        try {
                                            c1440lr = h;
                                            if (c1440lr == null) {
                                                c1440lr = new C1440lr(g);
                                                h = c1440lr;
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
                        return g;
                    }
                    return new C1376kr(g);
                }
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                obj3.e = 0;
                return obj3;
            }
            return new C1216iK(g, "\u0000\n\u0001\u0000\u0001\n\n\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000", new Object[]{"f", "e", RT.class, QT.class, UT.class, XT.class, TT.class, VT.class, ST.class, OT.class, PT.class, WT.class});
        }
        return (byte) 1;
    }
}
