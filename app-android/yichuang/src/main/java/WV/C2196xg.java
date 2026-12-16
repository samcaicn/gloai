package WV;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2196xg {
    public static final Object a = new Object();
    public static volatile C2196xg b;

    public final boolean a(Context context, String str, Intent intent, ServiceConnectionC0199Hr serviceConnectionC0199Hr, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((x10.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (executor == null) {
            executor = null;
        }
        if (executor != null) {
            return context.bindService(intent, 4225, executor, serviceConnectionC0199Hr);
        }
        return context.bindService(intent, serviceConnectionC0199Hr, 4225);
    }

    public final void b(Context context, ServiceConnectionC0199Hr serviceConnectionC0199Hr) {
        try {
            context.unbindService(serviceConnectionC0199Hr);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }
}
