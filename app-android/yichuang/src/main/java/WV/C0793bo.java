package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bo, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0793bo extends AbstractC1823rr implements SC {
    public static final C0793bo i;
    public static volatile C1440lr j;
    public int e;
    public int f;
    public String g;
    public C0857co h;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.q, WV.bo, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.g = "";
        i = obj;
        AbstractC1823rr.m(C0793bo.class, obj);
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, WV.q, WV.bo, WV.rr] */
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
                                    synchronized (C0793bo.class) {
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
                obj3.g = "";
                return obj3;
            }
            return new C1216iK(i, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003ဉ\u0000", new Object[]{"e", "f", "g", "h"});
        }
        return (byte) 1;
    }
}
