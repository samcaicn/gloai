package WV;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class XM {
    public final C0766bN a;
    public C1790rK b;

    public XM(C0766bN c0766bN) {
        this.a = c0766bN;
    }

    public final Bundle a(String str) {
        Bundle bundle;
        C0766bN c0766bN = this.a;
        if (c0766bN.g) {
            Bundle bundle2 = c0766bN.f;
            if (bundle2 == null) {
                return null;
            }
            if (bundle2.containsKey(str)) {
                if (bundle2.containsKey(str)) {
                    bundle = bundle2.getBundle(str);
                    if (bundle == null) {
                        throw new IllegalStateException(AbstractC1915tH.a("The saved state value associated with the key '", str, "' is either null or not of the expected type. This might happen if the value was saved with a different type or if the saved state has been modified unexpectedly."));
                    }
                } else {
                    throw new IllegalArgumentException(AbstractC1915tH.a("No saved state was found associated with the key '", str, "'."));
                }
            } else {
                bundle = null;
            }
            bundle2.remove(str);
            if (bundle2.isEmpty()) {
                c0766bN.f = null;
            }
            return bundle;
        }
        throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
    }

    public final WM b() {
        WM wm;
        C0766bN c0766bN = this.a;
        synchronized (c0766bN.c) {
            Iterator it = c0766bN.d.entrySet().iterator();
            do {
                wm = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                WM wm2 = (WM) entry.getValue();
                if (AbstractC1190hx.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    wm = wm2;
                }
            } while (wm == null);
        }
        return wm;
    }

    public final void c(String str, WM wm) {
        C0766bN c0766bN = this.a;
        synchronized (c0766bN.c) {
            if (!c0766bN.d.containsKey(str)) {
                c0766bN.d.put(str, wm);
            } else {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
        }
    }

    public final void d() {
        if (this.a.h) {
            C1790rK c1790rK = this.b;
            if (c1790rK == null) {
                c1790rK = new C1790rK(this);
            }
            this.b = c1790rK;
            try {
                C0180Gy.class.getDeclaredConstructor(null);
                C1790rK c1790rK2 = this.b;
                if (c1790rK2 != null) {
                    c1790rK2.a.add(C0180Gy.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class " + C0180Gy.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }
}
