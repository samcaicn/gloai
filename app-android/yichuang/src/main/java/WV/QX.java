package WV;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class QX extends AbstractC1823rr implements SC {
    public static final QX j;
    public static volatile C1440lr k;
    public int e;
    public String f;
    public String g;
    public String h;
    public byte i;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.QX, java.lang.Object, WV.q, WV.rr] */
    static {
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = NW.f;
        obj.i = (byte) 2;
        obj.f = "";
        Object[] objArr = C2173xJ.d;
        obj.g = "";
        obj.h = "";
        j = obj;
        AbstractC1823rr.m(QX.class, obj);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [WV.QX, java.lang.Object, WV.q, WV.rr] */
    @Override // WV.AbstractC1823rr
    public final Object h(EnumC1760qr enumC1760qr, Object obj, Object obj2) {
        C1440lr c1440lr;
        int i = 0;
        switch (enumC1760qr.ordinal()) {
            case 0:
                return Byte.valueOf(this.i);
            case 1:
                if (obj != null) {
                    i = 1;
                }
                this.i = (byte) i;
                return null;
            case 2:
                return new C1216iK(j, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"e", "f", "g", "h"});
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                ?? obj3 = new Object();
                obj3.a = 0;
                obj3.b = -1;
                obj3.c = NW.f;
                obj3.i = (byte) 2;
                obj3.f = "";
                Object[] objArr = C2173xJ.d;
                obj3.g = "";
                obj3.h = "";
                return obj3;
            case 4:
                return new C1376kr(j);
            case 5:
                return j;
            case 6:
                C1440lr c1440lr2 = k;
                if (c1440lr2 == null) {
                    synchronized (QX.class) {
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
            default:
                throw null;
        }
    }
}
