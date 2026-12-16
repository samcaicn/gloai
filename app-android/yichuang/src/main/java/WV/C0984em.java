package WV;

import com.google.protobuf.BaseGeneratedExtensionRegistryLite$Loader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceConfigurationError;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.em, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C0984em {
    public static volatile C0984em b;
    public static final C0984em c = new C0984em(0);
    public final Map a;

    public C0984em() {
        this.a = new HashMap();
    }

    public static C0984em b() {
        String str;
        ClassLoader classLoader = AbstractC1248ir.class.getClassLoader();
        if (C0984em.class.equals(C0984em.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else if (C0984em.class.getPackage().equals(AbstractC1248ir.class.getPackage())) {
            str = C0984em.class.getPackage().getName() + ".BlazeGenerated" + C0984em.class.getSimpleName() + "Loader";
        } else {
            throw new IllegalArgumentException(C0984em.class.getName());
        }
        try {
            try {
                try {
                    try {
                        return (C0984em) C0984em.class.cast(((AbstractC1248ir) Class.forName(str, true, classLoader).getConstructor(null).newInstance(null)).a());
                    } catch (IllegalAccessException e) {
                        throw new IllegalStateException(e);
                    } catch (InvocationTargetException e2) {
                        throw new IllegalStateException(e2);
                    }
                } catch (InstantiationException e3) {
                    throw new IllegalStateException(e3);
                } catch (NoSuchMethodException e4) {
                    throw new IllegalStateException(e4);
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        } catch (ClassNotFoundException unused) {
            Iterator it = Arrays.asList(new BaseGeneratedExtensionRegistryLite$Loader()).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    arrayList.add((C0984em) C0984em.class.cast(((AbstractC1248ir) it.next()).a()));
                } catch (ServiceConfigurationError unused2) {
                }
            }
            if (arrayList.size() == 1) {
                return (C0984em) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (C0984em) C0984em.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException(e5);
            } catch (NoSuchMethodException e6) {
                throw new IllegalStateException(e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException(e7);
            }
        }
    }

    public AbstractC1696pr a(RC rc, int i) {
        return (AbstractC1696pr) this.a.get(new C0920dm(rc, i));
    }

    public C0984em(int i) {
        this.a = Collections.EMPTY_MAP;
    }
}
