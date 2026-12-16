package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fT, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1030fT extends AbstractC1823rr implements SC {
    public static final C1030fT n;
    public static volatile C1440lr o;
    public int e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public int m;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.q, WV.fT, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.f = "";
        obj.g = "";
        obj.h = "";
        obj.i = "";
        int[] iArr = C1124gw.d;
        Object[] objArr = C2173xJ.d;
        obj.j = "";
        obj.k = "";
        obj.l = "";
        n = obj;
        AbstractC1823rr.m(C1030fT.class, obj);
    }

    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object, WV.q, WV.fT, WV.rr] */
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
                                    synchronized (C1030fT.class) {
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
                obj3.f = "";
                obj3.g = "";
                obj3.h = "";
                obj3.i = "";
                int[] iArr = C1124gw.d;
                Object[] objArr = C2173xJ.d;
                obj3.j = "";
                obj3.k = "";
                obj3.l = "";
                return obj3;
            }
            return new C1216iK(n, "\u0001\b\u0000\u0001\u0002,\b\u0000\u0000\u0000\u0002ဈ\u0001\u0004ဈ\r\fဈ\u0003\u001aဈ\u001c\u001cဈ\u0013\"ဈ\u0015(ဈ\u0002,᠌\u001f", new Object[]{"e", "f", "i", "h", "l", "j", "k", "g", "m", C0965eT.f});
        }
        return (byte) 1;
    }
}
