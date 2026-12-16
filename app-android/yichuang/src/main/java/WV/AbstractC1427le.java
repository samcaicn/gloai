package WV;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.util.Log;
import android.view.ContextThemeWrapper;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.le, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1427le {
    public static final WeakHashMap a = new WeakHashMap();
    public static final Object b = new Object();
    public static C1363ke c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.content.Context, java.lang.Object, WV.je, android.content.ContextWrapper] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static C1299je a(Context context) {
        C1299je c1299je;
        if (context instanceof C1299je) {
            return (C1299je) context;
        }
        synchronized (b) {
            WeakHashMap weakHashMap = a;
            WeakReference weakReference = (WeakReference) weakHashMap.get(context);
            if (weakReference == null) {
                c1299je = 0;
            } else {
                c1299je = (C1299je) weakReference.get();
            }
            if (c1299je == 0) {
                c1299je = new ContextWrapper(context);
                weakHashMap.put(context, new WeakReference(c1299je));
                try {
                    C1363ke c1363ke = c;
                    if (c1363ke != null) {
                        Context createPackageContext = c1299je.createPackageContext(c1363ke.a, 3);
                        c.getClass();
                        c1299je.b = new ContextThemeWrapper(createPackageContext, R.style.Theme.DeviceDefault.DayNight);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("cr_ClsLdrContextWrapper", "Could not get resource override context.");
                }
            }
        }
        return c1299je;
    }

    public static Context b(Context context) {
        if (context instanceof C1299je) {
            return ((C1299je) context).getBaseContext();
        }
        return context;
    }

    public static void c(String str) {
        synchronized (b) {
            c = new C1363ke(str);
        }
    }
}
