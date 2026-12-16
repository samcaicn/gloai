package WV;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import java.util.concurrent.Executor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WL extends com.google.android.gms.common.internal.a {
    @Override // WV.A2
    public final int b() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface e(IBinder iBinder) {
        int i = AbstractBinderC0305Lu.a;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safebrowsing.internal.ISafeBrowsingService");
        if (queryLocalInterface instanceof InterfaceC0331Mu) {
            return (InterfaceC0331Mu) queryLocalInterface;
        }
        return new AbstractC0467Sa(iBinder, "com.google.android.gms.safebrowsing.internal.ISafeBrowsingService");
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] h() {
        return AbstractC0583Wm.c;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Executor i() {
        return null;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String n() {
        return "com.google.android.gms.safebrowsing.internal.ISafeBrowsingService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String o() {
        return "com.google.android.gms.safebrowsing.SafeBrowsingService.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean p() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean u() {
        return true;
    }
}
