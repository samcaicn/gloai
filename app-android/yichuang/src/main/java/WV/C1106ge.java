package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ge, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1106ge extends AbstractC1823rr implements SC {
    public static final C1106ge i;
    public static volatile C1440lr j;
    public int e;
    public C1030fT f;
    public InterfaceC0126Ew g;
    public InterfaceC0126Ew h;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.q, WV.ge, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        C2173xJ c2173xJ = C2173xJ.e;
        obj.g = c2173xJ;
        obj.h = c2173xJ;
        i = obj;
        AbstractC1823rr.m(C1106ge.class, obj);
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, WV.q, WV.ge, WV.rr] */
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
                                C1440lr c1440lr2 = j;
                                if (c1440lr2 == null) {
                                    synchronized (C1106ge.class) {
                                        try {
                                            c1440lr = j;
                                            if (c1440lr == null) {
                                                c1440lr = new C1440lr(i);
                                                j = c1440lr;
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
                        return i;
                    }
                    return new C1376kr(i);
                }
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                C2173xJ c2173xJ = C2173xJ.e;
                obj3.g = c2173xJ;
                obj3.h = c2173xJ;
                return obj3;
            }
            return new C1216iK(i, "\u0001\u0003\u0000\u0001\u0003\u0006\u0003\u0000\u0002\u0000\u0003ဉ\b\u0004\u001b\u0006\u001b", new Object[]{"e", "f", "g", C1740qX.class, "h", C0407Ps.class});
        }
        return (byte) 1;
    }
}
