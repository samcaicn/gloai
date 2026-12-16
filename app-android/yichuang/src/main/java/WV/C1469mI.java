package WV;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.util.Log;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mI, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1469mI {
    public static C1469mI c;
    public static HandlerThread e;
    public static Handler f;
    public final boolean a;
    public C1938te b;
    public static final Object d = new Object();
    public static final Object g = new Object();

    public C1469mI() {
        PackageInfo packageInfo;
        int i;
        AbstractC1410lN.a("PlatformServiceBirdgeImpl.canUseGmsInternal");
        try {
            boolean z = false;
            try {
                if (AbstractC0721ah.a.getPackageManager().isInstantApp()) {
                    Log.i("cr_PlatformSer-Internal", "WebView cannot use GMS in instant apps");
                } else {
                    PackageManager packageManager = AbstractC0721ah.a.getPackageManager();
                    try {
                        packageInfo = packageManager.getPackageInfo("com.google.android.gms", 0);
                        i = packageInfo.versionCode;
                    } catch (PackageManager.NameNotFoundException unused) {
                        Log.w("cr_PlatformSer-Internal", "Unable to find GMS package on device");
                    }
                    if (i < 232900000) {
                        Log.w("cr_PlatformSer-Internal", "Installed GMS is version " + i + " but minimum supported version is 232900000");
                    } else {
                        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                        if (!(applicationInfo == null ? packageManager.getApplicationInfo("com.google.android.gms", 0) : applicationInfo).enabled) {
                            Log.w("cr_PlatformSer-Internal", "GMS is installed but not enabled");
                        } else {
                            Trace.endSection();
                            z = true;
                            this.a = z;
                            AbstractC1410lN.a("PlatformServiceBirdgeImpl.enableUsingApk");
                            AbstractC1569ns.b.set(true);
                            return;
                        }
                    }
                }
                AbstractC1569ns.b.set(true);
                return;
            } finally {
                try {
                    Trace.endSection();
                } catch (Throwable unused2) {
                }
            }
            Trace.endSection();
            this.a = z;
            AbstractC1410lN.a("PlatformServiceBirdgeImpl.enableUsingApk");
        } finally {
        }
    }

    public static C1469mI a() {
        C1469mI c1469mI;
        synchronized (d) {
            try {
                if (c == null) {
                    c = new C1469mI();
                }
                c1469mI = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1469mI;
    }

    public final void b(Callback callback) {
        if (!this.a) {
            callback.a(Boolean.FALSE);
            return;
        }
        synchronized (g) {
            try {
                if (f == null) {
                    HandlerThread handlerThread = new HandlerThread("PlatformServiceBridgeHandlerThread");
                    e = handlerThread;
                    handlerThread.start();
                    f = new Handler(e.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f.post(new RunnableC1277jI(callback));
    }
}
