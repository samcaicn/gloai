package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1908tA extends AbstractC1823rr implements SC {
    public static final C1908tA j;
    public static volatile C1440lr k;
    public int e;
    public int f;
    public String g;
    public long h;
    public long i;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.q, WV.tA, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.g = "";
        j = obj;
        AbstractC1823rr.m(C1908tA.class, obj);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, WV.q, WV.tA, WV.rr] */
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
                                C1440lr c1440lr2 = k;
                                if (c1440lr2 == null) {
                                    synchronized (C1908tA.class) {
                                        try {
                                            c1440lr = k;
                                            if (c1440lr == null) {
                                                c1440lr = new C1440lr(j);
                                                k = c1440lr;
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
                        return j;
                    }
                    return new C1376kr(j);
                }
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                obj3.g = "";
                return obj3;
            }
            return new C1216iK(j, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"e", "f", "g", "h", "i"});
        }
        return (byte) 1;
    }
}
