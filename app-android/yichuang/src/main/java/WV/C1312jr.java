package WV;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1312jr implements QC {
    public static final C1312jr a = new Object();

    @Override // WV.QC
    public final boolean a(Class cls) {
        return AbstractC1823rr.class.isAssignableFrom(cls);
    }

    @Override // WV.QC
    public final C1216iK b(Class cls) {
        if (AbstractC1823rr.class.isAssignableFrom(cls)) {
            try {
                Class asSubclass = cls.asSubclass(AbstractC1823rr.class);
                ConcurrentHashMap concurrentHashMap = AbstractC1823rr.d;
                AbstractC1823rr abstractC1823rr = (AbstractC1823rr) concurrentHashMap.get(asSubclass);
                if (abstractC1823rr == null) {
                    try {
                        Class.forName(asSubclass.getName(), true, asSubclass.getClassLoader());
                        abstractC1823rr = (AbstractC1823rr) concurrentHashMap.get(asSubclass);
                    } catch (ClassNotFoundException e) {
                        throw new IllegalStateException("Class initialization cannot fail.", e);
                    }
                }
                if (abstractC1823rr == null) {
                    abstractC1823rr = (AbstractC1823rr) ((AbstractC1823rr) ZW.a(asSubclass)).h(EnumC1760qr.f, null, null);
                    if (abstractC1823rr != null) {
                        concurrentHashMap.put(asSubclass, abstractC1823rr);
                    } else {
                        throw new IllegalStateException();
                    }
                }
                return (C1216iK) abstractC1823rr.h(EnumC1760qr.c, null, null);
            } catch (Exception e2) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
            }
        }
        throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
    }
}
