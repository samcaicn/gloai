package WV;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class D3 implements AutoCloseable {
    public static final Uri c = Uri.parse("content://com.google.android.gms.common.appdoctor/fixes");
    public final String a;
    public final ContentProviderClient b;

    public D3(Context context) {
        ProviderInfo resolveContentProvider;
        PackageManager.ComponentInfoFlags of;
        this.a = context.getPackageName();
        if (Build.VERSION.SDK_INT >= 33) {
            PackageManager packageManager = context.getPackageManager();
            of = PackageManager.ComponentInfoFlags.of(0L);
            resolveContentProvider = packageManager.resolveContentProvider("com.google.android.gms.common.appdoctor", of);
        } else {
            resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.common.appdoctor", 0);
        }
        if (resolveContentProvider != null && AbstractC1082gG.a(resolveContentProvider.applicationInfo.packageName, "com.google.android.gms")) {
            ContentProviderClient acquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(c);
            if (acquireContentProviderClient != null) {
                this.b = acquireContentProviderClient;
                return;
            }
            throw new RemoteException("Unable to acquire ContentProviderClient");
        }
        throw new RemoteException("com.google.android.gms is not the authority.");
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.common.appdoctor.package_name", this.a);
        return bundle;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
