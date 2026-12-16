package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class D9 extends AbstractC1823rr implements SC {
    public static final D9 l;
    public static volatile C1440lr m;
    public int e;
    public String f;
    public String g;
    public String h;
    public boolean i;
    public C0716ac j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.D9, java.lang.Object, WV.q, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.f = "";
        obj.g = "";
        obj.h = "";
        obj.j = C0716ac.c;
        l = obj;
        AbstractC1823rr.m(D9.class, obj);
    }

    /* JADX WARN: Type inference failed for: r7v5, types: [WV.D9, java.lang.Object, WV.q, WV.rr] */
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
                                C1440lr c1440lr2 = m;
                                if (c1440lr2 == null) {
                                    synchronized (D9.class) {
                                        try {
                                            c1440lr = m;
                                            if (c1440lr == null) {
                                                c1440lr = new C1440lr(l);
                                                m = c1440lr;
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
                        return l;
                    }
                    return new C1376kr(l);
                }
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                obj3.f = "";
                obj3.g = "";
                obj3.h = "";
                obj3.j = C0716ac.c;
                return obj3;
            }
            return new C1216iK(l, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005ည\u0004\u0006ဂ\u0005", new Object[]{"e", "f", "g", "h", "i", "j", "k"});
        }
        return (byte) 1;
    }
}
