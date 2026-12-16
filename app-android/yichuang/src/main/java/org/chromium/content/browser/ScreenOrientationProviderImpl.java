package org.chromium.content.browser;

import WV.AbstractC1047fk;
import WV.AbstractC1474mN;
import WV.C1538nN;
import WV.Q00;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.util.Log;
import android.util.Pair;
import java.util.WeakHashMap;
import org.chromium.content_public.browser.WebContents;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ScreenOrientationProviderImpl {
    public final WeakHashMap a = new WeakHashMap();
    public final WeakHashMap b = new WeakHashMap();
    public final WeakHashMap c = new WeakHashMap();

    public static int b(byte b, WindowAndroid windowAndroid, Activity activity) {
        AbstractC1047fk a;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return 1;
            case 2:
                return 9;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return 0;
            case 4:
                return 8;
            case 5:
                return 10;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                if (windowAndroid != null) {
                    a = windowAndroid.c;
                } else {
                    a = AbstractC1047fk.a(activity);
                }
                int i = a.k;
                if (i != 0 && i != 2) {
                    if (a.d.height() >= a.d.width()) {
                        return 0;
                    }
                    return 1;
                }
                if (a.d.height() < a.d.width()) {
                    return 0;
                }
                return 1;
            default:
                Log.w("cr_ScreenOrientation", "Trying to lock to unsupported orientation!");
                return -1;
        }
    }

    public static ScreenOrientationProviderImpl getInstance() {
        return AbstractC1474mN.a;
    }

    public final void a(WebContents webContents, boolean z, byte b) {
        Q00 c = Q00.c(webContents);
        WeakHashMap weakHashMap = this.c;
        C1538nN c1538nN = (C1538nN) weakHashMap.get(webContents);
        if (c1538nN != null && !c1538nN.e) {
            c1538nN.b.a.c(c1538nN);
            c1538nN.e = true;
        }
        weakHashMap.put(webContents, new C1538nN(this, c, z, b));
    }

    public final void c(Activity activity, boolean z, int i) {
        WeakHashMap weakHashMap = this.b;
        if (weakHashMap.containsKey(activity)) {
            weakHashMap.put(activity, Pair.create(Boolean.valueOf(z), Integer.valueOf(i)));
        } else {
            activity.setRequestedOrientation(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(WindowAndroid windowAndroid) {
        Activity activity;
        byte b;
        if (windowAndroid != null && (activity = (Activity) windowAndroid.a().get()) != null) {
            WeakHashMap weakHashMap = this.a;
            if (weakHashMap.containsKey(activity)) {
                b = ((Byte) weakHashMap.get(activity)).byteValue();
            } else {
                b = 0;
            }
            int b2 = b(b, windowAndroid, activity);
            if (b2 == -1) {
                try {
                    b2 = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 128).screenOrientation;
                } catch (PackageManager.NameNotFoundException unused) {
                } finally {
                    c(activity, false, b2);
                }
            }
        }
    }

    public final boolean isOrientationLockEnabled() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void lockOrientationForWebContents(WebContents webContents, byte b) {
        int b2;
        WindowAndroid O = webContents.O();
        if (O == null) {
            a(webContents, true, b);
            return;
        }
        Activity activity = (Activity) O.a().get();
        if (activity == null || (b2 = b(b, O, activity)) == -1) {
            return;
        }
        c(activity, true, b2);
    }

    public final void unlockOrientationForWebContents(WebContents webContents) {
        WindowAndroid O = webContents.O();
        if (O == null) {
            a(webContents, false, (byte) 0);
        } else {
            d(O);
        }
    }
}
