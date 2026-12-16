package WV;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ZM {
    public final C0766bN a;
    public final XM b;

    public ZM(C0766bN c0766bN) {
        this.a = c0766bN;
        this.b = new XM(c0766bN);
    }

    public final void a() {
        this.a.a();
    }

    public final void b(Bundle bundle) {
        C0766bN c0766bN = this.a;
        if (!c0766bN.e) {
            c0766bN.a();
        }
        InterfaceC0830cN interfaceC0830cN = c0766bN.a;
        if (!interfaceC0830cN.d().c.a(EnumC0439Qy.d)) {
            if (!c0766bN.g) {
                Bundle bundle2 = null;
                if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                    if (bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                        if (bundle2 == null) {
                            throw new IllegalStateException("The saved state value associated with the key 'androidx.lifecycle.BundlableSavedStateRegistry.key' is either null or not of the expected type. This might happen if the value was saved with a different type or if the saved state has been modified unexpectedly.");
                        }
                    } else {
                        throw new IllegalArgumentException("No saved state was found associated with the key 'androidx.lifecycle.BundlableSavedStateRegistry.key'.");
                    }
                }
                c0766bN.f = bundle2;
                c0766bN.g = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + interfaceC0830cN.d().c).toString());
    }

    public final void c(Bundle bundle) {
        C0766bN c0766bN = this.a;
        Bundle a = AbstractC0572Wb.a((C1532nH[]) Arrays.copyOf(new C1532nH[0], 0));
        Bundle bundle2 = c0766bN.f;
        if (bundle2 != null) {
            a.putAll(bundle2);
        }
        synchronized (c0766bN.c) {
            for (Map.Entry entry : c0766bN.d.entrySet()) {
                a.putBundle((String) entry.getKey(), ((WM) entry.getValue()).a());
            }
        }
        if (!a.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", a);
        }
    }
}
