package WV;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sK, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1854sK implements InterfaceC0465Ry {
    public final InterfaceC0830cN a;

    public C1854sK(InterfaceC0830cN interfaceC0830cN) {
        this.a = interfaceC0830cN;
    }

    @Override // WV.InterfaceC0465Ry
    public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
        if (enumC0413Py == EnumC0413Py.ON_CREATE) {
            interfaceC0517Ty.d().f(this);
            InterfaceC0830cN interfaceC0830cN = this.a;
            Bundle a = interfaceC0830cN.b().a("androidx.savedstate.Restarter");
            if (a != null) {
                if (a.containsKey("classes_to_restore")) {
                    ArrayList<String> stringArrayList = a.getStringArrayList("classes_to_restore");
                    if (stringArrayList != null) {
                        int size = stringArrayList.size();
                        int i = 0;
                        while (i < size) {
                            String str = stringArrayList.get(i);
                            i++;
                            String str2 = str;
                            try {
                                Class<? extends U> asSubclass = Class.forName(str2, false, C1854sK.class.getClassLoader()).asSubclass(VM.class);
                                try {
                                    Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                    declaredConstructor.setAccessible(true);
                                    try {
                                        if (interfaceC0830cN instanceof OY) {
                                            NY c = ((OY) interfaceC0830cN).c();
                                            XM b = interfaceC0830cN.b();
                                            c.getClass();
                                            LinkedHashMap linkedHashMap = c.a;
                                            Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                            while (it.hasNext()) {
                                                GY gy = (GY) linkedHashMap.get((String) it.next());
                                                if (gy != null) {
                                                    AbstractC0232Iy.a(gy, b, interfaceC0830cN.d());
                                                }
                                            }
                                            if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                b.d();
                                            }
                                        } else {
                                            throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + interfaceC0830cN).toString());
                                        }
                                    } catch (Exception e) {
                                        throw new RuntimeException(AbstractC0247Jn.a("Failed to instantiate ", str2), e);
                                    }
                                } catch (NoSuchMethodException e2) {
                                    throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                }
                            } catch (ClassNotFoundException e3) {
                                throw new RuntimeException(AbstractC1915tH.a("Class ", str2, " wasn't found"), e3);
                            }
                        }
                        return;
                    }
                    throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
