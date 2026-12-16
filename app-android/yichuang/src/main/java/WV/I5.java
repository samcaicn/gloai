package WV;

import android.content.ComponentName;
import android.util.Log;
import android.view.autofill.AutofillManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class I5 {
    public static boolean i;
    public final String a;
    public AutofillManager b;
    public boolean c;
    public final H5 d;
    public boolean e;
    public final boolean f;
    public ArrayList g;
    public final boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.view.autofill.AutofillManager$AutofillCallback, WV.H5] */
    public I5(C1299je c1299je) {
        boolean z;
        ComponentName componentName;
        int i2 = 5;
        i = false;
        AutofillManager autofillManager = (AutofillManager) c1299je.getSystemService(AutofillManager.class);
        this.b = autofillManager;
        if (autofillManager != null && autofillManager.isEnabled()) {
            z = false;
        } else {
            z = true;
        }
        this.f = z;
        if (z) {
            this.a = "";
            this.h = false;
            if (i) {
                b("disabled");
                return;
            }
            return;
        }
        try {
            componentName = this.b.getAutofillServiceComponentName();
        } catch (Exception e) {
            Log.e("cr_AwAutofillManager", "getAutofillServiceComponentName", e);
            componentName = null;
        }
        if (componentName != null) {
            String packageName = componentName.getPackageName();
            this.a = packageName;
            this.h = "com.google.android.gms/com.google.android.gms.autofill.service.AutofillService".equals(componentName.flattenToString());
            int i3 = R5.g;
            packageName.getClass();
            char c = 65535;
            switch (packageName.hashCode()) {
                case -1714881973:
                    if (packageName.equals("com.dashlane")) {
                        c = 0;
                        break;
                    }
                    break;
                case -740357007:
                    if (packageName.equals("com.lastpass.lpandroid")) {
                        c = 1;
                        break;
                    }
                    break;
                case 325967270:
                    if (packageName.equals("com.google.android.gms")) {
                        c = 2;
                        break;
                    }
                    break;
                case 481334421:
                    if (packageName.equals("com.onepassword.android")) {
                        c = 3;
                        break;
                    }
                    break;
                case 627210916:
                    if (packageName.equals("com.x8bit.bitwarden")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1693408221:
                    if (packageName.equals("com.samsung.android.samsungpassautofill")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    i2 = 4;
                    break;
                case 1:
                    i2 = 3;
                    break;
                case 2:
                    i2 = 1;
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    break;
                case 4:
                    i2 = 6;
                    break;
                case 5:
                    i2 = 2;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            AbstractC1663pK.h(i2, 7, "Autofill.WebView.Provider.PackageName");
        } else {
            this.a = "";
            this.h = false;
        }
        ?? autofillCallback = new AutofillManager.AutofillCallback();
        autofillCallback.a = new WeakReference(this);
        this.d = autofillCallback;
        this.b.registerCallback(autofillCallback);
    }

    public static void b(String str) {
        Log.i("cr_AwAutofillManager", str);
    }

    public final boolean a() {
        if (this.e) {
            Log.w("cr_AwAutofillManager", "Application attempted to call on a destroyed AutofillManagerWrapper", new Throwable());
        }
        return this.e;
    }
}
