package WV;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ee, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0108Ee extends AbstractC1568nr {
    public static final C0108Ee y;
    public static volatile C1440lr z;
    public int f;
    public long g;
    public long h;
    public String i;
    public int j;
    public String k;
    public C0716ac l;
    public C0716ac m;
    public String n;
    public String o;
    public String p;
    public String q;
    public long r;
    public C0716ac s;
    public String t;
    public boolean u;
    public String v;
    public double w;
    public byte x;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.nr, java.lang.Object, WV.q, WV.rr, WV.Ee] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.e = C0091Dn.c;
        obj.x = (byte) 2;
        obj.i = "";
        obj.k = "";
        Object[] objArr = C2173xJ.d;
        C0716ac c0716ac = C0716ac.c;
        obj.l = c0716ac;
        obj.m = c0716ac;
        obj.n = "";
        obj.o = "";
        obj.p = "";
        obj.q = "";
        obj.r = 180000L;
        obj.s = c0716ac;
        obj.t = "";
        int[] iArr = C1124gw.d;
        obj.v = "";
        y = obj;
        AbstractC1823rr.m(C0108Ee.class, obj);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [WV.nr, java.lang.Object, WV.q, WV.rr, WV.Ee] */
    @Override // WV.AbstractC1823rr
    public final Object h(EnumC1760qr enumC1760qr, Object obj, Object obj2) {
        C1440lr c1440lr;
        int i = 0;
        switch (enumC1760qr.ordinal()) {
            case 0:
                return Byte.valueOf(this.x);
            case 1:
                if (obj != null) {
                    i = 1;
                }
                this.x = (byte) i;
                return null;
            case 2:
                return new C1216iK(y, "\u0001\u0011\u0000\u0001\u0001 \u0011\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0004\u0004ည\t\u0006ည\u000b\bဈ\f\u000bင\u0005\rဈ\r\u000eဈ\u0010\u000fတ\u0011\u0011ဂ\u0001\u0012ည\u0013\u0018ဈ\u0014\u0019ဇ\u0017\u001aဈ\u0006\u001cဈ\u0018\u001dဈ\u000e က\u001a", new Object[]{"f", "g", "i", "l", "m", "n", "j", "o", "q", "r", "h", "s", "t", "u", "k", "v", "p", "w"});
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                obj3.e = C0091Dn.c;
                obj3.x = (byte) 2;
                obj3.i = "";
                obj3.k = "";
                Object[] objArr = C2173xJ.d;
                C0716ac c0716ac = C0716ac.c;
                obj3.l = c0716ac;
                obj3.m = c0716ac;
                obj3.n = "";
                obj3.o = "";
                obj3.p = "";
                obj3.q = "";
                obj3.r = 180000L;
                obj3.s = c0716ac;
                obj3.t = "";
                int[] iArr = C1124gw.d;
                obj3.v = "";
                return obj3;
            case 4:
                return new C1376kr(y);
            case 5:
                return y;
            case 6:
                C1440lr c1440lr2 = z;
                if (c1440lr2 == null) {
                    synchronized (C0108Ee.class) {
                        try {
                            c1440lr = z;
                            if (c1440lr == null) {
                                c1440lr = new C1440lr(y);
                                z = c1440lr;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return c1440lr;
                }
                return c1440lr2;
            default:
                throw null;
        }
    }
}
