package WV;

import dalvik.system.VMStack;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.k2, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
class C1325k2 extends AbstractC0890dI {
    public AbstractC2100wA a(Class cls, int i) {
        return AbstractC2100wA.a;
    }

    public String b(Class cls) {
        boolean z;
        boolean z2;
        StackTraceElement stackTraceElement;
        z = C1453m2.e;
        if (z) {
            try {
                if (cls.equals(C1453m2.r())) {
                    return VMStack.getStackClass2().getName();
                }
            } catch (Throwable unused) {
            }
        }
        z2 = C1453m2.f;
        if (z2) {
            C1097gV c1097gV = AbstractC2064vc.a;
            AbstractC0443Rc.a(cls, "target");
            AbstractC2064vc.a.getClass();
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            String name = cls.getName();
            boolean z3 = false;
            int i = 3;
            while (true) {
                if (i < stackTrace.length) {
                    if (stackTrace[i].getClassName().equals(name)) {
                        z3 = true;
                    } else if (z3) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                stackTraceElement = stackTrace[i];
            } else {
                stackTraceElement = null;
            }
            if (stackTraceElement != null) {
                return stackTraceElement.getClassName();
            }
        }
        return null;
    }
}
