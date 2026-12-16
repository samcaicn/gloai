package WV;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.TransactionTooLargeException;
import android.util.Log;
import java.util.Collections;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jH, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1276jH {
    static {
        new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.fromParts("http", "", null));
    }

    public static boolean a(int i, Intent intent) {
        return !c(i, intent).isEmpty();
    }

    public static boolean b() {
        return AbstractC0721ah.a.getPackageManager().hasSystemFeature("android.software.xr.immersive");
    }

    public static List c(int i, Intent intent) {
        try {
            C1670pR c = C1670pR.c();
            try {
                List<ResolveInfo> queryIntentActivities = AbstractC0721ah.a.getPackageManager().queryIntentActivities(intent, i);
                c.close();
                return queryIntentActivities;
            } catch (Throwable th) {
                try {
                    c.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (RuntimeException e) {
            if (!(e instanceof NullPointerException) && !(e.getCause() instanceof TransactionTooLargeException)) {
                throw e;
            }
            Log.e("cr_PackageManagerUtils", "Could not resolve Activity for intent " + intent.toString(), e);
            return Collections.EMPTY_LIST;
        }
    }
}
