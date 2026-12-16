package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.uD, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1975uD extends AbstractC1823rr implements SC {
    public static final C1975uD n;
    public static volatile C1440lr o;
    public int e;
    public int f;
    public String g;
    public int h;
    public int i;
    public int j;
    public int k;
    public C1847sD l;
    public long m;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.q, WV.rr, WV.uD] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.g = "";
        n = obj;
        AbstractC1823rr.m(C1975uD.class, obj);
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, WV.q, WV.rr, WV.uD] */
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
                                C1440lr c1440lr2 = o;
                                if (c1440lr2 == null) {
                                    synchronized (C1975uD.class) {
                                        try {
                                            c1440lr = o;
                                            if (c1440lr == null) {
                                                c1440lr = new C1440lr(n);
                                                o = c1440lr;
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
                        return n;
                    }
                    return new C1376kr(n);
                }
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                obj3.g = "";
                return obj3;
            }
            return new C1216iK(n, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\u0004\u0004\u0004\u0005\u0004\u0006\u0004\u0007ဉ\u0000\b\u0002", new Object[]{"e", "f", "g", "h", "i", "j", "k", "l", "m"});
        }
        return (byte) 1;
    }
}
