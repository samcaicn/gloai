package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fo, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1051fo extends AbstractC1823rr implements SC {
    public static final C1051fo f;
    public static volatile C1440lr g;
    public InterfaceC0126Ew e;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.fo, java.lang.Object, WV.q, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.e = C2173xJ.e;
        f = obj;
        AbstractC1823rr.m(C1051fo.class, obj);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [WV.fo, java.lang.Object, WV.q, WV.rr] */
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
                                C1440lr c1440lr2 = g;
                                if (c1440lr2 == null) {
                                    synchronized (C1051fo.class) {
                                        try {
                                            c1440lr = g;
                                            if (c1440lr == null) {
                                                c1440lr = new C1440lr(f);
                                                g = c1440lr;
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
                        return f;
                    }
                    return new C1376kr(f);
                }
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                obj3.e = C2173xJ.e;
                return obj3;
            }
            return new C1216iK(f, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"e", C0793bo.class});
        }
        return (byte) 1;
    }
}
