package WV;

import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class RM {
    public static final QM a = new Object();
    public static final QM b = new Object();
    public static final QM c = new Object();

    public static final LM a(C1080gE c1080gE) {
        TM tm;
        QM qm = a;
        LinkedHashMap linkedHashMap = c1080gE.a;
        InterfaceC0830cN interfaceC0830cN = (InterfaceC0830cN) linkedHashMap.get(qm);
        if (interfaceC0830cN != null) {
            OY oy = (OY) linkedHashMap.get(b);
            if (oy != null) {
                Bundle bundle = (Bundle) linkedHashMap.get(c);
                String str = (String) linkedHashMap.get(LY.b);
                if (str != null) {
                    WM b2 = interfaceC0830cN.b().b();
                    Bundle bundle2 = null;
                    if (b2 instanceof TM) {
                        tm = (TM) b2;
                    } else {
                        tm = null;
                    }
                    if (tm != null) {
                        LinkedHashMap linkedHashMap2 = c(oy).b;
                        LM lm = (LM) linkedHashMap2.get(str);
                        if (lm == null) {
                            tm.b();
                            Bundle bundle3 = tm.c;
                            if (bundle3 != null && bundle3.containsKey(str)) {
                                if (!bundle3.containsKey(str)) {
                                    AbstractC0572Wb.a((C1532nH[]) Arrays.copyOf(new C1532nH[0], 0));
                                }
                                Bundle bundle4 = bundle3.getBundle(str);
                                if (bundle4 == null) {
                                    bundle4 = AbstractC0572Wb.a((C1532nH[]) Arrays.copyOf(new C1532nH[0], 0));
                                }
                                bundle3.remove(str);
                                if (bundle3.isEmpty()) {
                                    tm.c = null;
                                }
                                bundle2 = bundle4;
                            }
                            LM a2 = KM.a(bundle2, bundle);
                            linkedHashMap2.put(str, a2);
                            return a2;
                        }
                        return lm;
                    }
                    throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    public static final void b(InterfaceC0830cN interfaceC0830cN) {
        EnumC0439Qy enumC0439Qy = interfaceC0830cN.d().c;
        if (enumC0439Qy != EnumC0439Qy.b && enumC0439Qy != EnumC0439Qy.c) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (interfaceC0830cN.b().b() == null) {
            TM tm = new TM(interfaceC0830cN.b(), (OY) interfaceC0830cN);
            interfaceC0830cN.b().c("androidx.lifecycle.internal.SavedStateHandlesProvider", tm);
            interfaceC0830cN.d().a(new MM(tm));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.KY] */
    public static final UM c(OY oy) {
        AbstractC0851ci abstractC0851ci;
        ?? obj = new Object();
        if (oy instanceof InterfaceC0303Ls) {
            abstractC0851ci = ((InterfaceC0303Ls) oy).a();
        } else {
            abstractC0851ci = C0722ai.b;
        }
        return (UM) new MY(oy.c(), obj, abstractC0851ci).a(CK.a(UM.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
