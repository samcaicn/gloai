package WV;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import java.util.ArrayList;
import org.chromium.android_webview.services.SafeModeService;
import org.chromium.base.BuildInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC1920tM extends Binder implements InterfaceC0383Ou {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.android_webview.common.services.ISafeModeService");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.android_webview.common.services.ISafeModeService");
            return true;
        }
        if (i != 1) {
            if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            long r = r();
            parcel2.writeNoException();
            parcel2.writeLong(r);
            return true;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        Object obj = SafeModeService.b;
        String[] packagesForUid = AbstractC0721ah.a.getPackageManager().getPackagesForUid(Binder.getCallingUid());
        if (packagesForUid != null) {
            if (Binder.getCallingUid() != Process.myUid()) {
                for (String str : packagesForUid) {
                    C1984uM c1984uM = SafeModeService.c[0];
                    c1984uM.getClass();
                    if ("com.android.vending".equals(str)) {
                        if (!AbstractC0721ah.a.getPackageManager().hasSigningCertificate(str, c1984uM.a, 1)) {
                            if (BuildInfo.a()) {
                                if (AbstractC0721ah.a.getPackageManager().hasSigningCertificate(str, c1984uM.b, 1)) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
            synchronized (SafeModeService.b) {
                SafeModeService.a(createStringArrayList);
            }
            parcel2.writeNoException();
            return true;
        }
        Log.e("cr_WebViewSafeMode", "Unable to find any packages associated with calling UID (" + Binder.getCallingUid() + ")");
        throw new SecurityException("setSafeMode() may only be called by a trusted app");
    }

    @Override // WV.InterfaceC0383Ou
    public final long r() {
        Object obj = SafeModeService.b;
        return AbstractC0721ah.a.getSharedPreferences("webview_safemode_prefs", 0).getLong("LAST_MODIFIED_TIME", 0L);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
