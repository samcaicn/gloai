package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qX, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1740qX extends AbstractC1823rr implements SC {
    public static final C1740qX e;
    public static volatile C1440lr f;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.qX, java.lang.Object, WV.q, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        e = obj;
        AbstractC1823rr.m(C1740qX.class, obj);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, WV.q, WV.rr] */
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
                                C1440lr c1440lr2 = f;
                                if (c1440lr2 == null) {
                                    synchronized (C1740qX.class) {
                                        try {
                                            c1440lr = f;
                                            if (c1440lr == null) {
                                                c1440lr = new C1440lr(e);
                                                f = c1440lr;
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
                        return e;
                    }
                    return new C1376kr(e);
                }
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                return obj3;
            }
            return new C1216iK(e, "\u0001\u0000", new Object[0]);
        }
        return (byte) 1;
    }
}
