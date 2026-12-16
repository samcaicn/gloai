package WV;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import java.util.HashMap;
import org.chromium.android_webview.services.DeveloperUiService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC1752qj extends Binder implements InterfaceC1953tt {
    public static final /* synthetic */ int b = 0;
    public final /* synthetic */ DeveloperUiService a;

    public BinderC1752qj(DeveloperUiService developerUiService) {
        this.a = developerUiService;
        attachInterface(this, "org.chromium.android_webview.common.services.IDeveloperUiService");
    }

    @Override // WV.InterfaceC1953tt
    public final void G(HashMap hashMap) {
        if (Binder.getCallingUid() == Process.myUid()) {
            Object obj = DeveloperUiService.b;
            synchronized (obj) {
                try {
                    DeveloperUiService.a(this.a, DeveloperUiService.c, hashMap);
                    DeveloperUiService.c = hashMap;
                    DeveloperUiService.c(hashMap);
                    if (DeveloperUiService.c.isEmpty()) {
                        DeveloperUiService developerUiService = this.a;
                        synchronized (obj) {
                            developerUiService.getPackageManager().setComponentEnabledSetting(new ComponentName(developerUiService, "org.chromium.android_webview.devui.DeveloperModeState"), 0, 1);
                            developerUiService.stopForeground(1);
                            developerUiService.stopSelf();
                        }
                    } else {
                        DeveloperUiService.b(this.a);
                    }
                } finally {
                }
            }
            return;
        }
        throw new SecurityException("setFlagOverrides() may only be called by the Developer UI app");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.android_webview.common.services.IDeveloperUiService");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.android_webview.common.services.IDeveloperUiService");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        G(parcel.readHashMap(BinderC1752qj.class.getClassLoader()));
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
